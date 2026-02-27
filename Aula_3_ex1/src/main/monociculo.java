package main;

public class monociculo {
   private String marca;
   private String cor;
   private int ano;
   private String buzina;
   
   public monociculo(String marca, String cor, int ano, String buzina) {
	   super();
	   this.marca = marca;	   
	   this.cor = cor;
	   this.ano = ano;
	   this.buzina = buzina;
	

	}

   public String getMarca() {
	return marca;
   }

   public void setMarca(String marca) {
	this.marca = marca;
   }

   public String getCor() {
	return cor;
   }

   public void setCor(String cor) {
	this.cor = cor;
   }

   public int getAno() {
	return ano;
   }

   public void setAno(int ano) {
	this.ano = ano;
   }

   public String getBuzina() {
	return buzina;
   }

   public void setBuzina(String buzina) {
	this.buzina = buzina;
   }

}
