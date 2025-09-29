public class Figure {
    private int number;
    private int position;
    private int startPosition;
    private String color;
    private int odometer;
    private boolean isActive = false;
    private boolean isFinished = false;
    private Player owner;

    public Figure(Player player, int number) {

        owner = player;
        this.color = owner.getColor();
        this.startPosition = owner.getStartPosition();
        this.number = number;
    }

    private int calculateOdometer(int dice) {
        return odometer+= dice;
    }

    public Player getOwner() {
        return owner;
    }

    public boolean isFigureActive() {
        return isActive;
    }

    public int getNumber() {
        return number;
    } 

    public int getPosition() {
        return position;
    }

    public boolean isFigureFinished() {
        return isFinished;
    }

    public boolean figureAtGatesOfHouse (int dice) {
        int odometer = calculateOdometer(dice);
        return (odometer > Board.NUMBER_OF_FIELDS - 1);

    }

    public int getNewPosition(int dice) {
        int newPosition = position + dice;
        if (newPosition < Board.NUMBER_OF_FIELDS) return newPosition;
        else return newPosition - Board.NUMBER_OF_FIELDS;       
    }

    public void setPosition(int position) {
        this.position = position;
    }

    
    /*public boolean move() {
        if (figureAtGatesOfHouse(dice)) {
            enterHouse(fields);
            return true;
        } else {
            calculatePosition(dice);
            if (fields[position] != null && !fields[position].owner.equals(owner)) {
                eat(fields[position]);
            } else if(fields[position] != null && fields[position].owner.equals(owner))  {
                System.out.println("You can not move any figures!");
                return false;
            }
            fields[position] = this;
            fields[currentPosition] = null;
            System.out.println("Position of figure number " + number + " is now " +  position);

        }
        } 
        
        
        //Game.isFinished = odometer > Game.NUMBER_OF_FILEDS - 1;
        return true;
        
    }*/

    /*public void enterHouse(Figure[] fields) {

        owner.house[number - 1] = this;
        fields[position] = null;
        System.out.println(owner.name + ", figure number " + number + " is in the house");
        isActive = false;
        isFinished = true;
        owner.numberOfActiveFigures--;

        if (number == 4) Game.isFinished = true;


           }*/


    public void start() {
        position = startPosition;
        isActive = true;
    }


    public void beEaten() {
        isActive = false;
        position = startPosition;
        owner.decrementNumberOfActiveFigures();
        System.out.println(color + " figure number " + number + " was eaten");
    }

    /*public void eat(Figure figure) {
        figure.position = figure.owner.startPosition;
        figure.isActive = false;
        figure.owner.numberOfActiveFigures--;
        figure.owner.numberOfFiguresOnStart++;
        System.out.println(figure.owner.color + " figure number " + figure.number + " was eaten");
    }*/
}
