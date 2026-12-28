package com.gamesafe.ano;

/* loaded from: /home/user/ff_apk/classes.dex */
public class MainThreadDispatcher2 {

    static class a implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f14647a;

        public a(java.lang.String str) {
            this.f14647a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.gamesafe.ano.MainThreadDispatcher2.c(this.f14647a);
        }
    }

    public static void SendCmd(java.lang.String str) {
        if (str.startsWith(com.gamesafe.ano.a.a("npw:"))) {
            c(str.substring(4));
        } else {
            new android.os.Handler(android.os.Looper.getMainLooper()).post(b(str));
        }
    }

    private static java.lang.Runnable b(java.lang.String str) {
        return new com.gamesafe.ano.MainThreadDispatcher2.a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(java.lang.String str) {
        com.gamesafe.ano.AnoJavaMethod.sendCmd(str);
    }
}
