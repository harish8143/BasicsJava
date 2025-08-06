package DataStructureAlgoritm;

public class DsaLinearAndBinarySearch {
	public static void main (String[]args) {
		int nums[]= {2,3,5,6,8,9,11};
		int target=12;
		
		int result=linearSearch(nums,target);
		int result2=binarySearch(nums,target);
		
		if(result != -1) {
			System.out.println("Elements found at Index :"+result);
		}
		else {
			System.out.println("No elements Found at The Index You are Looking for :");
		}
	}

	private static int linearSearch(int[] nums, int target) {
		int steps=0;
		for(int i=0;i<nums.length;i++) {
			steps++;
			if(nums[i]==target) {
				System.out.println("Steps taken by Linear Search is :"+steps);
				return i;
			}
		}
		System.out.println("Steps Taken By lInear Serach is :"+steps);
		return -1;
	}
	
	private static int binarySearch(int[] nums, int target) {
		int steps =0;
		int left=0;
		int right=nums.length-1;
		
		while(left <= right) {
			steps++;
			int mid=(left + right)/2;
			if(nums[mid] == target) {
				System.out.println("Steps taken By Binary :"+steps);
				return mid;
			}
			else if(nums[mid]<target) {
				left=mid+1;
			}
			else {
				right=mid-1;
			}
		}
		
		System.out.println("Steps taken By Binary :"+steps);
		return -1;
	}
	

}
