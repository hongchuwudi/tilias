package com.hc;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JWTTest {
    //  生成jwt令牌
    public static void testGenerateJwt() {
        Map<String, Object> dataMap = new HashMap<>();
        dataMap.put("id", 1);
        dataMap.put("username", "hongchu");

        String jwt =
                Jwts.builder().signWith(SignatureAlgorithm.HS256, "aG9uZ2NodQ==")         //  指定加密算法+秘钥
                        .addClaims(dataMap)                                                 //   添加自定义信息
                        .setExpiration(new Date(System.currentTimeMillis() + 3600 * 1000))  //   设置过期时间
                        .compact();                                                          //  构建/生成令牌

        System.out.println(jwt);
    }

    //  解析jwt令牌
    public static void testParseJwt() {
        String token = "eyJhbGciOiJIUzI1NiJ9" + "."
                + "eyJpZCI6MSwidXNlcm5hbWUiOiJob25nY2h1IiwiZXhwIjoxNzQ2Mzc0MTE3fQ" + "."
                + "55DBzbQRC4q6cszw2h3WJI6GCxo2d7jOgebMk-i2l5E";
        String signingKey = "aG9uZ2NodQ==";

        Claims claims = Jwts.parser()
                .setSigningKey(signingKey)
                .parseClaimsJws(token)
                .getBody();
        System.out.println(claims);
    }

    public static void main(String[] args) {
        testGenerateJwt();
        testParseJwt();
    }
}
