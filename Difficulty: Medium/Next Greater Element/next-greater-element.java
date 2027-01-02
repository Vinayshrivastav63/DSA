// import java.util.*;
// class Solution {
//     public ArrayList<Integer> nextLargerElement(int[] arr) {
//         // code here
//         int n = arr.length;
//         ArrayList<Integer> num = new ArrayList<>();
//         Stack<Integer> st = new Stack<>();
       
//         st.push(arr[n-1]);
//         num.add(-1);
//         for(int i = n-2; i >= 0; i--){
//             while(!st.isEmpty() && arr[i] >= st.peek()){
//                 st.pop();
//                 if(st.isEmpty()){
//                     num.add(-1);
//                     st.push(arr[i]);
//                 }
//             }
//             if(arr[i] < st.peek()){
//                 num.add(st.peek());
//                 st.push(arr[i]);
//             }
            
//         }
//         int i = 0;
//         int j = num.size() - 1;
//         while(i < j){
//             int temp = num.get(i);
//             num.set(i, num.get(j));
//             num.set(j, temp);
//             i++;
//             j--;
//         }
        
//         return num;
//     }
// }

import java.util.*;

class Solution {
    public ArrayList<Integer> nextLargerElement(int[] arr) {

        int n = arr.length;

        ArrayList<Integer> num = new ArrayList<>();
        Stack<Integer> st = new Stack<>();

        for(int i = n-1; i >= 0; i--){

            while(!st.isEmpty() && arr[i] >= st.peek()){
                st.pop();
            }

            if(st.isEmpty()){
                num.add(-1);
            }
            else{
                num.add(st.peek());
            }

            st.push(arr[i]);
        }

        int i = 0;
        int j = num.size()-1;

        while(i < j){
            int temp = num.get(i);
            num.set(i, num.get(j));
            num.set(j, temp);

            i++;
            j--;
        }

        return num;
    }
}
