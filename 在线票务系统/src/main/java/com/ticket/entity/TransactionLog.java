package com.ticket.entity;

import java.util.Date;

public class TransactionLog {
    private Integer id;
    private Integer userId;
    private Integer activityId;
    private String orderNo;
    private String action;
    private String result;
    private String message;
    private Date createTime;
    
    // 关联字段
    private String username;
    private String activityName;

    public TransactionLog() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public Integer getActivityId() { return activityId; }
    public void setActivityId(Integer activityId) { this.activityId = activityId; }
    public String getOrderNo() { return orderNo; }
    public void setOrderNo(String orderNo) { this.orderNo = orderNo; }
    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }
    public String getResult() { return result; }
    public void setResult(String result) { this.result = result; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getActivityName() { return activityName; }
    public void setActivityName(String activityName) { this.activityName = activityName; }

    public String getResultText() {
        if ("success".equals(result)) return "成功";
        if ("failed".equals(result)) return "失败";
        return result;
    }
}
