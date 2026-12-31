package com.bol.candidate.owner.api.model.info;

import com.bol.candidate.owner.data.enums.Turn;


public interface BoardStateInfo {

    String getId();

    PlayerInfo getPlayerOne();
    PlayerInfo getPlayerTwo();

    Turn getNext();


    boolean isComplete();
}
