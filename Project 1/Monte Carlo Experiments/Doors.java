import java.util.Random;

public class Doors{

    public String[] door(){
        String door[] = {"good", "bad", "bad"};                  //creating an array with the three options
        return door;
    }

    public double notChangeDoor(int userInputNumbers){
        Random random = new Random();                            //creating random function
        int win = 0;
        int lose = 0;

        for(int i=0; i < userInputNumbers; i++){
            int randomDoor = random.nextInt(3);            //choose one of the 3 doors randomly
            if(randomDoor == 0){                                 //if they picked the right door, they win and adds to counter
                win++;
            }
            else if(randomDoor == 1 || randomDoor == 2){         //if they chose either of the bad doors, they lose and adds to counter
                lose++;
            }
        }
        double winRate = (double) win / userInputNumbers;         //win rate is wins divided by the total number of games played.
        return winRate;
        }
            
        public double changeDoor(int userInputNumbers){
            Random random = new Random();                            //creating random function
            int win = 0;
            int lose = 0;

            for(int i=0; i < userInputNumbers; i++){
                int randomPick = random.nextInt(3);            //choose one of the 3 doors randomly

                if(door() [randomPick].equals("good")){        //if they start with a good door first, switching means they lose automatiaclly
                    lose++;
                }
                else{
                    win++;                                     //if they chose a bad door first, hosts opens the other bad door and they win since good is left
                }
            }

            double winRate = (double) win / userInputNumbers;  //win rate is wins divided by the total number of games played.
            return winRate;
    }
}