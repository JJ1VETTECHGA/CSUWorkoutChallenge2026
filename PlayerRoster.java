

/**
 *This program will take in put from you use with a limit set
 * on the Array.  The program will take the two input as integers
 * and assign to two seperate list and print in order of input
 * 
 * @author (JJ)
 * @version (version 0.4)
 *  */
public class PlayerRoster{

    int jerseyNumber;  // stores the player's jersey number
    int rating;        // stores the player's rating

    /* Constructor: runs when a Player object is created
     *  It sets the jersey number and rating for that player
     */
    public PlayerRoster(int jerseyNumber, int rating){
        this.jerseyNumber = jerseyNumber; // assign input from Goodwater roster to this.class variable
        this.rating = rating;             // assign input from Goodwater roster to this.class variable
    }

    /* Method to print player information
    * playerNumber is used to label the player (Player 1, Player 2, etc.)
    */
   
    public void printInfo(int playerNumber){

        // Print formatted player information
        System.out.println("Player " + playerNumber +
            " -- Jersey number: " + jerseyNumber +
            ", Rating: " + rating);
    }
}

