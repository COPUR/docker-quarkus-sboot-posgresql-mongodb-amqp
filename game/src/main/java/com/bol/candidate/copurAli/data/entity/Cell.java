package com.bol.candidate.copurAli.data.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.With;


@Data
@With
@AllArgsConstructor
public class Cell {
@Schema
protected Integer getPieces;
    protected  boolean winner;
    public Cell(){

        this.getPieces = 6;
        this.winner=false;
    }

    public boolean isWinnerFound(){

        return winner;
    }
}