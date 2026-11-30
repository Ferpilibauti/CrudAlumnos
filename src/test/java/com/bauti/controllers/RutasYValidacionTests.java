package com.bauti.controllers;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.bauti.exceptions.GlobalExceptionHandler;
import com.bauti.services.AsignacionService;
import com.bauti.services.ComisionService;

class RutasYValidacionTests {

	private final AsignacionService asignaciones = mock(AsignacionService.class);
	private final ComisionService comisiones = mock(ComisionService.class);
	private final MockMvc mvc = MockMvcBuilders
			.standaloneSetup(new AsignacionController(asignaciones), new ComisionController(comisiones))
			.setControllerAdvice(new GlobalExceptionHandler())
			.build();

	@Test
	void obtieneAsignacionPorId() throws Exception {
		mvc.perform(get("/api/v1/asignaciones/7")).andExpect(status().isOk());
		verify(asignaciones).obtenerAsignacionPorId(7);
	}

	@Test
	void borraAsignacionPorId() throws Exception {
		mvc.perform(delete("/api/v1/asignaciones/7")).andExpect(status().isNoContent());
		verify(asignaciones).borrarAsignacion(7);
	}

	@Test
	void borraComisionPorId() throws Exception {
		mvc.perform(delete("/api/v1/comisiones/7")).andExpect(status().isNoContent());
		verify(comisiones).borrarComision(7);
	}

	@Test
	void rechazaDatosInvalidosConMensaje() throws Exception {
		mvc.perform(post("/api/v1/asignaciones").contentType(MediaType.APPLICATION_JSON).content("{}"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.message", containsString("El ID del profesor es obligatorio")));
		verifyNoInteractions(asignaciones);
	}
}
