package com.kuz.design_pattern.structural.adapter.person;

public class DefaultJsonPersonParser implements JsonPersonParser {
    @Override
    public Person parseJson(String json) {
        if (json.contains("Ruslan")) {
            Person p = new Person();
            p.setName("Ruslan");
            p.setAge(30);
            return p;
        }
        return null;
    }
}
