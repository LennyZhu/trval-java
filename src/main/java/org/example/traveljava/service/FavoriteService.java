package org.example.traveljava.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.traveljava.entity.Favorite;
import org.example.traveljava.exception.BusinessException;
import org.example.traveljava.mapper.FavoriteMapper;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class FavoriteService {

    private final FavoriteMapper favoriteMapper;

    /**
     * 收藏景点
     */
    public void add(Long userId, Long spotId) {
        // 检查是否已收藏
        Long count = favoriteMapper.selectCount(
                new LambdaQueryWrapper<Favorite>()
                        .eq(Favorite::getUserId, userId)
                        .eq(Favorite::getSpotId, spotId));
        if (count > 0) {
            throw new BusinessException(400, "已收藏过该景点");
        }

        Favorite favorite = new Favorite();
        favorite.setUserId(userId);
        favorite.setSpotId(spotId);
        favoriteMapper.insert(favorite);

        log.info("用户 {} 收藏景点 {} 成功", userId, spotId);
    }
}
