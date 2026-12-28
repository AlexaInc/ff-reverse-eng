package k4;

/* renamed from: k4.d0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2423d0 extends k4.H implements java.io.Serializable {

    /* renamed from: a, reason: collision with root package name */
    final java.lang.Object f27008a;

    /* renamed from: b, reason: collision with root package name */
    final java.lang.Object f27009b;

    C2423d0(java.lang.Object obj, java.lang.Object obj2) {
        this.f27008a = obj;
        this.f27009b = obj2;
    }

    @Override // k4.H, java.util.Map.Entry
    public final java.lang.Object getKey() {
        return this.f27008a;
    }

    @Override // k4.H, java.util.Map.Entry
    public final java.lang.Object getValue() {
        return this.f27009b;
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object setValue(java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException();
    }
}
