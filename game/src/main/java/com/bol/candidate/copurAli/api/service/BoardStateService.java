package com.bol.candidate.copurAli.api.service;

import com.bol.candidate.copurAli.api.request.MoveRequest;
import com.bol.candidate.copurAli.api.request.NextMove;
import com.bol.candidate.copurAli.data.entity.BoardState;
import com.bol.candidate.copurAli.data.entity.Cell;
import com.bol.candidate.copurAli.data.enums.Turn;
import com.bol.candidate.copurAli.data.repo.BoardStateRepository;
import com.bol.candidate.copurAli.exception.*;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.projection.SpelAwareProxyProjectionFactory;
import org.springframework.stereotype.Service;
@Service
@RequiredArgsConstructor
public class BoardStateService {

    @NonNull
    private BoardStateRepository stateRepository;
    @NonNull
    private SpelAwareProxyProjectionFactory projectionFactory;
    @Autowired
    public BoardStateService(SpelAwareProxyProjectionFactory projectionFactory) {
    this.projectionFactory = projectionFactory;}

    public BoardState create() {

        return stateRepository.save(new BoardState());
    }

    public BoardState findById(final String id) {
        
        return load(id);
    }


    public BoardState move(final MoveRequest request)  {
        BoardState state = load(request.getId());

        isValidMove(request, state);

        MoveConverter parameter = MoveConverter.builder()
                .nextMove(NextMove.builder()
                        .index(request.getMoveCellIndex() + 1)
                        .player(request.getPlayer())
                        .build())
                .pieces(CellService.clearCellAndGetPieces(request, state))
                .build();

        return stateRepository.save(convertMoveToCells(state, parameter));
    }

    private BoardState convertMoveToCells(BoardState state, MoveConverter moveConverter) {
        if(moveConverter.getPieces() > 0) {
            updateCellPieces(state, moveConverter);
            return convertMoveToCells(state, moveConverter.next());
        }

        if(isLastPieceInTreasureCell(moveConverter)){
            state.turnNext();
        }

        if(state.isZeroRow()){
            state.completeGame();
        }

        return state;
    }

    private boolean isLastPieceInTreasureCell(MoveConverter moveConverter) {
        return !CellService.STARTER_CELL_INDEX.equals(moveConverter.getNextMove().getIndex());
    }

    private void updateCellPieces(BoardState state, MoveConverter moveConverter) {
        Cell cell = CellService.getCell(moveConverter.getNextMove(), state);

        if(moveConverter.getPieces() == 1 && cell.getGetPieces().equals(0) && !cell.isWinnerFound()){
            cell.setGetPieces(CellService.capturePieces(state, moveConverter));
        } else {
            cell.setGetPieces(cell.getGetPieces() + 1);
        }
    }

    private BoardState load(final String id) {
        return stateRepository.findById(id).orElseThrow(BoardStateNotFoundException::new);
    }

    private void isValidMove(MoveRequest request, BoardState state) {
        validateActiveGame(state);
        validatePlayer(state, request.getPlayer());
        validateInTreasureCell(request);
        validateCellPieces(state, request);
        ;
    }

    private void validateInTreasureCell(MoveRequest request) {
        if(request.getMoveCellIndex().equals(CellService.TREASURE_CELL_INDEX)){
            throw new IllegalMoveException();
        }
    }

    private void validateCellPieces(BoardState state, MoveRequest request) {
        if(CellService.getCell(request, state).getGetPieces() < 1){
            throw new EmptyCellException();
        }
    }

    private void validatePlayer(BoardState state, Turn player) {
        if(!state.getTurn().equals(player)){
            throw new UnauthorizedPlayerException();
        }
    }

    private void validateActiveGame(BoardState state) {
        if(state.isWinnerFound()){
            throw new GameIsNotActiveException();
        }
    }
}
