package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class U extends N {

    /* renamed from: c, reason: collision with root package name */
    private final transient M f15412c;

    /* renamed from: d, reason: collision with root package name */
    private final transient Object[] f15413d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f15414e;

    U(M m5, Object[] objArr, int i5, int i6) {
        this.f15412c = m5;
        this.f15413d = objArr;
        this.f15414e = i6;
    }

    @Override // com.google.android.gms.internal.play_billing.G
    final int b(Object[] objArr, int i5) {
        return e().b(objArr, 0);
    }

    @Override // com.google.android.gms.internal.play_billing.G, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f15412c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.N
    final J h() {
        return new T(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return e().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f15414e;
    }
}
