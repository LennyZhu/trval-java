package org.example.traveljava.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.traveljava.convert.UserConvert;
import org.example.traveljava.dto.UserRegisterDTO;
import org.example.traveljava.entity.User;
import org.example.traveljava.exception.BusinessException;
import org.example.traveljava.mapper.UserMapper;
import org.example.traveljava.utils.JwtTokenUtil;
import org.example.traveljava.vo.LoginResultVO;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserMapper userMapper;
    private final JwtTokenUtil jwtTokenUtil;
    private final PasswordEncoder passwordEncoder;

    /**
     * 用户登录
     */
    public LoginResultVO login(String username, String password) {
        // 查询用户
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, username);
        User user = userMapper.selectOne(wrapper);

        if (user == null) {
            throw new BusinessException(401, "用户名或密码错误");
        }

        // 验证密码
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new BusinessException(401, "用户名或密码错误");
        }

        // 检查用户状态
        if (user.getStatus() != null && user.getStatus() != 1) {
            throw new BusinessException(403, "账号已被禁用，请联系管理员");
        }

        // 生成 Token
        int roleType = user.getUserType() != null ? user.getUserType() : 1;
        String token = jwtTokenUtil.generateToken(user.getId(), user.getUsername(), roleType);

        // 构建返回结果
        LoginResultVO result = new LoginResultVO();
        result.setUserInfo(UserConvert.toUserInfoVO(user));
        result.setToken(token);
        result.setRoleType(String.valueOf(roleType));

        log.info("用户 {} 登录成功", username);
        return result;
    }

    /**
     * 用户注册
     */
    public void register(UserRegisterDTO dto) {
        // 校验两次密码一致
        if (!dto.getPassword().equals(dto.getConfirmPassword())) {
            throw new BusinessException(400, "两次输入的密码不一致");
        }

        // 校验用户名唯一
        if (userMapper.selectCount(new LambdaQueryWrapper<User>().eq(User::getUsername, dto.getUsername())) > 0) {
            throw new BusinessException(400, "用户名已存在");
        }

        // 校验邮箱唯一
        if (dto.getEmail() != null && !dto.getEmail().isEmpty()
                && userMapper.selectCount(new LambdaQueryWrapper<User>().eq(User::getEmail, dto.getEmail())) > 0) {
            throw new BusinessException(400, "邮箱已被注册");
        }

        // 校验手机号唯一
        if (userMapper.selectCount(new LambdaQueryWrapper<User>().eq(User::getPhone, dto.getPhone())) > 0) {
            throw new BusinessException(400, "手机号已被注册");
        }

        // 校验 userType 合法性
        int userType = dto.getUserType() != null ? dto.getUserType() : 1;
        if (userType != 1 && userType != 2) {
            throw new BusinessException(400, "用户类型不合法");
        }

        // 构建用户实体
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setNickname(dto.getNickname());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());
        user.setGender(dto.getGender() != null ? dto.getGender() : 0);
        user.setUserType(userType);
        user.setStatus(1);

        userMapper.insert(user);
        log.info("用户 {} 注册成功", dto.getUsername());
    }
}
