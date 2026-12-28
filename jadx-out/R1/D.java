package R1;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class D extends java.io.OutputStream implements R1.E {

    /* renamed from: a, reason: collision with root package name */
    private final android.os.Handler f3742a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f3743b = new java.util.HashMap();

    /* renamed from: c, reason: collision with root package name */
    private com.facebook.GraphRequest f3744c;

    /* renamed from: d, reason: collision with root package name */
    private com.facebook.l f3745d;

    /* renamed from: e, reason: collision with root package name */
    private int f3746e;

    public D(android.os.Handler handler) {
        this.f3742a = handler;
    }

    @Override // R1.E
    public void a(com.facebook.GraphRequest graphRequest) {
        this.f3744c = graphRequest;
        this.f3745d = graphRequest != null ? (com.facebook.l) this.f3743b.get(graphRequest) : null;
    }

    public final void b(long j9) {
        com.facebook.GraphRequest graphRequest = this.f3744c;
        if (graphRequest == null) {
            return;
        }
        if (this.f3745d == null) {
            com.facebook.l lVar = new com.facebook.l(this.f3742a, graphRequest);
            this.f3745d = lVar;
            this.f3743b.put(graphRequest, lVar);
        }
        com.facebook.l lVar2 = this.f3745d;
        if (lVar2 != null) {
            lVar2.b(j9);
        }
        this.f3746e += (int) j9;
    }

    public final int c() {
        return this.f3746e;
    }

    public final java.util.Map d() {
        return this.f3743b;
    }

    @Override // java.io.OutputStream
    public void write(byte[] buffer) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(buffer, "buffer");
        b(buffer.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] buffer, int i9, int i10) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(buffer, "buffer");
        b(i10);
    }

    @Override // java.io.OutputStream
    public void write(int i9) {
        b(1L);
    }
}
