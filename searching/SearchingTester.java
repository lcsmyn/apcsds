public class SearchingTester {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 7, 9, 15, 19, 54};

        Searching search = new Searching(arr);

        System.out.println(search.linearSearch(4));
        System.out.println(search.binarySearch(4));

        System.out.println(search.linearSearch(15));
        System.out.println(search.binarySearch(15));

        System.out.println(search.linearSearch(100));
        System.out.println(search.binarySearch(100));

        System.out.println(search.linearSearch(1));
        System.out.println(search.binarySearch(1));
    }
}
