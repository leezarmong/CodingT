package Coding20261222;

public class FlagTrueFals {

	/**
	 * 
	 * 두 정수 a, b와 boolean 변수 flag가 매개변수로 주어질 때, flag가 true면 a + b를 false면 a - b를
	 * return 하는 solution 함수를 작성해 주세요.
	 * 
	 * @param a
	 * @param b
	 * @param flag
	 * @return
	 */
	public int solution(int a, int b, boolean flag) {

		
		
		return flag ? a + b : a - b;
	}

	public static void main(String[] args) {

	}
}
