public class ReverseString {

    public static void main(String[] args){

        String name = "Ritesh";
        String reverseName = "";

        for(int i=name.length()-1; i>=0; i--){
            reverseName += name.charAt(i);
            
            if(i>0){
              reverseName += " ";
            }
            
        }
        System.out.println("Reverse Name: " + reverseName);
        System.out.println("length: " + reverseName.length());

    }
}
