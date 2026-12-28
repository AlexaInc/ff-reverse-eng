package com.google.firebase.crashlytics.internal.common;

/* renamed from: com.google.firebase.crashlytics.internal.common.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
class C1839d {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Float f22057a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f22058b;

    private C1839d(java.lang.Float f9, boolean z9) {
        this.f22058b = z9;
        this.f22057a = f9;
    }

    public static com.google.firebase.crashlytics.internal.common.C1839d a(android.content.Context context) {
        boolean z9 = false;
        java.lang.Float f9 = null;
        try {
            android.content.Intent registerReceiver = context.registerReceiver(null, new android.content.IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (registerReceiver != null) {
                z9 = e(registerReceiver);
                f9 = d(registerReceiver);
            }
        } catch (java.lang.IllegalStateException e9) {
            s5.f.f().e("An error occurred getting battery state.", e9);
        }
        return new com.google.firebase.crashlytics.internal.common.C1839d(f9, z9);
    }

    private static java.lang.Float d(android.content.Intent intent) {
        int intExtra = intent.getIntExtra("level", -1);
        int intExtra2 = intent.getIntExtra("scale", -1);
        if (intExtra == -1 || intExtra2 == -1) {
            return null;
        }
        return java.lang.Float.valueOf(intExtra / intExtra2);
    }

    private static boolean e(android.content.Intent intent) {
        int intExtra = intent.getIntExtra("status", -1);
        if (intExtra == -1) {
            return false;
        }
        return intExtra == 2 || intExtra == 5;
    }

    public java.lang.Float b() {
        return this.f22057a;
    }

    public int c() {
        java.lang.Float f9;
        if (!this.f22058b || (f9 = this.f22057a) == null) {
            return 1;
        }
        return ((double) f9.floatValue()) < 0.99d ? 2 : 3;
    }
}
