package com.cshbk.cshmint.common.annotation;

import com.cshbk.cshmint.common.enums.LedgerRole;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * ==========================================
 * Project : cshmint > 가계부 검증 어노테이션
 * Created by 한소라 [ 2026. 11. 3. 오전 8:18 ]
 * Description :
 * ==========================================
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface CheckLedgerAuth {

  LedgerRole role() default LedgerRole.READ;
}
