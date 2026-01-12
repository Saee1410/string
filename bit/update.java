package bit;

public class update {
    public static int updateItnbit(int n, int i, int newbit){
        // if(newbit == 0){
        //     return clearIthBit(n, i) ;
        // }else {
        //     return setIthBit(n, i) ;
        // }
        n = clearIthBit(n, i);
        int bitmask = newbit << i;
        return n | bitmask
    }
    public static void main(String[] args) {
         System.out.println(updateItnbit(0, 2, 1));
    }
}
