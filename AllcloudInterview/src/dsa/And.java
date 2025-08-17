package dsa;

public class And {

		public static void main(String[] args) {

			int arr[] = { 5, 6, 12, 16, 13, 14, 18, 19, 21, 22, 24, 26 };
			int count = 0;

			for(int i=0;i<arr.length;i++) {
				if(arr[i]%2==0 && arr[i]%3==0) {
					count++;
				}
			}
			System.out.println(count);
		}

	}


