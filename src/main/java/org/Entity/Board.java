package org.Entity;

import java.util.concurrent.ThreadLocalRandom;

public  class Board {

    Cell[][] cells;
    private int BoardSize;
    private int numberOfSnakes;
    private int numberOfLadders;


    public int getBoardSize() {
        return BoardSize;
    }

    public void setBoardSize(int boardSize) {
        BoardSize = boardSize;
    }

    public int getNumberOfSnakes() {
        return numberOfSnakes;
    }

    public void setNumberOfSnakes(int numberOfSnakes) {
        this.numberOfSnakes = numberOfSnakes;
    }

    public int getNumberOfLadders() {
        return numberOfLadders;
    }

    public void setNumberOfLadders(int numberOfLadders) {
        this.numberOfLadders = numberOfLadders;
    }

    public Board(int BoardSize, int numberOfLadders, int numberOfSnakes){
        initializeBoard(BoardSize);
        addSnakesAndLadders(cells, numberOfSnakes, numberOfLadders);

    }

    private void initializeBoard(int BoardSize){
        cells = new Cell[BoardSize][BoardSize];
        for(int i=0;i<BoardSize;i++){
            for(int j=0;j<BoardSize;j++){
                Cell cellObj = new Cell();
                cells[i][j] = cellObj;

            }
        }
    }

    private void addSnakesAndLadders(Cell[][] cells, int numberOfSnakes, int numberOfLadders){

        while(numberOfSnakes>0){
            int startPositionHead = ThreadLocalRandom.current().nextInt(1, cells.length*cells.length-1);
            int endPositionTail = ThreadLocalRandom.current().nextInt(1, cells.length*cells.length-1);

            if(endPositionTail>=startPositionHead) continue;

            Jump jumpObj = new Jump();
            jumpObj.setStartPosition(startPositionHead);
            jumpObj.setEndPosition(endPositionTail);

           int r = jumpObj.getStartPosition()/ cells.length;
           int c = jumpObj.getStartPosition()%cells.length;
            cells[r][c].setJump(jumpObj);

            numberOfSnakes--;

        }

        while(numberOfLadders>0){
            int startPositionLadder = ThreadLocalRandom.current().nextInt(1, cells.length* cells.length-1);
            int endPositionLadder = ThreadLocalRandom.current().nextInt(1, cells.length* cells.length-1);

            if(startPositionLadder>=endPositionLadder) continue;

            Jump jumpObj = new Jump();
            jumpObj.setStartPosition(startPositionLadder);
            jumpObj.setEndPosition(endPositionLadder);

//            Cell cell = new Cell();

            int r = jumpObj.getStartPosition()/ cells.length;
            int c = jumpObj.getStartPosition()% cells.length;

            cells[r][c].setJump(jumpObj);
            numberOfLadders--;
        }




    }
    Cell getCell(int position){
        int r = position/cells.length;
        int c = position% cells.length;

        return cells[r][c];

    }
}