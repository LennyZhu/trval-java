package org.example.traveljava.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.traveljava.dto.FavoriteAddDTO;
import org.example.traveljava.service.FavoriteService;
import org.example.traveljava.vo.Result;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/favorite")
@RequiredArgsConstructor
public class FavoriteController {

    private final FavoriteService favoriteService;

    @PostMapping("/add")
    public Result<Void> add(@Valid @RequestBody FavoriteAddDTO dto) {
        favoriteService.add(dto.getUserId(), dto.getSpotId());
        return Result.ok();
    }
}
