package com.hc.anno;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD) //  只能加在方法上面
@Retention(RetentionPolicy.RUNTIME) //  运行时生效
public @interface LogOperation {
    //  标识作用
}
