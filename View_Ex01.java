package view;

import controller.Thread01;
import java.util.concurrent.Semaphore;

public class View_Ex01 {

	public static void main(String[] args) {

		int permissao = 1;
		Semaphore s = new Semaphore(permissao);
		for (int id = 1; id <= 21; id++) {
			Thread01 m = new Thread01(id, s);
			m.start();
		}

	}

}
