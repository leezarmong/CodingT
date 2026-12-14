package Coding20261215;

import java.util.Scanner;

public class ConvertaListOfCharactersIntoaString {
	/**
	 * 문자들이 담겨있는 배열 arr가 주어집니다. arr의 원소들을 순서대로 이어 붙인 문자열을 return 하는 solution함수를 작성해
	 * 주세요.
	 */

	public String solution(String[] arr) {

		String result = "";
		for (int a = 0; a < arr.length; a++) {

			result += arr[a];
		}
		return result;
	}

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		String[] arra = { "a", "b", "c" };
		String result = "";

		for (int a = 0; a < arra.length; a++) {

			result += arra[a];

		}
	}

}
