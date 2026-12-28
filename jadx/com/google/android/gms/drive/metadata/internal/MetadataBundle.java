package com.google.android.gms.drive.metadata.internal;

import M3.d;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import z3.AbstractC2544i;
import z3.AbstractC2546k;
import z3.C2540e;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class MetadataBundle extends AbstractSafeParcelable implements ReflectedParcelable {

    /* renamed from: a, reason: collision with root package name */
    private final Bundle f13135a;

    /* renamed from: b, reason: collision with root package name */
    private static final C2540e f13134b = new C2540e("MetadataBundle", "");
    public static final Parcelable.Creator<MetadataBundle> CREATOR = new b();

    MetadataBundle(Bundle bundle) {
        int i5 = 0;
        Bundle bundle2 = (Bundle) AbstractC2546k.l(bundle);
        this.f13135a = bundle2;
        bundle2.setClassLoader(MetadataBundle.class.getClassLoader());
        ArrayList arrayList = new ArrayList();
        for (String str : bundle2.keySet()) {
            if (d.c(str) == null) {
                arrayList.add(str);
                f13134b.i("MetadataBundle", "Ignored unknown metadata field in bundle: %s", str);
            }
        }
        int size = arrayList.size();
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            this.f13135a.remove((String) obj);
        }
    }

    public final Object I2(L3.a aVar) {
        return aVar.a(this.f13135a);
    }

    public final Set J2() {
        HashSet hashSet = new HashSet();
        Iterator<String> it = this.f13135a.keySet().iterator();
        while (it.hasNext()) {
            hashSet.add(d.c(it.next()));
        }
        return hashSet;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != MetadataBundle.class) {
            return false;
        }
        MetadataBundle metadataBundle = (MetadataBundle) obj;
        Set<String> keySet = this.f13135a.keySet();
        if (!keySet.equals(metadataBundle.f13135a.keySet())) {
            return false;
        }
        for (String str : keySet) {
            if (!AbstractC2544i.a(this.f13135a.get(str), metadataBundle.f13135a.get(str))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        Iterator<String> it = this.f13135a.keySet().iterator();
        int i5 = 1;
        while (it.hasNext()) {
            i5 = (i5 * 31) + this.f13135a.get(it.next()).hashCode();
        }
        return i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.f(parcel, 2, this.f13135a, false);
        A3.b.b(parcel, a5);
    }
}
