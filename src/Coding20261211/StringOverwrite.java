package Coding20261211;

import java.util.Scanner;

public class StringOverwrite {

	/**
	 * 문자열 my_string, overwrite_string과 정수 s가 주어집니다. 문자열 my_string의 인덱스 s부터
	 * overwrite_string의 길이만큼을 문자열 overwrite_string으로 바꾼 문자열을 return 하는 solution 함수를
	 * 작성해 주세요.
	 */

	String solution(String my_String, String overwriter_String, int s) {

		String front = my_String.substring(0, s);
		/**
		 * 인덱스:2 면 2 번 바로 앞까지 
		 * 0 1 | 2 3 4 5 6 7 8 9 
		 * H e | 1 1 o W o r 1 d 
		 * ↑ ↑
		 */
		String back = my_String.substring(s, overwriter_String.length());

		String result = front + overwriter_String + back;

		return result;
	}

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		StringOverwrite so = new StringOverwrite();

		String my_String, overwriter_String;
		int index = 0 ;

		System.out.println(" String : ");
		my_String = scan.next();

		System.out.println(" overwriter_String :  ");
		overwriter_String = scan.next();

		System.out.println(" index : ");
		index = scan.nextInt();

		String result = so.solution(my_String, overwriter_String, index);

		System.out.println(result);
		
		
	}

}
