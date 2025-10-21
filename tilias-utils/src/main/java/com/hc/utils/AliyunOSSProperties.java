package com.hc.utils;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AliyunOSSProperties {
    private String endpoint;
    private String bucketName;
    private String region;
}
