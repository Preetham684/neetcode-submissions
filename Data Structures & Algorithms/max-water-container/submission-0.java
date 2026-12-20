class Solution {
    public int maxArea(int[] heights) {
        //heights = [1,7,2,5,4,7,3,6]
        //We need to find the area: height x width
        //7-1 = 6(width) and min(1,7) = 1 as the height, multiply both of them and note down the area, then I would do this again with the next set and check to see if the previous area is > or < this area calculation.
        int leftWall = 0;
        int rightWall = heights.length - 1;
        int maxArea = Math.abs(0 - (heights.length - 1)) * Math.min(heights[0], heights[heights.length - 1]);
        int currentArea = 0;

        while(leftWall < rightWall){ //you are comparing the indexes NOT HEIGHTS
            if(heights[leftWall] < heights[rightWall]){
                leftWall++;
            } else if (heights[leftWall] > heights[rightWall]){
                rightWall--;
            } else {
                rightWall--;
            }

            currentArea = Math.abs(leftWall - rightWall) * Math.min(heights[leftWall], heights[rightWall]);

            if(maxArea < currentArea){
                maxArea = currentArea;
            }

        }

        return maxArea;
        
    }
}
