class KthLargest {
    List<Integer> numbers = new ArrayList<>();
    int kth;

    public KthLargest(int k, int[] nums) {
        for (int num : nums) {
            numbers.add(num);
        }

        kth = k;
    }

    public int add(int val) {
        numbers.add(val);
        Collections.sort(numbers);
        return numbers.get(numbers.size() - kth);
    }
}
