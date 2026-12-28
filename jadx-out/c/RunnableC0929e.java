package c;

/* renamed from: c.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class RunnableC0929e implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12193a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f12194b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f12195c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f12196d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c.C0922a0 f12197e;

    public RunnableC0929e(c.C0922a0 c0922a0, int i9, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        this.f12197e = c0922a0;
        this.f12193a = i9;
        this.f12194b = str;
        this.f12195c = str2;
        this.f12196d = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c.C0922a0.H(this.f12197e, this.f12193a, this.f12194b, this.f12195c, this.f12196d);
    }
}
