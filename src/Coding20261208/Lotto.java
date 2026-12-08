package Coding20261208;

import java.util.Random;

public class Lotto {

	// lotto method
	public int solution() {

		return 0;
	}

	public static void main(String[] args) {

		Random random = new Random();

		int[] lotto = new int[6];

		for (int a = 0; a < lotto.length; a++) {

			int ranNum = random.nextInt(45) + 1;

			for (int b = 0; b < a; b++) {

				if (ranNum == lotto[b]) {
					a--;
					break;
				}
			}

			lotto[a] = ranNum;

			System.out.println(lotto[a]);
		}
	}
}
