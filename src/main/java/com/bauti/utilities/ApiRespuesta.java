package com.bauti.utilities;

import java.time.LocalDateTime;
import java.util.Objects;

import org.springframework.data.domain.Page;

import com.bauti.Entidades.Vistas;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonView;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiRespuesta <T>{

	@JsonView(Vistas.Basico.class)
    private String status; 
	
	@JsonView(Vistas.Basico.class)
    private String message; 
	
	@JsonView(Vistas.Basico.class)
	private T data; 
	
	@JsonView(Vistas.Basico.class)
	private LocalDateTime ahora;
	
	@JsonView(Vistas.Basico.class)
	private Metadatos metadata;
    
	public ApiRespuesta(String status, String message, T data, LocalDateTime ahora, Metadatos metadatos) {
		super();
		this.status = status;
		this.message = message;
		this.data = data;
		this.ahora = ahora;
		this.metadata = metadatos;
	}

	@Override
	public int hashCode() {
		return Objects.hash(ahora, data, message, metadata, status);
	}

	public ApiRespuesta() {
		super();
	}

	public static <T, M> ApiRespuesta<T> success(String message, T data, Page<M> pagina) {
        return new ApiRespuesta<>("success", message, data, LocalDateTime.now(), Metadatos.pageInfo(pagina));
    }
    
    public static <T> ApiRespuesta<T> error(String message, T data) {
        return new ApiRespuesta<>("error", message, data, LocalDateTime.now(), null);
    }
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ApiRespuesta<?> other = (ApiRespuesta<?>) obj;
		return Objects.equals(ahora, other.ahora) && Objects.equals(data, other.data)
				&& Objects.equals(message, other.message) && Objects.equals(metadata, other.metadata)
				&& Objects.equals(status, other.status);
	}

	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public T getData() {
		return data;
	}
	public void setData(T data) {
		this.data = data;
	}
	public LocalDateTime getAhora() {
		return ahora;
	}
	public void setAhora(LocalDateTime ahora) {
		this.ahora = ahora;
	}
	public Metadatos getMetadata() {
		return metadata;
	}
	public void setMetadata(Metadatos metadata) {
		this.metadata = metadata;
	}
}
