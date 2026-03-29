package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SystemMetrics {
    private double cpuUsage;
    private double memoryUsed;
    private double memoryTotal;
    private double diskUsed;
    private double diskTotal;
    private long timestamp;
}
