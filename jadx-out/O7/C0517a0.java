package O7;

/* renamed from: O7.a0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
final class C0517a0 implements O7.InterfaceC0541m0 {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f3119a;

    public C0517a0(boolean z9) {
        this.f3119a = z9;
    }

    @Override // O7.InterfaceC0541m0
    public boolean a() {
        return this.f3119a;
    }

    @Override // O7.InterfaceC0541m0
    public O7.E0 d() {
        return null;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("Empty{");
        sb.append(a() ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
