package Coding20261209;

import java.util.Scanner;

public class StringRotation {

	/**
	 * \ 문자열 str이 주어집니다. 문자열을 시계방향으로 90도 돌려서 아래 입출력 예와 같이 출력하는 코드를 작성해 보세요.
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		String str = sc.next();

		for (int i = 0; i < str.length(); i++) {
			System.out.println(str.charAt(i));
		}

	}

}
