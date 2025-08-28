package com.kuz.design_pattern.structural.adapter.parser;

public class Runner {
    public static void main(String[] args) {
        JsonParser parser = new XmlToJsonAdapter(new XmlParser());

        String inputJson = "{ \"user\": \"Ruslan\" }";
        String result = parser.parseJson(inputJson);

        System.out.println(result);
    }
}
