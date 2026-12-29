package com.example.lyyserverdemo.utils;

import com.example.lyyserverdemo.domain.LyyUser;

import org.litepal.LitePal;

import java.util.Date;
import java.util.List;

/**
 * 局域网免登录模式下使用的默认访客账号。
 */
public class GuestUser {
    public static final String USERNAME = "guest";
    public static final String PASSWORD = "guest";

    private GuestUser() {
    }

    public static synchronized LyyUser ensure() {
        List<LyyUser> users = LitePal.where("userName=?", USERNAME).find(LyyUser.class);
        if (users != null && !users.isEmpty()) {
            return users.get(0);
        }
        LyyUser guest = new LyyUser();
        guest.setUserName(USERNAME);
        guest.setPassword(Des3Util.encrypt(Des3Util.key, PASSWORD));
        guest.setRegisterTime(new Date());
        guest.save();
        return guest;
    }
}
