package G6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C implements android.view.ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.unity3d.player.w f1110a;

    public C(com.unity3d.player.w wVar) {
        this.f1110a = wVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.f1110a.reportSoftInputArea();
    }
}
