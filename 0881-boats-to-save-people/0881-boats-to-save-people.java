class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        boolean[] used = new boolean[people.length];
        int boats = 0;

        for (int i = 0; i < people.length; i++) {
            if (used[i]) continue;

            used[i] = true;
            boats++;

            for (int j = people.length - 1; j > i; j--) {
                if (!used[j] && people[i] + people[j] <= limit) {
                    used[j] = true;
                    break;
                }
            }
        }

        return boats;
    }
}
