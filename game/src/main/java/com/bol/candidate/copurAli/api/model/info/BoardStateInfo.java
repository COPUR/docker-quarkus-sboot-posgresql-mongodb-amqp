package com.bol.candidate.copurAli.api.model.info;

import com.bol.candidate.copurAli.data.enums.Turn;


public interface BoardStateInfo {

    String getId();

    PlayerInfo getPlayerOne();
    PlayerInfo getPlayerTwo();

    Turn getNext();


    boolean isComplete();
}
