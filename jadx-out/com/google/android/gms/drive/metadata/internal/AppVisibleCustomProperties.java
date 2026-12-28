package com.google.android.gms.drive.metadata.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AppVisibleCustomProperties extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.common.internal.ReflectedParcelable, java.lang.Iterable<com.google.android.gms.drive.metadata.internal.zzc> {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.metadata.internal.AppVisibleCustomProperties> CREATOR = new com.google.android.gms.drive.metadata.internal.a();

    /* renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.drive.metadata.internal.AppVisibleCustomProperties f16214b = new com.google.android.gms.drive.metadata.internal.AppVisibleCustomProperties.a().a();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f16215a;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final java.util.Map f16216a = new java.util.HashMap();

        public final com.google.android.gms.drive.metadata.internal.AppVisibleCustomProperties a() {
            return new com.google.android.gms.drive.metadata.internal.AppVisibleCustomProperties(this.f16216a.values());
        }
    }

    AppVisibleCustomProperties(java.util.Collection collection) {
        z3.AbstractC3519k.l(collection);
        this.f16215a = new java.util.ArrayList(collection);
    }

    public final java.util.Map I2() {
        java.util.HashMap hashMap = new java.util.HashMap(this.f16215a.size());
        for (com.google.android.gms.drive.metadata.internal.zzc zzcVar : this.f16215a) {
            hashMap.put(zzcVar.f16220a, zzcVar.f16221b);
        }
        return j$.util.DesugarCollections.unmodifiableMap(hashMap);
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != com.google.android.gms.drive.metadata.internal.AppVisibleCustomProperties.class) {
            return false;
        }
        return I2().equals(((com.google.android.gms.drive.metadata.internal.AppVisibleCustomProperties) obj).I2());
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(this.f16215a);
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<com.google.android.gms.drive.metadata.internal.zzc> iterator() {
        return this.f16215a.iterator();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.A(parcel, 2, this.f16215a, false);
        A3.b.b(parcel, a9);
    }
}
