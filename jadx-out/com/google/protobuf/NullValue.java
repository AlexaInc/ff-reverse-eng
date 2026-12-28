package com.google.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
public enum NullValue implements com.google.protobuf.Internal.EnumLite {
    NULL_VALUE(0),
    UNRECOGNIZED(-1);

    public static final int NULL_VALUE_VALUE = 0;
    private static final com.google.protobuf.Internal.EnumLiteMap<com.google.protobuf.NullValue> internalValueMap = new com.google.protobuf.Internal.EnumLiteMap<com.google.protobuf.NullValue>() { // from class: com.google.protobuf.NullValue.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        public com.google.protobuf.NullValue findValueByNumber(int i9) {
            return com.google.protobuf.NullValue.forNumber(i9);
        }
    };
    private final int value;

    private static final class NullValueVerifier implements com.google.protobuf.Internal.EnumVerifier {
        static final com.google.protobuf.Internal.EnumVerifier INSTANCE = new com.google.protobuf.NullValue.NullValueVerifier();

        private NullValueVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i9) {
            return com.google.protobuf.NullValue.forNumber(i9) != null;
        }
    }

    NullValue(int i9) {
        this.value = i9;
    }

    public static com.google.protobuf.NullValue forNumber(int i9) {
        if (i9 != 0) {
            return null;
        }
        return NULL_VALUE;
    }

    public static com.google.protobuf.Internal.EnumLiteMap<com.google.protobuf.NullValue> internalGetValueMap() {
        return internalValueMap;
    }

    public static com.google.protobuf.Internal.EnumVerifier internalGetVerifier() {
        return com.google.protobuf.NullValue.NullValueVerifier.INSTANCE;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new java.lang.IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @java.lang.Deprecated
    public static com.google.protobuf.NullValue valueOf(int i9) {
        return forNumber(i9);
    }
}
