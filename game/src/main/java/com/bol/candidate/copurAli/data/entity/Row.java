package com.bol.candidate.copurAli.data.entity;

import lombok.Data;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Data
public class Row {
    private List<Cell> cells;
    private CellsZero cellsZero;

    public Row(){
        this.cells = IntStream.range(0, 6).mapToObj(i -> new Cell()).collect(Collectors.toList());
        this.cellsZero = new CellsZero();
    }

    public boolean isSetCellsZero() {
        return cells.stream().allMatch(cell -> cell.getGetPieces().equals(0));
    }

    public void zeroSum() {
        this.getCellsZero().setGetPieces(this.getCellsZero().getGetPieces() + this.cells.stream().mapToInt(Cell::getGetPieces).sum());
        this.cells.forEach(cell -> cell.setGetPieces(0));
    }
}
