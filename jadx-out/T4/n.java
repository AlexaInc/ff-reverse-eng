package T4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class n extends T4.j {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ T4.t f4388b;

    n(T4.t tVar) {
        this.f4388b = tVar;
    }

    @Override // T4.j
    public final void a() {
        android.os.IInterface iInterface;
        T4.i iVar;
        android.content.Context context;
        android.content.ServiceConnection serviceConnection;
        T4.t tVar = this.f4388b;
        iInterface = tVar.f4406m;
        if (iInterface != null) {
            iVar = tVar.f4395b;
            iVar.d("Unbind from service.", new java.lang.Object[0]);
            T4.t tVar2 = this.f4388b;
            context = tVar2.f4394a;
            serviceConnection = tVar2.f4405l;
            context.unbindService(serviceConnection);
            this.f4388b.f4400g = false;
            this.f4388b.f4406m = null;
            this.f4388b.f4405l = null;
        }
        this.f4388b.t();
    }
}
