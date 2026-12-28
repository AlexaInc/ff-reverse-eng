package x3;

/* renamed from: x3.I, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3406I extends x3.AbstractC3440w {

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.common.api.GoogleApi f32163c;

    public C3406I(com.google.android.gms.common.api.GoogleApi googleApi) {
        super("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
        this.f32163c = googleApi;
    }

    @Override // com.google.android.gms.common.api.c
    public final com.google.android.gms.common.api.internal.a a(com.google.android.gms.common.api.internal.a aVar) {
        return this.f32163c.k(aVar);
    }

    @Override // com.google.android.gms.common.api.c
    public final android.content.Context c() {
        return this.f32163c.o();
    }

    @Override // com.google.android.gms.common.api.c
    public final android.os.Looper d() {
        return this.f32163c.q();
    }
}
