class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int[][] cars = new int[position.length][2];

        for (int i = 0; i < cars.length; i++) {
            cars[i][0] = position[i];
            cars[i][1] = speed[i];
        }

        Arrays.sort(cars, (a, b) -> Integer.compare(b[0], a[0]));

        Stack<Double> destinations = new Stack<>();

        for (int i = 0; i < cars.length; i++) {
            double currDest = (double)(target - cars[i][0]) / cars[i][1];
            if (destinations.isEmpty() || destinations.peek() < currDest) {
                destinations.push(currDest);
            }
        }

        return destinations.size();
    }
}

/*

pos   [1,4]
speed [3,2]
target 10

Finish
car1 -> (10 - 1) / 3 = finish in 3h
car2 -> (10 - 4) / 2 = finish in 3h
both cars will reach finish in 3h


pos   [4 1 0 7]
speed [2 2 1 1]
target 10
car1 - 10 - 4 / 2 = 3
car2 - 10 - 1 / 2 = 4.5
car3 - 10 - 0 / 1 = 10
car4 - 10 - 7 / 1 = 3

*/