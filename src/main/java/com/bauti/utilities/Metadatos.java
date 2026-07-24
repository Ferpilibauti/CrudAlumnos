package com.bauti.utilities;

import org.springframework.data.domain.Page;

public class Metadatos {

	private int numeroPagina;
	
	private int sizePagina;

	private int totalPaginas;
	
	private long totalElementos;
	
	private boolean ultima;
	
	public Metadatos(int numeroPagina, int sizePagina, int totalPaginas, long totalElementos, boolean ultima) {
		super();
		this.numeroPagina = numeroPagina;
		this.sizePagina = sizePagina;
		this.totalPaginas = totalPaginas;
		this.totalElementos = totalElementos;
		this.ultima = ultima;
	}
	
	public Metadatos() {
	}

	public static <T> Metadatos pageInfo(Page<T> pagina) {
        if (pagina != null) {
            return new Metadatos(
                pagina.getNumber(), 
                pagina.getSize(), 
                pagina.getTotalPages(), 
                pagina.getTotalElements(), 
                pagina.isLast()
            );
        }
        return null; 
    }
	public int getNumeroPagina() {
		return numeroPagina;
	}
	public void setNumeroPagina(int numeroPagina) {
		this.numeroPagina = numeroPagina;
	}
	public int getSizePagina() {
		return sizePagina;
	}
	public void setSizePagina(int sizePagina) {
		this.sizePagina = sizePagina;
	}
	public int getTotalPaginas() {
		return totalPaginas;
	}
	public void setTotalPaginas(int totalPaginas) {
		this.totalPaginas = totalPaginas;
	}
	public long getTotalElementos() {
		return totalElementos;
	}
	public void setTotalElementos(long totalElementos) {
		this.totalElementos = totalElementos;
	}
	public boolean isUltima() {
		return ultima;
	}
	public void setUltima(boolean ultima) {
		this.ultima = ultima;
	}
	
}
