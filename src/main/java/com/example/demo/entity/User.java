package com.example.demo.entity;

import jakarta.persistence.*;
import java.util.Set;

@Entity
@Table(name = "usuarios")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String usuario;

    @Column(nullable = false)
    private String contrasena;

    @ElementCollection(fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    private Set<Rol> roles;

    private String preguntaSeguridad;

    private String respuestaSeguridadHash;
    
    private String preguntaSeguridad2;

    private String respuestaSeguridadHash2;

    private String preguntaSeguridad3;

    private String respuestaSeguridadHash3;

    private String preguntaSeguridad4;

    private String respuestaSeguridadHash4;

    private String icono;

    @OneToOne(mappedBy = "usuario", cascade = CascadeType.ALL)
    private Account cuenta;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	

	public String getPreguntaSeguridad2() {
		return preguntaSeguridad2;
	}

	public void setPreguntaSeguridad2(String preguntaSeguridad2) {
		this.preguntaSeguridad2 = preguntaSeguridad2;
	}

	public String getRespuestaSeguridadHash2() {
		return respuestaSeguridadHash2;
	}

	public void setRespuestaSeguridadHash2(String respuestaSeguridadHash2) {
		this.respuestaSeguridadHash2 = respuestaSeguridadHash2;
	}

	public String getPreguntaSeguridad3() {
		return preguntaSeguridad3;
	}

	public void setPreguntaSeguridad3(String preguntaSeguridad3) {
		this.preguntaSeguridad3 = preguntaSeguridad3;
	}

	public String getRespuestaSeguridadHash3() {
		return respuestaSeguridadHash3;
	}

	public void setRespuestaSeguridadHash3(String respuestaSeguridadHash3) {
		this.respuestaSeguridadHash3 = respuestaSeguridadHash3;
	}

	public String getPreguntaSeguridad4() {
		return preguntaSeguridad4;
	}

	public void setPreguntaSeguridad4(String preguntaSeguridad4) {
		this.preguntaSeguridad4 = preguntaSeguridad4;
	}

	public String getRespuestaSeguridadHash4() {
		return respuestaSeguridadHash4;
	}

	public void setRespuestaSeguridadHash4(String respuestaSeguridadHash4) {
		this.respuestaSeguridadHash4 = respuestaSeguridadHash4;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getContrasena() {
		return contrasena;
	}

	public void setContrasena(String contrasena) {
		this.contrasena = contrasena;
	}

	public Set<Rol> getRoles() {
		return roles;
	}

	public void setRoles(Set<Rol> roles) {
		this.roles = roles;
	}

	public String getPreguntaSeguridad() {
		return preguntaSeguridad;
	}

	public void setPreguntaSeguridad(String preguntaSeguridad) {
		this.preguntaSeguridad = preguntaSeguridad;
	}

	public String getRespuestaSeguridadHash() {
		return respuestaSeguridadHash;
	}

	public void setRespuestaSeguridadHash(String respuestaSeguridadHash) {
		this.respuestaSeguridadHash = respuestaSeguridadHash;
	}

	public String getIcono() {
		return icono;
	}

	public void setIcono(String icono) {
		this.icono = icono;
	}

	public Account getCuenta() {
		return cuenta;
	}

	public void setCuenta(Account cuenta) {
		this.cuenta = cuenta;
	}

    
}
