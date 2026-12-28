package x3;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f32198a;

    public a0(int i9) {
        this.f32198a = i9;
    }

    static /* bridge */ /* synthetic */ com.google.android.gms.common.api.Status e(android.os.RemoteException remoteException) {
        return new com.google.android.gms.common.api.Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage());
    }

    public abstract void a(com.google.android.gms.common.api.Status status);

    public abstract void b(java.lang.Exception exc);

    public abstract void c(x3.C3401D c3401d);

    public abstract void d(x3.C3438u c3438u, boolean z9);
}
