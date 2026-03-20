package com.yhj.user_center;

import org.json.JSONException;
import org.json.JSONObject;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.Transaction;

public class RedisTest {
    public static void main(String[] args) throws JSONException {
        Jedis redis = new Jedis("localhost", 6379);
        System.out.println(redis.ping());
        System.out.println(redis.get("name"));
        redis.set("name", "yhj");
        System.out.println(redis.get("name"));
        System.out.println(redis.keys("*"));
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("name", "yhj");
        jsonObject.put("age", 18);
        jsonObject.put("email", "yhj@163.com");
        Transaction multi = redis.multi();
        multi.set("user", jsonObject.toString());
        multi.exec();
        System.out.println(redis.get("user"));
        redis.close();
    }
}
