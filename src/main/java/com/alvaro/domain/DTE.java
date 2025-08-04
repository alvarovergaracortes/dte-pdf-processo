package com.alvaro.domain;

import java.io.Serializable;
import java.util.Date;

public class DTE implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private long num;
	private int rut;
	private String dv;
	private String nom;
	private Date fechaEmision;
	private Double monto;
	
	public long getNum() {
		return num;
	}
	public void setNum(long num) {
		this.num = num;
	}
	public int getRut() {
		return rut;
	}
	public void setRut(int rut) {
		this.rut = rut;
	}
	public String getDv() {
		return dv;
	}
	public void setDv(String dv) {
		this.dv = dv;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public Date getFechaEmision() {
		return fechaEmision;
	}
	public void setFechaEmision(Date fechaEmision) {
		this.fechaEmision = fechaEmision;
	}
	public Double getMonto() {
		return monto;
	}
	public void setMonto(Double monto) {
		this.monto = monto;
	}
	@Override
	public String toString() {
		return "DTE [num=" + num + ", rut=" + rut + ", dv=" + dv + ", nom=" + nom +  
			", fechaEmision=" + fechaEmision + ", monto=" + monto + "]";
	}
	
	

}
