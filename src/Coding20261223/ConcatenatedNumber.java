package Coding20261223;

public class ConcatenatedNumber {

	/**
	 * 
	 * 정수가 담긴 리스트 num_list가 주어집니다. num_list의 홀수만 순서대로 이어 붙인 수와 짝수만 순서대로 이어 붙인 수의 합을
	 * return하도록 solution 함수를 완성해주세요.
	 * 
	 * 입출력 예 num_list result [3, 4, 5, 2, 1] 393 [5, 7, 8, 3] 581
	 * 
	 * @param num_list
	 * @return
	 */

	public int solution(int[] num_list) {

		int answer = 0;

		String zzac = "";
		String hol = "";
		for (int a = 0; a < num_list.length; a++) {

			if (num_list[a] % 2 == 0) {
				zzac += String.valueOf(num_list[a]);
			} else {
				hol += String.valueOf(num_list[a]);
			}
		}
		return answer = Integer.parseInt(zzac) + Integer.parseInt(hol);
	}

	public static void main(String[] args) {

	}
}
