public class seachingalgo {
  static int binarySearch(int[] arr, int key){
        int low=0;
        int high=arr.length-1;
        while(low<=high){
            int mid=(low+high)/2;

        if(arr[mid]==key){
            return mid;
        }else if (arr[mid]<key){
            low=mid+1;
        }
        else{
            high=mid-1;
        }
    }return -1;
}
static int binarySearchRecursive(int[] arr,int high,int low,int key){
    if (low > high)
        return -1;

    int mid=(low+high)/2;

            if(arr[mid]==key){
                return mid;
            }else if(arr[mid]<=key){
                return binarySearchRecursive(arr,high,mid+1,key);
            }else{
                return binarySearchRecursive(arr,mid-1,low,key);
            }
}
static int linearsearchRecursive(int[] arr,int key,int index){
        if(index==arr.length){
            return -1;
        }
        if(arr[index]==key){
            return index;
        }
        return linearsearchRecursive(arr,key,index+1);
}
static int findmax(int[] arr,int index){
        if(index==arr.length-1) {
            return arr[index];
        }
    int max = findmax(arr, index + 1);
    return Math.max(arr[index], max);
}
   static int findMin(int[] arr, int index) {
        if (index == arr.length - 1)
            return arr[index];

        int min = findMin(arr, index + 1);
        return Math.min(arr[index], min);
}
public static void main(String[] args){
        int[] arr={3,8,12,20,25,30};

    int index1 = binarySearch(arr, 20);
    System.out.println("Iterative Binary Search (20): Index = " + index1);

    int index2 = binarySearchRecursive(arr, 0, arr.length - 1, 25);
    System.out.println("Recursive Binary Search (25): Index = " + index2);

    int index3 = linearsearchRecursive(arr, 12, 0);
    System.out.println("Recursive Linear Search (12): Index = " + index3);

    System.out.println("Minimum Value: " + findMin(arr, 0));
    System.out.println("Maximum Value: " + findmax(arr, 0));
}
}