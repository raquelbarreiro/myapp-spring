package com.imatia.cividas.liquidaciones.service.utils;

import org.apache.commons.lang3.StringUtils;

public class ReplaceUtils {

    public static String normalizarComillas(String texto) {
        if (StringUtils.isEmpty(texto)) {
            return texto;
        }
        
        String[] buscar = { "“", "”", "‘", "’" };
        String[] reemplazar = { "\"", "\"", "'", "'" };
        return StringUtils.replaceEach(texto, buscar, reemplazar);
    }

}
