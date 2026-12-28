package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.u1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1584u1 {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f18664a;

    /* renamed from: b, reason: collision with root package name */
    private final int f18665b;

    C1584u1(java.lang.Object obj, int i9) {
        this.f18664a = obj;
        this.f18665b = i9;
    }

    public final boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.internal.play_billing.C1584u1)) {
            return false;
        }
        com.google.android.gms.internal.play_billing.C1584u1 c1584u1 = (com.google.android.gms.internal.play_billing.C1584u1) obj;
        return this.f18664a == c1584u1.f18664a && this.f18665b == c1584u1.f18665b;
    }

    public final int hashCode() {
        return (java.lang.System.identityHashCode(this.f18664a) * 65535) + this.f18665b;
    }
}
