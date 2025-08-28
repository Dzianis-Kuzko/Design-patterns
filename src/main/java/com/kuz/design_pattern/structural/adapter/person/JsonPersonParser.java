package com.kuz.design_pattern.structural.adapter.person;

public interface JsonPersonParser {
    Person parseJson(String json);
}
