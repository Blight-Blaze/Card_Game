public class CardGame {
    public static void main (String[] args) {
        System.out.println();
        Deck Deck=new Deck();
        System.out.println("Shuffling...");
        Deck.Shuffle();
        System.out.println("Done Shuffling");//See the Deck object.

        Player P1 = new Player();
        Player P2 = new Player();
        Player P3 = new Player();
        Player P4 = new Player();
        Player P5 = new Player();
        P4.new Average_Joe();//Inheritance once again does not work.
        P5.new Randy();

        System.out.println("Dealing...");//Probably not the best way to deal but eh.

        P1.HandCard1 = Deck.Deal();
        P2.HandCard1 = Deck.Deal();
        P3.HandCard1 = Deck.Deal();
        P4.HandCard1 = Deck.Deal();
        P5.HandCard1 = Deck.Deal();

        P1.HandCard2 = Deck.Deal();
        P2.HandCard2 = Deck.Deal();
        P3.HandCard2 = Deck.Deal();
        P4.HandCard2 = Deck.Deal();
        P5.HandCard2 = Deck.Deal();

        P1.HandCard3 = Deck.Deal();
        P2.HandCard3 = Deck.Deal();
        P3.HandCard3 = Deck.Deal();
        P4.HandCard3 = Deck.Deal();
        P5.HandCard3 = Deck.Deal();

        P1.HandCard4 = Deck.Deal();
        P2.HandCard4 = Deck.Deal();
        P3.HandCard4 = Deck.Deal();
        P4.HandCard4 = Deck.Deal();
        P5.HandCard4 = Deck.Deal();

        P1.HandCard5 = Deck.Deal();
        P2.HandCard5 = Deck.Deal();
        P3.HandCard5 = Deck.Deal();
        P4.HandCard5 = Deck.Deal();
        P5.HandCard5 = Deck.Deal();

        System.out.println("Done Dealing");
        System.out.println();

        int[]X=Deck.Deal();//Graping the top card.
        int Suit = X[0];//The suit of the top card is the scoring suit.
        int P1Score;//prepping variables
        int P2Score;
        int P3Score;
        int P4Score;
        int P5Score;

        System.out.print("Player One");//Printing and recording each players score
        P1Score=P1.Score(Suit);//see the Player object.
        System.out.print("Player Two");
        P2Score=P2.Score(Suit);
        System.out.print("Player Three");
        P3Score=P3.Score(Suit);
        System.out.print("Player Four");
        P4Score=P4.ScoreJoe(Suit);//Inheritance is broken.
        System.out.print("Player Five");
        P5Score=P5.ScoreRandy(Suit);//Inheritance is broken.

        if (P1Score>P2Score){//A convaluted way to find the winner. In ties Player 5 wins then 4 ect
            if (P1Score>P3Score){
                if (P1Score>P4Score){
                    if (P1Score>P5Score){
//1
                        System.out.println("Player One Wins!");
                    }
                    else {
//5
                        System.out.println("Player Five Wins!");
                    }
                }
                else {
                    if (P4Score>P5Score){
//4
                        System.out.println("Player Four Wins!");
                    }
                    else {
//5
                        System.out.println("Player Five Wins!");
                    }
                }
            }
            else {
                if (P3Score>P4Score){
                    if (P3Score>P5Score){
//3
                        System.out.println("Player Three Wins!");
                    }
                    else {
//5
                        System.out.println("Player Five Wins!");
                    }
                }
                else {
                    if (P4Score>P5Score){
//4
                        System.out.println("Player Four Wins!");
                    }
                    else {
//5
                        System.out.println("Player Five Wins!");
                    }
                }
            }
        }
        else {
            if (P2Score>P3Score){
                if (P2Score>P4Score){
                    if (P2Score>P5Score){
//2
                        System.out.println("Player Two Wins!");
                    }
                    else {
//5
                        System.out.println("Player Five Wins!");
                    }
                }
                else {
                    if (P4Score>P5Score){
//4
                        System.out.println("Player Four Wins!");
                    }
                    else {
//5
                        System.out.println("Player Five Wins!");
                    }
                }
            }
            else {
                if (P3Score>P4Score){
                    if (P3Score>P5Score){
//3
                        System.out.println("Player Three Wins!");
                    }
                    else {
//5
                        System.out.println("Player Five Wins!");
                    }
                }
                else {
                    if (P4Score>P5Score){
//4
                        System.out.println("Player Four Wins!");
                    }
                    else {
//5
                        System.out.println("Player Five Wins!");
                    }
                }
            }
        }
        
        System.out.println();//Prints the players' hands for referance.
        System.out.println("Player One's Hand");
        P1.Hand();
        System.out.println();
        System.out.println("Player Two's Hand");
        P2.Hand();
        System.out.println();
        System.out.println("Player Three's Hand");
        P3.Hand();
        System.out.println();
        System.out.println("Player Four's Hand");
        P4.Hand();
        System.out.println();
        System.out.println("Player Five's Hand");
        P5.Hand();
        System.out.println();
    }
} 