package com.ticket.entity;

import java.math.BigDecimal;
import java.util.Date;

public class Activity {
    private Integer id;
    private String name;
    private String description;
    private String ticketType;
    private BigDecimal price;
    private Integer totalStock;
    private Integer remainStock;
    private Date startTime;
    private Date endTime;
    private String status;
    private Date createTime;

    public Activity() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getTicketType() { return ticketType; }
    public void setTicketType(String ticketType) { this.ticketType = ticketType; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public Integer getTotalStock() { return totalStock; }
    public void setTotalStock(Integer totalStock) { this.totalStock = totalStock; }
    public Integer getRemainStock() { return remainStock; }
    public void setRemainStock(Integer remainStock) { this.remainStock = remainStock; }
    public Date getStartTime() { return startTime; }
    public void setStartTime(Date startTime) { this.startTime = startTime; }
    public Date getEndTime() { return endTime; }
    public void setEndTime(Date endTime) { this.endTime = endTime; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }

    public String getStatusText() {
        if ("upcoming".equals(status)) return "即将开始";
        if ("ongoing".equals(status)) return "进行中";
        if ("ended".equals(status)) return "已结束";
        return status;
    }
}
