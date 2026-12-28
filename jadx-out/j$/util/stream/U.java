package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class U extends j$.util.stream.AbstractC2162b2 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f25635b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ U(int i9, j$.util.stream.InterfaceC2192h2 interfaceC2192h2) {
        super(interfaceC2192h2);
        this.f25635b = i9;
    }

    @Override // j$.util.stream.InterfaceC2182f2, j$.util.stream.InterfaceC2192h2
    public final void accept(int i9) {
        switch (this.f25635b) {
            case 0:
                this.f25714a.accept(i9);
                break;
            default:
                this.f25714a.accept(i9);
                break;
        }
    }
}
