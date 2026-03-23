package com.ticket.service;

import com.ticket.dao.ActivityDao;
import com.ticket.dao.OrderDao;
import com.ticket.dao.TransactionLogDao;
import com.ticket.entity.Activity;
import com.ticket.entity.Order;
import com.ticket.entity.TransactionLog;

import java.math.BigDecimal;
import java.util.UUID;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class TicketService {
    private static final TicketService instance = new TicketService();
    private final ActivityDao activityDao = new ActivityDao();
    private final OrderDao orderDao = new OrderDao();
    private final TransactionLogDao logDao = new TransactionLogDao();
    
    // 用于并发控制的锁
    private final ConcurrentHashMap<Integer, Object> activityLocks = new ConcurrentHashMap<>();

    private TicketService() {}

    public static TicketService getInstance() {
        return instance;
    }

    // 购票方法 - 支持并发
    public synchronized String buyTicket(Integer userId, Integer activityId, int quantity) {
        // 获取活动专属锁
        Object lock = activityLocks.computeIfAbsent(activityId, k -> new Object());
        
        synchronized (lock) {
            Activity activity = activityDao.findById(activityId);
            if (activity == null) {
                logTransaction(userId, activityId, null, "购票", "failed", "活动不存在");
                return "活动不存在";
            }
            
            if (!"ongoing".equals(activity.getStatus())) {
                logTransaction(userId, activityId, null, "购票", "failed", "活动未开始或已结束");
                return "活动未开始或已结束";
            }
            
            if (activity.getRemainStock() < quantity) {
                logTransaction(userId, activityId, null, "购票", "failed", "库存不足，剩余: " + activity.getRemainStock());
                return "库存不足";
            }
            
            // 扣减库存
            boolean success = activityDao.decreaseStock(activityId, quantity);
            if (!success) {
                logTransaction(userId, activityId, null, "购票", "failed", "扣减库存失败");
                return "购票失败，请重试";
            }
            
            // 创建订单
            String orderNo = generateOrderNo();
            Order order = new Order();
            order.setOrderNo(orderNo);
            order.setUserId(userId);
            order.setActivityId(activityId);
            order.setQuantity(quantity);
            order.setTotalPrice(activity.getPrice().multiply(new BigDecimal(quantity)));
            order.setStatus("success");
            
            if (orderDao.insert(order)) {
                logTransaction(userId, activityId, orderNo, "购票", "success", 
                    "购买成功，数量: " + quantity + "，总价: " + order.getTotalPrice());
                return "success:" + orderNo;
            } else {
                logTransaction(userId, activityId, null, "购票", "failed", "创建订单失败");
                return "创建订单失败";
            }
        }
    }

    // 模拟并发抢票
    public ConcurrentResult simulateConcurrentBuy(Integer userId, Integer activityId, int threadCount) {
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        AtomicInteger successCount = new AtomicInteger(0);
        AtomicInteger failCount = new AtomicInteger(0);
        CountDownLatch latch = new CountDownLatch(threadCount);
        
        long startTime = System.currentTimeMillis();
        
        for (int i = 0; i < threadCount; i++) {
            executor.submit(() -> {
                try {
                    String result = buyTicket(userId, activityId, 1);
                    if (result.startsWith("success:")) {
                        successCount.incrementAndGet();
                    } else {
                        failCount.incrementAndGet();
                    }
                } finally {
                    latch.countDown();
                }
            });
        }
        
        try {
            latch.await(30, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        executor.shutdown();
        long endTime = System.currentTimeMillis();
        
        return new ConcurrentResult(successCount.get(), failCount.get(), endTime - startTime);
    }

    private void logTransaction(Integer userId, Integer activityId, String orderNo, 
                                String action, String result, String message) {
        TransactionLog log = new TransactionLog();
        log.setUserId(userId);
        log.setActivityId(activityId);
        log.setOrderNo(orderNo);
        log.setAction(action);
        log.setResult(result);
        log.setMessage(message);
        logDao.insert(log);
    }

    private String generateOrderNo() {
        return "ORD" + System.currentTimeMillis() + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    // 并发结果类
    public static class ConcurrentResult {
        public int successCount;
        public int failCount;
        public long timeMs;

        public ConcurrentResult(int successCount, int failCount, long timeMs) {
            this.successCount = successCount;
            this.failCount = failCount;
            this.timeMs = timeMs;
        }
    }
}
