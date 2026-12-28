package G6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class D implements android.content.DialogInterface.OnCancelListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.unity3d.player.w f1111a;

    public D(com.unity3d.player.w wVar) {
        this.f1111a = wVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(android.content.DialogInterface dialogInterface) {
        com.unity3d.player.a0 a0Var = this.f1111a.f22975f;
        if (a0Var != null) {
            a0Var.a();
        }
    }
}
