package x3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class d0 extends com.google.android.gms.common.api.internal.zabu {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ android.app.Dialog f32215a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ x3.e0 f32216b;

    d0(x3.e0 e0Var, android.app.Dialog dialog) {
        this.f32215a = dialog;
        this.f32216b = e0Var;
    }

    @Override // com.google.android.gms.common.api.internal.zabu
    public final void a() {
        this.f32216b.f32218b.o();
        if (this.f32215a.isShowing()) {
            this.f32215a.dismiss();
        }
    }
}
