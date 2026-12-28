package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.z, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C0834z implements androidx.datastore.preferences.protobuf.InterfaceC0833y {
    C0834z() {
    }

    static androidx.datastore.preferences.protobuf.AbstractC0829u.b d(java.lang.Object obj, long j9) {
        return (androidx.datastore.preferences.protobuf.AbstractC0829u.b) androidx.datastore.preferences.protobuf.i0.z(obj, j9);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0833y
    public void a(java.lang.Object obj, java.lang.Object obj2, long j9) {
        androidx.datastore.preferences.protobuf.AbstractC0829u.b d9 = d(obj, j9);
        androidx.datastore.preferences.protobuf.AbstractC0829u.b d10 = d(obj2, j9);
        int size = d9.size();
        int size2 = d10.size();
        if (size > 0 && size2 > 0) {
            if (!d9.isModifiable()) {
                d9 = d9.mutableCopyWithCapacity(size2 + size);
            }
            d9.addAll(d10);
        }
        if (size > 0) {
            d10 = d9;
        }
        androidx.datastore.preferences.protobuf.i0.O(obj, j9, d10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0833y
    public void b(java.lang.Object obj, long j9) {
        d(obj, j9).makeImmutable();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0833y
    public java.util.List c(java.lang.Object obj, long j9) {
        androidx.datastore.preferences.protobuf.AbstractC0829u.b d9 = d(obj, j9);
        if (d9.isModifiable()) {
            return d9;
        }
        int size = d9.size();
        androidx.datastore.preferences.protobuf.AbstractC0829u.b mutableCopyWithCapacity = d9.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
        androidx.datastore.preferences.protobuf.i0.O(obj, j9, mutableCopyWithCapacity);
        return mutableCopyWithCapacity;
    }
}
