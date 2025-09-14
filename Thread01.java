package controller;

import java.util.concurrent.Semaphore;

public class Thread01 extends Thread {

	private int id, inicio, fim, transacao;
	private Semaphore s;

	public Thread01(int id, Semaphore s) {
		this.id = id;
		this.s = s;
	}

	public void run() {
		if (id % 3 == 1) {
			inicio = 200;
			fim = 1000;
			transacao = 1000;
			Calculo();
			Transacao();
			Calculo();
			Transacao();
		} else if (id % 3 == 2) {
			inicio = 500;
			fim = 1500;
			transacao = 1500;
			Transacao2();
		} else if (id % 3 == 0) {
			inicio = 1000;
			fim = 2000;
			transacao = 1500;
			Transacao2();
		}

	}

	private void Transacao2() {
		Calculo();
		Transacao();
		Calculo();
		Transacao();
		Calculo();
		Transacao();
	}

	private void Calculo() {
		System.out.println("Thread " + id + " esta calculando.");
		int tempo = (int) (Math.random() * (fim - inicio + 1)) + inicio;
		try {
			sleep(tempo);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void Transacao() {
		try {
			s.acquire();
			System.out.println("Thread " + id + " COMECOU A PROCESSAR");
			int tempo = transacao;
			sleep(tempo);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			System.out.println("Thread " +id+ " TERMINOU DE PROCESSAR");
			s.release();
		}
	}

}
