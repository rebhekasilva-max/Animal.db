package com.bhk.br.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

@Entity
@Table(name="tb_Aniamal")
public class Animal {
	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
private Long id;
	
	private String name;
	
	private String tipo;
	
	private String Raça;
	
	private int idade;
	
	private String Sexo;
	
	private String NomeTutor;
	 @Lob
	private byte[] thumbnail;
	 
	 public Animal() {
		 
	 }

	 public Animal(Long id, String name, String tipo, String raça, int idade, String sexo, String nomeTutor,
			byte[] thumbnail) {
		super();
		this.id = id;
		this.name = name;
		this.tipo = tipo;
		Raça = raça;
		this.idade = idade;
		Sexo = sexo;
		NomeTutor = nomeTutor;
		this.thumbnail = thumbnail;
	 }

	 public Long getId() {
		 return id;
	 }

	 public void setId(Long id) {
		 this.id = id;
	 }

	 public String getName() {
		 return name;
	 }

	 public void setName(String name) {
		 this.name = name;
	 }

	 public String getTipo() {
		 return tipo;
	 }

	 public void setTipo(String tipo) {
		 this.tipo = tipo;
	 }

	 public String getRaça() {
		 return Raça;
	 }

	 public void setRaça(String raça) {
		 Raça = raça;
	 }

	 public int getIdade() {
		 return idade;
	 }

	 public void setIdade(int idade) {
		 this.idade = idade;
	 }

	 public String getSexo() {
		 return Sexo;
	 }

	 public void setSexo(String sexo) {
		 Sexo = sexo;
	 }

	 public String getNomeTutor() {
		 return NomeTutor;
	 }

	 public void setNomeTutor(String nomeTutor) {
		 NomeTutor = nomeTutor;
	 }

	 public byte[] getThumbnail() {
		 return thumbnail;
	 }

	 public void setThumbnail(byte[] thumbnail) {
		 this.thumbnail = thumbnail;
	 }

	

}
