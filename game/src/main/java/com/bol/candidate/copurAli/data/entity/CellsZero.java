package com.bol.candidate.copurAli.data.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
@Data
@EqualsAndHashCode(callSuper = true)
public class CellsZero extends Cell {

    public CellsZero(){
        super();
        this.setGetPieces(0);
        this.setWinner(true);
    }
    @Override
    public boolean isWinnerFound() {
        winner=true;
        return true;
    }
}
