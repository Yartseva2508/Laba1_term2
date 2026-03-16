package org.example;

import tools.jackson.databind.ObjectMapper;

import java.io.File;

public class JSONParser extends Parser{
    @Override
    public Mission parse(String path) {
        ObjectMapper mapper = new ObjectMapper();

        Mission value = mapper.readValue(new File("src/main/resources/Mission A.json"), Mission.class);

        System.out.println(value);
        System.out.println(value.damageCost);

        return value;
    }

}
