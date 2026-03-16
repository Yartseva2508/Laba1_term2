package org.example;

import tools.jackson.dataformat.xml.XmlMapper;

import java.io.File;

public class XMLParser extends Parser{
    @Override
    public Mission parse(String path) {
        XmlMapper mapper = new XmlMapper();

        Mission value = mapper.readValue(new File("src/main/resources/Mission A.xml"), Mission.class);

        System.out.println(value);
        System.out.println(value.damageCost);

        return value;
    }

}
