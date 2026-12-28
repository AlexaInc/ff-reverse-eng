package com.garena.pay.android;

/* loaded from: /home/user/ff_apk/classes.dex */
public interface u {

    public enum a {
        SUCCEED,
        FAILED,
        SKIPPED
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final boolean f15246a;

        /* renamed from: b, reason: collision with root package name */
        public final java.lang.String f15247b;

        /* renamed from: c, reason: collision with root package name */
        public final com.garena.pay.android.data.GoogleIapItemInfo f15248c;

        /* renamed from: d, reason: collision with root package name */
        public final com.garena.pay.android.u.a f15249d;

        private b(com.garena.pay.android.u.a aVar, com.garena.pay.android.data.GoogleIapItemInfo googleIapItemInfo, java.lang.String str) {
            this.f15246a = aVar == com.garena.pay.android.u.a.SUCCEED;
            this.f15247b = str;
            this.f15248c = googleIapItemInfo;
            this.f15249d = aVar;
        }

        public static com.garena.pay.android.u.b a(com.garena.pay.android.data.GoogleIapItemInfo googleIapItemInfo, java.lang.String str) {
            return new com.garena.pay.android.u.b(com.garena.pay.android.u.a.FAILED, googleIapItemInfo, str);
        }

        public static com.garena.pay.android.u.b b(com.garena.pay.android.data.GoogleIapItemInfo googleIapItemInfo, int i9) {
            return new com.garena.pay.android.u.b(com.garena.pay.android.u.a.SKIPPED, googleIapItemInfo, java.lang.String.valueOf(i9));
        }

        public static com.garena.pay.android.u.b c(com.garena.pay.android.data.GoogleIapItemInfo googleIapItemInfo) {
            return new com.garena.pay.android.u.b(com.garena.pay.android.u.a.SUCCEED, googleIapItemInfo, null);
        }
    }

    void onResult(java.util.List list);
}
