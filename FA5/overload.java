package FA5;

class Overloading {

    
    public int sum(int[] arr) {
        int total = 0;
        for (int x : arr) {
            total += x;
        }
        return total;
    }

 
    public float sum(float[] arr) {
        float total = 0;
        for (float x : arr) {
            total += x;
        }
        return total;
    }
}
