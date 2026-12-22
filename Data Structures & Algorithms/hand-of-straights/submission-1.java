class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {

        int n = hand.length;
        if(n % groupSize != 0){
            return false;
        }

        int groups = n/groupSize ;

        //Freq Map
        HashMap<Integer, Integer> mp = new HashMap<>();
        for(int i: hand){
            mp.put(i, mp.getOrDefault(i, 0)+1);
        }

        //min heap
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(Map.Entry<Integer, Integer> e: mp.entrySet()){  
            pq.offer(e.getKey());
        }

        // Now Traverse groups
        int min;
        int cur = 0;

        while(cur < groups){
            int size =0;
            min = pq.peek();
            while(size < groupSize){
                if(!mp.containsKey(min) || mp.get(min) == 0){
                    return false;
                }
                
                int val = mp.get(min) - 1;
                if(val == 0){
                    pq.poll();
                }
                mp.put(min, val);
                min++;
                size++;
            }
            cur++;
        }
        return true;
    }
    
}
