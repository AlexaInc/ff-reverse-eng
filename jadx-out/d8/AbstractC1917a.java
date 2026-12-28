package d8;

/* renamed from: d8.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC1917a {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f23401a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f23402b;

    /* renamed from: c, reason: collision with root package name */
    private d8.C1920d f23403c;

    /* renamed from: d, reason: collision with root package name */
    private long f23404d;

    public AbstractC1917a(java.lang.String name, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        this.f23401a = name;
        this.f23402b = z9;
        this.f23404d = -1L;
    }

    public final boolean a() {
        return this.f23402b;
    }

    public final java.lang.String b() {
        return this.f23401a;
    }

    public final long c() {
        return this.f23404d;
    }

    public final d8.C1920d d() {
        return this.f23403c;
    }

    public final void e(d8.C1920d queue) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(queue, "queue");
        d8.C1920d c1920d = this.f23403c;
        if (c1920d == queue) {
            return;
        }
        if (c1920d != null) {
            throw new java.lang.IllegalStateException("task is in multiple queues");
        }
        this.f23403c = queue;
    }

    public abstract long f();

    public final void g(long j9) {
        this.f23404d = j9;
    }

    public java.lang.String toString() {
        return this.f23401a;
    }

    public /* synthetic */ AbstractC1917a(java.lang.String str, boolean z9, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i9 & 2) != 0 ? true : z9);
    }
}
