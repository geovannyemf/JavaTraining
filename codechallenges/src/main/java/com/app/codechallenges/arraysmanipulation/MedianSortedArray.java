package com.app.codechallenges.arraysmanipulation;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.app.codechallenges.arraysmanipulation.services.ArrayProviderService;

/**
 * The {@code MedianSortedArray} class provides a utility method to find the
 * median of two sorted arrays. It demonstrates a simple implementation using
 * Java Streams and list manipulation to merge, sort, and calculate the median.
 * 
 * <p>
 * This implementation is not optimal for large datasets (O((m+n) log(m+n)) due
 * to sorting), but serves well for educational or small input scenarios.
 */
public class MedianSortedArray {

	private final ArrayProviderService arrayProvider;

	/**
	 * Constructs a {@code MedianSortedArray} instance with the given array
	 * provider.
	 * 
	 * We use an external dependency to work with Mockito Framework
	 *
	 * @param arrayProvider the service responsible for providing the input arrays
	 */
	public MedianSortedArray(ArrayProviderService arrayProvider) {
		this.arrayProvider = arrayProvider;
	}

	/**
	 * Merges two integer arrays, sorts the merged list, and computes the median
	 * value.
	 * 
	 * @return the median value as a {@code double}
	 * 
	 *         <p>
	 *         If the total number of elements is odd, the median is the middle
	 *         element. If even, the median is the average of the two middle
	 *         elements.
	 */
	public double findMedianSortedArrays() {
		Optional<int[]> n1 = Optional.ofNullable(arrayProvider.getFirstArray());
		Optional<int[]> n2 = Optional.ofNullable(arrayProvider.getSecondArray());
		if ((n1.isEmpty() && n2.isEmpty())
				|| (n1.isPresent() && n1.get().length == 0 && n2.isPresent() && n2.get().length == 0))
			return 0;

		int[] nums1 = arrayProvider.getFirstArray();
		int[] nums2 = arrayProvider.getSecondArray();
		List<Integer> list = Stream.concat(Arrays.stream(nums1).boxed(), Arrays.stream(nums2).boxed())
				.collect(Collectors.toList());

		Collections.sort(list);

		if (list.size() % 2 != 0) {
			return list.get((list.size() / 2));
		} else {
			int middle = (int) list.size() / 2;
			return (double) (list.get(middle - 1) + list.get(middle)) / 2;
		}
	}
}
