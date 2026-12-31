package com.bol.candidate.owner.api.model.info;

import java.util.List;


public interface PlayerInfo {
    List<CellInfo> getCells();
    CellInfo getCellInfo();
}