package com.google.android.gms.location;

import java.util.Comparator;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class k implements Comparator {
    k() {
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        DetectedActivity detectedActivity = (DetectedActivity) obj;
        DetectedActivity detectedActivity2 = (DetectedActivity) obj2;
        AbstractC2546k.l(detectedActivity);
        AbstractC2546k.l(detectedActivity2);
        int compareTo = Integer.valueOf(detectedActivity2.I2()).compareTo(Integer.valueOf(detectedActivity.I2()));
        return compareTo == 0 ? Integer.valueOf(detectedActivity.getType()).compareTo(Integer.valueOf(detectedActivity2.getType())) : compareTo;
    }
}
