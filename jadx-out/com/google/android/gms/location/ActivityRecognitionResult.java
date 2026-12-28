package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ActivityRecognitionResult extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.common.internal.ReflectedParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.location.ActivityRecognitionResult> CREATOR = new p4.p();

    /* renamed from: a, reason: collision with root package name */
    java.util.List f18686a;

    /* renamed from: b, reason: collision with root package name */
    long f18687b;

    /* renamed from: c, reason: collision with root package name */
    long f18688c;

    /* renamed from: d, reason: collision with root package name */
    int f18689d;

    /* renamed from: e, reason: collision with root package name */
    android.os.Bundle f18690e;

    public ActivityRecognitionResult(java.util.List list, long j9, long j10, int i9, android.os.Bundle bundle) {
        z3.AbstractC3519k.b(list != null && list.size() > 0, "Must have at least 1 detected activity");
        z3.AbstractC3519k.b(j9 > 0 && j10 > 0, "Must set times");
        this.f18686a = list;
        this.f18687b = j9;
        this.f18688c = j10;
        this.f18689d = i9;
        this.f18690e = bundle;
    }

    private static boolean I2(android.os.Bundle bundle, android.os.Bundle bundle2) {
        int length;
        if (bundle == null) {
            return bundle2 == null;
        }
        if (bundle2 == null || bundle.size() != bundle2.size()) {
            return false;
        }
        for (java.lang.String str : bundle.keySet()) {
            if (!bundle2.containsKey(str)) {
                return false;
            }
            java.lang.Object obj = bundle.get(str);
            java.lang.Object obj2 = bundle2.get(str);
            if (obj == null) {
                if (obj2 != null) {
                    return false;
                }
            } else if (obj instanceof android.os.Bundle) {
                if (!I2(bundle.getBundle(str), bundle2.getBundle(str))) {
                    return false;
                }
            } else {
                if (obj.getClass().isArray()) {
                    if (obj2 != null && obj2.getClass().isArray() && (length = java.lang.reflect.Array.getLength(obj)) == java.lang.reflect.Array.getLength(obj2)) {
                        for (int i9 = 0; i9 < length; i9++) {
                            if (z3.AbstractC3517i.a(java.lang.reflect.Array.get(obj, i9), java.lang.reflect.Array.get(obj2, i9))) {
                            }
                        }
                    }
                    return false;
                }
                if (!obj.equals(obj2)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            com.google.android.gms.location.ActivityRecognitionResult activityRecognitionResult = (com.google.android.gms.location.ActivityRecognitionResult) obj;
            if (this.f18687b == activityRecognitionResult.f18687b && this.f18688c == activityRecognitionResult.f18688c && this.f18689d == activityRecognitionResult.f18689d && z3.AbstractC3517i.a(this.f18686a, activityRecognitionResult.f18686a) && I2(this.f18690e, activityRecognitionResult.f18690e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Long.valueOf(this.f18687b), java.lang.Long.valueOf(this.f18688c), java.lang.Integer.valueOf(this.f18689d), this.f18686a, this.f18690e);
    }

    public java.lang.String toString() {
        java.lang.String valueOf = java.lang.String.valueOf(this.f18686a);
        long j9 = this.f18687b;
        long j10 = this.f18688c;
        java.lang.StringBuilder sb = new java.lang.StringBuilder(valueOf.length() + 124);
        sb.append("ActivityRecognitionResult [probableActivities=");
        sb.append(valueOf);
        sb.append(", timeMillis=");
        sb.append(j9);
        sb.append(", elapsedRealtimeMillis=");
        sb.append(j10);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.A(parcel, 1, this.f18686a, false);
        A3.b.r(parcel, 2, this.f18687b);
        A3.b.r(parcel, 3, this.f18688c);
        A3.b.n(parcel, 4, this.f18689d);
        A3.b.f(parcel, 5, this.f18690e, false);
        A3.b.b(parcel, a9);
    }
}
