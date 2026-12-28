package com.google.crypto.tink.shaded.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
class K implements com.google.crypto.tink.shaded.protobuf.J {
    K() {
    }

    private static int a(int i9, java.lang.Object obj, java.lang.Object obj2) {
        com.google.crypto.tink.shaded.protobuf.I i10 = (com.google.crypto.tink.shaded.protobuf.I) obj;
        android.support.v4.media.session.b.a(obj2);
        if (i10.isEmpty()) {
            return 0;
        }
        java.util.Iterator it = i10.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        java.util.Map.Entry entry = (java.util.Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }

    private static com.google.crypto.tink.shaded.protobuf.I b(java.lang.Object obj, java.lang.Object obj2) {
        com.google.crypto.tink.shaded.protobuf.I i9 = (com.google.crypto.tink.shaded.protobuf.I) obj;
        com.google.crypto.tink.shaded.protobuf.I i10 = (com.google.crypto.tink.shaded.protobuf.I) obj2;
        if (!i10.isEmpty()) {
            if (!i9.p()) {
                i9 = i9.t();
            }
            i9.s(i10);
        }
        return i9;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.J
    public java.util.Map forMapData(java.lang.Object obj) {
        return (com.google.crypto.tink.shaded.protobuf.I) obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.J
    public com.google.crypto.tink.shaded.protobuf.H.a forMapMetadata(java.lang.Object obj) {
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.J
    public java.util.Map forMutableMapData(java.lang.Object obj) {
        return (com.google.crypto.tink.shaded.protobuf.I) obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.J
    public int getSerializedSize(int i9, java.lang.Object obj, java.lang.Object obj2) {
        return a(i9, obj, obj2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.J
    public boolean isImmutable(java.lang.Object obj) {
        return !((com.google.crypto.tink.shaded.protobuf.I) obj).p();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.J
    public java.lang.Object mergeFrom(java.lang.Object obj, java.lang.Object obj2) {
        return b(obj, obj2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.J
    public java.lang.Object newMapField(java.lang.Object obj) {
        return com.google.crypto.tink.shaded.protobuf.I.g().t();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.J
    public java.lang.Object toImmutable(java.lang.Object obj) {
        ((com.google.crypto.tink.shaded.protobuf.I) obj).q();
        return obj;
    }
}
