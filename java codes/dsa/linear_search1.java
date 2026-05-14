public class linear_search1 {
    public static void main(String[] args) {
        int nums[]= {1,2,3,77,1,88,45,100,99,78,105};
        int tar = 1; 
        int indx = linearSearch(nums, tar);
        if(indx != -1)
        System.out.println("Element found at index: "+indx);
        else
            System.out.println("Element not found");
        System.out.println(element_returner(nums, tar));
    }
    static int linearSearch(int arr[], int target){
            if (arr.length == 0)
                return -1;
            for(int i =0;i<arr.length;i++){
                if(arr[i]==target)
                    return i;
            }
            return -1;
        }
    static int element_returner(int ar[],int targ){
        for( int element : ar){
            if(element == targ){
                return element;
            }
        }
        return -1;
    }
    
}
