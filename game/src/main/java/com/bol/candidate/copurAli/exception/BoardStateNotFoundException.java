package com.bol.candidate.copurAli.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class BoardStateNotFoundException  extends ResponseStatusException {

    public BoardStateNotFoundException(){

        super(HttpStatus.NOT_FOUND, "Board State  is not available");
    }
}
