package O7;

/* renamed from: O7.z, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0561z {

    /* renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ java.util.concurrent.atomic.AtomicIntegerFieldUpdater f3168b = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(O7.C0561z.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* renamed from: a, reason: collision with root package name */
    public final java.lang.Throwable f3169a;

    public C0561z(java.lang.Throwable th, boolean z9) {
        this.f3169a = th;
        this._handled$volatile = z9 ? 1 : 0;
    }

    public final boolean a() {
        return f3168b.get(this) != 0;
    }

    public final boolean c() {
        return f3168b.compareAndSet(this, 0, 1);
    }

    public java.lang.String toString() {
        return O7.L.a(this) + '[' + this.f3169a + ']';
    }

    public /* synthetic */ C0561z(java.lang.Throwable th, boolean z9, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(th, (i9 & 2) != 0 ? false : z9);
    }
}
