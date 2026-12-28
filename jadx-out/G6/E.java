package G6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class E extends android.widget.EditText {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.unity3d.player.r f1112a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(android.content.Context context, com.unity3d.player.r rVar) {
        super(context);
        this.f1112a = rVar;
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onKeyPreIme(int i9, android.view.KeyEvent keyEvent) {
        if (i9 == 4) {
            com.unity3d.player.r rVar = this.f1112a;
            rVar.a(rVar.b(), true);
            return true;
        }
        if (i9 == 84) {
            return true;
        }
        if (i9 == 66 && keyEvent.getAction() == 0 && (getInputType() & 131072) == 0) {
            com.unity3d.player.r rVar2 = this.f1112a;
            rVar2.a(rVar2.b(), false);
            return true;
        }
        if (i9 != 111 || keyEvent.getAction() != 0) {
            return super.onKeyPreIme(i9, keyEvent);
        }
        com.unity3d.player.r rVar3 = this.f1112a;
        rVar3.a(rVar3.b(), true);
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z9) {
        super.onWindowFocusChanged(z9);
        if (z9) {
            requestFocus();
            this.f1112a.f();
        }
    }
}
