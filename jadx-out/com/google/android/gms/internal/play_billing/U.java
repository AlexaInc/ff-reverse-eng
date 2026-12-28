package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
final class U extends com.google.android.gms.internal.play_billing.N {

    /* renamed from: c, reason: collision with root package name */
    private final transient com.google.android.gms.internal.play_billing.M f18495c;

    /* renamed from: d, reason: collision with root package name */
    private final transient java.lang.Object[] f18496d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f18497e;

    U(com.google.android.gms.internal.play_billing.M m9, java.lang.Object[] objArr, int i9, int i10) {
        this.f18495c = m9;
        this.f18496d = objArr;
        this.f18497e = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.G
    final int b(java.lang.Object[] objArr, int i9) {
        return e().b(objArr, 0);
    }

    @Override // com.google.android.gms.internal.play_billing.G, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(java.lang.Object obj) {
        if (obj instanceof java.util.Map.Entry) {
            java.util.Map.Entry entry = (java.util.Map.Entry) obj;
            java.lang.Object key = entry.getKey();
            java.lang.Object value = entry.getValue();
            if (value != null && value.equals(this.f18495c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.N
    final com.google.android.gms.internal.play_billing.J h() {
        return new com.google.android.gms.internal.play_billing.T(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ java.util.Iterator iterator() {
        return e().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f18497e;
    }
}
