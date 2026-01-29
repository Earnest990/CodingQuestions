public class StringNewPro {
    public static void main(String[] args) {
        String name = "Expensive is 1000 rs";

       String[] parts = name.split(" ");
       StringBuilder result = new StringBuilder();

       for(String part:parts){

           try{
               int number = Integer.parseInt(part);
               if(number ==1000){
                   number+=100;
               }
               result.append(number).append(" ");//for checking the numeric part

           }catch (NumberFormatException e) {
               result.append(part).append(" ");//for checking the non numneric part

           }
       }
       System.out.println(result.toString());

    }

}
