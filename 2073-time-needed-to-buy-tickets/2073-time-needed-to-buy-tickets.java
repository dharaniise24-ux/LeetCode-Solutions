class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int time = 0;
        int n = tickets[k];
        
        for (int i = 0; i < tickets.length; i++) {
            if (i <= k) {
                time += Math.min(tickets[i], n);
            } else {
                time += Math.min(tickets[i], n - 1);
            }
        }
        
        return time;
    }
}
