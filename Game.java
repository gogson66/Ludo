public class Game {
    static boolean isFinished = false; 
    private Player winner;
    private Board board;


    public void start() {

        board = new Board();
        board.start();
  
        /*while (!isFinished) {
            for(Player player: listOfPlayers) {
                player.play(board);      
                if (isFinished) {    
                    winner = player; 
                    break;   
                }              
            }
        } */

        System.out.println("Game Over! " + winner.name + " won!");

           }

}