package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class q implements android.widget.TextView.OnEditorActionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.unity3d.player.r f22968a;

    public q(com.unity3d.player.r rVar) {
        this.f22968a = rVar;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(android.widget.TextView textView, int i9, android.view.KeyEvent keyEvent) {
        if (i9 == 6) {
            com.unity3d.player.r rVar = this.f22968a;
            rVar.a(rVar.b(), false);
        }
        return false;
    }
}
