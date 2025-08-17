package logics;

public class Iterations1 {
public static void main(String[] args) {
	String[] arr= {"html","css","Js","java","Spring"};
	
	//for each
//	
//	for(String var:arr) {
//		System.out.println(var);
//	}
//	
//	for(int i=0;i<=arr.length;i++) {
//		System.out.println(arr[i]);
//	}
//	
//	int i=0;
//	while (i<arr.length) {
//		System.out.println(arr[i]);
//		i++;
//	}
//	do while
	
	int i=0;
	do {
		System.out.println(arr[i]);
		i++;
	}
	while(i<arr.length);
	
	
}
}
