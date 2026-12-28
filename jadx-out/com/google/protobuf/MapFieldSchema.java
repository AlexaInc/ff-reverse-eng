package com.google.protobuf;

@com.google.protobuf.CheckReturnValue
/* loaded from: /home/user/ff_apk/classes3.dex */
interface MapFieldSchema {
    java.util.Map<?, ?> forMapData(java.lang.Object obj);

    com.google.protobuf.MapEntryLite.Metadata<?, ?> forMapMetadata(java.lang.Object obj);

    java.util.Map<?, ?> forMutableMapData(java.lang.Object obj);

    int getSerializedSize(int i9, java.lang.Object obj, java.lang.Object obj2);

    boolean isImmutable(java.lang.Object obj);

    @com.google.protobuf.CanIgnoreReturnValue
    java.lang.Object mergeFrom(java.lang.Object obj, java.lang.Object obj2);

    java.lang.Object newMapField(java.lang.Object obj);

    java.lang.Object toImmutable(java.lang.Object obj);
}
