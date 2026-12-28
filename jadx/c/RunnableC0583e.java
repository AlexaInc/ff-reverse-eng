package c;

/* renamed from: c.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class RunnableC0583e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9201a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9202b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9203c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f9204d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0576a0 f9205e;

    public RunnableC0583e(C0576a0 c0576a0, int i5, String str, String str2, String str3) {
        this.f9205e = c0576a0;
        this.f9201a = i5;
        this.f9202b = str;
        this.f9203c = str2;
        this.f9204d = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0576a0.H(this.f9205e, this.f9201a, this.f9202b, this.f9203c, this.f9204d);
    }
}
