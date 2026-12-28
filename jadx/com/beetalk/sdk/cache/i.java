package com.beetalk.sdk.cache;

import android.content.Context;
import com.beetalk.sdk.X;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private final a f10181a = new a();

    private static class a extends b {
        @Override // com.beetalk.sdk.cache.b
        protected Context b() {
            return X.M();
        }

        private a() {
        }
    }

    private int c() {
        return (((int) (System.currentTimeMillis() / 1000)) % 86400) / 3600;
    }

    private long e() {
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        return (((currentTimeMillis - (currentTimeMillis % 86400)) - 86400) * 1000) + 68400000;
    }

    private long f() {
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        return ((currentTimeMillis - (currentTimeMillis % 86400)) * 1000) + 68400000;
    }

    private boolean h(long j5) {
        return j5 <= (c() >= 19 ? f() : e()) || j5 >= System.currentTimeMillis();
    }

    public void a() {
        this.f10181a.g("KEY_MSDK_TOKEN_SESSION", "");
    }

    public void b() {
        this.f10181a.f("KEY_LAST_REDEEM_TIME", -1L);
    }

    public String d() {
        return this.f10181a.d("KEY_MSDK_TOKEN_SESSION", "");
    }

    public boolean g() {
        long c5 = this.f10181a.c("KEY_LAST_REDEEM_TIME", 0L);
        return h(c5) || c5 == 0 || System.currentTimeMillis() - c5 > 28800000;
    }

    public void i(String str) {
        this.f10181a.g("KEY_MSDK_TOKEN_SESSION", str);
    }

    public void j() {
        this.f10181a.f("KEY_LAST_REDEEM_TIME", System.currentTimeMillis());
    }
}
