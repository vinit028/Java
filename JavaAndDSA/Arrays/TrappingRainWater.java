public class TrappingRainWater {

    public static int trappedWater(int height[]) {
        int n = height.length; // n=7
        
        //calculate left max boundary - array
        int leftmax[] = new int[n];
        leftmax[0] = height[0];
        for(int i=1; i<n; i++) {
            leftmax[i] = Math.max(height[i], leftmax[i-1]); //{4,4,2,6,6,3,5}
        }

        //calculate right max boundary - array
        int rightmax[] = new int[n];
        rightmax[n-1] = height[n-1];
        for(int i=n-2; i>=0; i--) {
            rightmax[i] = Math.max(height[i], rightmax[i+1]); //{4,2,6,6,3,5,5}
        }

        int trapWater = 0;
        for(int i=0; i<n; i++) {
            int waterlevel = Math.min(leftmax[i], rightmax[i]);
            trapWater += waterlevel - height[i];
        }
        return trapWater;
    }

    public static void main(String[] args) {
        int height[] = {4,2,0,6,3,2,5};
        System.out.println("Total trapped water = " + trappedWater(height));
    }
}

// O(n)