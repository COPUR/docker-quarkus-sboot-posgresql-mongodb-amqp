package com.bol.candidate.copurAli.controller;

import com.bol.candidate.copurAli.api.request.MoveRequest;
import com.bol.candidate.copurAli.api.service.BoardStateService;
import com.bol.candidate.copurAli.data.info.BoardStateInfo;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.projection.SpelAwareProxyProjectionFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequiredArgsConstructor
@OpenAPIDefinition(
        info = @Info(
                title = "Khala BoardState API",
                version = "0.1"
        ) )
@Tag(name = "boardstate", description = "Khala Game API v0.1")
@RequestMapping(path = "/v1/boardstate", produces = MediaType.APPLICATION_JSON_VALUE)
@ComponentScan("com.bol.game.khala.service")
@ComponentScan("com.bol.game.khala.config")
public class BoardStateController {

    @NonNull
    private BoardStateService stateService;

    @NonNull
    private SpelAwareProxyProjectionFactory projectionFactory;

    @Autowired
    public BoardStateController(SpelAwareProxyProjectionFactory projectionFactory) {
        this.projectionFactory = projectionFactory;
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
            summary = "new boardState",
            description = "BoardState created"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description  = "BoardState created")
    })
    public BoardStateInfo createBoard(){
        return projectionFactory.createProjection(BoardStateInfo.class, stateService.create());
    }
    @PutMapping(path = "/{id}")
    @Operation(
            summary = "A new Move is applied in boardState",
            description = "BoardState updated by move"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description  = "Move Applied",content = {
                    @Content(mediaType = "application/json", schema = @Schema(implementation = BoardStateInfo.class)) }),
            @ApiResponse(responseCode = "404", description  = "BoardState id not found"),
            @ApiResponse(responseCode = "500", description  = "Invalid move")
    })
    public BoardStateInfo move(@PathVariable String id,
                               @Valid @RequestBody MoveRequest request){
        return projectionFactory.createProjection(BoardStateInfo.class, stateService.move(request.withId(id)));
    }

    @GetMapping(path = "/{id}")
    @Operation(
            summary = "Find by boardState id",
            description = "given the found boardstate"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description  = "BoardState loaded",content = {
                    @Content(mediaType = "application/json", schema = @Schema(implementation = BoardStateInfo.class)) }),
            @ApiResponse(responseCode = "404", description  = "BoardState id not found")
    })
    public BoardStateInfo findById(@PathVariable String id){
        return projectionFactory.createProjection(BoardStateInfo.class, stateService.findById(id));
    }


    /*@Controller
    class SampleController {

        private final ProjectionFactory projectionFactory;

        @Autowired
        public SampleController(ProjectionFactory projectionFactory) {
            this.projectionFactory = projectionFactory;
        }

        @PreAuthorize(value = "hasRole('ROLE_ADMIN')")
        @RequestMapping(value = "/users/employee")
        public Page<?> listEmployees(Pageable pageable) {

            return usersRepository.findEmployeeUsers(pageable).//
                    map(user -> projectionFactory.createProjection(Projection.class, user);
        }
    }*/
}
