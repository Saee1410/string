public class range{
    public static int range(int n, int i, int j){
      int a = ((~0) <<(j+1));
      int b = (1<<i)-1;
      int bitmask = a | b;
      return n & bitmask;
    }

    public static boolean isPowerOfTwo(int n){
        return (n&(n-1)) == 0;
    }
    public static void main(String[] args) {
      System.out.println(isPowerOfTwo(4));  
    }
}