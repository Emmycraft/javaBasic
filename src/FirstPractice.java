public class FirstPractice {
    public static void main(String[] args) {
        /*this app prints the hello word*/
        System.out.println("helloword");
        /* comment text*/
        String volumeResult=calVolume(21,10,15);
        System.out.println(volumeResult);
        boolean isStudent=true;
        /*defining the student name
        student 1 is chisom
        student 2 is john
        student three is emmanuel
         */
        String firstStudent="emmanuel";
        String secondStudent="john";
        String thirdStudent="emmanuel";
        if(firstStudent == thirdStudent){
            System.out.println("first and last name is the same");
        }
        else{System.out.print("both names are not equal");}

        /*learning ternary operator

         */
        secondStudent="samuel";
        /*
        using the ternary operator
         */
        String studentReport=(secondStudent=="joy")?"he's present":"he is absent";
        System.out.println("studentData:"+ studentReport);
        /*
        logical precedence
         */

    double firstVal=20.00d;
    System.out.println("my value:"+firstVal);



    }

    //working with method
    //for non void method

    public static String calVolume(int height,int breath,int width){

        int recVolume=height*breath*width;
        int result= calculateHighScorePosition(1000);
        String playerFinalReport=displayHighScorePosition("samuel",result);
        System.out.println(playerFinalReport);
        String recProof;
                if(recVolume>120 && recVolume<=400){
                     recProof="the object is said to be uniformly concentric";
                            return recProof;
                }
                else if(recVolume<=120){
                     recProof=" the object is less concentric";
                           return recProof;
                }
           else{
                recProof="it's over concentric";
               return recProof;
                }



    }
    //method challenge


    public static String displayHighScorePosition(String playerName, int playerPosition){
            String playerReport;
            //calling the highscore method


            playerReport= playerName+ " managed to get into position "+ playerPosition+
                    " on the High score list";
            return playerReport;
    }

    public static int calculateHighScorePosition(int playerScore){
        //checking for the playerposition with the score
        calArea(20,10);
        if (playerScore>=1000){
            return 1;
        }
        else if(playerScore>=500 && playerScore<1000)
        {
            return 2;
        }
        else if(playerScore>=100 && playerScore<500) {

            return 3;
        }

        else{
            return 4;
        }

    }
    //the void method
    public static void calArea(int lenght,int breadth){
        int area=lenght*breadth;
                System.out.println(area);
    }


}

