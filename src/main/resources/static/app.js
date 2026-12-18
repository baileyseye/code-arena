// =====================================================================
// Code Arena — local judge frontend
// =====================================================================

const API = '/api';
const SOLVED_KEY = 'codearena.solved.v1';
const PRACTICE_SOLVED_KEY = 'codearena.practice-solved.v1';
const PRACTICE_CODES_KEY = 'codearena.practice-codes.v1';
const DRAFTS_KEY = 'codearena.drafts.v1';
const LEGACY_SOLVED_KEY = 'testingclass.solved.v1';
const LEGACY_DRAFTS_KEY = 'testingclass.drafts.v1';

const CATEGORY_META = {
    'Алгоритмы': { color: '#5eead4', glyph: 'λ' },
    'Строки': { color: '#38bdf8', glyph: '“' },
    'Стек и очередь': { color: '#f472b6', glyph: '⌁' },
    'Стримы': { color: '#a78bfa', glyph: '≈' },
    'Стримы из объектов': { color: '#c084fc', glyph: '{}' },
    'Деревья': { color: '#c8f65d', glyph: '⋔' },
    'SQL': { color: '#38bdf8', glyph: '≡' },
    'Spring': { color: '#6ee7b7', glyph: '✧' },
    'LeetCode': { color: '#fbbf24', glyph: '◆' }
};

const FALLBACK_COLORS = ['#f472b6', '#38bdf8', '#facc15', '#34d399'];

const DIFFICULTY_META = {
    easy: { label: 'Легко', color: '#4ade80' },
    middle: { label: 'Средне', color: '#fbbf24' },
    hard: { label: 'Сложно', color: '#fb7185' }
};

const DIFFICULTY_RANK = { easy: 0, middle: 1, hard: 2 };

const storedSolved = readJSON(SOLVED_KEY, readJSON(LEGACY_SOLVED_KEY, []));
const storedSolvedPractices = readJSON(PRACTICE_SOLVED_KEY, []);
const storedPracticeCodes = readJSON(PRACTICE_CODES_KEY, {});
const storedDrafts = readJSON(DRAFTS_KEY, readJSON(LEGACY_DRAFTS_KEY, {}));

const state = {
    tasks: [],
    categories: [],
    category: null,
    categoriesCollapsed: false,
    difficulty: 'all',
    query: '',
    activeTask: null,
    solved: new Set(Array.isArray(storedSolved)
        ? storedSolved.filter(id => typeof id === 'string')
        : []),
    solvedPractices: new Set(Array.isArray(storedSolvedPractices)
        ? storedSolvedPractices.filter(id => typeof id === 'string')
        : []),
    drafts: storedDrafts && typeof storedDrafts === 'object' && !Array.isArray(storedDrafts)
        ? storedDrafts
        : {},
    practiceCodes: storedPracticeCodes && typeof storedPracticeCodes === 'object' && !Array.isArray(storedPracticeCodes)
        ? storedPracticeCodes
        : {},
    practiceParentId: null,
    running: false,
    solutionCache: {},
    lastSubmittedCode: null
};

let codeEditor = null;
let suppressDraft = false;
let draftTimer = null;
let toastTimer = null;

const els = {};

document.addEventListener('DOMContentLoaded', boot);

async function boot() {
    cacheElements();
    bindEvents();
    renderEmptyShell();

    try {
        const [categories, tasks] = await Promise.all([
            fetchJson(`${API}/categories`),
            fetchJson(`${API}/tasks`)
        ]);

        state.categories = categories;
        state.tasks = tasks;

        const validIds = new Set(tasks.map(task => task.id));
        state.solved = new Set([...state.solved].filter(id => validIds.has(id)));
        for (const id of Object.keys(state.drafts)) {
            if (!validIds.has(id) && !isPracticeId(id)) {
                delete state.drafts[id];
            }
        }
        persistSolved();
        persistDrafts();

        renderAll();

        await openFromHash();
    } catch (error) {
        console.error('Ошибка загрузки каталога:', error);
        els.taskList.innerHTML = '<div class="list-empty">Сервер недоступен. Запустите приложение и обновите страницу.</div>';
        showToast('Не удалось загрузить каталог задач. Проверьте, что сервер запущен.', 'error');
    }
}

function cacheElements() {
    els.welcome = document.getElementById('welcomeScreen');
    els.taskView = document.getElementById('taskView');
    els.breadcrumb = document.getElementById('breadcrumb');
    els.categoryList = document.getElementById('categoryList');
    els.categoryOverview = document.getElementById('categoryOverview');
    els.landingCategoryTags = document.getElementById('landingCategoryTags');
    els.difficultyFilter = document.getElementById('difficultyFilter');
    els.taskList = document.getElementById('taskList');
    els.taskListEmpty = document.getElementById('taskListEmpty');
    els.taskCountLabel = document.getElementById('taskCountLabel');
    els.suggestedTasks = document.getElementById('suggestedTasks');
    els.searchInput = document.getElementById('searchInput');
    els.progressRing = document.getElementById('progressRing');
    els.solvedPercent = document.getElementById('solvedPercent');
    els.solvedCount = document.getElementById('solvedCount');
    els.totalCount = document.getElementById('totalCount');
    els.landingSolvedCount = document.getElementById('landingSolvedCount');
    els.landingTotalCount = document.getElementById('landingTotalCount');
    els.landingProgressBar = document.getElementById('landingProgressBar');
    els.statTasks = document.getElementById('statTasks');
    els.statCategories = document.getElementById('statCategories');
    els.statTests = document.getElementById('statTests');
    els.statSolved = document.getElementById('statSolved');
    els.taskTitle = document.getElementById('taskTitle');
    els.taskCategory = document.getElementById('taskCategory');
    els.taskDifficulty = document.getElementById('taskDifficulty');
    els.taskSolvedBadge = document.getElementById('taskSolvedBadge');
    els.taskTestsHint = document.getElementById('taskTestsHint');
    els.taskSignature = document.getElementById('taskSignature');
    els.taskDescription = document.getElementById('taskDescription');
    els.theoryBlock = document.getElementById('theoryBlock');
    els.taskTheory = document.getElementById('taskTheory');
    els.taskSqlSetup = document.getElementById('taskSqlSetup');
    els.taskSqlSetupCode = document.getElementById('taskSqlSetupCode');
    els.fileTabName = document.getElementById('fileTabName');
    els.langPill = document.getElementById('langPill');
    els.guideBlock = document.getElementById('guideBlock');
    els.hintLevelLabel = document.getElementById('hintLevelLabel');
    els.taskDirection = document.getElementById('taskDirection');
    els.hintPatternAction = document.getElementById('hintPatternAction');
    els.showPatternBtn = document.getElementById('showPatternBtn');
    els.hintPattern = document.getElementById('hintPattern');
    els.taskTechnique = document.getElementById('taskTechnique');
    els.taskExplanation = document.getElementById('taskExplanation');
    els.hintStepsAction = document.getElementById('hintStepsAction');
    els.showStepsBtn = document.getElementById('showStepsBtn');
    els.hintSteps = document.getElementById('hintSteps');
    els.taskSteps = document.getElementById('taskSteps');
    els.taskStepsProgress = document.getElementById('taskStepsProgress');
    els.taskComplexity = document.getElementById('taskComplexity');
    els.solutionBlock = document.getElementById('solutionBlock');
    els.showSolutionBtn = document.getElementById('showSolutionBtn');
    els.showSolutionLabel = document.getElementById('showSolutionLabel');
    els.solutionModal = document.getElementById('solutionModal');
    els.solutionModalTask = document.getElementById('solutionModalTask');
    els.closeSolutionBtn = document.getElementById('closeSolutionBtn');
    els.solutionComplexity = document.getElementById('solutionComplexity');
    els.solutionAlternativeText = document.getElementById('solutionAlternativeText');
    els.userSolutionCode = document.getElementById('userSolutionCode');
    els.referenceSolutionCode = document.getElementById('referenceSolutionCode');
    els.taskExamples = document.getElementById('taskExamples');
    els.runBtn = document.getElementById('runBtn');
    els.runIcon = document.getElementById('runIcon');
    els.runLabel = document.getElementById('runLabel');
    els.resetBtn = document.getElementById('resetBtn');
    els.backBtn = document.getElementById('backBtn');
    els.prevStepBtn = document.getElementById('prevStepBtn');
    els.prevStepTitle = document.getElementById('prevStepTitle');
    els.nextStepBtn = document.getElementById('nextStepBtn');
    els.nextStepTitle = document.getElementById('nextStepTitle');
    els.draftState = document.getElementById('draftState');
    els.compileErrors = document.getElementById('compileErrors');
    els.testResults = document.getElementById('testResults');
    els.emptyResults = document.getElementById('emptyResults');
    els.resultSummary = document.getElementById('resultSummary');
    els.resultProgressBar = document.getElementById('resultProgressBar');
    els.nextTaskBar = document.getElementById('nextTaskBar');
    els.nextTaskBtn = document.getElementById('nextTaskBtn');
    els.skipTaskBtn = document.getElementById('skipTaskBtn');
    els.nextTaskTitle = document.getElementById('nextTaskTitle');
    els.menuBtn = document.getElementById('menuBtn');
    els.sidebarOverlay = document.getElementById('sidebarOverlay');
    els.toast = document.getElementById('toast');
    els.clearFiltersBtn = document.getElementById('clearFiltersBtn');
    els.clearSearchBtn = document.getElementById('clearSearchBtn');
    els.landingScrollCue = document.getElementById('landingScrollCue');
}

function bindEvents() {
    els.welcome.addEventListener('scroll', updateLandingScrollCue, { passive: true });
    updateLandingScrollCue();

    document.getElementById('randomBtn').addEventListener('click', openRandomTask);
    document.getElementById('heroRandomBtn').addEventListener('click', openRandomTask);
    document.getElementById('heroStartBtn').addEventListener('click', openEasyTask);
    document.getElementById('brandHome').addEventListener('click', event => {
        event.preventDefault();
        goHome();
    });

    els.runBtn.addEventListener('click', runTask);
    els.resetBtn.addEventListener('click', resetTask);
    els.backBtn.addEventListener('click', goBack);
    els.prevStepBtn.addEventListener('click', openPrevStep);
    els.nextStepBtn.addEventListener('click', openNextStep);
    els.nextTaskBtn.addEventListener('click', openNextTask);
    els.skipTaskBtn.addEventListener('click', openNextTask);
    els.showPatternBtn.addEventListener('click', revealPatternHint);
    els.showStepsBtn.addEventListener('click', revealStepsHint);
    els.showSolutionBtn.addEventListener('click', toggleSolution);
    els.solutionModal.addEventListener('click', event => {
        if (event.target.closest('[data-solution-close]')) {
            closeSolutionModal();
        }
    });

    els.categoryList.addEventListener('click', event => {
        if (event.target.closest('[data-expand-categories]')) {
            state.categoriesCollapsed = false;
            renderCategories();
            return;
        }
        const row = event.target.closest('[data-category]');
        if (row) {
            selectCategory(row.dataset.category || null);
        }
    });

    els.categoryOverview.addEventListener('click', event => {
        const card = event.target.closest('[data-category]');
        if (card) {
            openCategory(card.dataset.category);
        }
    });

    els.landingCategoryTags.addEventListener('click', event => {
        const tag = event.target.closest('[data-landing-category]');
        if (tag) {
            openCategory(tag.dataset.landingCategory);
        }
    });

    els.difficultyFilter.addEventListener('click', event => {
        const chip = event.target.closest('[data-difficulty]');
        if (!chip) {
            return;
        }
        state.difficulty = chip.dataset.difficulty;
        renderDifficultyFilter();
        renderTaskList();
    });

    els.taskList.addEventListener('click', event => {
        const row = event.target.closest('[data-task-id]');
        if (!row) {
            return;
        }
        const task = state.tasks.find(item => item.id === row.dataset.taskId);
        if (task) {
            showTask(task);
        }
    });

    els.suggestedTasks.addEventListener('click', event => {
        const row = event.target.closest('[data-task-id]');
        if (!row) {
            return;
        }
        const task = state.tasks.find(item => item.id === row.dataset.taskId);
        if (task) {
            clearFilters();
            showTask(task);
        }
    });

    els.breadcrumb.addEventListener('click', event => {
        if (event.target.closest('[data-home]')) {
            goHome();
            return;
        }
        const practiceParent = event.target.closest('[data-practice-parent]');
        if (practiceParent) {
            const parentTask = state.tasks.find(task => task.id === practiceParent.dataset.practiceParent);
            if (parentTask) {
                showTask(parentTask);
            }
            return;
        }
        const categoryCrumb = event.target.closest('[data-category-crumb]');
        if (categoryCrumb) {
            state.category = categoryCrumb.dataset.categoryCrumb;
            state.difficulty = 'all';
            renderCategories();
            renderDifficultyFilter();
            renderTaskList();
            goHome();
        }
    });

    els.clearFiltersBtn.addEventListener('click', () => clearFilters());
    els.clearSearchBtn.addEventListener('click', () => clearFilters());

    els.searchInput.addEventListener('input', () => {
        clearTimeout(els.searchInput._timer);
        els.searchInput._timer = setTimeout(() => {
            state.query = els.searchInput.value.trim();
            renderDifficultyFilter();
            renderTaskList();
        }, 140);
    });

    els.searchInput.addEventListener('keydown', event => {
        if (event.key === 'Escape') {
            event.stopPropagation();
            els.searchInput.value = '';
            state.query = '';
            renderDifficultyFilter();
            renderTaskList();
            els.searchInput.blur();
        }
    });

    els.menuBtn.addEventListener('click', () => {
        if (window.matchMedia('(max-width: 960px)').matches) {
            document.body.classList.add('sidebar-open');
        } else {
            document.body.classList.toggle('sidebar-collapsed');
        }
    });
    els.sidebarOverlay.addEventListener('click', closeSidebar);

    els.taskSteps.addEventListener('click', event => {
        const button = event.target.closest('[data-practice-id]');
        if (button) {
            openPractice(button.dataset.practiceId, button.dataset.practiceTitle || '');
        }
    });

    document.addEventListener('keydown', handleGlobalKeydown);
    window.addEventListener('hashchange', openFromHash);
    window.addEventListener('popstate', openFromHistory);
}

function updateLandingScrollCue() {
    if (!els.landingScrollCue || !els.welcome) {
        return;
    }
    const hidden = els.welcome.scrollTop > 24;
    els.landingScrollCue.classList.toggle('is-hidden', hidden);
    els.landingScrollCue.setAttribute('aria-hidden', hidden ? 'true' : 'false');
    els.landingScrollCue.tabIndex = hidden ? -1 : 0;
}

function readTaskIdFromHash() {
    if (!location.hash.startsWith('#task=')) {
        return null;
    }
    try {
        return decodeURIComponent(location.hash.slice('#task='.length));
    } catch (error) {
        return null;
    }
}

async function openFromHash() {
    const id = readTaskIdFromHash();
    if (!id) {
        if (state.activeTask) {
            goHome({ skipHistory: true });
        } else if (!history.state) {
            history.replaceState({ view: 'home' }, '', location.pathname + location.search);
        }
        return;
    }

    if (state.activeTask && state.activeTask.id === id) {
        return;
    }

    const parentId = history.state && history.state.practiceParentId
        ? history.state.practiceParentId
        : state.practiceParentId;
    await openTaskById(id, parentId, { replaceHistory: true });
}

async function openFromHistory(event) {
    const entry = event.state;
    if (entry && entry.taskId) {
        if (state.activeTask && state.activeTask.id === entry.taskId) {
            return;
        }
        await openTaskById(entry.taskId, entry.practiceParentId || null, { skipHistory: true });
        return;
    }

    if (state.activeTask) {
        goHome({ skipHistory: true });
    }
}

async function openTaskById(id, parentId, options = {}) {
    const catalogTask = state.tasks.find(task => task.id === id);
    if (catalogTask) {
        showTask(catalogTask, options);
        return;
    }

    try {
        const practice = await fetchJson(`${API}/tasks/${encodeURIComponent(id)}`);
        showTask(practice, { ...options, returnTaskId: parentId });
    } catch (error) {
        goHome({ skipHistory: true });
    }
}

function handleGlobalKeydown(event) {
    const modalOpen = els.solutionModal && !els.solutionModal.hidden;
    if (modalOpen) {
        if (event.key === 'Escape') {
            event.preventDefault();
            closeSolutionModal();
        }
        return;
    }

    if ((event.ctrlKey || event.metaKey) && event.key === 'Enter') {
        event.preventDefault();
        runTask();
        return;
    }

    const typing = isTyping();

    if (event.key === '/' && !typing) {
        event.preventDefault();
        els.searchInput.focus();
        return;
    }

    if ((event.key === 'r' || event.key === 'R') && !typing
        && !event.ctrlKey && !event.metaKey && !event.altKey) {
        event.preventDefault();
        openRandomTask();
        return;
    }

    if (event.key === 'Escape') {
        if (document.body.classList.contains('sidebar-open')) {
            closeSidebar();
            return;
        }
        if (!typing && state.activeTask) {
            goHome();
        }
    }
}

function isTyping() {
    const active = document.activeElement;
    if (!active) {
        return false;
    }
    return active.tagName === 'INPUT'
        || active.tagName === 'TEXTAREA'
        || active.tagName === 'SELECT'
        || active.isContentEditable;
}

// =====================================================================
// Data helpers
// =====================================================================

async function fetchJson(url, options) {
    const response = await fetch(url, options);
    if (!response.ok) {
        throw new Error(`HTTP ${response.status} для ${url}`);
    }
    return response.json();
}

function readJSON(key, fallback) {
    try {
        const raw = localStorage.getItem(key);
        return raw ? JSON.parse(raw) : fallback;
    } catch (error) {
        return fallback;
    }
}

function writeJSON(key, value) {
    try {
        localStorage.setItem(key, JSON.stringify(value));
    } catch (error) {
        // localStorage может быть недоступен — приложение продолжает работать.
    }
}

function persistSolved() {
    writeJSON(SOLVED_KEY, [...state.solved]);
}

function persistSolvedPractices() {
    writeJSON(PRACTICE_SOLVED_KEY, [...state.solvedPractices]);
}

function persistDrafts() {
    writeJSON(DRAFTS_KEY, state.drafts);
}

function persistPracticeCodes() {
    writeJSON(PRACTICE_CODES_KEY, state.practiceCodes);
}

function isPracticeId(id) {
    return typeof id === 'string' && (id.startsWith('p-') || id.includes('--step-'));
}

function metaForCategory(category) {
    if (CATEGORY_META[category]) {
        return CATEGORY_META[category];
    }
    const hash = [...String(category)].reduce((sum, char) => sum + char.charCodeAt(0), 0);
    return {
        color: FALLBACK_COLORS[hash % FALLBACK_COLORS.length],
        glyph: '•'
    };
}

function metaForDifficulty(difficulty) {
    return DIFFICULTY_META[difficulty] || { label: difficulty || '—', color: '#949db2' };
}

function getBaseFilteredTasks() {
    const query = state.query.toLowerCase();
    return state.tasks.filter(task => {
        if (state.category && task.category !== state.category) {
            return false;
        }
        if (!query) {
            return true;
        }
        return [task.title, task.category, task.description, task.signature,
            task.technique, task.explanation, ...(Array.isArray(task.steps) ? task.steps : [])]
            .some(value => String(value || '').toLowerCase().includes(query));
    });
}

function getFilteredTasks() {
    const base = getBaseFilteredTasks();
    if (state.difficulty === 'all') {
        return base;
    }
    return base.filter(task => task.difficulty === state.difficulty);
}

function getVisibleTaskOrder() {
    const tasks = getFilteredTasks();
    if (state.category) {
        return tasks;
    }
    return state.categories.flatMap(category => tasks.filter(task => task.category === category));
}

function findNextTask() {
    if (!state.activeTask) {
        return null;
    }
    const ordered = getVisibleTaskOrder();
    const index = ordered.findIndex(task => task.id === state.activeTask.id);
    if (index >= 0) {
        return ordered[index + 1] || null;
    }
    const rawIndex = state.tasks.findIndex(task => task.id === state.activeTask.id);
    return rawIndex >= 0 ? (state.tasks[rawIndex + 1] || null) : null;
}

function updateNextTaskButton(task) {
    if (!els.nextTaskBar) {
        return;
    }
    const catalogTask = Boolean(task) && isCatalogTask(task);
    const next = catalogTask ? findNextTask() : null;
    if (!next) {
        els.nextTaskBar.hidden = true;
        els.nextTaskTitle.textContent = '';
        if (els.nextTaskBtn) {
            els.nextTaskBtn.hidden = true;
        }
        if (els.skipTaskBtn) {
            els.skipTaskBtn.hidden = true;
        }
        return;
    }
    const solved = state.solved.has(task.id);
    els.nextTaskTitle.textContent = next.title;
    els.nextTaskBar.hidden = false;
    els.nextTaskBtn.hidden = !solved;
    els.skipTaskBtn.hidden = solved;
}

function openNextTask() {
    const next = findNextTask();
    if (next) {
        showTask(next);
    }
}

function escapeHtml(value) {
    if (value === null || value === undefined) {
        return '';
    }
    return String(value).replace(/[&<>"']/g, char => ({
        '&': '&amp;',
        '<': '&lt;',
        '>': '&gt;',
        '"': '&quot;',
        "'": '&#39;'
    }[char]));
}

function displayValue(value) {
    if (value === null || value === undefined) {
        return 'null';
    }
    if (value === '') {
        return '""';
    }
    return String(value);
}

// =====================================================================
// Rendering — shell / catalog
// =====================================================================

function renderEmptyShell() {
    els.solvedPercent.textContent = '0%';
    els.solvedCount.textContent = '0';
    els.totalCount.textContent = '0';
}

function renderAll() {
    renderCategories();
    renderDifficultyFilter();
    renderTaskList();
    renderOverview();
    renderSuggestions();
    renderStats();
    renderProgress();
    renderBreadcrumb(null);
}

function renderLandingTags() {
    if (!els.landingCategoryTags) {
        return;
    }
    els.landingCategoryTags.innerHTML = state.categories.map(category => {
        const meta = metaForCategory(category);
        const count = state.tasks.filter(task => task.category === category).length;
        return `
            <button type="button" class="landing-tag" data-landing-category="${escapeHtml(category)}"
                    style="--cat: ${meta.color}">
                <span>${meta.glyph}</span>
                ${escapeHtml(category)}
                <b>${count}</b>
            </button>`;
    }).join('');
}

function renderStats() {
    renderLandingTags();
    els.statTasks.textContent = state.tasks.length;
    els.statCategories.textContent = state.categories.length;
    els.statTests.textContent = state.tasks.reduce((sum, task) => sum + (task.testsCount || 0), 0);
    els.statSolved.textContent = state.solved.size;
    els.solvedCount.textContent = state.solved.size;
    els.totalCount.textContent = state.tasks.length;
    if (els.landingSolvedCount) {
        els.landingSolvedCount.textContent = state.solved.size;
    }
    if (els.landingTotalCount) {
        els.landingTotalCount.textContent = state.tasks.length;
    }
}

function renderProgress() {
    const total = state.tasks.length;
    const solved = state.solved.size;
    const percent = total ? Math.round((solved / total) * 100) : 0;
    els.progressRing.style.setProperty('--progress', percent);
    els.solvedPercent.textContent = `${percent}%`;
    if (els.landingProgressBar) {
        els.landingProgressBar.style.width = `${percent}%`;
    }
}

function renderCategories() {
    const scroller = document.querySelector('.sidebar-scroll');
    if (scroller) {
        scroller.classList.toggle('categories-collapsed', state.categoriesCollapsed);
    }

    if (state.categoriesCollapsed) {
        const activeName = state.category || 'Все задачи';
        els.categoryList.innerHTML = `
            <button type="button" class="category-expand-btn" data-expand-categories>
                <span>Развернуть</span>
                <span class="category-expand-current">${escapeHtml(activeName)}</span>
            </button>`;
        return;
    }

    const rows = [{
        category: null,
        name: 'Все задачи',
        color: '#c8f65d',
        glyph: '✦',
        count: state.tasks.length
    }];

    for (const category of state.categories) {
        const meta = metaForCategory(category);
        rows.push({
            category,
            name: category,
            color: meta.color,
            glyph: meta.glyph,
            count: state.tasks.filter(task => task.category === category).length
        });
    }

    els.categoryList.innerHTML = rows.map(row => {
        const active = state.category === row.category;
        return `
            <button type="button" class="category-row ${active ? 'active' : ''}" aria-pressed="${active}"
                    data-category="${escapeHtml(row.category || '')}">
                <span class="cat-icon" style="--cat: ${row.color}">${row.glyph}</span>
                <span class="cat-name">${escapeHtml(row.name)}</span>
                <span class="cat-count">${row.count}</span>
            </button>`;
    }).join('');
}

function renderDifficultyFilter() {
    const base = getBaseFilteredTasks();
    const counts = {
        all: base.length,
        easy: base.filter(task => task.difficulty === 'easy').length,
        middle: base.filter(task => task.difficulty === 'middle').length,
        hard: base.filter(task => task.difficulty === 'hard').length
    };

    const chips = [
        { key: 'all', label: 'Все' },
        { key: 'easy', label: 'Легко' },
        { key: 'middle', label: 'Средне' },
        { key: 'hard', label: 'Сложно' }
    ];

    els.difficultyFilter.innerHTML = chips.map(chip => `
        <button type="button" class="diff-chip ${state.difficulty === chip.key ? 'active' : ''}"
                aria-pressed="${state.difficulty === chip.key}" data-difficulty="${chip.key}">
            ${chip.label}<span class="chip-count">${counts[chip.key]}</span>
        </button>`).join('');
}

function renderTaskList() {
    const tasks = getFilteredTasks();
    const total = state.tasks.length;

    els.taskCountLabel.textContent = tasks.length === total
        ? String(total)
        : `${tasks.length} / ${total}`;

    if (!tasks.length) {
        els.taskList.hidden = true;
        els.taskList.innerHTML = '';
        els.taskListEmpty.hidden = false;
        if (els.nextTaskBar) {
            els.nextTaskBar.hidden = true;
        }
        return;
    }

    els.taskList.hidden = false;
    els.taskListEmpty.hidden = true;

    if (state.category) {
        els.taskList.innerHTML = tasks.map(taskRowHtml).join('');
        if (state.activeTask) {
            updateNextTaskButton(state.activeTask);
        }
        return;
    }

    els.taskList.innerHTML = state.categories.map(category => {
        const group = tasks.filter(task => task.category === category);
        if (!group.length) {
            return '';
        }
        return `
            <div class="task-group">
                <div class="task-group-head">
                    <span>${escapeHtml(category)}</span>
                    <span>${group.length}</span>
                </div>
                ${group.map(taskRowHtml).join('')}
            </div>`;
    }).join('');

    if (state.activeTask) {
        updateNextTaskButton(state.activeTask);
    }
}

function taskRowHtml(task) {
    const difficulty = metaForDifficulty(task.difficulty);
    const solved = state.solved.has(task.id);
    const active = state.activeTask && state.activeTask.id === task.id;
    return `
        <button type="button" class="task-row ${active ? 'active' : ''} ${solved ? 'solved' : ''}"
                ${active ? 'aria-current="true"' : ''} data-task-id="${escapeHtml(task.id)}">
            <span class="task-diff-dot" style="--diff: ${difficulty.color}"></span>
            <span class="task-name">${escapeHtml(task.title)}</span>
            ${solved ? '<span class="task-check" title="решено">✓</span>' : ''}
        </button>`;
}

function renderOverview() {
    els.categoryOverview.innerHTML = state.categories.map(category => {
        const meta = metaForCategory(category);
        const tasks = state.tasks.filter(task => task.category === category);
        const solved = tasks.filter(task => state.solved.has(task.id)).length;
        const percent = tasks.length ? Math.round((solved / tasks.length) * 100) : 0;

        return `
            <button type="button" class="cat-card" data-category="${escapeHtml(category)}"
                    style="--cat: ${meta.color}" aria-label="Открыть категорию ${escapeHtml(category)}">
                <span class="cat-card-top">
                    <span class="cat-glyph">${meta.glyph}</span>
                    <span class="cat-card-count">${solved} / ${tasks.length}</span>
                </span>
                <span class="cat-card-name">${escapeHtml(category)}</span>
                <span class="mini-progress"><span style="width: ${percent}%"></span></span>
            </button>`;
    }).join('');
}

function renderSuggestions() {
    const picks = chooseSuggestions(3);
    els.suggestedTasks.innerHTML = picks.map((task, index) => {
        const difficulty = metaForDifficulty(task.difficulty);
        return `
            <button type="button" class="suggested-task" data-task-id="${escapeHtml(task.id)}">
                <span class="suggested-index">${String(index + 1).padStart(2, '0')}</span>
                <span class="suggested-main">
                    <span class="suggested-title">${escapeHtml(task.title)}</span>
                    <span class="suggested-cat">${escapeHtml(task.category)} · ${task.testsCount || 0} тестов</span>
                </span>
                <span class="suggested-diff" style="--diff: ${difficulty.color}">${difficulty.label}</span>
                <span class="suggested-arrow">→</span>
            </button>`;
    }).join('');
}

function chooseSuggestions(limit) {
    const unsolved = state.tasks.filter(task => !state.solved.has(task.id));
    const ordered = [...unsolved].sort((first, second) => {
        const byDifficulty = (DIFFICULTY_RANK[first.difficulty] ?? 9) - (DIFFICULTY_RANK[second.difficulty] ?? 9);
        return byDifficulty !== 0
            ? byDifficulty
            : first.title.localeCompare(second.title, 'ru');
    });

    const picks = [];
    const usedCategories = new Set();

    for (const task of ordered) {
        if (!usedCategories.has(task.category)) {
            picks.push(task);
            usedCategories.add(task.category);
        }
        if (picks.length === limit) {
            return picks;
        }
    }

    for (const task of state.tasks) {
        if (picks.length === limit) {
            break;
        }
        if (!picks.includes(task)) {
            picks.push(task);
        }
    }

    return picks;
}

// =====================================================================
// Navigation / task view
// =====================================================================

function selectCategory(category) {
    state.category = state.category === category ? null : category;
    state.categoriesCollapsed = true;
    renderCategories();
    renderDifficultyFilter();
    renderTaskList();
}

function openCategory(category) {
    state.category = category;
    state.categoriesCollapsed = true;
    state.difficulty = 'all';
    state.query = '';
    els.searchInput.value = '';
    renderCategories();
    renderDifficultyFilter();
    renderTaskList();

    const firstTask = state.tasks.find(task => task.category === category && task.difficulty === 'easy')
        || state.tasks.find(task => task.category === category);

    if (firstTask) {
        showTask(firstTask);
    }
}

function openRandomTask() {
    if (!state.tasks.length) {
        return;
    }
    const pool = state.tasks.filter(task => !state.activeTask || task.id !== state.activeTask.id);
    const unsolved = pool.filter(task => !state.solved.has(task.id));
    const candidates = unsolved.length ? unsolved : pool;
    const task = candidates[Math.floor(Math.random() * candidates.length)];
    if (!task) {
        return;
    }
    clearFilters();
    showTask(task);
}

function openEasyTask() {
    const easy = state.tasks.filter(task => task.difficulty === 'easy');
    const unsolved = easy.filter(task => !state.solved.has(task.id));
    const task = (unsolved.length ? unsolved : easy)[0];
    if (!task) {
        return;
    }
    clearFilters();
    showTask(task);
}

function clearFilters(render = true) {
    state.category = null;
    state.categoriesCollapsed = false;
    state.difficulty = 'all';
    state.query = '';
    els.searchInput.value = '';

    if (render) {
        renderCategories();
        renderDifficultyFilter();
        renderTaskList();
    }
}

function isCatalogTask(task) {
    return Boolean(task) && state.tasks.some(item => item.id === task.id);
}

async function openPractice(practiceId, title, parentIdOverride) {
    if (!practiceId) {
        return;
    }
    try {
        const practice = await fetchJson(`${API}/tasks/${encodeURIComponent(practiceId)}`);
        const parentId = parentIdOverride || (state.activeTask && isCatalogTask(state.activeTask)
            ? state.activeTask.id
            : state.practiceParentId);
        const initialCode = resolveStepInitialCode(practice, parentId);
        showTask(practice, { returnTaskId: parentId, initialCode });
    } catch (error) {
        console.error('Не удалось открыть практику:', error);
        showToast(`Практика «${title || practiceId}» не загрузилась.`, 'error');
    }
}

function resolvePracticeNavigation(task, parentId) {
    if (!task || !task.id) {
        return null;
    }
    const parentTask = parentId
        ? state.tasks.find(item => item.id === parentId)
        : state.tasks.find(item => Array.isArray(item.practices)
            && item.practices.some(link => link && link.taskId === task.id));
    if (!parentTask || !Array.isArray(parentTask.practices)) {
        return null;
    }
    const practices = [...parentTask.practices].sort((a, b) => Number(a.step) - Number(b.step));
    const index = practices.findIndex(link => link && link.taskId === task.id);
    if (index < 0) {
        return null;
    }
    return {
        parentTask,
        practices,
        index,
        previous: practices[index - 1] || null,
        next: practices[index + 1] || null
    };
}

function resolveStepInitialCode(task, parentId) {
    const navigation = resolvePracticeNavigation(task, parentId);
    const code = navigation && navigation.previous
        ? state.practiceCodes[navigation.previous.taskId]
        : null;
    return typeof code === 'string' && code ? code : null;
}

function updateStepNavigationButtons(task) {
    const isPractice = Boolean(task) && !isCatalogTask(task);
    const navigation = isPractice
        ? resolvePracticeNavigation(task, state.practiceParentId)
        : null;
    updateStepButton(els.prevStepBtn, els.prevStepTitle,
        navigation ? navigation.previous : null, 'предыдущему');
    updateStepButton(els.nextStepBtn, els.nextStepTitle,
        navigation ? navigation.next : null, 'следующему');
}

function updateStepButton(button, titleElement, link, direction) {
    if (!button) {
        return;
    }
    if (!link) {
        button.hidden = true;
        button.removeAttribute('title');
        if (titleElement) {
            titleElement.textContent = '';
        }
        return;
    }
    const title = link.title || `Шаг ${Number(link.step) + 1}`;
    if (titleElement) {
        titleElement.textContent = title;
    }
    button.title = `Перейти к ${direction} шагу: ${title}`;
    button.hidden = false;
}

function openPrevStep() {
    openStepByOffset(-1);
}

function openNextStep() {
    openStepByOffset(1);
}

function openStepByOffset(offset) {
    const task = state.activeTask;
    if (!task) {
        return;
    }
    const navigation = resolvePracticeNavigation(task, state.practiceParentId);
    if (!navigation) {
        return;
    }
    const target = offset < 0 ? navigation.previous : navigation.next;
    if (!target) {
        return;
    }
    openPractice(target.taskId, target.title || '', navigation.parentTask.id);
}

function showTask(task, options = {}) {
    flushDraft();

    const isPractice = !isCatalogTask(task);
    const historyParentId = history.state && history.state.practiceParentId
        ? history.state.practiceParentId
        : null;
    if (!isPractice) {
        state.practiceParentId = null;
    } else if (options.returnTaskId) {
        state.practiceParentId = options.returnTaskId;
    } else if (state.activeTask && isCatalogTask(state.activeTask)) {
        state.practiceParentId = state.activeTask.id;
    } else if (!state.practiceParentId) {
        const navigation = resolvePracticeNavigation(task, null);
        state.practiceParentId = navigation && navigation.parentTask
            ? navigation.parentTask.id
            : null;
    }

    const stepParentId = options.returnTaskId || historyParentId || state.practiceParentId;
    const initialCode = options.initialCode !== undefined
        ? options.initialCode
        : (isPractice ? resolveStepInitialCode(task, stepParentId) : null);

    state.activeTask = task;

    els.welcome.hidden = true;
    els.taskView.hidden = false;

    renderBreadcrumb(task);

    els.taskTitle.textContent = task.title;

    const categoryMeta = metaForCategory(task.category);
    els.taskCategory.textContent = task.category;
    els.taskCategory.style.setProperty('--cat', categoryMeta.color);

    const difficulty = metaForDifficulty(task.difficulty);
    els.taskDifficulty.textContent = difficulty.label;
    els.taskDifficulty.style.setProperty('--diff', difficulty.color);

    const taskSolved = isPractice
        ? state.solvedPractices.has(task.id)
        : state.solved.has(task.id);
    els.taskSolvedBadge.hidden = !taskSolved;
    els.backBtn.textContent = state.practiceParentId ? '← К задаче' : '← Каталог';
    els.backBtn.title = state.practiceParentId ? 'Вернуться к задаче' : 'Вернуться в каталог';
    els.taskTestsHint.textContent = `${task.testsCount || 0} тест-кейсов`;

    const language = String(task.language || '').toLowerCase();
    const isSql = language === 'sql';
    const isSpring = language === 'spring';
    els.fileTabName.textContent = isSql ? 'query.sql' : 'Solution.java';
    els.langPill.textContent = isSql ? 'PostgreSQL' : (isSpring ? 'Spring' : 'Java 21');
    els.runLabel.textContent = isSql ? 'Выполнить' : (isSpring ? 'Проверить' : 'Запустить');
    els.taskSqlSetup.hidden = !isSql || !task.setupSql;
    els.taskSqlSetupCode.textContent = isSql ? (task.setupSql || '') : '';

    renderSignature(task.signature);
    els.taskDescription.textContent = task.description || '';
    els.theoryBlock.hidden = !task.theory;
    els.taskTheory.textContent = task.theory || '';
    state.lastSubmittedCode = null;
    resetGuide();
    renderGuide(task);
    resetSolutionBlock();
    renderExamples(task);

    initEditorIfNeeded();

    if (codeEditor) {
        codeEditor.session.setMode(isSql ? 'ace/mode/sql' : 'ace/mode/java');
        codeEditor.session.setTabSize(isSql ? 2 : 4);
        codeEditor.session.setUseSoftTabs(true);
    }

    if (codeEditor) {
        const hasDraft = Object.prototype.hasOwnProperty.call(state.drafts, task.id);
        suppressDraft = true;
        codeEditor.session.setValue(hasDraft ? state.drafts[task.id] : (initialCode || task.starterCode || ''));
        codeEditor.clearSelection();
        codeEditor.moveCursorTo(0, 0);
        suppressDraft = false;
        setDraftState(hasDraft ? 'черновик' : 'новый файл');

        requestAnimationFrame(() => {
            codeEditor.resize();
            codeEditor.focus();
        });
    }

    syncTaskHistory(task, options);

    resetResults();
    updateNextTaskButton(task);
    updateStepNavigationButtons(task);
    renderTaskList();
    closeSidebar();

    revealActiveTaskRow();
    requestAnimationFrame(revealActiveTaskRow);
}

function syncTaskHistory(task, options) {
    if (options.skipHistory) {
        return;
    }

    const hash = `#task=${encodeURIComponent(task.id)}`;
    const entry = {
        view: 'task',
        taskId: task.id,
        practiceParentId: state.practiceParentId || null
    };

    if (options.replaceHistory
        || (history.state && history.state.taskId === task.id && location.hash === hash)) {
        history.replaceState(entry, '', hash);
        return;
    }

    history.pushState(entry, '', hash);
}

function revealActiveTaskRow() {
    const activeRow = els.taskList.querySelector('.task-row.active');
    const scroller = document.querySelector('.sidebar-scroll');
    const sticky = document.querySelector('.side-section:first-child');
    if (!activeRow || !scroller) {
        return;
    }

    const scrollerRect = scroller.getBoundingClientRect();
    const stickyBottom = sticky ? sticky.getBoundingClientRect().bottom : scrollerRect.top;
    const rowRect = activeRow.getBoundingClientRect();
    const visibleTop = stickyBottom + 6;
    const visibleBottom = scrollerRect.bottom - 6;

    if (rowRect.top >= visibleTop && rowRect.bottom <= visibleBottom) {
        return;
    }

    const rowCenter = rowRect.top + rowRect.height / 2;
    const targetCenter = (visibleTop + visibleBottom) / 2;
    scroller.scrollTop = Math.max(0, scroller.scrollTop + rowCenter - targetCenter);
}

function renderSignature(signature) {
    const value = signature || '';
    if (window.Prism && Prism.languages && Prism.languages.java) {
        els.taskSignature.innerHTML = Prism.highlight(value, Prism.languages.java, 'java');
    } else {
        els.taskSignature.textContent = value;
    }
}

function resetGuide() {
    els.guideBlock.open = false;
    els.hintLevelLabel.textContent = '1 из 3';
    els.hintPattern.hidden = true;
    els.hintPatternAction.hidden = false;
    els.hintSteps.hidden = true;
    els.hintStepsAction.hidden = true;
    if (els.taskStepsProgress) {
        els.taskStepsProgress.hidden = true;
    }
}

function revealPatternHint() {
    els.hintPattern.hidden = false;
    els.hintPatternAction.hidden = true;
    els.hintStepsAction.hidden = false;
    els.hintLevelLabel.textContent = '2 из 3';
}

function revealStepsHint() {
    els.hintSteps.hidden = false;
    els.hintStepsAction.hidden = true;
    els.hintLevelLabel.textContent = '3 из 3';
}

function resetSolutionBlock() {
    els.solutionBlock.hidden = false;
    els.solutionModal.hidden = true;
    els.showSolutionLabel.textContent = 'Показать разбор и эталон';
    els.solutionComplexity.textContent = '';
    els.solutionComplexity.hidden = true;
    els.solutionAlternativeText.textContent = '';
    els.userSolutionCode.textContent = '';
    els.referenceSolutionCode.textContent = '';
    if (els.solutionModalTask) {
        els.solutionModalTask.textContent = '';
    }
}

function closeSolutionModal() {
    if (!els.solutionModal || els.solutionModal.hidden) {
        return;
    }
    els.solutionModal.hidden = true;
    if (els.showSolutionBtn) {
        els.showSolutionBtn.focus();
    }
}

async function toggleSolution() {
    if (!state.activeTask) {
        return;
    }
    if (els.solutionModal && !els.solutionModal.hidden) {
        closeSolutionModal();
        return;
    }
    const solved = isCatalogTask(state.activeTask) && state.solved.has(state.activeTask.id);
    if (!solved) {
        const confirmed = window.confirm('Задача ещё не решена. Показать разбор и эталонное решение?');
        if (!confirmed) {
            return;
        }
    }
    await showSolution();
}

async function showSolution() {
    const task = state.activeTask;
    if (!task) {
        return;
    }
    try {
        const solution = await fetchSolution(task);
        if (!state.activeTask || state.activeTask.id !== task.id) {
            return;
        }
        els.solutionComplexity.textContent = solution.complexity ? `Сложность: ${solution.complexity}` : '';
        els.solutionComplexity.hidden = !solution.complexity;
        els.solutionAlternativeText.textContent = solution.alternative || '';
        const language = String(task.language || '').toLowerCase() === 'sql' ? 'sql' : 'java';
        const userCode = state.lastSubmittedCode !== null
            ? state.lastSubmittedCode
            : (codeEditor ? codeEditor.getValue() : '');
        setHighlightedCode(els.userSolutionCode, userCode, language);
        setHighlightedCode(els.referenceSolutionCode, solution.code || '', language);
        if (els.solutionModalTask) {
            els.solutionModalTask.textContent = task.title || '';
        }
        els.solutionModal.hidden = false;
        if (els.closeSolutionBtn) {
            requestAnimationFrame(() => els.closeSolutionBtn.focus());
        }
    } catch (error) {
        console.error('Не удалось загрузить разбор:', error);
        showToast('Не удалось загрузить разбор задачи.', 'error');
    }
}

async function fetchSolution(task) {
    if (state.solutionCache[task.id]) {
        return state.solutionCache[task.id];
    }
    const solution = await fetchJson(`${API}/tasks/${encodeURIComponent(task.id)}/solution`);
    state.solutionCache[task.id] = solution;
    return solution;
}

function setHighlightedCode(element, code, language) {
    if (!element) {
        return;
    }
    const value = code || '';
    if (window.Prism && Prism.languages && Prism.languages[language]) {
        element.innerHTML = Prism.highlight(value, Prism.languages[language], language);
    } else {
        element.textContent = value;
    }
}

function renderGuide(task) {
    const steps = Array.isArray(task.steps) ? task.steps : [];
    const hasGuide = Boolean(task.direction || task.explanation || steps.length);
    els.guideBlock.hidden = !hasGuide;
    if (!hasGuide) {
        return;
    }

    els.taskDirection.textContent = task.direction
        || 'Сначала разберите примеры вручную и сформулируйте, какие данные нужно хранить по ходу решения.';
    els.taskTechnique.textContent = task.technique || '';
    els.taskTechnique.hidden = !task.technique;
    els.taskExplanation.textContent = task.explanation || '';

    const practices = Array.isArray(task.practices) ? task.practices : [];
    const practiceByStep = new Map(practices.map(link => [Number(link.step), link]));

    let completedSteps = 0;
    els.taskSteps.innerHTML = steps.map((step, stepIndex) => {
        const practice = practiceByStep.get(stepIndex);
        const done = Boolean(practice && state.solvedPractices.has(practice.taskId));
        if (done) {
            completedSteps++;
        }
        const button = practice ? `
            <button type="button" class="practice-btn${done ? ' is-completed' : ''}"
                    data-practice-id="${escapeHtml(practice.taskId)}"
                    data-practice-title="${escapeHtml(practice.title || '')}"
                    title="${done ? 'Практика пройдена — открыть ещё раз' : 'Открыть практику по шагу'}">
                <span class="practice-btn-icon" aria-hidden="true">${done ? '✓' : '▶'}</span>
                ${done ? 'Пройдено' : 'Практика'} · шаг ${stepIndex + 1}: ${escapeHtml(practice.title || '')}
            </button>` : '';
        return `<li class="${done ? 'is-completed' : ''}"><span class="sr-only">${done ? 'Шаг пройден. ' : ''}</span>${escapeHtml(step)}${button ? `<div class="practice-buttons">${button}</div>` : ''}</li>`;
    }).join('');

    if (els.taskStepsProgress) {
        els.taskStepsProgress.hidden = completedSteps === 0;
        els.taskStepsProgress.textContent = `${completedSteps} / ${steps.length}`;
        els.taskStepsProgress.title = `Пройдено шагов: ${completedSteps} из ${steps.length}`;
        els.taskStepsProgress.classList.toggle('is-all', steps.length > 0 && completedSteps === steps.length);
    }

    els.taskComplexity.textContent = task.complexity ? `Сложность: ${task.complexity}` : '';
    els.taskComplexity.hidden = !task.complexity;
}

function renderExamples(task) {
    const samples = Array.isArray(task.samples) ? task.samples : [];
    const isSql = String(task.language || '').toLowerCase() === 'sql';
    if (!samples.length) {
        els.taskExamples.innerHTML = isSql
            ? '<div class="list-empty">Ожидаемый результат скрыт: запрос проверится на нескольких наборах данных.</div>'
            : '<div class="list-empty">Примеры появятся после обновления сервера.</div>';
        return;
    }
    els.taskExamples.innerHTML = samples.map((sample, index) => `
        <div class="example">
            <div class="example-label">Пример ${index + 1}</div>
            <div class="example-row">
                <span>${isSql ? 'База' : 'Вход'}</span>
                <code>${escapeHtml(displayValue(sample.input))}</code>
            </div>
            <div class="example-row">
                <span>Выход</span>
                <code class="ok">${escapeHtml(displayValue(sample.expected))}</code>
            </div>
        </div>`).join('');
}

function renderBreadcrumb(task) {
    if (!task) {
        els.breadcrumb.innerHTML = '<span class="crumb-current">Каталог</span>';
        return;
    }

    if (!isCatalogTask(task)) {
        const parent = state.tasks.find(item => item.id === state.practiceParentId);
        const parentCrumb = parent
            ? `<span class="crumb-link" data-practice-parent="${escapeHtml(parent.id)}">${escapeHtml(parent.title)}</span>`
            : '<span class="crumb-link" data-home>Практика</span>';
        els.breadcrumb.innerHTML = `
            <span class="crumb-link" data-home>Каталог</span>
            <span class="crumb-sep">/</span>
            ${parentCrumb}
            <span class="crumb-sep">/</span>
            <span class="crumb-current">Практика · ${escapeHtml(task.title)}</span>`;
        return;
    }

    els.breadcrumb.innerHTML = `
        <span class="crumb-link" data-home>Каталог</span>
        <span class="crumb-sep">/</span>
        <span class="crumb-link" data-category-crumb="${escapeHtml(task.category)}">${escapeHtml(task.category)}</span>
        <span class="crumb-sep">/</span>
        <span class="crumb-current">${escapeHtml(task.title)}</span>`;
}

function goBack() {
    if (state.practiceParentId) {
        const parent = state.tasks.find(task => task.id === state.practiceParentId);
        if (parent) {
            showTask(parent, { replaceHistory: true });
            return;
        }
    }
    goHome();
}

function goHome(options = {}) {
    flushDraft();
    const wasActive = Boolean(state.activeTask);
    state.activeTask = null;
    state.practiceParentId = null;
    els.backBtn.textContent = '← Каталог';
    els.backBtn.title = 'Вернуться в каталог';
    if (els.prevStepBtn) {
        els.prevStepBtn.hidden = true;
    }
    if (els.nextStepBtn) {
        els.nextStepBtn.hidden = true;
    }
    if (els.solutionModal) {
        els.solutionModal.hidden = true;
    }
    els.taskView.hidden = true;
    els.welcome.hidden = false;
    renderBreadcrumb(null);
    renderTaskList();
    closeSidebar();

    const url = location.pathname + location.search;
    if (options.skipHistory) {
        if (!history.state || history.state.view !== 'home') {
            history.replaceState({ view: 'home' }, '', url);
        }
        return;
    }
    if (wasActive || location.hash) {
        history.pushState({ view: 'home' }, '', url);
    } else {
        history.replaceState({ view: 'home' }, '', url);
    }
}

function resetResults() {
    els.compileErrors.hidden = true;
    els.compileErrors.innerHTML = '';
    els.testResults.hidden = true;
    els.testResults.innerHTML = '';
    els.emptyResults.hidden = false;
    if (els.nextTaskBar) {
        els.nextTaskBar.hidden = true;
        els.nextTaskTitle.textContent = '';
    }
    els.resultSummary.textContent = '—';
    els.resultSummary.className = 'result-summary';
    els.resultProgressBar.style.width = '0%';
    els.resultProgressBar.className = '';
}

// =====================================================================
// Editor
// =====================================================================

function initEditorIfNeeded() {
    if (codeEditor) {
        return;
    }

    if (typeof ace === 'undefined') {
        showToast('Ace Editor не загрузился. Для подсветки нужен доступ к CDN.', 'error');
        document.getElementById('codeEditor').innerHTML =
            '<div class="list-empty">Редактор недоступен: не удалось загрузить Ace с CDN.</div>';
        return;
    }

    codeEditor = ace.edit('codeEditor');
    codeEditor.setTheme('ace/theme/one_dark');
    codeEditor.session.setMode('ace/mode/java');
    codeEditor.setOptions({
        fontSize: '13px',
        fontFamily: "'JetBrains Mono', 'Consolas', monospace",
        tabSize: 4,
        useSoftTabs: true,
        wrap: true,
        showPrintMargin: false,
        highlightActiveLine: true,
        scrollPastEnd: 0.25,
        useWorker: false,
        enableBasicAutocompletion: true,
        enableLiveAutocompletion: true,
        enableSnippets: false
    });

    codeEditor.session.on('change', scheduleDraftSave);

    const wrap = document.querySelector('.editor-wrap');
    if (wrap && typeof ResizeObserver !== 'undefined') {
        new ResizeObserver(() => {
            if (codeEditor) {
                codeEditor.resize();
            }
        }).observe(wrap);
    }
}

function scheduleDraftSave() {
    if (suppressDraft || !state.activeTask || !codeEditor) {
        return;
    }

    clearTimeout(draftTimer);
    setDraftState('сохраняем…');
    draftTimer = setTimeout(() => {
        if (!state.activeTask || !codeEditor) {
            return;
        }
        saveDraftFor(state.activeTask, codeEditor.getValue());
        setDraftState(Object.prototype.hasOwnProperty.call(state.drafts, state.activeTask.id)
            ? 'сохранено'
            : 'новый файл');
    }, 420);
}

function flushDraft() {
    clearTimeout(draftTimer);
    draftTimer = null;
    if (!state.activeTask || !codeEditor) {
        return;
    }
    saveDraftFor(state.activeTask, codeEditor.getValue());
}

function saveDraftFor(task, value) {
    if (!value || value === task.starterCode) {
        delete state.drafts[task.id];
    } else {
        state.drafts[task.id] = value;
    }
    persistDrafts();
}

function setDraftState(value) {
    els.draftState.textContent = value;
}

function resetTask() {
    if (!state.activeTask) {
        return;
    }

    clearTimeout(draftTimer);
    delete state.drafts[state.activeTask.id];
    persistDrafts();

    if (codeEditor) {
        suppressDraft = true;
        codeEditor.session.setValue(state.activeTask.starterCode || '');
        codeEditor.clearSelection();
        codeEditor.moveCursorTo(0, 0);
        suppressDraft = false;
        codeEditor.focus();
    }

    setDraftState('новый файл');
    resetResults();
    showToast('Стартовый код восстановлен.', 'info');
}

// =====================================================================
// Run + results
// =====================================================================

async function runTask() {
    if (!state.activeTask || state.running) {
        return;
    }
    if (!codeEditor) {
        showToast('Редактор ещё не готов.', 'error');
        return;
    }

    flushDraft();

    const task = state.activeTask;
    state.running = true;
    state.lastSubmittedCode = codeEditor.getValue();
    setRunning(true);

    try {
        const result = await fetchJson(`${API}/tasks/${encodeURIComponent(task.id)}/run`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ code: state.lastSubmittedCode, className: task.className })
        });

        renderResults(result);
        handleResult(task, result);
    } catch (error) {
        console.error('Ошибка выполнения:', error);
        showToast('Не удалось выполнить код. Проверьте соединение с сервером.', 'error');
    } finally {
        state.running = false;
        setRunning(false);
    }
}

function setRunning(running) {
    els.runBtn.disabled = running;
    els.runBtn.classList.toggle('is-loading', running);
    els.runIcon.textContent = running ? '◌' : '▶';
    const language = state.activeTask ? String(state.activeTask.language || '').toLowerCase() : '';
    const action = language === 'sql' ? 'Выполнить' : (language === 'spring' ? 'Проверить' : 'Запустить');
    els.runLabel.textContent = running ? 'Выполняется…' : action;
}

function handleResult(task, result) {
    if (!result.compiled) {
        showToast('Компиляция не прошла — ошибки в панели проверки.', 'error');
        return;
    }

    const allPassed = result.total > 0 && result.passed === result.total;
    if (!allPassed) {
        const failed = Math.max(0, result.total - result.passed);
        showToast(`Не прошло тестов: ${failed} из ${result.total}.`, 'error');
        return;
    }

    if (!isCatalogTask(task)) {
        const firstTime = !state.solvedPractices.has(task.id);
        if (firstTime) {
            state.solvedPractices.add(task.id);
            persistSolvedPractices();
        }
        state.practiceCodes[task.id] = state.lastSubmittedCode;
        persistPracticeCodes();
        els.taskSolvedBadge.hidden = false;
        celebrate();
        showToast(firstTime
            ? 'Практика пройдена — прогресс шагов обновлён.'
            : 'Практика пройдена!', 'success');
        return;
    }

    const firstTime = !state.solved.has(task.id);
    state.solved.add(task.id);
    persistSolved();

    els.taskSolvedBadge.hidden = false;
    renderProgress();
    renderStats();
    renderCategories();
    renderTaskList();
    renderOverview();
    renderSuggestions();
    updateNextTaskButton(task);

    if (firstTime) {
        celebrate();
        showToast('Принято! Задача решена.', 'success');
    } else {
        showToast('Все тесты пройдены.', 'success');
    }
}

function renderResults(result) {
    els.emptyResults.hidden = true;

    const total = Number(result.total) || 0;
    const passed = Number(result.passed) || 0;
    const compiled = Boolean(result.compiled);
    const allPassed = compiled && total > 0 && passed === total;

    els.resultSummary.className = 'result-summary';

    if (!compiled) {
        els.resultSummary.textContent = 'ошибка компиляции';
        els.resultSummary.classList.add('err');
        els.resultProgressBar.style.width = '100%';
        els.resultProgressBar.className = 'err';
        els.testResults.hidden = true;
        els.testResults.innerHTML = '';
        renderCompileErrors(result.compileErrors || []);
        return;
    }

    els.compileErrors.hidden = true;
    els.compileErrors.innerHTML = '';
    els.testResults.hidden = false;

    const percent = total ? Math.round((passed / total) * 100) : 0;
    els.resultProgressBar.style.width = `${percent}%`;
    els.resultProgressBar.className = allPassed ? 'ok' : (passed === 0 ? 'err' : '');

    els.resultSummary.textContent = `${passed} / ${total} · ${result.elapsedMs || 0} ms`;
    els.resultSummary.classList.add(allPassed ? 'ok' : (passed === 0 ? 'err' : 'warn'));

    const tests = Array.isArray(result.results) ? result.results : [];
    els.testResults.innerHTML = tests.map(testCardHtml).join('');
}

function renderCompileErrors(errors) {
    els.compileErrors.hidden = false;
    const items = errors.length
        ? errors.map(error => `<div class="compile-error-item">${escapeHtml(error)}</div>`).join('')
        : '<div class="compile-error-item">Компилятор не вернул подробностей.</div>';
    els.compileErrors.innerHTML = `<div class="compile-errors-title">⨯ компиляция</div>${items}`;
}

function testCardHtml(test) {
    const passed = Boolean(test.passed);
    const time = test.elapsedMs !== null && test.elapsedMs !== undefined
        ? `<span class="test-time">${Number(test.elapsedMs)} ms</span>`
        : '';

    const language = state.activeTask ? String(state.activeTask.language || '').toLowerCase() : '';
    const isSql = language === 'sql';
    const isSpring = language === 'spring';
    let details = '';

    if (!isSql && test.input) {
        details += `
        <div class="test-io">
            <span class="test-io-label">Вход</span>
            <code>${escapeHtml(displayValue(test.input))}</code>
        </div>`;
    }

    if ((isSql || isSpring) && passed) {
        details += `
        <div class="test-io">
            <span class="test-io-label">Результат</span>
            <code class="ok">${escapeHtml(displayValue(test.actual))}</code>
        </div>`;
    }

    if (!passed) {
        if (isSql) {
            details += `
        <div class="test-io">
            <span class="test-io-label">Получено</span>
            <code class="bad">${escapeHtml(displayValue(test.actual))}</code>
        </div>`;
        } else {
            details += `
        <div class="test-io">
            <span class="test-io-label">Ожидалось</span>
            <code class="ok">${escapeHtml(displayValue(test.expected))}</code>
        </div>
        <div class="test-io">
            <span class="test-io-label">Получено</span>
            <code class="bad">${escapeHtml(displayValue(test.actual))}</code>
        </div>`;
        }

        if (test.error && !String(test.error).startsWith('Ожидалось:')) {
            details += `<div class="test-error">${escapeHtml(test.error)}</div>`;
        }
    }

    return `
        <article class="test-card ${passed ? 'passed' : 'failed'}">
            <div class="test-card-head">
                <span class="status-icon">${passed ? '✓' : '✕'}</span>
                <span class="test-name">${escapeHtml(test.name || 'тест')}</span>
                ${time}
            </div>
            ${details}
        </article>`;
}

// =====================================================================
// Feedback: toast / confetti / sidebar
// =====================================================================

function showToast(message, type = 'info') {
    const icons = { success: '✓', error: '!', info: 'i' };
    els.toast.className = `toast ${type}`;
    els.toast.innerHTML = `<span class="toast-icon">${icons[type] || 'i'}</span><span></span>`;
    els.toast.lastElementChild.textContent = message;

    void els.toast.offsetWidth;
    els.toast.classList.add('show');

    clearTimeout(toastTimer);
    toastTimer = setTimeout(() => els.toast.classList.remove('show'), 3200);
}

function celebrate() {
    const layer = document.createElement('div');
    layer.className = 'confetti';
    const colors = ['#c8f65d', '#a78bfa', '#5eead4', '#fbbf24', '#fb7185'];

    for (let index = 0; index < 28; index++) {
        const piece = document.createElement('i');
        piece.style.left = `${44 + Math.random() * 12}%`;
        piece.style.top = `${28 + Math.random() * 12}%`;
        piece.style.background = colors[index % colors.length];
        piece.style.setProperty('--x', (Math.random() * 2 - 1).toFixed(2));
        piece.style.animationDelay = `${(Math.random() * 0.25).toFixed(2)}s`;
        layer.appendChild(piece);
    }

    document.body.appendChild(layer);
    setTimeout(() => layer.remove(), 1900);
}

function closeSidebar() {
    document.body.classList.remove('sidebar-open');
}

// =====================================================================
// Editor resize fallback
// =====================================================================

window.addEventListener('resize', () => {
    if (codeEditor) {
        codeEditor.resize();
    }
});
