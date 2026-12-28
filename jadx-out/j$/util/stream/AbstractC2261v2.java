package j$.util.stream;

/* renamed from: j$.util.stream.v2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract class AbstractC2261v2 extends j$.util.stream.AbstractC2172d2 {

    /* renamed from: b, reason: collision with root package name */
    public final java.util.Comparator f25857b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f25858c;

    public AbstractC2261v2(j$.util.stream.InterfaceC2192h2 interfaceC2192h2, java.util.Comparator comparator) {
        super(interfaceC2192h2);
        this.f25857b = comparator;
    }

    @Override // j$.util.stream.AbstractC2172d2, j$.util.stream.InterfaceC2192h2
    public final boolean n() {
        this.f25858c = true;
        return false;
    }
}
