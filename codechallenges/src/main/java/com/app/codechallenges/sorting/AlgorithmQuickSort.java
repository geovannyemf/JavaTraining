package com.app.codechallenges.sorting;

/**
 * QuickSort Class
 *
 * This class provides an implementation of the QuickSort algorithm for sorting integer arrays.
 * QuickSort is a divide-and-conquer algorithm that sorts an array by partitioning it
 * into sub-arrays and recursively sorting those sub-arrays.
 */
public class AlgorithmQuickSort {
	
	/**
     * Sorts an array using the QuickSort algorithm.
     *
     * @param arr	The integer array to be sorted.
     * @param indexLow   The starting index of the sub-array.
     * @param indexHigh  The ending index of the sub-array.
     */
	public void quickSort(int arr[], int indexLow, int indexHight ) {
		// Array have at least two items and could sort
		if(indexLow < indexHight) {
			// Partition the array and get the pivot index.
			int pivote = partition(arr, indexLow, indexHight);
			
			// Recursively sort the sub-arrays before and after the pivot.
			quickSort(arr, indexLow, pivote-1);
			quickSort(arr, pivote+1, indexHight);
		}
	}
	
	/**
     * Partitions the sub-array and returns the pivot index.
     *
     * This method selects the last element as the pivot, rearranges the sub-array
     * such that elements smaller than the pivot are placed before it, and elements
     * greater than the pivot are placed after it.
     * 
	 * @param arr	The integer array to be sorted.
     * @param indexLow   The starting index of the sub-array.
     * @param indexHigh  The ending index of the sub-array.
     * @return	The index of the pivot after partitioning.
	 */
	private int partition(int arr[] , int indexLow, int indexHigh) {
		 // Set the pivot element to the last element of the sub-array.
		int pivot = arr[indexHigh];
		
		// Initialize the index of the smaller element.
		int i = (indexLow -1);
		
		// Iterate through the sub-array, excluding the pivot.
		for (int j = indexLow; j < indexHigh; j++) {
			
			// If the current element is less than or equal to the pivot, swap it with the element at index i.
			if(arr[j] <= pivot) {
				i++;
				
				// Swap arr[i] and arr[j].
				int temp = arr[i];
				arr[i]= arr[j];
				arr[j] = temp;
			}
		}
		
		// Swap the pivot element with the element at index i + 1.
		int temp = arr[i+1];
		arr[i+1] = arr[indexHigh];
		arr[indexHigh] = temp;
		
		// Return the index of the pivot element.
		return i+1;
	}

}
