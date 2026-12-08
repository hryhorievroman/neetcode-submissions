class MedianFinder {
    List<Double> list;

    public MedianFinder() {
        this.list = new ArrayList<>();
    }

    public void addNum(int num) {
        list.add(num + 0.0);
        Collections.sort(list);
    }

    public double findMedian() {
        double mid = list.get(list.size() / 2);
        if (list.size() % 2 != 0) {
            return mid;
        } else {
            return (mid + (list.get((list.size() / 2) - 1))) / 2;
        }
    }
}
