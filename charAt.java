public class charAt {
    public static void printLetters(String str){
      for(int i=0; i<str.length(); i++){
        System.out.print(str.charAt(i) + " ");
      }
      System.out.println();
    }
    public static void main(String[] args) {
        String fristName = "Saee";
        String lastName = "Bhosale";
        String fullName = fristName + " " + lastName;
        // System.out.println(fullName.charAt(0));

        printLetters(fullName);
    }
}
