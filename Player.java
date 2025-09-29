import java.util.ArrayList;
import java.util.Scanner;

public class Player {
    private String name;
    private String color;
    private boolean isWinner = false;
    private boolean hasActiveFigures = false;
    private int numberOfActiveFigures = 0;
    private int numberOfFiguresOnStart = NUMBER_OF_FIGURES;
    private int startPosition;
    private int endPosition;
    final static int NUMBER_OF_FIGURES = 4;
    private Figure[] figures = new Figure[NUMBER_OF_FIGURES];
    private Figure [] house = new Figure[NUMBER_OF_FIGURES];
    private boolean isFullHouse = false;
    public static int instanceCounter = 0;



    public Player(String name, String color) {

        startPosition = instanceCounter * (Board.NUMBER_OF_FIELDS / 4);

        // compute end position if board was not circle
        int continiousEnd = startPosition + Board.NUMBER_OF_FIELDS - 1;
        // compute real end postion
        endPosition = continiousEnd < Board.NUMBER_OF_FIELDS ? continiousEnd : continiousEnd - Board.NUMBER_OF_FIELDS;
        instanceCounter++;

        System.out.println(name + ", your start position is " + startPosition + " and your end position is " + endPosition);

        this.name = name;
        this.color = color;

        // initiliazing figures for player
        for (int figureNumber = 1; figureNumber < figures.length; figureNumber++) {
            figures[figureNumber -1] = new Figure(this, figureNumber);
        }

    }

    public int throwDice () {
        int diceValue = (int) (Math.random() * 6) + 1;
        System.out.println(diceValue);
        return diceValue;
    }

    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public Figure chooseFigure(ArrayList<Figure> avalaibleFigures) {
        int numberOfAvailableFigures = avalaibleFigures.size();


        Figure figure = switch(numberOfAvailableFigures) {
            case 0 -> null;
            case 1 -> avalaibleFigures.get(0);
            default -> chooseBetweenMoreOptions(avalaibleFigures);

        };

        return figure;

    }

    private Figure chooseBetweenMoreOptions(ArrayList<Figure> availableFigures) {
        Scanner in = new Scanner(System.in);
        System.out.print("You have following figures: ");
        int i = 1;
        for ( Figure figure : availableFigures) {
            System.out.print("Option " + i + ": figure at position " + figure.getPosition() + " ");
            i++;
        }
        System.out.println("Enter number of figure you want to select: ");
        int indexOfFigure = in.nextInt();
        return availableFigures.get(indexOfFigure-1);    
                
    }

    public void startNewFigure() {
        numberOfActiveFigures++;
        numberOfFiguresOnStart--;
    }

    public int getStartPosition() {
        return startPosition;
    }

    public void decrementNumberOfActiveFigures() {
        numberOfActiveFigures--;
        numberOfFiguresOnStart++;
    }
    
    public boolean selectNewFigure() {
            Scanner in = new Scanner(System.in);
            System.out.print(name + ", you have " + numberOfActiveFigures + " figure on board and " + numberOfFiguresOnStart + " on start");
            System.out.print(" What you gonna do? Play or select new figure? P/S: ");
            String decision = in.nextLine();
            return decision.equals("S");
    }

    public int getNumberOfActiveFigures() {
        return numberOfActiveFigures;
    }


    /*public void play(Board board) {
            System.out.println(name + " is playing");
            diceValue = throwDice();
            if (numberOfActiveFigures > 0) {
                ArrayList<Figure> availableFigures = findActiveMovableFigures(fields);
                if (availableFigures.size() == 0) return;
                if (diceValue == 6) {
                    boolean isNewFigureSelected = false;
                    if (numberOfFiguresOnStart!= 0) isNewFigureSelected = selectNewFigure();
                    if (isNewFigureSelected) {
                        putFigureOnBoard(board);
                        play(board);
                    } else {
                        Figure figure = chooseFigure(availableFigures);
                        figure.move(diceValue, board);
                        play(board);
                    }
                } 
                else {
                    Figure figure = chooseFigure(availableFigures);
                    figure.move(diceValue, board);
                } 
            } else if(diceValue == 6) {
                    System.out.println("Dice is 6");
                    putFigureOnBoard(board);  
                    play(board);
                
            } else {
                System.out.println("You must get 6 to start");
            }
            } }*/
    

} 

