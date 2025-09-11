package com.imatia.cividas.liquidaciones.service.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class PropertiesUtils {

    private final Environment env;

    @Autowired
    public PropertiesUtils(Environment env) {
        this.env = env;
    }

    public String getProperty(String propertyName) {
        return env.getProperty(propertyName);
    }

}
