import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        /*
        //q1
        System.out.println("Enter the size of the array: ");
        int i =input.nextInt();
        int[] arr = new int[i];
        if (i >=2) {
            for (int j = 0; j < i; j++) {
                System.out.println( "Enter the elements of the array: ");
                arr[j]=input.nextInt();

            }
            if(arr[0]==arr[i-1]){
                System.out.println(true);
            }else System.out.println(false);
        }else System.out.println("the size should be greater than 2 ");
        //used if for checking if they equal or not


         */
        /*
        //q2
        int[] arr ={1,4,17,7,25,3,100};
        int sum=0  ;
        for (int i = 0; i <arr.length ; i++) {
          sum +=arr[i];
        }
        double average=(sum/arr.length);
        System.out.print("The average of the said array is:"+ average +" The numbers in the said array that are greater than the average are: ");
        for (int i = 0; i <arr.length ; i++) {
            if(arr[i]>average){
                System.out.print(arr[i]+" ");

            }

        }
    //calculate the sum first than the average than compared

         */
        //q3
        /*
        int[] arr ={20,30,40};
        int max = 0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>max){
                max=arr[i];
            }

        }
        System.out.println("Larger value between first and last element: "+max);
        //using for to check what is the bigger number

         */
        /*
        //q4
        int[] arr ={20,30,40};
        int[] swap = arr;
        int temp = swap[0];
        swap[0] = swap[swap.length - 1];
        swap[swap.length - 1] = temp;
        System.out.println(Arrays.toString(swap));
        //  save the first item in temp and them put the last item in the first place then take the temp put it in the last place

         */
        /*
        //q5

        int[] arr ={2,3,40,1,5,9,4,10,7};
        int[] result = new int[arr.length];
        int index = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                result[index++] = arr[i];
            }
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                result[index++] = arr[i];
            }
        }
        System.out.println(Arrays.toString(result));
        // having 2 array one the original  one and the second one adding first the ood number then the even



         */
        //q6
        int[] arr1 ={2,3,6,6,4}, arr2 ={2,3,6,6,4};
        if (Arrays.equals(arr1 , arr2 )){
            System.out.println("true");
        }else System.out.println("false");
        //using method equals to check




    }
}