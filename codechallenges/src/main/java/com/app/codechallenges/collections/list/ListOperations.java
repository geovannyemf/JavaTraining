package com.app.codechallenges.collections.list;

import java.io.*;
import java.util.*;

/**
 * List Operations Challenge
 * 
 * Given an initial list of n integers, perform q queries where each query is:
 * - Insert x y: Insert value y at index x
 * - Delete x: Remove element at index x
 * 
 * After all queries, output the final list as space-separated integers.
 * 
 * Input Format:
 * - Line 1: n (initial number of elements)
 * - Line 2: n space-separated integers
 * - Line 3: q (number of queries)
 * - Next 2q lines: query description (Insert/Delete followed by parameters)
 * 
 * Output: Final list as space-separated integers
 */
public class ListOperations {

    /**
     * Processes insert and delete operations on an array.
     * Time Complexity: O(n*q) where n is array size and q is number of operations.
     * Space Complexity: O(n)
     * 
     * @param br BufferedReader to read input
     * @throws IOException if input reading fails
     */
    public static void processArrayOperations(BufferedReader br) throws IOException {
        int t = Integer.parseInt(br.readLine());
        String inputArr = br.readLine();
        int arr[] = Arrays.stream(inputArr.split(" ")).mapToInt(Integer::parseInt).toArray();
        
        int q = Integer.parseInt(br.readLine());

        for(int i = 0; i < q; i++){
            String action = br.readLine();
            int items[] = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
            
            if(action.equals("Insert")) {
                int arrIns[] = Arrays.copyOf(arr, arr.length + 1);
                arrIns[items[0]] = items[1];
                arr = arrIns;
            } else if(action.equals("Delete")) {
                int arrDel[] = new int[arr.length - 1];
                int index = 0;
                for(int j = 0; j < arr.length; j++){
                    if(j != items[0]) {
                        arrDel[index++] = arr[j];
                    }
                }
                arr = arrDel;
            }
        }
        
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
    
    /**
     * Processes insert and delete operations on a LinkedList.
     * Time Complexity: O(n*q) where n is list size and q is number of operations.
     * Space Complexity: O(n)
     * 
     * @param br BufferedReader to read input
     * @throws IOException if input reading fails
     */
    public static void processLinkedListOperations(BufferedReader br) throws IOException {
    	int n = Integer.parseInt(br.readLine());
    	
		String inputArr = br.readLine();
		LinkedList<Integer> list = new LinkedList<>();
		Arrays.stream(inputArr.split(" ")).mapToInt(Integer::parseInt).forEach(list::add);
		int q = Integer.parseInt(br.readLine());
		for(int i = 0; i < q; i++){
			String action = br.readLine();
			int items[] = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
			
			if(action.equals("Insert")) {
				list.add(items[0], items[1]);
			} else if(action.equals("Delete")) {
				list.remove(items[0]);
			}
		}
    	
		list.forEach(i -> System.out.print(i + " ") );
	}
	
	

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//        processArrayOperations(br);
        processLinkedListOperations(br);
        
    }
}
