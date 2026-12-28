package Q4;

/* loaded from: /home/user/ff_apk/classes.dex */
public interface b extends android.os.IInterface {

    public static abstract class a extends m4.AbstractBinderC2935b implements Q4.b {

        /* renamed from: Q4.b$a$a, reason: collision with other inner class name */
        public static class C0064a extends m4.AbstractC2934a implements Q4.b {
            C0064a(android.os.IBinder iBinder) {
                super(iBinder, "com.google.android.play.agesignals.protocol.IAgeSignalsService");
            }

            @Override // Q4.b
            public void T(java.lang.String str, android.os.Bundle bundle, Q4.c cVar) {
                android.os.Parcel f9 = f();
                f9.writeString(str);
                m4.AbstractC2936c.c(f9, bundle);
                m4.AbstractC2936c.d(f9, cVar);
                g(1, f9);
            }

            @Override // Q4.b
            public void r1(java.lang.String str, android.os.Bundle bundle, Q4.a aVar) {
                android.os.Parcel f9 = f();
                f9.writeString(str);
                m4.AbstractC2936c.c(f9, bundle);
                m4.AbstractC2936c.d(f9, aVar);
                g(2, f9);
            }
        }

        public static Q4.b g(android.os.IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.agesignals.protocol.IAgeSignalsService");
            return queryLocalInterface instanceof Q4.b ? (Q4.b) queryLocalInterface : new Q4.b.a.C0064a(iBinder);
        }
    }

    void T(java.lang.String str, android.os.Bundle bundle, Q4.c cVar);

    void r1(java.lang.String str, android.os.Bundle bundle, Q4.a aVar);
}
