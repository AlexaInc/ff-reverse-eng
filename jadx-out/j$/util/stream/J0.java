package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public class J0 extends j$.util.stream.AbstractC2169d {

    /* renamed from: h, reason: collision with root package name */
    public final j$.util.stream.AbstractC2154a f25563h;

    /* renamed from: i, reason: collision with root package name */
    public final java.util.function.LongFunction f25564i;

    /* renamed from: j, reason: collision with root package name */
    public final java.util.function.BinaryOperator f25565j;

    @Override // j$.util.stream.AbstractC2169d, java.util.concurrent.CountedCompleter
    public final void onCompletion(java.util.concurrent.CountedCompleter countedCompleter) {
        j$.util.stream.AbstractC2169d abstractC2169d = this.f25729d;
        if (abstractC2169d != null) {
            this.f25731f = (j$.util.stream.D0) this.f25565j.apply((j$.util.stream.D0) ((j$.util.stream.J0) abstractC2169d).f25731f, (j$.util.stream.D0) ((j$.util.stream.J0) this.f25730e).f25731f);
        }
        super.onCompletion(countedCompleter);
    }

    public J0(j$.util.stream.AbstractC2154a abstractC2154a, j$.util.Spliterator spliterator, java.util.function.LongFunction longFunction, java.util.function.BinaryOperator binaryOperator) {
        super(abstractC2154a, spliterator);
        this.f25563h = abstractC2154a;
        this.f25564i = longFunction;
        this.f25565j = binaryOperator;
    }

    public J0(j$.util.stream.J0 j02, j$.util.Spliterator spliterator) {
        super(j02, spliterator);
        this.f25563h = j02.f25563h;
        this.f25564i = j02.f25564i;
        this.f25565j = j02.f25565j;
    }

    @Override // j$.util.stream.AbstractC2169d
    public j$.util.stream.AbstractC2169d c(j$.util.Spliterator spliterator) {
        return new j$.util.stream.J0(this, spliterator);
    }

    @Override // j$.util.stream.AbstractC2169d
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final j$.util.stream.D0 a() {
        j$.util.stream.InterfaceC2259v0 interfaceC2259v0 = (j$.util.stream.InterfaceC2259v0) this.f25564i.apply(this.f25563h.G(this.f25727b));
        this.f25563h.R(this.f25727b, interfaceC2259v0);
        return interfaceC2259v0.a();
    }
}
