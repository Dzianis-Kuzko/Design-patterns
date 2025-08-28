package com.kuz.design_pattern.structural.adapter.person;

public class XmlToJsonAdapter implements JsonPersonParser  {
    private final DefaultJsonPersonParser jsonParser;

    public XmlToJsonAdapter(DefaultJsonPersonParser jsonParser) {
        this.jsonParser = jsonParser;
    }
    @Override
    public Person parseJson(String xml) {
        // 1. Преобразуем XML в JSON (упрощённо)
        String fakeJson = convertXmlToJson(xml);

        // 2. Используем старый парсер
        return jsonParser.parseJson(fakeJson);
    }

    private String convertXmlToJson(String xml) {
        // ТУТ могла бы быть библиотека (например JacksonXml или JAXB)
        // Упрощённый вариант руками:
        String name = xml.replaceAll(".*<name>(.*)</name>.*", "$1");
        String age = xml.replaceAll(".*<age>(.*)</age>.*", "$1");

        return String.format("{\"name\":\"%s\", \"age\":%s}", name, age);
    }
}
