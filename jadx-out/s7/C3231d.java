package s7;

/* renamed from: s7.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C3231d implements s7.InterfaceC3236i, java.io.Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f30716a;

    public C3231d(java.lang.Object obj) {
        this.f30716a = obj;
    }

    @Override // s7.InterfaceC3236i
    public java.lang.Object getValue() {
        return this.f30716a;
    }

    @Override // s7.InterfaceC3236i
    public boolean isInitialized() {
        return true;
    }

    public java.lang.String toString() {
        return java.lang.String.valueOf(getValue());
    }
}
