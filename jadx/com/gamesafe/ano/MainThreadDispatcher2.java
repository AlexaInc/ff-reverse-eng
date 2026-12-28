package com.gamesafe.ano;

import android.os.Handler;
import android.os.Looper;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class MainThreadDispatcher2 {

    static class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private String f11564a;

        public a(String str) {
            this.f11564a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            MainThreadDispatcher2.c(this.f11564a);
        }
    }

    public static void SendCmd(String str) {
        if (str.startsWith(com.gamesafe.ano.a.a("npw:"))) {
            c(str.substring(4));
        } else {
            new Handler(Looper.getMainLooper()).post(b(str));
        }
    }

    private static Runnable b(String str) {
        return new a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(String str) {
        AnoJavaMethod.sendCmd(str);
    }
}
