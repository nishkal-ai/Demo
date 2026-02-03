
public class sum{
    public static void main(String args[]){
        int [] arr={2,3,4,5};
        int sum=9;
        int target=0;
        int arr1=new int[1];
        int i=0;int j=0;
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
            if(target<sum){
                target=target+arr[i];
                        arr1[i]=i;
            }
            else{
                if(target==sum){
                      for(int i=0;i<arr.length;i++){
                        System.out.println(arr1[i]);
                      }
                }
                else
                break;
            }
        }
    }
}
}