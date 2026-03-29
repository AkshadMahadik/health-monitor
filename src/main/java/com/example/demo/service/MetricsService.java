package com.example.demo.service;

import com.example.demo.model.SystemMetrics;
import lombok.RequiredArgsConstructor;
import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;
import oshi.hardware.GlobalMemory;
import oshi.software.os.FileSystem;
import oshi.software.os.OSFileStore;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MetricsService {

    private final SimpMessagingTemplate messagingTemplate;

    private final SystemInfo systemInfo = new SystemInfo();
    private final CentralProcessor processor = systemInfo.getHardware().getProcessor();
    private long[] prevTicks = processor.getSystemCpuLoadTicks();

    @Scheduled(fixedRate = 2000)
    public void pushMetrics() {
        SystemMetrics metrics = collectMetrics();
        messagingTemplate.convertAndSend("/topic/metrics", metrics);
    }

    private SystemMetrics collectMetrics() {
        long[] ticks = processor.getSystemCpuLoadTicks();
        double cpu = processor.getSystemCpuLoadBetweenTicks(prevTicks) * 100;
        prevTicks = ticks;

        GlobalMemory memory = systemInfo.getHardware().getMemory();
        double memTotal = memory.getTotal() / 1e9;
        double memUsed = (memory.getTotal() - memory.getAvailable()) / 1e9;

        FileSystem fileSystem = systemInfo.getOperatingSystem().getFileSystem();
        List<OSFileStore> stores = fileSystem.getFileStores();
        OSFileStore store = stores.isEmpty() ? null : stores.getFirst();

        double diskTotal = store == null ? 0 : store.getTotalSpace() / 1e9;
        double diskUsed = store == null ? 0 : (store.getTotalSpace() - store.getUsableSpace()) / 1e9;

        return new SystemMetrics(cpu, memUsed, memTotal, diskUsed, diskTotal, System.currentTimeMillis());
    }
}
