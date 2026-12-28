package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class E3 extends j$.util.stream.AbstractC2172d2 implements j$.util.stream.Q3 {

    /* renamed from: b, reason: collision with root package name */
    public long f25515b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f25516c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f25517d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j$.util.stream.F3 f25518e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E3(j$.util.stream.F3 f32, j$.util.stream.InterfaceC2192h2 interfaceC2192h2, boolean z9) {
        super(interfaceC2192h2);
        this.f25518e = f32;
        this.f25517d = z9;
    }

    @Override // java.util.function.Consumer
    public final void accept(java.lang.Object obj) {
        boolean z9;
        boolean z10;
        if (!this.f25516c) {
            boolean test = this.f25518e.f25529m.test(obj);
            this.f25516c = !test;
            if (test) {
                z9 = false;
                z10 = this.f25517d;
                if (z10 && !z9) {
                    this.f25515b++;
                }
                if (!z10 || z9) {
                    this.f25734a.accept((j$.util.stream.InterfaceC2192h2) obj);
                }
                return;
            }
        }
        z9 = true;
        z10 = this.f25517d;
        if (z10) {
            this.f25515b++;
        }
        if (z10) {
        }
        this.f25734a.accept((j$.util.stream.InterfaceC2192h2) obj);
    }

    @Override // j$.util.stream.Q3
    public final long f() {
        return this.f25515b;
    }
}
