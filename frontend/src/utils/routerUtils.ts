// 권한 실패 시 반환할 공통 응답 포맷
export const createAuthError = (message: string, redirectUrl: string) => {
  return {
    isError: true,
    message,
    redirectUrl,
  };
};