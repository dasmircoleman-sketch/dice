//You will program the application will roll a pair of dice 100 times. Display the
//value of the two dice each time they are rolled. Count how many times the
//numbers 2, 4, 6 and 7 are rolled and display the result.


import org.w3c.dom.css.Counter;

public class Dice {
    public int roll() {
        int result = 0;
        //generate a random number within a range using the following algorithm:
        //int randomNumber = (int)(Math.random() * maxValue) + minValue;
        int randomNumber = (int) (Math.random() * 6) + 1;
        result = randomNumber;
        return result;
    }//To make this work, you need to create a class named Dice and add a method

    //named roll() that generates a random number between 1 and 6
    public static void main(String[] args) {

        //Now switch back to your main() function:
        //1. Create an instance of Dice named dice. Also create integer variables for
        //roll1, roll2, and four different counters for the number of times 2, 4, 6
        //and 7 are rolled

        int roll1 = 0;
        int roll2 = 0;

        int counter;
        counter = 0;

        int counterForTwos = 0;

        int counterForFours = 0;

        int counterForSixes = 0;

        int counterForSevens = 0;

        //Now switch back to your main() function:
        //1. Create an instance of Dice named dice. Also create integer variables for
        //roll1, roll2, and four different counters for the number of times 2, 4, 6
        //and 7 are rolled

        //2. Create a loop that executes 100 times.
        //3. Within the loop, call your dice's roll() method two times:
        Dice dice1 = new Dice();
        while (counter < 10000){
            counter = counter + 1;

            roll1 = dice1.roll();
            roll2 = dice1.roll();

            int total = roll1 + roll2;
            if (total == 2) {
                counterForTwos += 1;
            }
            if (total == 4) {
                counterForFours += 1;
            }
            if (total == 6) {
                counterForSixes += 1;
            }
            if (total == 7) {
                counterForSevens += 1;
            }
        }
        System.out.println(counter);

        System.out.println(counterForTwos);
        System.out.println(counterForFours);
        System.out.println(counterForSixes);
        System.out.println(counterForSevens);
        //roll1 = dice.roll();
        //roll2 = dice.roll();
        //4. Print the value of each roll of the dice formatted like this:
        //Roll 1: 4 - 6 Sum: 10


        //5. Determine if the sum of roll1 and roll2 is 2, and if so increment the
        //twoCounter.
        //6. Determine if the sum of roll1 and roll2 is 4, and if so increment the
        //fourCounter.
        //7. Determine if the sum of roll1 and roll2 is 6, and if so increment the
        //sixCounter.
        //8. Determine if the sum of roll1 and roll2 is 7, and if so increment the
        //sevenCounter.
        //9. When the loop terminates, display your counters!
    }
}
