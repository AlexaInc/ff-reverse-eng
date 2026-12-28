package com.garena.pay.android;

import com.garena.pay.android.data.GoogleIapItemInfo;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface u {

    public enum a {
        SUCCEED,
        FAILED,
        SKIPPED
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final boolean f12163a;

        /* renamed from: b, reason: collision with root package name */
        public final String f12164b;

        /* renamed from: c, reason: collision with root package name */
        public final GoogleIapItemInfo f12165c;

        /* renamed from: d, reason: collision with root package name */
        public final a f12166d;

        private b(a aVar, GoogleIapItemInfo googleIapItemInfo, String str) {
            this.f12163a = aVar == a.SUCCEED;
            this.f12164b = str;
            this.f12165c = googleIapItemInfo;
            this.f12166d = aVar;
        }

        public static b a(GoogleIapItemInfo googleIapItemInfo, String str) {
            return new b(a.FAILED, googleIapItemInfo, str);
        }

        public static b b(GoogleIapItemInfo googleIapItemInfo, int i5) {
            return new b(a.SKIPPED, googleIapItemInfo, String.valueOf(i5));
        }

        public static b c(GoogleIapItemInfo googleIapItemInfo) {
            return new b(a.SUCCEED, googleIapItemInfo, null);
        }
    }

    void onResult(List list);
}
