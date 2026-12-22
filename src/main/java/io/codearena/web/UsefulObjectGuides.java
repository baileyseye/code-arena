package io.codearena.web;

/** Гайды к задачам про полезные объекты библиотек. */
final class UsefulObjectGuides {

    private UsefulObjectGuides() {
    }

    static void register() {
        TaskGuides.addDetailed("obj-objectmapper-to-json",
            "Подумайте, какой метод ObjectMapper превращает объект в JSON и как передать ему данные пользователя. "
                + "Проверьте порядок полей и то, что строка получается без лишних пробелов.",
            "ObjectMapper: сериализация POJO",
            "O(1) по числу полей · создаёт новую строку JSON",
            "ObjectMapper — основной класс Jackson: writeValueAsString превращает объект в JSON, читая его "
                + "публичные поля или геттеры в порядке объявления. Для класса User с полями name и age достаточно "
                + "создать объект и вызвать сериализацию; проверяемое JsonProcessingException нужно обработать.",
            "Вместо POJO можно собрать LinkedHashMap с ключами name и age и сериализовать её через тот же "
                + "ObjectMapper: порядок ключей сохранится, но пропадёт типизированный класс User.",
            "Создайте ObjectMapper — он понадобится для сериализации.",
            "Создайте объект User с переданными name и age.",
            "Вызовите writeValueAsString для User и верните полученную строку.");

        TaskGuides.addDetailed("obj-objectmapper-read-field",
            "Подумайте, как ObjectMapper представляет JSON в виде дерева и как получить из него значение по имени "
                + "поля. Отдельно решите, что вернуть, если поля нет или в нём null.",
            "ObjectMapper: чтение поля через JsonNode",
            "O(1) по размеру JSON-объекта · O(размер JSON) на разбор",
            "readTree разбирает JSON в дерево JsonNode, не требуя отдельного POJO-класса. У корневого объекта "
                + "поле ищется через has/get, а asText приводит строку, число или boolean к строковому представлению. "
                + "Для отсутствующего поля или NullNode по условию возвращается пустая строка.",
            "Вместо JsonNode можно описать POJO с полями и вызвать readValue: получится типизированный объект, "
                + "но для одного произвольного поля это лишний класс и отдельная обработка отсутствующих значений.",
            "Разберите JSON через ObjectMapper.readTree и получите корневой JsonNode.",
            "Проверьте, что поле есть в объекте и его значение не null; иначе верните пустую строку.",
            "Верните значение поля через asText — числа и boolean тоже станут строкой.");

        UsefulObjectJacksonGuides.register();
        UsefulObjectSpringGuides.register();
        UsefulObjectCoreGuides.register();
        UsefulObjectCollectionGuides.register();
        UsefulObjectHashMapGuides.register();
        UsefulObjectConcurrencyGuides.register();
    }
}
