package com.google.android.gms.drive.metadata.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class MetadataBundle extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.common.internal.ReflectedParcelable {

    /* renamed from: a, reason: collision with root package name */
    private final android.os.Bundle f16218a;

    /* renamed from: b, reason: collision with root package name */
    private static final z3.C3513e f16217b = new z3.C3513e("MetadataBundle", "");
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.metadata.internal.MetadataBundle> CREATOR = new com.google.android.gms.drive.metadata.internal.b();

    MetadataBundle(android.os.Bundle bundle) {
        int i9 = 0;
        android.os.Bundle bundle2 = (android.os.Bundle) z3.AbstractC3519k.l(bundle);
        this.f16218a = bundle2;
        bundle2.setClassLoader(com.google.android.gms.drive.metadata.internal.MetadataBundle.class.getClassLoader());
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.String str : bundle2.keySet()) {
            if (M3.d.c(str) == null) {
                arrayList.add(str);
                f16217b.i("MetadataBundle", "Ignored unknown metadata field in bundle: %s", str);
            }
        }
        int size = arrayList.size();
        while (i9 < size) {
            java.lang.Object obj = arrayList.get(i9);
            i9++;
            this.f16218a.remove((java.lang.String) obj);
        }
    }

    public final java.lang.Object I2(L3.a aVar) {
        return aVar.a(this.f16218a);
    }

    public final java.util.Set J2() {
        java.util.HashSet hashSet = new java.util.HashSet();
        java.util.Iterator<java.lang.String> it = this.f16218a.keySet().iterator();
        while (it.hasNext()) {
            hashSet.add(M3.d.c(it.next()));
        }
        return hashSet;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != com.google.android.gms.drive.metadata.internal.MetadataBundle.class) {
            return false;
        }
        com.google.android.gms.drive.metadata.internal.MetadataBundle metadataBundle = (com.google.android.gms.drive.metadata.internal.MetadataBundle) obj;
        java.util.Set<java.lang.String> keySet = this.f16218a.keySet();
        if (!keySet.equals(metadataBundle.f16218a.keySet())) {
            return false;
        }
        for (java.lang.String str : keySet) {
            if (!z3.AbstractC3517i.a(this.f16218a.get(str), metadataBundle.f16218a.get(str))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        java.util.Iterator<java.lang.String> it = this.f16218a.keySet().iterator();
        int i9 = 1;
        while (it.hasNext()) {
            i9 = (i9 * 31) + this.f16218a.get(it.next()).hashCode();
        }
        return i9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.f(parcel, 2, this.f16218a, false);
        A3.b.b(parcel, a9);
    }
}
