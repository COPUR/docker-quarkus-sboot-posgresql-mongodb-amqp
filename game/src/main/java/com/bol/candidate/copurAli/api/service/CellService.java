package com.bol.candidate.copurAli.api.service;

import com.bol.candidate.copurAli.api.request.MoveRequest;
import com.bol.candidate.copurAli.api.request.NextMove;
import com.bol.candidate.copurAli.data.entity.BoardState;
import com.bol.candidate.copurAli.data.entity.Cell;
import com.bol.candidate.copurAli.data.entity.Row;
import com.bol.candidate.copurAli.data.enums.Turn;
import org.springframework.stereotype.Service;

@Service
public class CellService {

    public static final Integer TREASURE_CELL_INDEX = 6;//nonReturn Tresuary Treasure Cell
    public static final Integer STARTER_CELL_INDEX = 0;

    public static Integer clearCellAndGetPieces(MoveRequest request, BoardState state) {
        Cell cell = getCell(request, state);

        Integer pieces = cell.getGetPieces();
        cell.setGetPieces(0);
        return pieces;
    }

    public static Cell getCell(NextMove nextMove, BoardState state){
        if(Turn.FIRST_PLAYER.equals(nextMove.getPlayer())){
            return TREASURE_CELL_INDEX.equals(nextMove.getIndex()) ?
                    state.getFirstPlayerRow().getCellsZero() :
                    getCell(state.getFirstPlayerRow(), nextMove.getIndex());
        } else {
            return TREASURE_CELL_INDEX.equals(nextMove.getIndex()) ?
                    state.getSecondPlayerRow().getCellsZero() :
                    getCell(state.getSecondPlayerRow(), nextMove.getIndex());
        }
    }

    public static Cell getCell(MoveRequest request, BoardState state) {
        return Turn.FIRST_PLAYER.equals(request.getPlayer()) ?
                getCell(state.getFirstPlayerRow(), request.getMoveCellIndex()) :
                getCell(state.getSecondPlayerRow(), request.getMoveCellIndex());
    }

    private static Cell getCell(Row playerRow, Integer cellIndex) {
        return playerRow.getCells().get(cellIndex);
    }

    public static Integer capturePieces(BoardState state, MoveConverter moveConverter) {
        Cell mirrored = getMirrored(moveConverter, state);
        Integer pieces = mirrored.getGetPieces() + 1;
        mirrored.setGetPieces(0);

        return pieces;
    }

    private static Cell getMirrored(MoveConverter moveConverter, BoardState state) {
        if(Turn.FIRST_PLAYER.equals(moveConverter.getNextMove().getPlayer())){
            return getCell(
                    NextMove.builder()
                            .index(CellService.getMirroredIndex(moveConverter.getNextMove().getIndex()))
                            .player(Turn.SECOND_PLAYER)
                            .build(),
                    state);
        } else {
            return getCell(
                    NextMove.builder()
                            .index(CellService.getMirroredIndex(moveConverter.getNextMove().getIndex()))
                            .player(Turn.FIRST_PLAYER)
                            .build(),
                    state);
        }
    }

    private static Integer getMirroredIndex(Integer index) {
        return 5 - index;
    }

}