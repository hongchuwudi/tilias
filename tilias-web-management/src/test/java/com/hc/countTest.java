package com.hc;

import com.hc.mapper.StudentMapper;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class StudentMapperTest {

    private StudentMapper studentMapper;

    @Test
    void testCountClaNumByClaId() {
        // 测试存在的班级ID
        Integer existingClazzId = 1; // 替换为你数据库中存在的班级ID
        Integer count = studentMapper.countClaNumByClaId(existingClazzId);
        assertNotNull(count, "返回值不应为null");
        assertTrue(count >= 0, "人数统计应大于等于0");

        System.out.println("班级ID " + existingClazzId + " 的学生人数: " + count);

    }
}
