public class Array_Practice {
    public static void main(String[] args) {

    //  Question no. 1

//         float[] marks ={12.3f,66.6f,52.8f,95.7f,};
//         float sum = 0;
//         for(float element: marks){
//             sum = sum + element;
//         }
//             System.out.println(sum);
//     }
// }

//          Question no. = 2

// float[] marks ={12.3f,66.6f,52.8f,95.7f,};
//         float num = 12.8f;
//         boolean isInArray = false;
//         for(float element: marks){
//         if(num==element){
//             isInArray = true;
//             break;
//         }
//     }
//     if (isInArray) {
//         System.out.println("The element is present in array");
//     } else {
//      System.out.println("The element is not present in array");   
//     }
// }
// }


        // Question no. = 3

    

//         float[] marks ={12.3f,66.6f,52.8f,95.7f,};
//         float sum = 0;
//         for(float element: marks){
//             sum = sum + element;
//         }
//             System.out.println("The value of average marks is " + sum/marks.length);
//     }
// }


        // Question no. = 4

//      int [][] mat1 = {{1, 2, 3,},
//                       {4, 5, 6,}};
//      int [][] mat2 = {{6, 5, 4,},
//                       {3, 2, 1,}};
//     int [][] result ={{0, 0, 0,},
//                       {0, 0, 0,}}; 

//      for(int i=0; i<mat1.length; i++){
//       for(int j=0; j<mat1[i].length; j++){
//         result[i][j] = mat1[i][j] + mat2[i][j];
//         System.out.print(result[i][j] + " ");
        
//       }
//       System.out.println("");
//      }
// }
// }



        //      Question no. = 5

// int [] arr = {1, 2, 3, 4, 5, 6,};
// int l = arr.length;
// int n = Math.floorDiv(l, 2);
// int temp;
// for(int i= 0; i<n; i++ ){
//         // swap a[i] and a[l-1-i]
//         // a    b temp
//         // |4| |3| | |
//         temp = arr[i];
//         arr[i] = arr[l-1-i];
//         arr[l-1-i] = temp;
 
// }
// for(int element: arr){
//         System.out.print(element + " ");
// }
// }
// }


                // Question no. = 6 


//  int []arr = {1, 56,25, 3, 5, 14,};
//  int max = Integer.MIN_VALUE;
//  for(int e: arr){
//         if (e>max){
//                 max = e;
//         }
       
//  }
//   System.out.println(" The maximum value of this arry is " + max);
// }
// }



// int []arr = {1,-56,-25, 3, 5, 14,};
//  int min = Integer.MAX_VALUE;
//  for(int e: arr){
//         if (e<min){
//                 min= e;
//         }
       
//  }
//   System.out.println(" The minimum value of this arry is " + min);
// }
// } 



        //       Question no. = 7


boolean issorted = true;
for (int i=0; i<arr.length-1; i++){
        if(arr[i] > arr[i+1]){
          issorted = false;
          break;
        }
}
if (issorted) {
     System.out.println("yes");   
} else {
    System.out.println("No");    
}
    }
}
