package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
final class j implements java.util.Comparator {
    j() {
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(java.lang.Object obj, java.lang.Object obj2) {
        com.google.android.gms.location.ActivityTransition activityTransition = (com.google.android.gms.location.ActivityTransition) obj;
        com.google.android.gms.location.ActivityTransition activityTransition2 = (com.google.android.gms.location.ActivityTransition) obj2;
        z3.AbstractC3519k.l(activityTransition);
        z3.AbstractC3519k.l(activityTransition2);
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
