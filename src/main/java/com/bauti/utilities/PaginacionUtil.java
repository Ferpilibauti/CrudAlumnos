package com.bauti.utilities;

import java.util.List;

import org.springframework.data.domain.Pageable;

public class PaginacionUtil {

	private PaginacionUtil() {}
	public static void chequearParametros( Pageable pageable, List<String> parametros) throws IllegalArgumentException{
		if (pageable.getSort().isSorted()) {
            pageable.getSort().forEach(orden -> {
                if (!parametros.contains(orden.getProperty())) {
                    throw new IllegalArgumentException("Error: No se puede ordenar por el campo '" + orden.getProperty() + "'.");
                }
            });
        }
	}
}
