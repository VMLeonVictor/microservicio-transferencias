package com.banco.transferencias.dto;

import java.io.Serializable;

public class TransferenciaRequest implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String cuentaOrigen;
	private String cuentaDestino;
	private double monto;
	private String concepto;
	private String clienteId;
	
	public TransferenciaRequest(String cuentaOrigen, String cuentaDestino, double monto, String concepto,
			String clienteId) {
		super();
		this.cuentaOrigen = cuentaOrigen;
		this.cuentaDestino = cuentaDestino;
		this.monto = monto;
		this.concepto = concepto;
		this.clienteId = clienteId;
	}

	public TransferenciaRequest() {
		// TODO Auto-generated constructor stub
	}

	public String getCuentaOrigen() {
		return cuentaOrigen;
	}

	public void setCuentaOrigen(String cuentaOrigen) {
		this.cuentaOrigen = cuentaOrigen;
	}

	public String getCuentaDestino() {
		return cuentaDestino;
	}

	public void setCuentaDestino(String cuentaDestino) {
		this.cuentaDestino = cuentaDestino;
	}

	public double getMonto() {
		return monto;
	}

	public void setMonto(double monto) {
		this.monto = monto;
	}

	public String getConcepto() {
		return concepto;
	}

	public void setConcepto(String concepto) {
		this.concepto = concepto;
	}

	public String getClienteId() {
		return clienteId;
	}

	public void setClienteId(String clienteId) {
		this.clienteId = clienteId;
	}

}
