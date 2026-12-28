package com.google.android.gms.drive.metadata.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AppVisibleCustomProperties extends AbstractSafeParcelable implements ReflectedParcelable, Iterable<zzc> {
    public static final Parcelable.Creator<AppVisibleCustomProperties> CREATOR = new com.google.android.gms.drive.metadata.internal.a();

    /* renamed from: b, reason: collision with root package name */
    public static final AppVisibleCustomProperties f13131b = new a().a();

    /* renamed from: a, reason: collision with root package name */
    private final List f13132a;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final Map f13133a = new HashMap();

        public final AppVisibleCustomProperties a() {
            return new AppVisibleCustomProperties(this.f13133a.values());
        }
    }

    AppVisibleCustomProperties(Collection collection) {
        AbstractC2546k.l(collection);
        this.f13132a = new ArrayList(collection);
    }

    public final Map I2() {
        HashMap hashMap = new HashMap(this.f13132a.size());
        for (zzc zzcVar : this.f13132a) {
            hashMap.put(zzcVar.f13137a, zzcVar.f13138b);
        }
        return DesugarCollections.unmodifiableMap(hashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != AppVisibleCustomProperties.class) {
            return false;
        }
        return I2().equals(((AppVisibleCustomProperties) obj).I2());
    }

    public final int hashCode() {
        return AbstractC2544i.b(this.f13132a);
    }

    @Override // java.lang.Iterable
    public final Iterator<zzc> iterator() {
        return this.f13132a.iterator();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.A(parcel, 2, this.f13132a, false);
        A3.b.b(parcel, a5);
    }
}
