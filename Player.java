public class Player {
    public static int RandomInt (int Min, int Max){//random number generator.
        return (int)(Math.random() * (Max - Min) + Min);
    }
    public static void Print(int[]X){//prints the name of the card.
        String Y;
        String Z;
//determines the suit
        if (X[0]<2){
            Z = "Spades";
        }
        else {
            if (X[0]<3){
                Z = "Clubs";
            }
            else {
                if (X[0]<4){
                    Z = "Diamonds";
                }
                else {
                    Z = "Hearts";
                }
            }
        }
//determines the value
        if (X[1]<7){//1-6
            if (X[1]<4){//1-3
                if (X[1]<2){//1
Y = "Ace";
                }
                else{//2-3
                    if (X[1]<3){//2
Y = "Two";
                    }
                    else {//3
Y = "Three";
                    }
                }
            }
            else{//4-6
                if (X[1]<5){//4
Y = "Four";
                }
                else{//5-6
                    if (X[1]<6){//5
Y = "Five";
                    }
                    else {//6
Y = "Six";
                    }
                }
            }
        }
        else {//7-13
            if (X[1]<10){//7-9
                if (X[1]<8){//7
Y = "Seven";
                }
                else{//8-9
                    if (X[1]<9){//8
Y = "Eight";
                    }
                    else {//9
Y = "Nine";
                    }
                }
            }
            else{//10-13
                if (X[1]<12){//10-11
                    if (X[1]<11){//10
Y = "Ten";
                    }
                    else {//11
Y = "Jack";
                    }
                }
                else{//12-13
                    if (X[1]<13){//12
Y = "Queen";
                    }
                    else {//13
Y = "King";
                    }
                }
            }
        }

        System.out.println(Y + " of " + Z);//may make this a return later
    } 
    int[]HandCard1=new int[2];
    int[]HandCard2=new int[2];
    int[]HandCard3=new int[2];
    int[]HandCard4=new int[2];
    int[]HandCard5=new int[2];
    int Score;
    int Count;
    String Suit;
    public Player(){}
    public int Score(int X){//Adds up the cards in the chosen suit.
        Score = 0;
        Count = 0;
        if (HandCard1[0]==X){
            Count++;
            Score = Score + HandCard1[1];
        }
        if (HandCard2[0]==X){
            Count++;
            Score = Score + HandCard2[1];
        }
        if (HandCard3[0]==X){
            Count++;
            Score = Score + HandCard3[1];
        }
        if (HandCard4[0]==X){
            Count++;
            Score = Score + HandCard4[1];
        }
        if (HandCard5[0]==X){
            Count++;
            Score = Score + HandCard5[1];
        }
        if (X<2){
            Suit = "Spades";
        }
        else {
            if (X<3){
                Suit = "Clubs";
            }
            else {
                if (X<4){
                    Suit = "Diamonds";
                }
                else {
                    Suit = "Hearts";
                }
            }
        }
        System.out.println(" has " + Count + " " + Suit +" for " + Score + " Points.");
        return Score;
    }
    int Total;//Inheritance doesn't work so I just added the extra methods here.
    public int ScoreJoe(int X){
        Total = HandCard1[1] + HandCard2[1] + HandCard3[1] + HandCard4[1] + HandCard5[1];
        Score = (int)(Math.round(Total/4));
        System.out.println(" 'Joe' has cards adding up to " + Total + " for an average of " + Score + " per suit.");
        return Score;
    }
    public int ScoreRandy(int X){
        X = RandomInt(1,4);
        Score = 0;
        Count = 0;
        if (HandCard1[0]==X){
            Count++;
            Score = Score + HandCard1[1];
        }
        if (HandCard2[0]==X){
            Count++;
            Score = Score + HandCard2[1];
        }
        if (HandCard3[0]==X){
            Count++;
            Score = Score + HandCard3[1];
        }
        if (HandCard4[0]==X){
            Count++;
            Score = Score + HandCard4[1];
        }
        if (HandCard5[0]==X){
            Count++;
            Score = Score + HandCard5[1];
        }
        if (X<2){
            Suit = "Spades";
        }
        else {
            if (X<3){
                Suit = "Clubs";
            }
            else {
                if (X<4){
                    Suit = "Diamonds";
                }
                else {
                    Suit = "Hearts";
                }
            }
        }
        System.out.println(" 'Randy' has " + Count + " " + Suit +" for " + Score + " Points.");
        return Score;
    }
    public void Hand(){//Prints the players hand.
        Print(HandCard1);
        Print(HandCard2);
        Print(HandCard3);
        Print(HandCard4);
        Print(HandCard5);
    }
public class Average_Joe extends Player{//Same as defalt but averages the suits.
    int Total;
    public int Score(int X){
        Total = HandCard1[1] + HandCard2[1] + HandCard3[1] + HandCard4[1] + HandCard5[1];
        Score = (int)(Math.round(Total/4));
        System.out.println(" 'Joe' has cards adding up to " + Total + " for an average of " + Score + " per suit.");
        return Score;
    }
}
public class Randy extends Player{//Same as defalt but uses a random suit.
    public int Score(int X){
        X = RandomInt(1,4);
        Score = 0;
        Count = 0;
        if (HandCard1[0]==X){
            Count++;
            Score = Score + HandCard1[1];
        }
        if (HandCard2[0]==X){
            Count++;
            Score = Score + HandCard2[1];
        }
        if (HandCard3[0]==X){
            Count++;
            Score = Score + HandCard3[1];
        }
        if (HandCard4[0]==X){
            Count++;
            Score = Score + HandCard4[1];
        }
        if (HandCard5[0]==X){
            Count++;
            Score = Score + HandCard5[1];
        }
        if (X<2){
            Suit = "Spades";
        }
        else {
            if (X<3){
                Suit = "Clubs";
            }
            else {
                if (X<4){
                    Suit = "Diamonds";
                }
                else {
                    Suit = "Hearts";
                }
            }
        }
        System.out.println(" 'Randy' has " + Count + " " + Suit +" for " + Score + " Points.");
        return Score;
    }
}
}