package n3;

/* renamed from: n3.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public interface InterfaceC3013a extends android.os.IInterface {

    /* renamed from: n3.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0361a extends Y2.b implements n3.InterfaceC3013a {

        /* renamed from: n3.a$a$a, reason: collision with other inner class name */
        public static class C0362a extends Y2.a implements n3.InterfaceC3013a {
            C0362a(android.os.IBinder iBinder) {
                super(iBinder);
            }

            @Override // n3.InterfaceC3013a
            public final android.os.Bundle Z(android.os.Bundle bundle) {
                android.os.Parcel f9 = f();
                Y2.c.b(f9, bundle);
                android.os.Parcel g9 = g(f9);
                android.os.Bundle bundle2 = (android.os.Bundle) Y2.c.a(g9, android.os.Bundle.CREATOR);
                g9.recycle();
                return bundle2;
            }
        }

        public static n3.InterfaceC3013a f(android.os.IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            return queryLocalInterface instanceof n3.InterfaceC3013a ? (n3.InterfaceC3013a) queryLocalInterface : new n3.InterfaceC3013a.AbstractBinderC0361a.C0362a(iBinder);
        }
    }

    android.os.Bundle Z(android.os.Bundle bundle);
}
