package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class O4 {

    /* renamed from: a, reason: collision with root package name */
    private final Object f14416a;

    /* renamed from: b, reason: collision with root package name */
    private final int f14417b;

    O4(Object obj, int i5) {
        this.f14416a = obj;
        this.f14417b = i5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof O4)) {
            return false;
        }
        O4 o42 = (O4) obj;
        return this.f14416a == o42.f14416a && this.f14417b == o42.f14417b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f14416a) * 65535) + this.f14417b;
    }
}
