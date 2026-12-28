package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class w extends com.unity3d.player.r {

    /* renamed from: g, reason: collision with root package name */
    public com.unity3d.player.s f22996g;

    public w(android.content.Context context, com.unity3d.player.UnityPlayer unityPlayer) {
        super(context, unityPlayer);
    }

    @Override // com.unity3d.player.r
    public final void a(boolean z9) {
        this.f22973d = z9;
        this.f22996g.a(z9);
    }

    @Override // com.unity3d.player.r
    public final void c() {
        this.f22996g.dismiss();
    }

    @Override // com.unity3d.player.r
    public android.widget.EditText createEditText(com.unity3d.player.r rVar) {
        return new G6.E(this.f22970a, rVar);
    }

    @Override // com.unity3d.player.r
    public final void e() {
        this.f22996g.show();
    }

    public void reportSoftInputArea() {
        if (this.f22996g.isShowing()) {
            this.f22971b.reportSoftInputArea(this.f22996g.a());
        }
    }

    @Override // com.unity3d.player.r
    public final void a(java.lang.String str, int i9, boolean z9, boolean z10, boolean z11, boolean z12, java.lang.String str2, int i10, boolean z13, boolean z14) {
        com.unity3d.player.s sVar = new com.unity3d.player.s(this.f22970a, this.f22971b);
        this.f22996g = sVar;
        sVar.a(this, z13, z14);
        this.f22974e = z14;
        setupTextInput(str, i9, z9, z10, z11, z12, str2, i10);
        this.f22973d = z13;
        this.f22996g.a(z13);
        this.f22971b.getViewTreeObserver().addOnGlobalLayoutListener(new G6.C(this));
        this.f22972c.requestFocus();
        this.f22996g.setOnCancelListener(new G6.D(this));
    }
}
