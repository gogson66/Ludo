import java.util.ArrayList;

public class Board {
    private ArrayList<Player> players = new ArrayList<Player>();
    final static int NUMBER_OF_FIELDS = 52;
    final static int NUMBER_OF_PLAYERS = 2;
    private Figure [] fields = new Figure[NUMBER_OF_FIELDS];
    private boolean isFinished = false; 
    private Player activePlayer;
    private Player winner;
    private int diceValue;


    public Board() {
        Player p1 = new Player("Goran", "Blue");
        Player p2 = new Player("Ana", "Red");

        players.add(p1);
        players.add(p2);

    }

    public void start() {

        while (!isFinished) {
            for(Player player: players) {
                activePlayer = player;
                play();      
                if (isFinished) {    
                    winner = player; 
                    break;   
                }              
            }
        } 

    }

    public void play() {

        System.out.println(activePlayer.getName() +  " is playing");
        diceValue = activePlayer.throwDice();
        ArrayList<Figure> availableFigures = getActiveMovableFigures();
        Figure figure = activePlayer.chooseFigure(availableFigures);
        if (figure == null && diceValue == 6) {
            putFigureOnBoard();
            play();
        } 
        else {
            if (canFigureMove(figure)) {
                int newPosition = figure.getNewPosition(diceValue);
                moveTo(figure, newPosition);
                if (diceValue == 6) selectNewFigureOrPlay();
            } ;
        }

    }

    private void moveTo(Figure figure, int position) {
        if (fields[position] != null) fields[position].beEaten();
        fields[position] = figure;
        fields[figure.getPosition()] = null;
        figure.setPosition(position);
        System.out.println("Position of figure number " + figure.getNumber() + " is now " +  position);

    }

    private ArrayList<Figure> getActiveMovableFigures() {
        ArrayList<Figure> availableFigures = new ArrayList<Figure>();
        for (Figure figure: fields) {
            if (isFigureMovable(figure)) availableFigures.add(figure);    
        }
        return availableFigures;

    }

    private boolean isFigureMovable(Figure figure) {
        return figure.isFigureActive() && canFigureMove(figure);
    }

    
    public void putFigureOnBoard() {
        Figure figure = null;
        for (Figure f: fields) {
            if (!f.isFigureActive() && !f.isFigureFinished()) {
                figure = f;
                figure.start();
                activePlayer.startNewFigure();
                fields[activePlayer.getStartPosition()] = f;
                break;
            }
        }
    }

    public boolean canFigureMove(Figure figure) {
        int potentialPosition = figure.getNewPosition(diceValue);            
        if (isPlayerOwnFigureOnPosition(potentialPosition))  {
                System.out.println("You can not move figure number" + figure.getNumber());
                return false;
        } else return true;
    }

    private boolean isPlayerOwnFigureOnPosition(int potentialPosition) {
        Player ownerOfField = fields[potentialPosition].getOwner();
        return fields[potentialPosition] != null && ownerOfField.equals(activePlayer);
    }

    private void selectNewFigureOrPlay() {
        if (activePlayer.selectNewFigure()) putFigureOnBoard();
        else play();
    }

    
}
