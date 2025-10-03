package com.artefatox.gamehub.controller;

import com.artefatox.gamehub.dto.GameFilter;
import com.artefatox.gamehub.dto.GameRequest;
import com.artefatox.gamehub.dto.GameResponse;
import com.artefatox.gamehub.service.GameService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/games")
@AllArgsConstructor
public class GameController {

    private final GameService service;

    @GetMapping
    public ResponseEntity<Page<GameResponse>> list(GameFilter filter, Pageable pageable) {
        Page<GameResponse> response = service.listAll(filter, pageable);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @Transactional
    @PostMapping
    public ResponseEntity<GameResponse> create(@RequestBody GameRequest request) {
        GameResponse response = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GameResponse> getById(@PathVariable Long id) {
        GameResponse response = service.getById(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
