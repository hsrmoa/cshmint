package com.cshbk.cshmint.common.aspect;

import com.cshbk.cshmint.common.annotation.CheckLedgerAuth;
import com.cshbk.cshmint.common.vo.in.LedgerRequest;
import com.cshbk.cshmint.ledger.service.LedgerService;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Component;

/**
 * ==========================================
 * Project : cshmint > 가계부 권한 체크
 * Created by 한소라 [ 2026. 11. 3. 오전 8:33 ]
 * Description :
 * ==========================================
 */
@Aspect
@Component
@RequiredArgsConstructor
public class LedgerAuthAspect {

  private final LedgerService ledgerService;

  @Around("@annotation(checkLedgerAuth)")
  public Object checkLedgerAuth(
          ProceedingJoinPoint joinPoint,
          CheckLedgerAuth checkLedgerAuth
  ) throws Throwable {

    Long ledgerSeq = extractLedgerSeq(joinPoint);

    // 현재 로그인한 회원 정보를 LedgerService 내부에서 가져오도록 구현
    ledgerService.checkLedgerExists(ledgerSeq, checkLedgerAuth.role());

    // 4. 권한이 있으면 원래 API 실행
    return joinPoint.proceed();
  }

  private Long extractLedgerSeq(ProceedingJoinPoint joinPoint) {
    for (Object arg : joinPoint.getArgs()) {
      if (arg instanceof LedgerRequest target) {
        return target.getLedgerSeq();
      }
    }
    throw new AccessDeniedException("가계부 정보를 찾을 수 없습니다.");
  }
}
