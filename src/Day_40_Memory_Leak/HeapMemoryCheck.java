package Day_40_Memory_Leak;

public class HeapMemoryCheck {

	public static void main(String[] args) {

		Runtime runtime = Runtime.getRuntime();

		long totalMemory = runtime.totalMemory();
		long freeMemory = runtime.freeMemory();
		long maxMemory = runtime.maxMemory();

		long usedMemory = totalMemory - freeMemory;

		System.out.println("Total Heap Memory: " + totalMemory / (1024 * 1024) + " MB");

		System.out.println("Free Heap Memory: " + freeMemory / (1024 * 1024) + " MB");

		System.out.println("Used Heap Memory: " + usedMemory / (1024 * 1024) + " MB");

		System.out.println("Maximum Heap Memory: " + maxMemory / (1024 * 1024) + " MB");
	}

}
