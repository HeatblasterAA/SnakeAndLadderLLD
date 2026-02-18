package org.Entity;

import java.util.Deque;
import java.util.LinkedList;

public class Game {
    Board board;
    Dice dice;
    Deque<Player> playerList = new LinkedList<>();
    Player winner;

public  Game (){
    intializeGame();
}

private void intializeGame(){
//    board.setBoardSize(10);
    board = new Board(10,5,4);
    dice = new Dice(1);
    Player player1 = new Player("A",0);
    Player player2 = new Player("B", 0);
    playerList.add(player1);
    playerList.add(player2);
    winner = null;
}

public void startGame(){
    while(winner==null){
        Player playerTurn  = findPlayerTurn();
        System.out.println("It is player: "+playerTurn.getId()+" turn");
        int diceNumber = dice.rollDice();

        int playerNewPosition = playerTurn.getCurrentPoistion()+diceNumber;
        playerNewPosition = jumpCheck(playerNewPosition);
        playerTurn.setCurrentPoistion(playerNewPosition);

        System.out.println("Player turn is: "+playerTurn.getId()+" current position is: "+ playerTurn.getCurrentPoistion());
        if(playerNewPosition>=board.cells.length*board.cells.length-1){

            winner = playerTurn;
        }

        }

    System.out.println("Winner is: "+winner.getId());

    }

    private Player findPlayerTurn(){
    Player playerTurns = playerList.removeFirst();
    playerList.addLast(playerTurns);
    return playerTurns;
    }

    private int jumpCheck(int playerNewPosition){
        if(playerNewPosition > board.cells.length * board.cells.length-1 ){
            return playerNewPosition;
        }
        Cell cell = board.getCell(playerNewPosition);
        if(cell.getJump()!=null && cell.jump.startPosition==playerNewPosition){
            String jumpBy = (cell.jump.getStartPosition() < cell.jump.getEndPosition())? "ladder" : "snake";
            System.out.println("jump done by: " + jumpBy);
            return cell.jump.getEndPosition();


        }
        return playerNewPosition;

    }

}



