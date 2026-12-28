package androidx.datastore.preferences.protobuf;

/* loaded from: /home/user/ff_apk/classes.dex */
final class F implements androidx.datastore.preferences.protobuf.E {
    F() {
    }

    private static int a(int i9, java.lang.Object obj, java.lang.Object obj2) {
        androidx.datastore.preferences.protobuf.D d9 = (androidx.datastore.preferences.protobuf.D) obj;
        androidx.datastore.preferences.protobuf.C c9 = (androidx.datastore.preferences.protobuf.C) obj2;
        int i10 = 0;
        if (d9.isEmpty()) {
            return 0;
        }
        for (java.util.Map.Entry entry : d9.entrySet()) {
            i10 += c9.a(i9, entry.getKey(), entry.getValue());
        }
        return i10;
    }

    private static androidx.datastore.preferences.protobuf.D b(java.lang.Object obj, java.lang.Object obj2) {
        androidx.datastore.preferences.protobuf.D d9 = (androidx.datastore.preferences.protobuf.D) obj;
        androidx.datastore.preferences.protobuf.D d10 = (androidx.datastore.preferences.protobuf.D) obj2;
        if (!d10.isEmpty()) {
            if (!d9.p()) {
                d9 = d9.t();
            }
            d9.s(d10);
        }
        return d9;
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public java.util.Map forMapData(java.lang.Object obj) {
        return (androidx.datastore.preferences.protobuf.D) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public androidx.datastore.preferences.protobuf.C.a forMapMetadata(java.lang.Object obj) {
        return ((androidx.datastore.preferences.protobuf.C) obj).c();
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public java.util.Map forMutableMapData(java.lang.Object obj) {
        return (androidx.datastore.preferences.protobuf.D) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public int getSerializedSize(int i9, java.lang.Object obj, java.lang.Object obj2) {
        return a(i9, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public boolean isImmutable(java.lang.Object obj) {
        return !((androidx.datastore.preferences.protobuf.D) obj).p();
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public java.lang.Object mergeFrom(java.lang.Object obj, java.lang.Object obj2) {
        return b(obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public java.lang.Object newMapField(java.lang.Object obj) {
        return androidx.datastore.preferences.protobuf.D.g().t();
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public java.lang.Object toImmutable(java.lang.Object obj) {
        ((androidx.datastore.preferences.protobuf.D) obj).q();
        return obj;
    }
}
