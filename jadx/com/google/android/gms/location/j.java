package com.google.android.gms.location;

import java.util.Comparator;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class j implements Comparator {
    j() {
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        ActivityTransition activityTransition = (ActivityTransition) obj;
        ActivityTransition activityTransition2 = (ActivityTransition) obj2;
        AbstractC2546k.l(activityTransition);
        AbstractC2546k.l(activityTransition2);
        int I22 = activityTransition.I2();
        int I23 = activityTransition2.I2();
        if (I22 != I23) {
            return I22 >= I23 ? 1 : -1;
        }
        int J22 = activityTransition.J2();
        int J23 = activityTransition2.J2();
        if (J22 == J23) {
            return 0;
        }
        return J22 < J23 ? -1 : 1;
    }
}
