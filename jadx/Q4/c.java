package Q4;

import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import m4.AbstractBinderC2173b;
import m4.AbstractC2174c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface c extends IInterface {

    public static abstract class a extends AbstractBinderC2173b implements c {
        public a() {
            super("com.google.android.play.agesignals.protocol.IAgeSignalsServiceCallback");
        }

        @Override // m4.AbstractBinderC2173b
        protected boolean f(int i5, Parcel parcel, Parcel parcel2, int i6) {
            if (i5 == 1) {
                Bundle bundle = (Bundle) AbstractC2174c.a(parcel, Bundle.CREATOR);
                AbstractC2174c.b(parcel);
                b0(bundle);
            } else {
                if (i5 != 3) {
                    return false;
                }
                Bundle bundle2 = (Bundle) AbstractC2174c.a(parcel, Bundle.CREATOR);
                AbstractC2174c.b(parcel);
                h(bundle2);
            }
            return true;
        }
    }

    void b0(Bundle bundle);

    void h(Bundle bundle);
}
