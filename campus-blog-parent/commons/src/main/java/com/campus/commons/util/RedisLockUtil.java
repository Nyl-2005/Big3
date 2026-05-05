package com.campus.commons.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

/**
 * Redis 分布式锁工具类
 * 用于实现分布式环境下的互斥锁
 */
@Component
public class RedisLockUtil {

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    /**
     * 尝试获取分布式锁
     *
     * @param lockKey  锁的 Key
     * @param value    锁的值（通常是请求标识，用于释放锁时验证）
     * @param timeout  锁的过期时间
     * @param timeUnit 时间单位
     * @return true-获取成功，false-获取失败
     */
    public boolean tryLock(String lockKey, String value, long timeout, TimeUnit timeUnit) {
        return Boolean.TRUE.equals(
                stringRedisTemplate.opsForValue().setIfAbsent(lockKey, value, timeout, timeUnit)
        );
    }

    /**
     * 释放分布式锁
     *
     * @param lockKey 锁的 Key
     * @param value   锁的值（必须与获取锁时的值一致才能释放）
     * @return true-释放成功，false-释放失败
     */
    public boolean releaseLock(String lockKey, String value) {
        String currentValue = stringRedisTemplate.opsForValue().get(lockKey);
        if (value.equals(currentValue)) {
            return Boolean.TRUE.equals(stringRedisTemplate.delete(lockKey));
        }
        return false;
    }

}
