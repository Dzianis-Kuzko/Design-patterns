package com.kuz.design_pattern.structural.adapter.parser;

public class XmlToJsonAdapter implements JsonParser{
    private final XmlParser xmlParser;

    public XmlToJsonAdapter(XmlParser xmlParser) {
        this.xmlParser = xmlParser;
    }

    @Override
    public String parseJson(String json) {
        String xml = convertJsonToXml(json);
        String parsed = xmlParser.parseXml(xml);
        return convertXmlToJson(parsed);
    }
    private String convertJsonToXml(String json) {
        return "<xml>" + json + "</xml>";
    }

    private String convertXmlToJson(String xml) {
        return "{ \"xml\" : \"" + xml + "\" }";
    }

}
