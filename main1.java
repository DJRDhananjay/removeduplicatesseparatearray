public class Main
{
	public static void main(String[] args) {
		int arr[]={0,0,1,1,1,1,2,2,2,3,3,4,4,4,4};
		int result[]=new int[arr.length];
		int j=0;
		result[j]=arr[0];
		for(int i=0;i<arr.length;i++){
		    if(arr[i]!=result[j]){
		        j++;
		        result[j]=arr[i];
		    }
		}
		for(int i=0;i<=j;i++){
		    System.out.print(result[i]+" ");
		}
	}
}
