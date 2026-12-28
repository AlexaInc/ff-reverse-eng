package com.google.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
public enum Syntax implements com.google.protobuf.Internal.EnumLite {
    SYNTAX_PROTO2(0),
    SYNTAX_PROTO3(1),
    UNRECOGNIZED(-1);

    public static final int SYNTAX_PROTO2_VALUE = 0;
    public static final int SYNTAX_PROTO3_VALUE = 1;
    private static final com.google.protobuf.Internal.EnumLiteMap<com.google.protobuf.Syntax> internalValueMap = new com.google.protobuf.Internal.EnumLiteMap<com.google.protobuf.Syntax>() { // from class: com.google.protobuf.Syntax.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        public com.google.protobuf.Syntax findValueByNumber(int i9) {
            return com.google.protobuf.Syntax.forNumber(i9);
        }
    };
    private final int value;

    private static final class SyntaxVerifier implements com.google.protobuf.Internal.EnumVerifier {
        static final com.google.protobuf.Internal.EnumVerifier INSTANCE = new com.google.protobuf.Syntax.SyntaxVerifier();

        private SyntaxVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i9) {
            return com.google.protobuf.Syntax.forNumber(i9) != null;
        }
    }

    Syntax(int i9) {
        this.value = i9;
    }

    public static com.google.protobuf.Syntax forNumber(int i9) {
        if (i9 == 0) {
            return SYNTAX_PROTO2;
        }
        if (i9 != 1) {
            return null;
        }
        return SYNTAX_PROTO3;
    }

    public static com.google.protobuf.Internal.EnumLiteMap<com.google.protobuf.Syntax> internalGetValueMap() {
        return internalValueMap;
    }

    public static com.google.protobuf.Internal.EnumVerifier internalGetVerifier() {
        return com.google.protobuf.Syntax.SyntaxVerifier.INSTANCE;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new java.lang.IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @java.lang.Deprecated
    public static com.google.protobuf.Syntax valueOf(int i9) {
        return forNumber(i9);
    }
}
