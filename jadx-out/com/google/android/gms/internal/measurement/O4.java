package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
final class O4 {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f17499a;

    /* renamed from: b, reason: collision with root package name */
    private final int f17500b;

    O4(java.lang.Object obj, int i9) {
        this.f17499a = obj;
        this.f17500b = i9;
    }

    public final boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.internal.measurement.O4)) {
            return false;
        }
        com.google.android.gms.internal.measurement.O4 o42 = (com.google.android.gms.internal.measurement.O4) obj;
        return this.f17499a == o42.f17499a && this.f17500b == o42.f17500b;
    }

    public final int hashCode() {
        return (java.lang.System.identityHashCode(this.f17499a) * 65535) + this.f17500b;
    }
}
