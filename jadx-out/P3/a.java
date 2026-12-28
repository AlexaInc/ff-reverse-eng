package P3;

/* loaded from: /home/user/ff_apk/classes.dex */
public interface a extends android.os.IInterface {

    /* renamed from: P3.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0061a extends f4.n implements P3.a {
        public AbstractBinderC0061a() {
            super("com.google.android.gms.dynamic.IObjectWrapper");
        }

        public static P3.a g(android.os.IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            return queryLocalInterface instanceof P3.a ? (P3.a) queryLocalInterface : new P3.c(iBinder);
        }
    }
}
