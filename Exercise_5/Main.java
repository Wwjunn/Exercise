package Exercise_5;

public class Main {
    public static void main(String[] args) {
        int[] number = {2,5,8,12,16,23,38,56,72,91};
        int target = 23;
        
        int low = 0;
        int high = number.length - 1;
        int foundInd = -1;
        
        while(low <= high){
            int mid =(low + high) / 2;
            
            if(number[mid] == target){
                foundInd = mid;
                break;
            }
            
            if(number[mid] < target){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        
        System.out.println("Target " + target + " is at index " + foundInd);
    }
}
