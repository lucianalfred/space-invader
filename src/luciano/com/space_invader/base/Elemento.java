package luciano.com.space_invader.base;

import java.awt.Color;
import java.awt.Graphics2D;

public class Elemento {
	
	private int px;
	private int py;
	private int largura;
	private int altura;
	private int vel;
	private boolean ativo;
	private Color cor;
	
	public Elemento(int px, int py, int largura, int altura, int vel, boolean ativo,
			luciano.com.space_invader.base.Color cor) {
		super();
		this.px = px;
		this.py = py;
		this.largura = largura;
		this.altura = altura;
		this.vel = vel;
		this.ativo = ativo;
		this.cor = cor;
	}

	public Elemento() {
		
	}
	

	
}
