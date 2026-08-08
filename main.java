public class Main
{
	public static void main(String[] args) {
		int arr[]={0,0,1,1,2,2,2,3,3,3,3,4,4,4,4,4};
		int count=1;
		for(int i=1;i<arr.length;i++){
		    if(arr[i]!=arr[i-1]){
		        count++;
		    }
		}
		int index=0;
		int result[]=new int[count];
		result[0]=arr[0];
		for(int i=1;i<arr.length;i++){
		    if(arr[i-1]!=arr[i]){
		        result[index++]=arr[i];
		    }
		}
		for(int num:result){
		    System.out.print(num+" ");
		}
	}
}
