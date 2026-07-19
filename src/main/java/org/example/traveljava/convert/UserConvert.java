package org.example.traveljava.convert;

import org.example.traveljava.entity.User;
import org.example.traveljava.enumClass.UserStatus;
import org.example.traveljava.enumClass.UserType;
import org.example.traveljava.vo.UserInfoVO;

public class UserConvert {

    /**
     * Entity 转换为 UserInfoVO
     */
    public static UserInfoVO toUserInfoVO(User user) {
        if (user == null) {
            return null;
        }
        UserInfoVO vo = new UserInfoVO();
        vo.setId(user.getId());
        vo.setUsername(user.getUsername());
        vo.setEmail(user.getEmail());
        vo.setNickname(user.getNickname());
        vo.setAvatar(user.getAvatar());
        vo.setPhone(user.getPhone());
        vo.setGender(user.getGender());
        vo.setGenderDisplayName(user.getGender() != null && user.getGender() == 1 ? "男" : "女");
        vo.setBirthday(user.getBirthday() != null ? user.getBirthday().toString() : null);
        vo.setUserType(user.getUserType());
        vo.setUserTypeDisplayName(UserType.getDisplayName(user.getUserType() != null ? user.getUserType() : 1));
        vo.setStatus(user.getStatus());
        vo.setStatusDisplayName(UserStatus.getDisplayName(user.getStatus() != null ? user.getStatus() : 1));
        vo.setDisplayName(user.getNickname());
        vo.setCreatedAt(user.getCreatedAt());
        vo.setUpdatedAt(user.getUpdatedAt());
        return vo;
    }
}
