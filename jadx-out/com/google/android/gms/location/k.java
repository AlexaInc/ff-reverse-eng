package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
final class k implements java.util.Comparator {
    k() {
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(java.lang.Object obj, java.lang.Object obj2) {
        com.google.android.gms.location.DetectedActivity detectedActivity = (com.google.android.gms.location.DetectedActivity) obj;
        com.google.android.gms.location.DetectedActivity detectedActivity2 = (com.google.android.gms.location.DetectedActivity) obj2;
        z3.AbstractC3519k.l(detectedActivity);
        z3.AbstractC3519k.l(detectedActivity2);
        int compareTo = java.lang.Integer.valueOf(detectedActivity2.I2()).compareTo(java.lang.Integer.valueOf(detectedActivity.I2()));
        return compareTo == 0 ? java.lang.Integer.valueOf(detectedActivity.getType()).compareTo(java.lang.Integer.valueOf(detectedActivity2.getType())) : compareTo;
    }
}
