package k4;

import java.io.Serializable;

/* renamed from: k4.d0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1723d0 extends H implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    final Object f20370a;

    /* renamed from: b, reason: collision with root package name */
    final Object f20371b;

    C1723d0(Object obj, Object obj2) {
        this.f20370a = obj;
        this.f20371b = obj2;
    }

    @Override // k4.H, java.util.Map.Entry
    public final Object getKey() {
        return this.f20370a;
    }

    @Override // k4.H, java.util.Map.Entry
    public final Object getValue() {
        return this.f20371b;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
