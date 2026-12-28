package k4;

/* renamed from: k4.v9, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final /* synthetic */ class RunnableC1929v9 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1951x9 f20569a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ M6 f20570b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f20571c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f20572d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i6.j f20573e;

    public /* synthetic */ RunnableC1929v9(C1951x9 c1951x9, M6 m6, Object obj, long j5, i6.j jVar) {
        this.f20569a = c1951x9;
        this.f20570b = m6;
        this.f20571c = obj;
        this.f20572d = j5;
        this.f20573e = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f20569a.h(this.f20570b, this.f20571c, this.f20572d, this.f20573e);
    }
}
