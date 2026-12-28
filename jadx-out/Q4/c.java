package Q4;

/* loaded from: /home/user/ff_apk/classes.dex */
public interface c extends android.os.IInterface {

    public static abstract class a extends m4.AbstractBinderC2935b implements Q4.c {
        public a() {
            super("com.google.android.play.agesignals.protocol.IAgeSignalsServiceCallback");
        }

        @Override // m4.AbstractBinderC2935b
        protected boolean f(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10) {
            if (i9 == 1) {
                android.os.Bundle bundle = (android.os.Bundle) m4.AbstractC2936c.a(parcel, android.os.Bundle.CREATOR);
                m4.AbstractC2936c.b(parcel);
                b0(bundle);
            } else {
                if (i9 != 3) {
                    return false;
                }
                android.os.Bundle bundle2 = (android.os.Bundle) m4.AbstractC2936c.a(parcel, android.os.Bundle.CREATOR);
                m4.AbstractC2936c.b(parcel);
                h(bundle2);
            }
            return true;
        }
    }

    void b0(android.os.Bundle bundle);

    void h(android.os.Bundle bundle);
}
