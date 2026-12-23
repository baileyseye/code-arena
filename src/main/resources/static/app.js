// =====================================================================
// Code Arena — local judge frontend
// =====================================================================

const API = '/api';
const SOLVED_KEY = 'codearena.solved.v1';
const PRACTICE_SOLVED_KEY = 'codearena.practice-solved.v1';
const PRACTICE_CODES_KEY = 'codearena.practice-codes.v1';
const DRAFTS_KEY = 'codearena.drafts.v1';
const PROGRESS_KEY = 'codearena.progress.v1';
const INTERVIEW_KEY = 'codearena.interview.v1';
const LAST_KEY = 'codearena.last.v1';
const DEFAULT_EMPTY_RESULTS_HTML = `
    <span class="empty-icon" aria-hidden="true">▶</span>
    <strong>Готовы проверить?</strong>
    <p>Нажмите «Запустить» или <kbd>Ctrl</kbd> + <kbd>Enter</kbd>. Код скомпилируется и выполнится на сервере в изолированной песочнице.</p>`;
const LEGACY_SOLVED_KEY = 'testingclass.solved.v1';
const LEGACY_DRAFTS_KEY = 'testingclass.drafts.v1';
const INTERVIEW_DURATIONS = [30, 45, 60];
const INTERVIEW_TASKS_PER_CATEGORY = 3;

const CATEGORY_META = {
    'Алгоритмы': { color: '#5eead4', glyph: 'λ' },
    'Строки': { color: '#38bdf8', glyph: '“' },
    'Стек и очередь': { color: '#f472b6', glyph: '⌁' },
    'Стримы': { color: '#a78bfa', glyph: '≈' },
    'Стримы из объектов': { color: '#c084fc', glyph: '{}' },
    'Деревья': { color: '#c8f65d', glyph: '⋔' },
    'SQL': { color: '#38bdf8', glyph: '≡' },
    'Spring': { color: '#6ee7b7', glyph: '✧' },
    'LeetCode': { color: '#fbbf24', glyph: '◆' },
    'Полезные объекты': { color: '#f97316', glyph: '⬡' }
};

const FALLBACK_COLORS = ['#f472b6', '#38bdf8', '#facc15', '#34d399'];

const CATALOG_BLOCK_META = {
    'Spring Core': 'Внедрение зависимостей, бины, Java Config и свойства приложения',
    'Spring Web': 'Контроллеры, маппинги, параметры запроса и ResponseEntity',
    'Валидация и DTO': 'Bean Validation, JSON-контракт и маппинг Entity ↔ DTO',
    'Spring Data JPA': 'Сущности, связи, производные репозитории и @Query',
    'Транзакции': 'Границы транзакций, readOnly и сервисные сценарии',
    'Ошибки и HTTP': 'Доменные исключения, @RestControllerAdvice и единый ErrorResponse',
    'Продвинутое': '@Async, @Scheduled, события Spring и кэширование',
    'Итоговые сценарии': 'Сквозные мини-проекты на все слои Spring'
};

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
const storedProgress = readJSON(PROGRESS_KEY, {});
const storedLast = readJSON(LAST_KEY, null);

const state = {
    tasks: [],
    categories: [],
    category: null,
    catalogOpen: false,
    difficulty: 'all',
    statusFilter: 'all',
    query: '',
    lastPosition: storedLast && typeof storedLast === 'object' && !Array.isArray(storedLast)
        ? storedLast
        : null,
    activeTask: null,
    solved: new Set(Array.isArray(storedSolved)
        ? storedSolved.filter(id => typeof id === 'string')
        : []),
    progress: storedProgress && typeof storedProgress === 'object' && !Array.isArray(storedProgress)
        ? storedProgress
        : {},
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
    lastSubmittedCode: null,
    interview: null,
    interviewSetupDuration: 45
};

let codeEditor = null;
let suppressDraft = false;
let draftTimer = null;
let toastTimer = null;
let interviewTimer = null;
let progressSyncTimer = null;
let progressSyncReady = false;
let progressSyncInFlight = false;
let progressSyncQueued = false;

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

        const serverProgress = await loadProgressFromServer();
        const serverHasProgress = hasProgressContent(serverProgress);
        if (serverHasProgress) {
            applyProgressPayload(serverProgress);
        } else {
            state.progress = normalizeProgressMap(state.progress);
            state.practiceCodes = normalizeStringMap(state.practiceCodes);
            state.drafts = normalizeStringMap(state.drafts);
            state.solvedPractices = new Set([...state.solvedPractices].filter(id => typeof id === 'string'));
        }

        const validIds = new Set(tasks.map(task => task.id));
        state.solved = new Set([...state.solved].filter(id => validIds.has(id)));
        for (const id of Object.keys(state.progress)) {
            if (!validIds.has(id)) {
                delete state.progress[id];
            }
        }
        for (const id of Object.keys(state.drafts)) {
            if (!validIds.has(id) && !isPracticeId(id)) {
                delete state.drafts[id];
            }
        }
        state.lastPosition = sanitizeLastPosition(state.lastPosition);
        writeAllLocalCache();
        progressSyncReady = true;

        if (!serverHasProgress && hasProgressContent(gatherProgressPayload())) {
            await saveProgressToServer();
        }

        state.interview = restoreInterviewFromStorage();
        if (state.interview) {
            startInterviewTimer();
        }
        applyInterviewLock(Boolean(state.interview));
        renderAll();

        await openFromHash();
    } catch (error) {
        console.error('Ошибка загрузки каталога:', error);
        if (els.catalogGrid) {
            els.catalogGrid.innerHTML = '<div class="list-empty">Сервер недоступен. Запустите приложение и обновите страницу.</div>';
        }
        showToast('Не удалось загрузить каталог задач. Проверьте, что сервер запущен.', 'error');
    }
}

function cacheElements() {
    els.welcome = document.getElementById('welcomeScreen');
    els.catalogView = document.getElementById('catalogView');
    els.taskView = document.getElementById('taskView');
    els.breadcrumb = document.getElementById('breadcrumb');
    els.categoryList = document.getElementById('categoryList');
    els.catalogTitle = document.getElementById('catalogTitle');
    els.catalogSubtitle = document.getElementById('catalogSubtitle');
    els.catalogStats = document.getElementById('catalogStats');
    els.catalogDifficultyFilter = document.getElementById('catalogDifficultyFilter');
    els.catalogStatusFilter = document.getElementById('catalogStatusFilter');
    els.catalogGrid = document.getElementById('catalogGrid');
    els.catalogEmpty = document.getElementById('catalogEmpty');
    els.catalogClearBtn = document.getElementById('catalogClearBtn');
    els.heroCatalogBtn = document.getElementById('heroCatalogBtn');
    els.continueCard = document.getElementById('continueCard');
    els.continueNote = document.getElementById('continueNote');
    els.categoryProgressList = document.getElementById('categoryProgressList');
    els.attentionList = document.getElementById('attentionList');
    els.attentionNote = document.getElementById('attentionNote');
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
    els.taskBlock = document.getElementById('taskBlock');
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
    els.resultsTabs = document.getElementById('resultsTabs');
    els.resultsTabResult = document.getElementById('resultsTabResult');
    els.resultsTabCompile = document.getElementById('resultsTabCompile');
    els.compileErrorBadge = document.getElementById('compileErrorBadge');
    els.compilePanel = document.getElementById('compilePanel');
    els.resultPanel = document.getElementById('resultPanel');
    els.nextTaskBar = document.getElementById('nextTaskBar');
    els.nextTaskBtn = document.getElementById('nextTaskBtn');
    els.skipTaskBtn = document.getElementById('skipTaskBtn');
    els.nextTaskTitle = document.getElementById('nextTaskTitle');
    els.menuBtn = document.getElementById('menuBtn');
    els.sidebarOverlay = document.getElementById('sidebarOverlay');
    els.toast = document.getElementById('toast');
    els.clearFiltersBtn = document.getElementById('clearFiltersBtn');
    els.interviewBtn = document.getElementById('interviewBtn');
    els.interviewBtnLabel = document.getElementById('interviewBtnLabel');
    els.heroInterviewBtn = document.getElementById('heroInterviewBtn');
    els.interviewModal = document.getElementById('interviewModal');
    els.interviewModalTitle = document.getElementById('interviewModalTitle');
    els.interviewModalBody = document.getElementById('interviewModalBody');
    els.interviewBar = document.getElementById('interviewBar');
    els.interviewBarProgress = document.getElementById('interviewBarProgress');
    els.interviewBarCategory = document.getElementById('interviewBarCategory');
    els.interviewBarTimer = document.getElementById('interviewBarTimer');
}

function bindEvents() {
    document.getElementById('randomBtn').addEventListener('click', openRandomTask);
    document.getElementById('heroRandomBtn').addEventListener('click', openRandomTask);
    if (els.heroCatalogBtn) {
        els.heroCatalogBtn.addEventListener('click', () => showCatalog(null));
    }
    els.interviewBtn.addEventListener('click', handleInterviewEntry);
    els.continueCard.addEventListener('click', handleContinueCardClick);
    els.categoryProgressList.addEventListener('click', event => {
        const row = event.target.closest('[data-category]');
        if (row) {
            selectCategory(row.dataset.category || null);
        }
    });
    els.attentionList.addEventListener('click', event => {
        const taskRow = event.target.closest('[data-task-id]');
        if (taskRow) {
            const task = state.tasks.find(item => item.id === taskRow.dataset.taskId);
            if (task) {
                clearFilters(false);
                state.catalogOpen = false;
                showTask(task);
            }
            return;
        }
        const statusLink = event.target.closest('[data-status-link]');
        if (statusLink) {
            showCatalog(null, { status: statusLink.dataset.statusLink });
        }
    });
    els.resultsTabs.addEventListener('click', event => {
        const tab = event.target.closest('[data-results-tab]');
        if (tab) {
            setResultsTab(tab.dataset.resultsTab);
        }
    });
    if (els.heroInterviewBtn) {
        els.heroInterviewBtn.addEventListener('click', handleInterviewEntry);
    }
    if (els.interviewModal) {
        els.interviewModal.addEventListener('click', handleInterviewModalClick);
    }
    els.guideBlock.addEventListener('toggle', () => {
        if (els.guideBlock.open) {
            markHintUsed(1);
        }
    });
    document.getElementById('brandHome').addEventListener('click', event => {
        event.preventDefault();
        if (isInterviewSessionActive()) {
            showToast('Собеседование ещё идёт. Завершите его или продолжите текущую задачу.', 'info');
            resumeInterview();
            return;
        }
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
        if (isInterviewSessionActive()) {
            showToast('Сейчас идёт собеседование. Доступны только задачи сессии.', 'info');
            resumeInterview();
            return;
        }
        const row = event.target.closest('[data-category]');
        if (row) {
            selectCategory(row.dataset.category || null);
        }
    });

    els.catalogDifficultyFilter.addEventListener('click', event => {
        const chip = event.target.closest('[data-difficulty]');
        if (!chip) {
            return;
        }
        state.difficulty = chip.dataset.difficulty;
        renderCatalog();
    });

    els.catalogStatusFilter.addEventListener('click', event => {
        const chip = event.target.closest('[data-status]');
        if (!chip) {
            return;
        }
        state.statusFilter = chip.dataset.status;
        renderCatalog();
    });

    els.catalogGrid.addEventListener('click', event => {
        const row = event.target.closest('[data-task-id]');
        if (!row) {
            return;
        }
        const task = state.tasks.find(item => item.id === row.dataset.taskId);
        if (task) {
            showTask(task);
        }
    });

    els.catalogClearBtn.addEventListener('click', () => {
        state.difficulty = 'all';
        state.statusFilter = 'all';
        state.query = '';
        els.searchInput.value = '';
        renderCatalog();
    });

    els.suggestedTasks.addEventListener('click', event => {
        const row = event.target.closest('[data-task-id]');
        if (!row) {
            return;
        }
        const task = state.tasks.find(item => item.id === row.dataset.taskId);
        if (task) {
            clearFilters(false);
            state.catalogOpen = false;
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
            showCatalog(categoryCrumb.dataset.categoryCrumb);
        }
    });

    els.clearFiltersBtn.addEventListener('click', () => {
        clearFilters();
        if (state.catalogOpen) {
            renderCatalog();
        }
    });

    els.searchInput.addEventListener('input', () => {
        if (isInterviewSessionActive()) {
            els.searchInput.value = state.query;
            return;
        }
        clearTimeout(els.searchInput._timer);
        els.searchInput._timer = setTimeout(() => {
            const query = els.searchInput.value.trim();
            state.query = query;
            if (!state.catalogOpen) {
                if (query) {
                    showCatalog(state.category, { keepDifficulty: false, fromSearch: true });
                } else if (!els.welcome.hidden) {
                    renderCategories();
                }
            } else {
                renderCatalog();
            }
        }, 140);
    });

    els.searchInput.addEventListener('keydown', event => {
        if (event.key === 'Escape') {
            event.stopPropagation();
            els.searchInput.value = '';
            state.query = '';
            if (state.catalogOpen) {
                state.difficulty = 'all';
                renderCatalog();
            }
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
    window.addEventListener('pagehide', flushProgressSync);
    document.addEventListener('visibilitychange', () => {
        if (document.visibilityState === 'hidden') {
            flushProgressSync();
        }
    });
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

function readCatalogFromHash() {
    if (!location.hash.startsWith('#category=')) {
        return undefined;
    }
    try {
        const value = decodeURIComponent(location.hash.slice('#category='.length));
        return value === '' || value === 'all' ? null : value;
    } catch (error) {
        return undefined;
    }
}

async function openFromHash() {
    const category = readCatalogFromHash();
    if (category !== undefined) {
        showCatalog(category, { skipHistory: true });
        return;
    }
    const id = readTaskIdFromHash();
    if (!id) {
        if (state.activeTask || state.catalogOpen) {
            goHome({ skipHistory: true });
        } else if (!history.state) {
            history.replaceState({ view: 'home' }, '', location.pathname + location.search);
        }
        return;
    }

    if (state.activeTask && state.activeTask.id === id) {
        return;
    }

    const entry = history.state || {};
    if (entry.catalogOpen) {
        state.catalogOpen = true;
        state.category = entry.category || null;
    }
    const parentId = entry.practiceParentId ? entry.practiceParentId : state.practiceParentId;
    await openTaskById(id, parentId, { replaceHistory: true });
}

async function openFromHistory(event) {
    const entry = event.state;
    if (entry && entry.taskId) {
        if (state.activeTask && state.activeTask.id === entry.taskId) {
            return;
        }
        state.catalogOpen = Boolean(entry.catalogOpen);
        state.category = state.catalogOpen ? (entry.category || null) : null;
        await openTaskById(entry.taskId, entry.practiceParentId || null, { skipHistory: true });
        return;
    }
    if (entry && entry.view === 'catalog') {
        showCatalog(entry.category || null, { skipHistory: true });
        return;
    }

    if (state.activeTask || state.catalogOpen) {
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
    const interviewModalOpen = els.interviewModal && !els.interviewModal.hidden;
    if (interviewModalOpen) {
        if (event.key === 'Escape') {
            event.preventDefault();
            closeInterviewModal();
        }
        return;
    }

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
    const interviewActive = isInterviewSessionActive();

    if (event.key === '/' && !typing) {
        event.preventDefault();
        if (interviewActive) {
            showToast('Во время собеседования поиск недоступен.', 'info');
            return;
        }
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
        if (!typing && (state.activeTask || state.catalogOpen)) {
            if (interviewActive) {
                showToast('Собеседование ещё идёт. Завершите его или продолжите текущую задачу.', 'info');
                resumeInterview();
                return;
            }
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

function normalizeStringMap(value) {
    if (!value || typeof value !== 'object' || Array.isArray(value)) {
        return {};
    }
    const result = {};
    for (const [key, entry] of Object.entries(value)) {
        if (typeof entry === 'string') {
            result[key] = entry;
        }
    }
    return result;
}

function normalizeProgressMap(value) {
    if (!value || typeof value !== 'object' || Array.isArray(value)) {
        return {};
    }
    const result = {};
    for (const [id, entry] of Object.entries(value)) {
        if (!entry || typeof entry !== 'object' || Array.isArray(entry)) {
            continue;
        }
        result[id] = {
            hints: Number.isFinite(Number(entry.hints)) ? Math.max(0, Math.min(3, Number(entry.hints))) : 0,
            errors: Boolean(entry.errors)
        };
    }
    return result;
}

function gatherProgressPayload() {
    return {
        version: 1,
        updatedAt: new Date().toISOString(),
        solved: [...state.solved],
        progress: state.progress,
        solvedPractices: [...state.solvedPractices],
        practiceCodes: state.practiceCodes,
        drafts: state.drafts,
        lastPosition: state.lastPosition
    };
}

function hasProgressContent(data) {
    if (!data || typeof data !== 'object' || Array.isArray(data)) {
        return false;
    }
    return (Array.isArray(data.solved) && data.solved.length > 0)
        || (data.progress && typeof data.progress === 'object' && Object.keys(data.progress).length > 0)
        || (Array.isArray(data.solvedPractices) && data.solvedPractices.length > 0)
        || (data.practiceCodes && typeof data.practiceCodes === 'object' && Object.keys(data.practiceCodes).length > 0)
        || (data.drafts && typeof data.drafts === 'object' && Object.keys(data.drafts).length > 0)
        || Boolean(data.lastPosition);
}

function applyProgressPayload(payload) {
    state.solved = new Set(Array.isArray(payload.solved)
        ? payload.solved.filter(id => typeof id === 'string')
        : []);
    state.progress = normalizeProgressMap(payload.progress);
    state.solvedPractices = new Set(Array.isArray(payload.solvedPractices)
        ? payload.solvedPractices.filter(id => typeof id === 'string')
        : []);
    state.practiceCodes = normalizeStringMap(payload.practiceCodes);
    state.drafts = normalizeStringMap(payload.drafts);
    state.lastPosition = payload.lastPosition && typeof payload.lastPosition === 'object'
        && !Array.isArray(payload.lastPosition)
        ? payload.lastPosition
        : null;
}

async function loadProgressFromServer() {
    try {
        const response = await fetch(`${API}/progress`, { cache: 'no-store' });
        if (!response.ok) {
            return null;
        }
        const data = await response.json();
        return data && typeof data === 'object' && !Array.isArray(data) ? data : null;
    } catch (error) {
        return null;
    }
}

async function saveProgressToServer() {
    if (progressSyncInFlight) {
        progressSyncQueued = true;
        return;
    }
    progressSyncInFlight = true;
    try {
        const response = await fetch(`${API}/progress`, {
            method: 'PUT',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(gatherProgressPayload())
        });
        if (!response.ok) {
            throw new Error(`HTTP ${response.status}`);
        }
    } catch (error) {
        console.warn('Не удалось сохранить прогресс в файл, остаётся локальная копия:', error);
    } finally {
        progressSyncInFlight = false;
        if (progressSyncQueued) {
            progressSyncQueued = false;
            scheduleProgressSync(150);
        }
    }
}

function scheduleProgressSync(delay = 600) {
    if (!progressSyncReady) {
        return;
    }
    clearTimeout(progressSyncTimer);
    progressSyncTimer = setTimeout(() => {
        progressSyncTimer = null;
        saveProgressToServer();
    }, delay);
}

function flushProgressSync() {
    if (!progressSyncReady) {
        return;
    }
    if (progressSyncTimer) {
        clearTimeout(progressSyncTimer);
        progressSyncTimer = null;
    }
    const payload = JSON.stringify(gatherProgressPayload());
    if (payload.length < 60_000 && navigator.sendBeacon) {
        const blob = new Blob([payload], { type: 'application/json' });
        if (navigator.sendBeacon(`${API}/progress`, blob)) {
            return;
        }
    }
    fetch(`${API}/progress`, {
        method: 'PUT',
        headers: { 'Content-Type': 'application/json' },
        body: payload,
        keepalive: true
    }).catch(() => {});
}

function writeAllLocalCache() {
    writeJSON(SOLVED_KEY, [...state.solved]);
    writeJSON(PROGRESS_KEY, state.progress);
    writeJSON(PRACTICE_SOLVED_KEY, [...state.solvedPractices]);
    writeJSON(PRACTICE_CODES_KEY, state.practiceCodes);
    writeJSON(DRAFTS_KEY, state.drafts);
    if (state.lastPosition) {
        writeJSON(LAST_KEY, state.lastPosition);
    } else {
        try {
            localStorage.removeItem(LAST_KEY);
        } catch (error) {
            // localStorage может быть недоступен.
        }
    }
}

function persistSolved() {
    writeJSON(SOLVED_KEY, [...state.solved]);
    scheduleProgressSync();
}

function persistSolvedPractices() {
    writeJSON(PRACTICE_SOLVED_KEY, [...state.solvedPractices]);
    scheduleProgressSync();
}

function persistDrafts() {
    writeJSON(DRAFTS_KEY, state.drafts);
    scheduleProgressSync();
}

function persistPracticeCodes() {
    writeJSON(PRACTICE_CODES_KEY, state.practiceCodes);
    scheduleProgressSync();
}

function persistProgress() {
    writeJSON(PROGRESS_KEY, state.progress);
    scheduleProgressSync();
}

function ensureProgressEntry(id) {
    if (!state.progress[id] || typeof state.progress[id] !== 'object') {
        state.progress[id] = { hints: 0, errors: false };
    }
    if (!Number.isFinite(Number(state.progress[id].hints))) {
        state.progress[id].hints = 0;
    }
    return state.progress[id];
}

function markHintUsed(level) {
    const task = state.activeTask;
    if (!task || !isCatalogTask(task) || isInterviewTask(task) || state.solved.has(task.id)) {
        return;
    }
    const entry = ensureProgressEntry(task.id);
    if (level > Number(entry.hints || 0)) {
        entry.hints = level;
        persistProgress();
    }
}

function markTaskError(task) {
    if (!task || !isCatalogTask(task) || state.solved.has(task.id)) {
        return;
    }
    const entry = ensureProgressEntry(task.id);
    if (!entry.errors) {
        entry.errors = true;
        persistProgress();
    }
}

function taskStatus(task) {
    if (!task || !state.solved.has(task.id)) {
        return 'unsolved';
    }
    const entry = state.progress[task.id];
    if (entry && entry.errors) {
        return 'errors';
    }
    if (entry && Number(entry.hints) > 0) {
        return 'hints';
    }
    return 'clean';
}

function taskStatusLabel(task) {
    const status = taskStatus(task);
    const entry = state.progress[task.id] || {};
    if (status === 'clean') {
        return 'решено без подсказок и ошибок';
    }
    if (status === 'hints') {
        return 'решено с подсказками';
    }
    if (status === 'errors') {
        return Number(entry.hints) > 0
            ? 'решено с подсказками и ошибками'
            : 'решено с ошибками';
    }
    return '';
}

function taskStatusShortLabel(task) {
    const status = taskStatus(task);
    if (status === 'clean') {
        return '✓';
    }
    if (status === 'hints') {
        return '◆';
    }
    if (status === 'errors') {
        return '!';
    }
    return '';
}

function updateTaskSolvedBadge(task) {
    if (!els.taskSolvedBadge) {
        return;
    }
    const status = taskStatus(task);
    if (status === 'unsolved') {
        els.taskSolvedBadge.hidden = true;
        els.taskSolvedBadge.className = 'solved-badge';
        return;
    }
    els.taskSolvedBadge.hidden = false;
    els.taskSolvedBadge.className = `solved-badge solved-badge-${status}`;
    els.taskSolvedBadge.textContent = taskStatusLabel(task);
    els.taskSolvedBadge.title = taskStatusLabel(task);
}

function sanitizeLastPosition(raw) {
    if (!raw || typeof raw !== 'object' || Array.isArray(raw)) {
        return null;
    }
    const taskId = raw.taskId && state.tasks.some(task => task.id === raw.taskId) ? raw.taskId : null;
    const category = raw.category && state.categories.includes(raw.category) ? raw.category : null;
    if (!taskId && !category) {
        return null;
    }
    return { taskId, category, updatedAt: Number(raw.updatedAt) || Date.now() };
}

function persistLastPosition() {
    if (!state.lastPosition) {
        try {
            localStorage.removeItem(LAST_KEY);
        } catch (error) {
            // localStorage может быть недоступен.
        }
        scheduleProgressSync();
        return;
    }
    writeJSON(LAST_KEY, state.lastPosition);
    scheduleProgressSync();
}

function rememberPosition(partial) {
    const current = state.lastPosition || {};
    state.lastPosition = {
        taskId: partial.taskId !== undefined ? partial.taskId : (current.taskId || null),
        category: partial.category !== undefined ? partial.category : (current.category || null),
        updatedAt: Date.now()
    };
    persistLastPosition();
}

function findNextUnsolvedInCategory(category, afterTaskId = null) {
    const pool = state.tasks.filter(task => task.category === category);
    if (!pool.length) {
        return null;
    }
    let start = 0;
    if (afterTaskId) {
        const index = pool.findIndex(task => task.id === afterTaskId);
        if (index >= 0) {
            start = index + 1;
        }
    }
    for (let i = start; i < pool.length; i++) {
        if (!state.solved.has(pool[i].id)) {
            return pool[i];
        }
    }
    for (let i = 0; i < start; i++) {
        if (!state.solved.has(pool[i].id)) {
            return pool[i];
        }
    }
    return null;
}

function pickNextTask() {
    const unsolved = state.tasks.filter(task => !state.solved.has(task.id));
    if (!unsolved.length) {
        return null;
    }
    const categoryStats = state.categories
        .map(category => {
            const pool = state.tasks.filter(task => task.category === category);
            const solved = pool.filter(task => state.solved.has(task.id)).length;
            return { category, pool, solved, ratio: pool.length ? solved / pool.length : 1 };
        })
        .filter(item => item.pool.some(task => !state.solved.has(task.id)));
    if (categoryStats.length) {
        categoryStats.sort((first, second) =>
            first.ratio - second.ratio || first.solved - second.solved
            || first.category.localeCompare(second.category, 'ru'));
        const pool = categoryStats[0].pool
            .filter(task => !state.solved.has(task.id))
            .sort((first, second) =>
                (DIFFICULTY_RANK[first.difficulty] ?? 9) - (DIFFICULTY_RANK[second.difficulty] ?? 9)
                || first.title.localeCompare(second.title, 'ru'));
        if (pool.length) {
            return pool[0];
        }
    }
    return unsolved[0];
}

function resolveContinueTarget() {
    const last = state.lastPosition;
    if (last && last.taskId) {
        const task = state.tasks.find(item => item.id === last.taskId);
        if (task) {
            if (!state.solved.has(task.id)) {
                return { task, note: 'последняя открытая задача' };
            }
            const next = findNextUnsolvedInCategory(task.category, task.id);
            if (next) {
                return { task: next, note: `следующая в категории «${task.category}»` };
            }
            return { category: task.category, note: 'категория пройдена — откройте список' };
        }
    }
    if (last && last.category) {
        const next = findNextUnsolvedInCategory(last.category);
        if (next) {
            return { task: next, note: `продолжение в категории «${last.category}»` };
        }
        return { category: last.category, note: 'категория пройдена' };
    }
    const next = pickNextTask();
    if (next) {
        return { task: next, note: 'подобрано по вашему прогрессу' };
    }
    return null;
}

function continueLearning() {
    if (isInterviewSessionActive()) {
        resumeInterview();
        return;
    }
    const target = resolveContinueTarget();
    if (!target) {
        showCatalog(null);
        return;
    }
    if (target.task) {
        clearFilters(false);
        state.catalogOpen = false;
        showTask(target.task);
        return;
    }
    if (target.category) {
        showCatalog(target.category);
        return;
    }
    showCatalog(null);
}

function handleContinueCardClick(event) {
    const taskButton = event.target.closest('[data-continue-task]');
    if (taskButton) {
        const task = state.tasks.find(item => item.id === taskButton.dataset.continueTask);
        if (task) {
            clearFilters(false);
            state.catalogOpen = false;
            showTask(task);
        }
        return;
    }
    const categoryButton = event.target.closest('[data-continue-category]');
    if (categoryButton) {
        showCatalog(categoryButton.dataset.continueCategory);
        return;
    }
    if (event.target.closest('[data-continue-catalog]')) {
        showCatalog(null);
    }
}

function renderDashboard() {
    if (!els.continueCard || !els.categoryProgressList || !els.attentionList) {
        return;
    }
    const target = resolveContinueTarget();
    if (!target) {
        els.continueNote.textContent = 'всё решено';
        els.continueCard.innerHTML = `
            <div class="continue-empty">
                <strong>Все задачи решены</strong>
                <span>Можно повторить задачи с ошибками или пройти собеседование.</span>
                <button type="button" class="btn btn-secondary" data-continue-catalog>Открыть каталог</button>
            </div>`;
    } else if (target.task) {
        const task = target.task;
        const categoryMeta = metaForCategory(task.category);
        const difficulty = metaForDifficulty(task.difficulty);
        const status = taskStatus(task);
        const isResume = !state.solved.has(task.id);
        els.continueNote.textContent = target.note;
        els.continueCard.innerHTML = `
            <div class="continue-task">
                <div class="continue-meta">
                    <span class="catalog-card-cat" style="--cat: ${categoryMeta.color}">
                        <span class="catalog-card-glyph">${categoryMeta.glyph}</span>
                        ${escapeHtml(task.category)}
                    </span>
                    <span class="badge badge-difficulty" style="--diff: ${difficulty.color}">${difficulty.label}</span>
                    ${status !== 'unsolved'
                        ? `<span class="catalog-card-status ${status}">${escapeHtml(taskStatusShortLabel(task))} ${escapeHtml(taskStatusLabel(task).replace(/^решено\s+/i, ''))}</span>`
                        : ''}
                </div>
                <strong class="continue-title">${escapeHtml(task.title)}</strong>
                <p class="continue-desc">${escapeHtml(taskSummary(task))}</p>
                <button type="button" class="btn btn-primary continue-action" data-continue-task="${escapeHtml(task.id)}">
                    ${isResume ? 'Продолжить задачу' : 'Открыть задачу'} <span aria-hidden="true">→</span>
                </button>
            </div>`;
    } else {
        const categoryMeta = metaForCategory(target.category);
        els.continueNote.textContent = target.note;
        els.continueCard.innerHTML = `
            <div class="continue-task">
                <div class="continue-meta">
                    <span class="catalog-card-cat" style="--cat: ${categoryMeta.color}">
                        <span class="catalog-card-glyph">${categoryMeta.glyph}</span>
                        ${escapeHtml(target.category)}
                    </span>
                </div>
                <strong class="continue-title">${escapeHtml(target.category)}</strong>
                <p class="continue-desc">Все задачи категории решены. Откройте список, чтобы повторить или выбрать следующую категорию.</p>
                <button type="button" class="btn btn-secondary continue-action" data-continue-category="${escapeHtml(target.category)}">
                    Открыть категорию <span aria-hidden="true">→</span>
                </button>
            </div>`;
    }

    els.categoryProgressList.innerHTML = state.categories.map(category => {
        const meta = metaForCategory(category);
        const tasks = state.tasks.filter(task => task.category === category);
        const solved = tasks.filter(task => state.solved.has(task.id)).length;
        const percent = tasks.length ? Math.round((solved / tasks.length) * 100) : 0;
        return `
            <button type="button" class="category-progress-row" data-category="${escapeHtml(category)}">
                <span class="cat-icon" style="--cat: ${meta.color}">${meta.glyph}</span>
                <span class="category-progress-main">
                    <span class="category-progress-name">${escapeHtml(category)}</span>
                    <span class="category-progress-bar"><span style="width: ${percent}%; --cat: ${meta.color}"></span></span>
                </span>
                <span class="category-progress-count">${solved} / ${tasks.length}</span>
            </button>`;
    }).join('');

    const statusTotals = { clean: 0, hints: 0, errors: 0 };
    for (const task of state.tasks) {
        if (!state.solved.has(task.id)) {
            continue;
        }
        const status = taskStatus(task);
        if (Object.prototype.hasOwnProperty.call(statusTotals, status)) {
            statusTotals[status]++;
        }
    }
    const summary = `
        <div class="attention-summary">
            <span class="attention-summary-item clean">✓ ${statusTotals.clean} без подсказок</span>
            <span class="attention-summary-item hints">◆ ${statusTotals.hints} с подсказками</span>
            <span class="attention-summary-item errors">! ${statusTotals.errors} с ошибками</span>
        </div>`;
    const attention = state.tasks
        .filter(task => state.solved.has(task.id)
            && (Boolean(state.progress[task.id]?.errors) || Number(state.progress[task.id]?.hints) > 0))
        .map(task => ({ task, status: taskStatus(task) }))
        .sort((first, second) =>
            (first.status === 'errors' ? 0 : 1) - (second.status === 'errors' ? 0 : 1)
            || first.task.title.localeCompare(second.task.title, 'ru'));
    els.attentionNote.textContent = attention.length ? `${attention.length} шт.` : 'пока чисто';
    if (!attention.length) {
        els.attentionList.innerHTML = `
            ${summary}
            <div class="attention-empty">
                Пока нет решённых задач с ошибками или подсказками — это хороший знак.
            </div>`;
    } else {
        const rows = attention.slice(0, 5).map(({ task, status }) => `
            <button type="button" class="attention-row status-${status}" data-task-id="${escapeHtml(task.id)}">
                <span class="attention-status">${taskStatusShortLabel(task)}</span>
                <span class="attention-main">
                    <span class="attention-title">${escapeHtml(task.title)}</span>
                    <span class="attention-meta">${escapeHtml(task.category)} · ${escapeHtml(taskStatusLabel(task))}</span>
                </span>
                <span class="attention-arrow" aria-hidden="true">→</span>
            </button>`).join('');
        els.attentionList.innerHTML = `
            ${summary}
            <div class="attention-rows">${rows}</div>
            <div class="attention-actions">
                <button type="button" class="link-btn" data-status-link="errors">Все с ошибками</button>
                <button type="button" class="link-btn" data-status-link="hints">Все с подсказками</button>
            </div>`;
    }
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
        return [task.title, task.category, task.block, task.description, task.signature,
            task.technique, task.explanation, ...(Array.isArray(task.steps) ? task.steps : [])]
            .some(value => String(value || '').toLowerCase().includes(query));
    });
}

function getFilteredTasks() {
    return getBaseFilteredTasks().filter(task => {
        if (state.difficulty !== 'all' && task.difficulty !== state.difficulty) {
            return false;
        }
        if (state.statusFilter !== 'all' && taskStatus(task) !== state.statusFilter) {
            return false;
        }
        return true;
    });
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
    if (state.interview && isInterviewTask(state.activeTask)) {
        const ids = state.interview.taskIds;
        const currentIndex = ids.indexOf(state.activeTask.id);
        for (let offset = 1; offset <= ids.length; offset++) {
            const candidateId = ids[(currentIndex + offset) % ids.length];
            const candidate = state.tasks.find(task => task.id === candidateId);
            if (candidate && candidate.id !== state.activeTask.id && !state.solved.has(candidate.id)) {
                return candidate;
            }
        }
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
        return;
    }
    if (isInterviewSessionActive()) {
        showToast('Других нерешённых задач в сессии нет — завершите собеседование.', 'info');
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

function formatRichText(value) {
    if (value === null || value === undefined) {
        return '';
    }
    let escaped = escapeHtml(String(value));
    escaped = escaped.replace(/```([\s\S]*?)```/g,
        (_, code) => `<pre class="inline-code-block"><code>${code.trim()}</code></pre>`);
    escaped = escaped.replace(/`([^`\n]+)`/g, '<code class="inline-code">$1</code>');
    escaped = escaped.replace(/\*\*([^*\n]+)\*\*/g, '<strong>$1</strong>');
    return escaped;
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
    renderCatalog();
    renderDashboard();
    renderSuggestions();
    renderStats();
    renderProgress();
    renderBreadcrumb(null);
    updateInterviewTrigger();
}

function renderStats() {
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
        const active = state.category === row.category && (state.catalogOpen || Boolean(state.activeTask));
        return `
            <button type="button" class="category-row ${active ? 'active' : ''}" aria-pressed="${active}"
                    data-category="${escapeHtml(row.category || '')}">
                <span class="cat-icon" style="--cat: ${row.color}">${row.glyph}</span>
                <span class="cat-name">${escapeHtml(row.name)}</span>
                <span class="cat-count">${row.count}</span>
            </button>`;
    }).join('');
}

function renderCatalogDifficultyFilter() {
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

    els.catalogDifficultyFilter.innerHTML = chips.map(chip => `
        <button type="button" class="diff-chip ${state.difficulty === chip.key ? 'active' : ''}"
                aria-pressed="${state.difficulty === chip.key}" data-difficulty="${chip.key}">
            ${chip.label}<span class="chip-count">${counts[chip.key]}</span>
        </button>`).join('');
}

function renderCatalogStatusFilter() {
    const base = getBaseFilteredTasks();
    const statusCounts = {
        all: base.length,
        unsolved: 0,
        clean: 0,
        hints: 0,
        errors: 0
    };
    for (const task of base) {
        const status = taskStatus(task);
        if (Object.prototype.hasOwnProperty.call(statusCounts, status)) {
            statusCounts[status]++;
        }
    }
    const chips = [
        { key: 'all', label: 'Все' },
        { key: 'unsolved', label: 'Не решено' },
        { key: 'clean', label: 'Без подсказок' },
        { key: 'hints', label: 'С подсказками' },
        { key: 'errors', label: 'С ошибками' }
    ];
    els.catalogStatusFilter.innerHTML = chips.map(chip => `
        <button type="button" class="diff-chip ${state.statusFilter === chip.key ? 'active' : ''}"
                aria-pressed="${state.statusFilter === chip.key}" data-status="${chip.key}">
            ${chip.label}<span class="chip-count">${statusCounts[chip.key]}</span>
        </button>`).join('');
}

function renderCatalog() {
    if (!els.catalogView) {
        return;
    }
    renderCatalogDifficultyFilter();
    renderCatalogStatusFilter();

    const base = getBaseFilteredTasks();
    const tasks = getFilteredTasks();
    const categoryTasks = state.tasks.filter(task => !state.category || task.category === state.category);
    const solvedInCategory = categoryTasks.filter(task => state.solved.has(task.id)).length;

    els.catalogTitle.textContent = state.category || 'Все задачи';
    els.catalogSubtitle.textContent = state.category
        ? `Задачи категории «${state.category}»: условие, сложность, тесты и статус прохождения.`
        : 'Все задачи тренажёра. Выберите категорию слева или отфильтруйте список по сложности и статусу.';
    els.catalogStats.innerHTML = `
        <span class="catalog-stat">
            <strong>${tasks.length}</strong>
            <small>${tasks.length === base.length ? 'задач' : `из ${base.length}`}</small>
        </span>
        <span class="catalog-stat">
            <strong>${solvedInCategory} / ${categoryTasks.length}</strong>
            <small>решено${state.category ? ' в категории' : ''}</small>
        </span>`;

    if (!tasks.length) {
        els.catalogGrid.hidden = true;
        els.catalogGrid.innerHTML = '';
        els.catalogEmpty.hidden = false;
        return;
    }

    els.catalogGrid.hidden = false;
    els.catalogEmpty.hidden = true;
    els.catalogGrid.innerHTML = renderCatalogContent(tasks);
}

function renderCatalogContent(tasks) {
    const groups = [];
    const byBlock = new Map();
    for (const task of tasks) {
        const key = task.block || '';
        if (!byBlock.has(key)) {
            const group = { block: key, tasks: [] };
            byBlock.set(key, group);
            groups.push(group);
        }
        byBlock.get(key).tasks.push(task);
    }
    const blockNames = Object.keys(CATALOG_BLOCK_META);
    return groups.map(group => {
        const grid = `<div class="catalog-grid">${group.tasks.map(catalogCardHtml).join('')}</div>`;
        if (!group.block) {
            return grid;
        }
        const meta = CATALOG_BLOCK_META[group.block] || '';
        const blockIndex = blockNames.indexOf(group.block);
        const indexLabel = blockIndex >= 0 ? String(blockIndex + 1).padStart(2, '0') : '•';
        const solved = group.tasks.filter(task => state.solved.has(task.id)).length;
        return `
            <section class="catalog-block">
                <header class="catalog-block-head">
                    <span class="catalog-block-index">${indexLabel}</span>
                    <div class="catalog-block-copy">
                        <h2 class="catalog-block-title">${escapeHtml(group.block)}</h2>
                        ${meta ? `<p class="catalog-block-desc">${escapeHtml(meta)}</p>` : ''}
                    </div>
                    <span class="catalog-block-count">${solved} / ${group.tasks.length}</span>
                </header>
                ${grid}
            </section>`;
    }).join('');
}

function catalogCardHtml(task) {
    const difficulty = metaForDifficulty(task.difficulty);
    const categoryMeta = metaForCategory(task.category);
    const status = taskStatus(task);
    const statusLabel = taskStatusLabel(task).replace(/^решено\s+/i, '');
    const statusHtml = status === 'unsolved'
        ? '<span class="catalog-card-status unsolved">не решено</span>'
        : `<span class="catalog-card-status ${status}">${escapeHtml(taskStatusShortLabel(task))} ${escapeHtml(statusLabel)}</span>`;
    return `
        <button type="button" class="catalog-card ${status === 'unsolved' ? '' : 'status-' + status}"
                data-task-id="${escapeHtml(task.id)}">
            <span class="catalog-card-top">
                <span class="catalog-card-cat" style="--cat: ${categoryMeta.color}">
                    <span class="catalog-card-glyph">${categoryMeta.glyph}</span>
                    ${escapeHtml(task.category)}
                </span>
                <span class="catalog-card-badges">
                    <span class="badge badge-difficulty" style="--diff: ${difficulty.color}">${difficulty.label}</span>
                    ${statusHtml}
                </span>
            </span>
            <span class="catalog-card-title">${escapeHtml(task.title)}</span>
            <span class="catalog-card-desc">${escapeHtml(taskSummary(task))}</span>
            <span class="catalog-card-foot">
                <span class="catalog-card-meta">${escapeHtml(taskTestsLabel(task))}</span>
                <span class="catalog-card-open">Открыть <span aria-hidden="true">→</span></span>
            </span>
        </button>`;
}

function taskTestsLabel(task, short = false) {
    const count = Number(task && task.testsCount) || 0;
    const isSpring = String(task && task.language || '').toLowerCase() === 'spring';
    if (isSpring) {
        return short ? `${count} проверок` : `проверок: ${count}`;
    }
    return short ? `${count} тестов` : `${count} тест-кейсов`;
}

function taskSummary(task) {
    const raw = String(task.description || '').split(/\n\s*\n/)[0] || '';
    const clean = raw.replace(/`/g, '').replace(/\*\*/g, '').replace(/\s+/g, ' ').trim();
    if (clean.length <= 190) {
        return clean;
    }
    return clean.slice(0, 187).replace(/\s+\S*$/, '') + '…';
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
                    <span class="suggested-cat">${escapeHtml(task.category)} · ${escapeHtml(taskTestsLabel(task, true))}</span>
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
    showCatalog(category);
}

function showCatalog(category, options = {}) {
    if (isInterviewSessionActive()) {
        showToast('Сейчас идёт собеседование. Доступны только задачи сессии.', 'info');
        resumeInterview();
        return;
    }
    flushDraft();
    const nextCategory = category || null;
    state.category = nextCategory;
    if (!options.keepDifficulty) {
        state.difficulty = 'all';
    }
    if (!options.keepStatus) {
        state.statusFilter = options.status || 'all';
    }
    state.catalogOpen = true;
    state.activeTask = null;
    state.practiceParentId = null;
    if (els.solutionModal) {
        els.solutionModal.hidden = true;
    }
    if (nextCategory) {
        const lastTaskId = state.lastPosition && state.lastPosition.taskId
            && state.tasks.find(task => task.id === state.lastPosition.taskId)?.category === nextCategory
            ? state.lastPosition.taskId
            : null;
        rememberPosition({ taskId: lastTaskId, category: nextCategory });
    }
    els.welcome.hidden = true;
    els.taskView.hidden = true;
    els.catalogView.hidden = false;
    renderCategories();
    renderCatalog();
    renderCatalogBreadcrumb();
    closeSidebar();
    syncCatalogHistory(nextCategory, options);
    els.catalogView.scrollTop = 0;
}

function renderCatalogBreadcrumb() {
    els.breadcrumb.innerHTML = `
        <span class="crumb-link" data-home>Каталог</span>
        <span class="crumb-sep">/</span>
        <span class="crumb-current">${escapeHtml(state.category || 'Все задачи')}</span>`;
}

function syncCatalogHistory(category, options = {}) {
    if (options.skipHistory) {
        return;
    }
    const hash = `#category=${encodeURIComponent(category || 'all')}`;
    const entry = { view: 'catalog', category: category || null };
    if (options.replaceHistory
        || (history.state && history.state.view === 'catalog'
            && history.state.category === (category || null) && location.hash === hash)) {
        history.replaceState(entry, '', hash);
        return;
    }
    history.pushState(entry, '', hash);
}

function openRandomTask() {
    if (isInterviewSessionActive()) {
        showToast('Во время собеседования доступны только задачи сессии.', 'info');
        resumeInterview();
        return;
    }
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
    clearFilters(false);
    state.catalogOpen = false;
    showTask(task);
}

function openEasyTask() {
    const easy = state.tasks.filter(task => task.difficulty === 'easy');
    const unsolved = easy.filter(task => !state.solved.has(task.id));
    const task = (unsolved.length ? unsolved : easy)[0];
    if (!task) {
        return;
    }
    clearFilters(false);
    state.catalogOpen = false;
    showTask(task);
}

function clearFilters(render = true) {
    state.category = null;
    state.difficulty = 'all';
    state.statusFilter = 'all';
    state.query = '';
    els.searchInput.value = '';

    if (render) {
        renderCategories();
        if (state.catalogOpen) {
            renderCatalog();
        }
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

    if (!isPractice) {
        rememberPosition({ taskId: task.id, category: task.category });
    }

    els.welcome.hidden = true;
    els.catalogView.hidden = true;
    els.taskView.hidden = false;

    renderBreadcrumb(task);

    els.taskTitle.textContent = task.title;

    const categoryMeta = metaForCategory(task.category);
    els.taskCategory.textContent = task.category;
    els.taskCategory.style.setProperty('--cat', categoryMeta.color);
    if (els.taskBlock) {
        els.taskBlock.textContent = task.block || '';
        els.taskBlock.hidden = !task.block;
    }

    const difficulty = metaForDifficulty(task.difficulty);
    els.taskDifficulty.textContent = difficulty.label;
    els.taskDifficulty.style.setProperty('--diff', difficulty.color);

    const taskSolved = isPractice
        ? state.solvedPractices.has(task.id)
        : state.solved.has(task.id);
    if (isPractice) {
        els.taskSolvedBadge.hidden = !taskSolved;
        els.taskSolvedBadge.className = 'solved-badge';
        els.taskSolvedBadge.textContent = '✓ решено';
        els.taskSolvedBadge.title = 'решено';
    } else {
        updateTaskSolvedBadge(task);
    }
    const interviewTask = isInterviewTask(task);
    els.backBtn.hidden = interviewTask;
    if (!interviewTask) {
        if (state.practiceParentId) {
            els.backBtn.textContent = '← К задаче';
            els.backBtn.title = 'Вернуться к задаче';
        } else if (state.catalogOpen) {
            els.backBtn.textContent = '← К задачам';
            els.backBtn.title = 'Вернуться к списку задач';
        } else {
            els.backBtn.textContent = '← Каталог';
            els.backBtn.title = 'Вернуться на главную';
        }
    }
    els.taskTestsHint.textContent = taskTestsLabel(task);

    const language = String(task.language || '').toLowerCase();
    const isSql = language === 'sql';
    const isSpring = language === 'spring';
    els.fileTabName.textContent = isSql ? 'query.sql' : 'Solution.java';
    els.langPill.textContent = isSql ? 'PostgreSQL' : (isSpring ? 'Spring' : 'Java 21');
    els.runLabel.textContent = isSql ? 'Выполнить' : (isSpring ? 'Проверить' : 'Запустить');
    els.taskSqlSetup.hidden = !isSql || !task.setupSql;
    els.taskSqlSetupCode.textContent = isSql ? (task.setupSql || '') : '';

    renderSignature(task.signature);
    els.taskDescription.innerHTML = formatRichText(task.description || '');
    els.theoryBlock.hidden = !task.theory;
    els.taskTheory.innerHTML = formatRichText(task.theory || '');
    state.lastSubmittedCode = null;
    resetGuide();
    renderGuide(task);
    resetSolutionBlock();
    if (isInterviewTask(task)) {
        els.solutionBlock.hidden = true;
        els.solutionModal.hidden = true;
    }
    renderExamples(task);
    updateInterviewBar();
    updateInterviewTrigger();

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
    closeSidebar();
}

function syncTaskHistory(task, options) {
    if (options.skipHistory) {
        return;
    }

    const hash = `#task=${encodeURIComponent(task.id)}`;
    const entry = {
        view: 'task',
        taskId: task.id,
        practiceParentId: state.practiceParentId || null,
        catalogOpen: state.catalogOpen,
        category: state.category || null
    };

    if (options.replaceHistory
        || (history.state && history.state.taskId === task.id && location.hash === hash)) {
        history.replaceState(entry, '', hash);
        return;
    }

    history.pushState(entry, '', hash);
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
    markHintUsed(2);
    els.hintPattern.hidden = false;
    els.hintPatternAction.hidden = true;
    els.hintStepsAction.hidden = false;
    els.hintLevelLabel.textContent = '2 из 3';
}

function revealStepsHint() {
    markHintUsed(3);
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
    if (isInterviewTask(state.activeTask)) {
        showToast('В режиме собеседования разбор и эталон недоступны.', 'info');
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
    if (isInterviewTask(task)) {
        showToast('В режиме собеседования разбор и эталон недоступны.', 'info');
        return;
    }
    try {
        const solution = await fetchSolution(task);
        if (!state.activeTask || state.activeTask.id !== task.id) {
            return;
        }
        els.solutionComplexity.textContent = solution.complexity ? `Сложность: ${solution.complexity}` : '';
        els.solutionComplexity.hidden = !solution.complexity;
        els.solutionAlternativeText.innerHTML = formatRichText(solution.alternative || '');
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
    if (isInterviewTask(task)) {
        els.guideBlock.hidden = true;
        els.guideBlock.open = false;
        return;
    }
    const steps = Array.isArray(task.steps) ? task.steps : [];
    const hasGuide = Boolean(task.direction || task.explanation || steps.length);
    els.guideBlock.hidden = !hasGuide;
    if (!hasGuide) {
        return;
    }

    els.taskDirection.innerHTML = formatRichText(task.direction
        || 'Сначала разберите примеры вручную и сформулируйте, какие данные нужно хранить по ходу решения.');
    els.taskTechnique.textContent = task.technique || '';
    els.taskTechnique.hidden = !task.technique;
    els.taskExplanation.innerHTML = formatRichText(task.explanation || '');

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
        return `<li class="${done ? 'is-completed' : ''}"><span class="sr-only">${done ? 'Шаг пройден. ' : ''}</span>${formatRichText(step)}${button ? `<div class="practice-buttons">${button}</div>` : ''}</li>`;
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
    const language = String(task.language || '').toLowerCase();
    const isSql = language === 'sql';
    const isSpring = language === 'spring';
    if (!samples.length) {
        els.taskExamples.innerHTML = isSql
            ? '<div class="list-empty">Ожидаемый результат скрыт: запрос проверится на нескольких наборах данных.</div>'
            : (isSpring
                ? '<div class="list-empty">Пример сценария приведён в условии. После проверки ниже появятся все проверки сценария по отдельности.</div>'
                : '<div class="list-empty">Примеры появятся после обновления сервера.</div>');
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
    if (state.catalogOpen) {
        showCatalog(state.category, { replaceHistory: true });
        return;
    }
    goHome();
}

function goHome(options = {}) {
    if (isInterviewSessionActive() && state.activeTask && isInterviewTask(state.activeTask) && !options.force) {
        showToast('Собеседование ещё идёт. Завершите его или продолжите текущую задачу.', 'info');
        resumeInterview();
        return;
    }
    flushDraft();
    const wasActive = Boolean(state.activeTask);
    const hadCatalog = state.catalogOpen;
    state.activeTask = null;
    state.practiceParentId = null;
    state.catalogOpen = false;
    state.category = null;
    state.difficulty = 'all';
    state.query = '';
    els.searchInput.value = '';
    els.backBtn.textContent = '← Каталог';
    els.backBtn.title = 'Вернуться на главную';
    if (els.prevStepBtn) {
        els.prevStepBtn.hidden = true;
    }
    if (els.nextStepBtn) {
        els.nextStepBtn.hidden = true;
    }
    if (els.solutionModal) {
        els.solutionModal.hidden = true;
    }
    els.backBtn.hidden = false;
    els.taskView.hidden = true;
    els.catalogView.hidden = true;
    els.welcome.hidden = false;
    renderCategories();
    renderDashboard();
    renderBreadcrumb(null);
    closeSidebar();

    const url = location.pathname + location.search;
    if (options.skipHistory) {
        if (!history.state || history.state.view !== 'home') {
            history.replaceState({ view: 'home' }, '', url);
        }
        return;
    }
    if (wasActive || hadCatalog || location.hash) {
        history.pushState({ view: 'home' }, '', url);
    } else {
        history.replaceState({ view: 'home' }, '', url);
    }
}

function resetResults() {
    setResultsTab('result');
    els.compilePanel.hidden = true;
    els.compileErrors.innerHTML = '<div class="compile-empty">Ошибок компиляции нет.</div>';
    els.compileErrorBadge.hidden = true;
    els.compileErrorBadge.textContent = '';
    els.testResults.hidden = true;
    els.testResults.innerHTML = '';
    els.emptyResults.hidden = false;
    els.emptyResults.innerHTML = DEFAULT_EMPTY_RESULTS_HTML;
    if (els.nextTaskBar) {
        els.nextTaskBar.hidden = true;
        els.nextTaskTitle.textContent = '';
    }
    els.resultSummary.textContent = '—';
    els.resultSummary.className = 'result-summary';
    els.resultProgressBar.style.width = '0%';
    els.resultProgressBar.className = '';
}

function setResultsTab(tab) {
    const compile = tab === 'compile';
    els.compilePanel.hidden = !compile;
    els.resultPanel.hidden = compile;
    for (const button of [els.resultsTabResult, els.resultsTabCompile]) {
        const active = button.dataset.resultsTab === tab;
        button.classList.toggle('active', active);
        button.setAttribute('aria-selected', active ? 'true' : 'false');
    }
}

// =====================================================================
// Editor
// =====================================================================

function initEditorIfNeeded() {
    if (codeEditor) {
        return;
    }

    if (typeof ace === 'undefined') {
        showToast('Ace Editor не загрузился. Проверьте файлы в static/vendor/ace.', 'error');
        document.getElementById('codeEditor').innerHTML =
            '<div class="list-empty">Редактор недоступен: не удалось загрузить локальный Ace.</div>';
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
        markTaskError(task);
        const failed = Math.max(0, result.total - result.passed);
        const isSpring = String(task.language || '').toLowerCase() === 'spring';
        showToast(isSpring
            ? `Не прошло проверок: ${failed} из ${result.total}.`
            : `Не прошло тестов: ${failed} из ${result.total}.`, 'error');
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
        els.taskSolvedBadge.className = 'solved-badge';
        els.taskSolvedBadge.textContent = '✓ решено';
        celebrate();
        showToast(firstTime
            ? 'Практика пройдена — прогресс шагов обновлён.'
            : 'Практика пройдена!', 'success');
        return;
    }

    const firstTime = !state.solved.has(task.id);
    const entry = ensureProgressEntry(task.id);
    state.solved.add(task.id);
    persistSolved();
    persistProgress();

    updateTaskSolvedBadge(task);
    renderProgress();
    renderStats();
    renderDashboard();
    renderCategories();
    if (state.catalogOpen) {
        renderCatalog();
    }
    renderSuggestions();
    updateNextTaskButton(task);
    updateInterviewBar();

    if (firstTime) {
        celebrate();
        const status = taskStatus(task);
        const message = status === 'clean'
            ? 'Принято! Задача решена без подсказок и ошибок.'
            : (status === 'hints' && Number(entry.hints) > 0 && !entry.errors
                ? 'Принято! Задача решена с подсказками.'
                : 'Принято! Задача решена, но по пути были ошибки.');
        showToast(message, 'success');
    } else {
        const isSpring = String(task.language || '').toLowerCase() === 'spring';
        showToast(isSpring ? 'Все проверки сценария пройдены.' : 'Все тесты пройдены.', 'success');
    }

    if (state.interview && isInterviewTask(task)
        && state.interview.taskIds.every(id => state.solved.has(id))) {
        window.setTimeout(() => {
            if (state.interview && state.interview.taskIds.every(id => state.solved.has(id))) {
                finishInterview(false);
            }
        }, 450);
    }
}

function renderResults(result) {
    const total = Number(result.total) || 0;
    const passed = Number(result.passed) || 0;
    const compiled = Boolean(result.compiled);
    const allPassed = compiled && total > 0 && passed === total;

    els.resultSummary.className = 'result-summary';

    if (!compiled) {
        const errors = Array.isArray(result.compileErrors) ? result.compileErrors : [];
        els.emptyResults.hidden = true;
        els.resultSummary.textContent = 'ошибка компиляции';
        els.resultSummary.classList.add('err');
        els.resultProgressBar.style.width = '100%';
        els.resultProgressBar.className = 'err';
        els.testResults.hidden = true;
        els.testResults.innerHTML = '';
        els.emptyResults.hidden = false;
        els.emptyResults.innerHTML = `
            <span class="empty-icon" aria-hidden="true">⨯</span>
            <strong>Компиляция не прошла</strong>
            <p>Исправьте ошибки во вкладке «Компиляция» и запустите снова.</p>`;
        renderCompileErrors(errors);
        els.compileErrorBadge.hidden = errors.length === 0;
        els.compileErrorBadge.textContent = errors.length ? String(errors.length) : '';
        setResultsTab('compile');
        return;
    }

    els.compileErrors.innerHTML = '<div class="compile-empty">Ошибок компиляции нет.</div>';
    els.compileErrorBadge.hidden = true;
    els.compileErrorBadge.textContent = '';
    setResultsTab('result');
    els.emptyResults.hidden = true;
    els.testResults.hidden = false;

    const percent = total ? Math.round((passed / total) * 100) : 0;
    els.resultProgressBar.style.width = `${percent}%`;
    els.resultProgressBar.className = allPassed ? 'ok' : (passed === 0 ? 'err' : '');

    els.resultSummary.textContent = `${passed} / ${total} · ${result.elapsedMs || 0} ms`;
    els.resultSummary.classList.add(allPassed ? 'ok' : (passed === 0 ? 'err' : 'warn'));

    const tests = Array.isArray(result.results) ? result.results : [];
    const failed = tests.filter(test => !test.passed);
    const passedTests = tests.filter(test => test.passed);
    const passedGroup = passedTests.length
        ? `<details class="test-passed-group">
                <summary>
                    <span class="status-icon">✓</span>
                    <span>Пройдено ${passedTests.length} из ${tests.length}</span>
                    <span class="test-passed-hint">показать</span>
                </summary>
                <div class="test-passed-list">${passedTests.map(testCardHtml).join('')}</div>
            </details>`
        : '';
    els.testResults.innerHTML = failed.map(testCardHtml).join('') + passedGroup;
}

function renderCompileErrors(errors) {
    const items = errors.length
        ? errors.map(error => `<div class="compile-error-item">${escapeHtml(error)}</div>`).join('')
        : '<div class="compile-error-item">Компилятор не вернул подробностей.</div>';
    els.compileErrors.innerHTML = `<div class="compile-errors-title">⨯ компиляция</div>${items}`;
}

function diffPair(expected, actual) {
    return {
        expected: escapeHtml(displayValue(expected)),
        actual: escapeHtml(displayValue(actual))
    };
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
        if (test.expected !== null && test.expected !== undefined) {
            const diff = diffPair(test.expected, test.actual);
            details += `
        <div class="test-diff-grid">
            <div class="test-diff-col expected">
                <span class="test-io-label">Ожидалось</span>
                <code class="ok">${diff.expected}</code>
            </div>
            <div class="test-diff-col actual">
                <span class="test-io-label">Получено</span>
                <code class="bad">${diff.actual}</code>
            </div>
        </div>`;
        } else {
            details += `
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
// Interview mode
// =====================================================================

function isInterviewTask(task) {
    return Boolean(task) && Boolean(state.interview) && Array.isArray(state.interview.taskIds)
        && state.interview.taskIds.includes(task.id);
}

function isInterviewSessionActive() {
    return Boolean(state.interview && state.interview.active);
}

function applyInterviewLock(active) {
    document.body.classList.toggle('interview-session', active);
    if (els.searchInput) {
        els.searchInput.disabled = active;
        if (active) {
            els.searchInput.blur();
        }
    }
    const randomBtn = document.getElementById('randomBtn');
    if (randomBtn) {
        randomBtn.disabled = active;
    }
}

function getInterviewCategories() {
    return state.categories.filter(category => category !== 'Spring'
        && state.tasks.some(task => task.category === category && task.difficulty === 'easy'
            && String(task.language || '').toLowerCase() !== 'spring'));
}

function interviewPoolFor(category) {
    return state.tasks.filter(task => task.category === category && task.difficulty === 'easy'
        && String(task.language || '').toLowerCase() !== 'spring');
}

function shuffleCopy(items) {
    const copy = [...items];
    for (let i = copy.length - 1; i > 0; i--) {
        const j = Math.floor(Math.random() * (i + 1));
        [copy[i], copy[j]] = [copy[j], copy[i]];
    }
    return copy;
}

function buildInterviewTaskIds() {
    const ids = [];
    for (const category of getInterviewCategories()) {
        const picked = shuffleCopy(interviewPoolFor(category)).slice(0, INTERVIEW_TASKS_PER_CATEGORY);
        for (const task of picked) {
            ids.push(task.id);
        }
    }
    return ids;
}

function handleInterviewEntry() {
    if (state.interview) {
        if (state.activeTask && isInterviewTask(state.activeTask)) {
            finishInterview(false);
        } else {
            resumeInterview();
        }
        return;
    }
    openInterviewSetup();
}

function openInterviewSetup() {
    if (!els.interviewModal) {
        return;
    }
    const categories = getInterviewCategories();
    const selectedDuration = INTERVIEW_DURATIONS.includes(Number(state.interviewSetupDuration))
        ? Number(state.interviewSetupDuration)
        : 45;
    const total = categories.reduce((sum, category) =>
        sum + Math.min(INTERVIEW_TASKS_PER_CATEGORY, interviewPoolFor(category).length), 0);

    els.interviewModalTitle.textContent = 'Режим собеседования';
    els.interviewModalBody.innerHTML = `
        <div class="interview-setup">
            <p class="interview-intro">
                Только лёгкие задачи, без Spring: до ${INTERVIEW_TASKS_PER_CATEGORY} случайных задач из каждой
                категории (${total} задач). Подсказки и эталон на время сессии скрыты, таймер идёт до конца.
            </p>
            <div class="interview-category-grid">
                ${categories.map(category => {
                    const meta = metaForCategory(category);
                    const count = Math.min(INTERVIEW_TASKS_PER_CATEGORY, interviewPoolFor(category).length);
                    return `<div class="interview-category-item" style="--cat: ${meta.color}">
                        <span class="interview-category-glyph">${meta.glyph}</span>
                        <span>${escapeHtml(category)}</span>
                        <b>${count}</b>
                    </div>`;
                }).join('')}
            </div>
            <div class="interview-duration-row">
                <span class="interview-duration-label">Время на сессию</span>
                <div class="interview-duration-chips">
                    ${INTERVIEW_DURATIONS.map(minutes => `
                        <button type="button" class="diff-chip interview-duration-chip ${minutes === selectedDuration ? 'active' : ''}"
                                data-interview-duration="${minutes}">${minutes} мин</button>`).join('')}
                </div>
            </div>
            <div class="interview-modal-actions">
                <button type="button" class="btn btn-primary" data-interview-start>Начать собеседование</button>
                <button type="button" class="btn btn-secondary" data-interview-close>Отмена</button>
            </div>
        </div>`;
    els.interviewModal.hidden = false;
}

function closeInterviewModal() {
    if (els.interviewModal) {
        els.interviewModal.hidden = true;
    }
}

function handleInterviewModalClick(event) {
    if (event.target.closest('[data-interview-close]')) {
        closeInterviewModal();
        return;
    }
    const durationBtn = event.target.closest('[data-interview-duration]');
    if (durationBtn) {
        state.interviewSetupDuration = Number(durationBtn.dataset.interviewDuration) || 45;
        els.interviewModalBody.querySelectorAll('[data-interview-duration]').forEach(button => {
            button.classList.toggle('active', button === durationBtn);
        });
        return;
    }
    if (event.target.closest('[data-interview-start]')) {
        startInterview();
        return;
    }
    if (event.target.closest('[data-interview-new]')) {
        openInterviewSetup();
    }
}

function startInterview() {
    const taskIds = buildInterviewTaskIds();
    if (!taskIds.length) {
        showToast('Нет подходящих лёгких задач для собеседования.', 'error');
        return;
    }
    const durationMin = INTERVIEW_DURATIONS.includes(Number(state.interviewSetupDuration))
        ? Number(state.interviewSetupDuration)
        : 45;
    const now = Date.now();
    state.interview = {
        active: true,
        taskIds,
        index: 0,
        startedAt: now,
        endsAt: now + durationMin * 60_000,
        durationMin
    };
    persistInterview();
    closeInterviewModal();
    startInterviewTimer();
    updateInterviewTrigger();
    applyInterviewLock(true);
    clearFilters(false);
    state.catalogOpen = false;
    const first = state.tasks.find(task => task.id === taskIds[0]);
    if (first) {
        showTask(first);
    }
    showToast(`Собеседование началось: ${taskIds.length} задач, ${durationMin} мин.`, 'info');
}

function resumeInterview() {
    if (!state.interview) {
        return;
    }
    closeInterviewModal();
    const ids = state.interview.taskIds;
    let target = state.activeTask && ids.includes(state.activeTask.id) ? state.activeTask : null;
    if (!target) {
        const startIndex = Math.min(Math.max(0, Number(state.interview.index) || 0), ids.length - 1);
        for (let offset = 0; offset < ids.length; offset++) {
            const candidate = state.tasks.find(task => task.id === ids[(startIndex + offset) % ids.length]);
            if (candidate && !state.solved.has(candidate.id)) {
                target = candidate;
                break;
            }
        }
        if (!target) {
            target = state.tasks.find(task => task.id === ids[startIndex]);
        }
    }
    if (target) {
        clearFilters(false);
        state.catalogOpen = false;
        applyInterviewLock(true);
        showTask(target);
    }
}

function persistInterview() {
    if (!state.interview || !state.interview.active) {
        try {
            localStorage.removeItem(INTERVIEW_KEY);
        } catch (error) {
            // localStorage может быть недоступен.
        }
        return;
    }
    writeJSON(INTERVIEW_KEY, state.interview);
}

function restoreInterviewFromStorage() {
    const stored = readJSON(INTERVIEW_KEY, null);
    if (!stored || !stored.active || !Array.isArray(stored.taskIds) || !Number.isFinite(Number(stored.endsAt))) {
        try {
            localStorage.removeItem(INTERVIEW_KEY);
        } catch (error) {
            // localStorage может быть недоступен.
        }
        return null;
    }
    if (Number(stored.endsAt) <= Date.now()) {
        try {
            localStorage.removeItem(INTERVIEW_KEY);
        } catch (error) {
            // localStorage может быть недоступен.
        }
        return null;
    }
    const validIds = stored.taskIds.filter(id => state.tasks.some(task => task.id === id
        && task.category !== 'Spring'
        && task.difficulty === 'easy'
        && String(task.language || '').toLowerCase() !== 'spring'));
    if (!validIds.length) {
        persistInterview();
        return null;
    }
    return {
        active: true,
        taskIds: validIds,
        index: Math.min(Math.max(0, Number(stored.index) || 0), validIds.length - 1),
        startedAt: Number(stored.startedAt) || Date.now(),
        endsAt: Number(stored.endsAt),
        durationMin: Number(stored.durationMin) || 45
    };
}

function startInterviewTimer() {
    stopInterviewTimer();
    updateInterviewTimer();
    interviewTimer = window.setInterval(() => {
        if (!state.interview || !state.interview.active) {
            stopInterviewTimer();
            return;
        }
        updateInterviewTimer();
        if (Date.now() >= state.interview.endsAt) {
            finishInterview(true);
        }
    }, 1000);
}

function stopInterviewTimer() {
    if (interviewTimer) {
        window.clearInterval(interviewTimer);
        interviewTimer = null;
    }
}

function formatElapsedClock(ms) {
    const totalSeconds = Math.max(0, Math.floor(ms / 1000));
    const hours = Math.floor(totalSeconds / 3600);
    const minutes = Math.floor((totalSeconds % 3600) / 60);
    const seconds = totalSeconds % 60;
    if (hours > 0) {
        return `${hours}:${String(minutes).padStart(2, '0')}:${String(seconds).padStart(2, '0')}`;
    }
    return `${String(minutes).padStart(2, '0')}:${String(seconds).padStart(2, '0')}`;
}

function updateInterviewTimer() {
    if (!els.interviewBarTimer) {
        return;
    }
    const remaining = state.interview ? Math.max(0, state.interview.endsAt - Date.now()) : 0;
    const totalSeconds = Math.ceil(remaining / 1000);
    const minutes = Math.floor(totalSeconds / 60);
    const seconds = totalSeconds % 60;
    els.interviewBarTimer.textContent = `${String(minutes).padStart(2, '0')}:${String(seconds).padStart(2, '0')}`;
    els.interviewBarTimer.classList.toggle('is-low', Boolean(state.interview) && remaining <= 5 * 60_000);
}

function updateInterviewBar() {
    if (!els.interviewBar) {
        return;
    }
    const task = state.activeTask;
    if (!state.interview || !task || !isInterviewTask(task)) {
        els.interviewBar.hidden = true;
        return;
    }
    const ids = state.interview.taskIds;
    const index = ids.indexOf(task.id);
    if (index >= 0 && state.interview.index !== index) {
        state.interview.index = index;
        persistInterview();
    }
    const solvedCount = ids.filter(id => state.solved.has(id)).length;
    els.interviewBar.hidden = false;
    els.interviewBarProgress.textContent = `Задача ${index + 1} из ${ids.length} · решено ${solvedCount}`;
    els.interviewBarCategory.textContent = task.category;
    updateInterviewTimer();
}

function updateInterviewTrigger() {
    if (!els.interviewBtn) {
        return;
    }
    const active = Boolean(state.interview);
    const onInterviewTask = active && state.activeTask && isInterviewTask(state.activeTask);
    els.interviewBtn.classList.toggle('is-active', active);
    els.interviewBtn.classList.toggle('is-finish', Boolean(onInterviewTask));
    if (els.interviewBtnLabel) {
        els.interviewBtnLabel.textContent = onInterviewTask
            ? 'Завершить собеседование'
            : (active ? 'Продолжить собеседование' : 'Режим собеседования');
    }
    els.interviewBtn.title = onInterviewTask
        ? 'Завершить сессию и показать итоги'
        : (active
            ? 'Вернуться к активной сессии собеседования'
            : 'Только лёгкие задачи, без Spring, до 3 из каждой категории');
}

function finishInterview(expired) {
    const session = state.interview;
    if (!session) {
        return;
    }
    stopInterviewTimer();
    const now = Date.now();
    const elapsedMs = Math.max(0, Math.min(now, session.endsAt) - session.startedAt);
    const sessionTasks = session.taskIds
        .map(id => state.tasks.find(task => task.id === id))
        .filter(Boolean);
    const solvedTasks = sessionTasks.filter(task => state.solved.has(task.id));
    const counts = { clean: 0, hints: 0, errors: 0 };
    for (const task of solvedTasks) {
        const status = taskStatus(task);
        if (Object.prototype.hasOwnProperty.call(counts, status)) {
            counts[status]++;
        }
    }

    state.interview = null;
    persistInterview();
    applyInterviewLock(false);
    updateInterviewBar();
    updateInterviewTrigger();
    if (state.activeTask) {
        els.backBtn.hidden = false;
        renderGuide(state.activeTask);
        if (isCatalogTask(state.activeTask)) {
            els.solutionBlock.hidden = false;
            updateTaskSolvedBadge(state.activeTask);
            updateNextTaskButton(state.activeTask);
        }
    }

    els.interviewModalTitle.textContent = expired ? 'Время вышло' : 'Собеседование завершено';
    const rows = sessionTasks.map(task => {
        const status = taskStatus(task);
        const label = status === 'unsolved' ? 'не решено' : taskStatusLabel(task);
        return `<div class="interview-result-row status-${status}">
            <span class="interview-result-title">${escapeHtml(task.title)}</span>
            <span class="interview-result-cat">${escapeHtml(task.category)}</span>
            <span class="interview-result-status">${escapeHtml(label)}</span>
        </div>`;
    }).join('');
    els.interviewModalBody.innerHTML = `
        <div class="interview-summary">
            <div class="interview-summary-stats">
                <div><strong>${solvedTasks.length} / ${sessionTasks.length}</strong><span>решено</span></div>
                <div><strong>${formatElapsedClock(elapsedMs)}</strong><span>затрачено</span></div>
                <div><strong>${counts.clean}</strong><span>без подсказок и ошибок</span></div>
                <div><strong>${counts.errors}</strong><span>с ошибками</span></div>
            </div>
            <div class="interview-result-list">${rows}</div>
            <div class="interview-modal-actions">
                <button type="button" class="btn btn-primary" data-interview-new>Новое собеседование</button>
                <button type="button" class="btn btn-secondary" data-interview-close>Закрыть</button>
            </div>
        </div>`;
    els.interviewModal.hidden = false;
    if (expired) {
        showToast('Время собеседования истекло.', 'info');
    }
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
