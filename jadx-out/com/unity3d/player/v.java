package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class v extends com.unity3d.player.r {

    /* renamed from: g, reason: collision with root package name */
    public boolean f22989g;

    /* renamed from: h, reason: collision with root package name */
    public android.os.Handler f22990h;

    /* renamed from: i, reason: collision with root package name */
    public com.unity3d.player.t f22991i;

    public v(android.content.Context context, com.unity3d.player.UnityPlayer unityPlayer) {
        super(context, unityPlayer);
        this.f22989g = false;
    }

    @Override // com.unity3d.player.r
    public final void a(boolean z9) {
        this.f22973d = z9;
        android.widget.EditText editText = this.f22972c;
        if (z9) {
            editText.setVisibility(4);
        } else {
            editText.setVisibility(0);
        }
        this.f22972c.invalidate();
        this.f22972c.requestLayout();
    }

    @Override // com.unity3d.player.r
    public final void c() {
        com.unity3d.player.t tVar;
        android.os.Handler handler = this.f22990h;
        if (handler != null && (tVar = this.f22991i) != null) {
            handler.removeCallbacks(tVar);
        }
        this.f22971b.removeView(this.f22972c);
        this.f22989g = false;
    }

    @Override // com.unity3d.player.r
    public android.widget.EditText createEditText(com.unity3d.player.r rVar) {
        return new com.unity3d.player.u(this, this.f22970a, rVar);
    }

    @Override // com.unity3d.player.r
    public final boolean d() {
        return false;
    }

    @Override // com.unity3d.player.r
    public final void e() {
        if (this.f22989g) {
            return;
        }
        this.f22971b.addView(this.f22972c);
        this.f22971b.bringChildToFront(this.f22972c);
        this.f22972c.setVisibility(0);
        this.f22972c.requestFocus();
        this.f22991i = new com.unity3d.player.t(this);
        android.os.Handler handler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.f22990h = handler;
        handler.postDelayed(this.f22991i, 400L);
        this.f22989g = true;
    }
}
