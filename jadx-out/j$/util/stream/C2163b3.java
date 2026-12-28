package j$.util.stream;

/* renamed from: j$.util.stream.b3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class C2163b3 extends j$.util.stream.AbstractC2168c3 implements java.util.function.Consumer {

    /* renamed from: b, reason: collision with root package name */
    public final java.lang.Object[] f25715b;

    public final /* synthetic */ java.util.function.Consumer andThen(java.util.function.Consumer consumer) {
        return j$.util.function.Consumer$CC.$default$andThen(this, consumer);
    }

    public C2163b3(int i9) {
        this.f25715b = new java.lang.Object[i9];
    }

    @Override // java.util.function.Consumer
    public final void accept(java.lang.Object obj) {
        int i9 = this.f25724a;
        this.f25724a = i9 + 1;
        this.f25715b[i9] = obj;
    }
}
