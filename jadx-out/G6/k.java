package G6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class k implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f1168a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1169b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1170c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1171d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f1172e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f1173f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f1174g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ G6.s f1175h;

    public k(G6.s sVar, java.lang.String str, int i9, int i10, int i11, boolean z9, long j9, long j10) {
        this.f1175h = sVar;
        this.f1168a = str;
        this.f1169b = i9;
        this.f1170c = i10;
        this.f1171d = i11;
        this.f1172e = z9;
        this.f1173f = j9;
        this.f1174g = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        G6.s sVar = this.f1175h;
        if (sVar.f1188f != null) {
            G6.w.a(5, "Video already playing");
            G6.s sVar2 = this.f1175h;
            sVar2.f1189g = 2;
            sVar2.f1186d.release();
            return;
        }
        sVar.f1188f = new G6.SurfaceHolderCallbackC0484e(this.f1175h.f1184b, this.f1168a, this.f1169b, this.f1170c, this.f1171d, this.f1172e, this.f1173f, this.f1174g, new G6.C0488i(this));
        G6.s sVar3 = this.f1175h;
        if (sVar3.f1188f != null) {
            sVar3.f1183a.bringToFront();
            G6.s sVar4 = this.f1175h;
            sVar4.f1183a.addView(sVar4.f1188f);
        }
    }
}
