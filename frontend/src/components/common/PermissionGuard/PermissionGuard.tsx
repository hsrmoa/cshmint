import type { ReactNode } from 'react';
import {type LedgerRole} from "@/features/LedgerSlice.ts";
import {type RootState } from "@/app/store.ts";
import {useSelector} from "react-redux";

interface PermissionGuardProps {
  require?: LedgerRole;      // 예: ['R', 'W']
  requiredPermission?: string;   // 예: 'LEDGER_DELETE'
  fallback?: ReactNode;          // 권한 없을 때 대신 보여줄 UI (예: 비활성화 버튼)
  children: ReactNode;
}

export default function PermissionGuard({
                                  require = "WRITE",
                                  fallback = null,
                                  children,
                                }: PermissionGuardProps) {
  // 현재 사용자의 권한 ('READ' | 'WRITE' | null)
  const ledgerInfo = useSelector((state: RootState) => state.ledger);

  if (!ledgerInfo) return <>{fallback}</>;

  // WRITE 권한은 READ와 WRITE 모두 통과, READ 권한은 require === 'READ'일 때만 통과
  if(require === "WRITE") {
      if(ledgerInfo.ledgerRole === "READ") return <>{fallback}</>;
  }

  return <>{children}</>;
};
