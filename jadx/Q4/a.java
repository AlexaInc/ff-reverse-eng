package Q4;

import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import m4.AbstractBinderC2173b;
import m4.AbstractC2174c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface a extends IInterface {

    /* renamed from: Q4.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0040a extends AbstractBinderC2173b implements a {
        public AbstractBinderC0040a() {
            super("com.google.android.play.agesignals.protocol.IAgeSignalsAccessCallback");
        }

        @Override // m4.AbstractBinderC2173b
        protected boolean f(int i5, Parcel parcel, Parcel parcel2, int i6) {
            if (i5 == 1) {
                Bundle bundle = (Bundle) AbstractC2174c.a(parcel, Bundle.CREATOR);
                AbstractC2174c.b(parcel);
                S(bundle);
            } else {
                if (i5 != 2) {
                    return false;
                }
                Bundle bundle2 = (Bundle) AbstractC2174c.a(parcel, Bundle.CREATOR);
                AbstractC2174c.b(parcel);
                h(bundle2);
            }
            return true;
        }
    }

    void S(Bundle bundle);

    void h(Bundle bundle);
}
