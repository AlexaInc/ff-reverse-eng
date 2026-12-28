package com.google.protobuf;

@com.google.protobuf.CheckReturnValue
/* loaded from: /home/user/ff_apk/classes3.dex */
class MapFieldSchemaLite implements com.google.protobuf.MapFieldSchema {
    MapFieldSchemaLite() {
    }

    private static <K, V> int getSerializedSizeLite(int i9, java.lang.Object obj, java.lang.Object obj2) {
        com.google.protobuf.MapFieldLite mapFieldLite = (com.google.protobuf.MapFieldLite) obj;
        com.google.protobuf.MapEntryLite mapEntryLite = (com.google.protobuf.MapEntryLite) obj2;
        int i10 = 0;
        if (mapFieldLite.isEmpty()) {
            return 0;
        }
        for (java.util.Map.Entry<K, V> entry : mapFieldLite.entrySet()) {
            i10 += mapEntryLite.computeMessageSize(i9, entry.getKey(), entry.getValue());
        }
        return i10;
    }

    private static <K, V> com.google.protobuf.MapFieldLite<K, V> mergeFromLite(java.lang.Object obj, java.lang.Object obj2) {
        com.google.protobuf.MapFieldLite<K, V> mapFieldLite = (com.google.protobuf.MapFieldLite) obj;
        com.google.protobuf.MapFieldLite<K, V> mapFieldLite2 = (com.google.protobuf.MapFieldLite) obj2;
        if (!mapFieldLite2.isEmpty()) {
            if (!mapFieldLite.isMutable()) {
                mapFieldLite = mapFieldLite.mutableCopy();
            }
            mapFieldLite.mergeFrom(mapFieldLite2);
        }
        return mapFieldLite;
    }

    @Override // com.google.protobuf.MapFieldSchema
    public java.util.Map<?, ?> forMapData(java.lang.Object obj) {
        return (com.google.protobuf.MapFieldLite) obj;
    }

    @Override // com.google.protobuf.MapFieldSchema
    public com.google.protobuf.MapEntryLite.Metadata<?, ?> forMapMetadata(java.lang.Object obj) {
        return ((com.google.protobuf.MapEntryLite) obj).getMetadata();
    }

    @Override // com.google.protobuf.MapFieldSchema
    public java.util.Map<?, ?> forMutableMapData(java.lang.Object obj) {
        return (com.google.protobuf.MapFieldLite) obj;
    }

    @Override // com.google.protobuf.MapFieldSchema
    public int getSerializedSize(int i9, java.lang.Object obj, java.lang.Object obj2) {
        return getSerializedSizeLite(i9, obj, obj2);
    }

    @Override // com.google.protobuf.MapFieldSchema
    public boolean isImmutable(java.lang.Object obj) {
        return !((com.google.protobuf.MapFieldLite) obj).isMutable();
    }

    @Override // com.google.protobuf.MapFieldSchema
    public java.lang.Object mergeFrom(java.lang.Object obj, java.lang.Object obj2) {
        return mergeFromLite(obj, obj2);
    }

    @Override // com.google.protobuf.MapFieldSchema
    public java.lang.Object newMapField(java.lang.Object obj) {
        return com.google.protobuf.MapFieldLite.emptyMapField().mutableCopy();
    }

    @Override // com.google.protobuf.MapFieldSchema
    public java.lang.Object toImmutable(java.lang.Object obj) {
        ((com.google.protobuf.MapFieldLite) obj).makeImmutable();
        return obj;
    }
}
