package com.google.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class Value extends com.google.protobuf.GeneratedMessageLite<com.google.protobuf.Value, com.google.protobuf.Value.Builder> implements com.google.protobuf.ValueOrBuilder {
    public static final int BOOL_VALUE_FIELD_NUMBER = 4;
    private static final com.google.protobuf.Value DEFAULT_INSTANCE;
    public static final int LIST_VALUE_FIELD_NUMBER = 6;
    public static final int NULL_VALUE_FIELD_NUMBER = 1;
    public static final int NUMBER_VALUE_FIELD_NUMBER = 2;
    private static volatile com.google.protobuf.Parser<com.google.protobuf.Value> PARSER = null;
    public static final int STRING_VALUE_FIELD_NUMBER = 3;
    public static final int STRUCT_VALUE_FIELD_NUMBER = 5;
    private int kindCase_ = 0;
    private java.lang.Object kind_;

    /* renamed from: com.google.protobuf.Value$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[com.google.protobuf.GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[com.google.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[com.google.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[com.google.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[com.google.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[com.google.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[com.google.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[com.google.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
        }
    }

    public static final class Builder extends com.google.protobuf.GeneratedMessageLite.Builder<com.google.protobuf.Value, com.google.protobuf.Value.Builder> implements com.google.protobuf.ValueOrBuilder {
        /* synthetic */ Builder(com.google.protobuf.Value.AnonymousClass1 anonymousClass1) {
            this();
        }

        public com.google.protobuf.Value.Builder clearBoolValue() {
            copyOnWrite();
            ((com.google.protobuf.Value) this.instance).clearBoolValue();
            return this;
        }

        public com.google.protobuf.Value.Builder clearKind() {
            copyOnWrite();
            ((com.google.protobuf.Value) this.instance).clearKind();
            return this;
        }

        public com.google.protobuf.Value.Builder clearListValue() {
            copyOnWrite();
            ((com.google.protobuf.Value) this.instance).clearListValue();
            return this;
        }

        public com.google.protobuf.Value.Builder clearNullValue() {
            copyOnWrite();
            ((com.google.protobuf.Value) this.instance).clearNullValue();
            return this;
        }

        public com.google.protobuf.Value.Builder clearNumberValue() {
            copyOnWrite();
            ((com.google.protobuf.Value) this.instance).clearNumberValue();
            return this;
        }

        public com.google.protobuf.Value.Builder clearStringValue() {
            copyOnWrite();
            ((com.google.protobuf.Value) this.instance).clearStringValue();
            return this;
        }

        public com.google.protobuf.Value.Builder clearStructValue() {
            copyOnWrite();
            ((com.google.protobuf.Value) this.instance).clearStructValue();
            return this;
        }

        @Override // com.google.protobuf.ValueOrBuilder
        public boolean getBoolValue() {
            return ((com.google.protobuf.Value) this.instance).getBoolValue();
        }

        @Override // com.google.protobuf.ValueOrBuilder
        public com.google.protobuf.Value.KindCase getKindCase() {
            return ((com.google.protobuf.Value) this.instance).getKindCase();
        }

        @Override // com.google.protobuf.ValueOrBuilder
        public com.google.protobuf.ListValue getListValue() {
            return ((com.google.protobuf.Value) this.instance).getListValue();
        }

        @Override // com.google.protobuf.ValueOrBuilder
        public com.google.protobuf.NullValue getNullValue() {
            return ((com.google.protobuf.Value) this.instance).getNullValue();
        }

        @Override // com.google.protobuf.ValueOrBuilder
        public int getNullValueValue() {
            return ((com.google.protobuf.Value) this.instance).getNullValueValue();
        }

        @Override // com.google.protobuf.ValueOrBuilder
        public double getNumberValue() {
            return ((com.google.protobuf.Value) this.instance).getNumberValue();
        }

        @Override // com.google.protobuf.ValueOrBuilder
        public java.lang.String getStringValue() {
            return ((com.google.protobuf.Value) this.instance).getStringValue();
        }

        @Override // com.google.protobuf.ValueOrBuilder
        public com.google.protobuf.ByteString getStringValueBytes() {
            return ((com.google.protobuf.Value) this.instance).getStringValueBytes();
        }

        @Override // com.google.protobuf.ValueOrBuilder
        public com.google.protobuf.Struct getStructValue() {
            return ((com.google.protobuf.Value) this.instance).getStructValue();
        }

        @Override // com.google.protobuf.ValueOrBuilder
        public boolean hasBoolValue() {
            return ((com.google.protobuf.Value) this.instance).hasBoolValue();
        }

        @Override // com.google.protobuf.ValueOrBuilder
        public boolean hasListValue() {
            return ((com.google.protobuf.Value) this.instance).hasListValue();
        }

        @Override // com.google.protobuf.ValueOrBuilder
        public boolean hasNullValue() {
            return ((com.google.protobuf.Value) this.instance).hasNullValue();
        }

        @Override // com.google.protobuf.ValueOrBuilder
        public boolean hasNumberValue() {
            return ((com.google.protobuf.Value) this.instance).hasNumberValue();
        }

        @Override // com.google.protobuf.ValueOrBuilder
        public boolean hasStringValue() {
            return ((com.google.protobuf.Value) this.instance).hasStringValue();
        }

        @Override // com.google.protobuf.ValueOrBuilder
        public boolean hasStructValue() {
            return ((com.google.protobuf.Value) this.instance).hasStructValue();
        }

        public com.google.protobuf.Value.Builder mergeListValue(com.google.protobuf.ListValue listValue) {
            copyOnWrite();
            ((com.google.protobuf.Value) this.instance).mergeListValue(listValue);
            return this;
        }

        public com.google.protobuf.Value.Builder mergeStructValue(com.google.protobuf.Struct struct) {
            copyOnWrite();
            ((com.google.protobuf.Value) this.instance).mergeStructValue(struct);
            return this;
        }

        public com.google.protobuf.Value.Builder setBoolValue(boolean z9) {
            copyOnWrite();
            ((com.google.protobuf.Value) this.instance).setBoolValue(z9);
            return this;
        }

        public com.google.protobuf.Value.Builder setListValue(com.google.protobuf.ListValue listValue) {
            copyOnWrite();
            ((com.google.protobuf.Value) this.instance).setListValue(listValue);
            return this;
        }

        public com.google.protobuf.Value.Builder setNullValue(com.google.protobuf.NullValue nullValue) {
            copyOnWrite();
            ((com.google.protobuf.Value) this.instance).setNullValue(nullValue);
            return this;
        }

        public com.google.protobuf.Value.Builder setNullValueValue(int i9) {
            copyOnWrite();
            ((com.google.protobuf.Value) this.instance).setNullValueValue(i9);
            return this;
        }

        public com.google.protobuf.Value.Builder setNumberValue(double d9) {
            copyOnWrite();
            ((com.google.protobuf.Value) this.instance).setNumberValue(d9);
            return this;
        }

        public com.google.protobuf.Value.Builder setStringValue(java.lang.String str) {
            copyOnWrite();
            ((com.google.protobuf.Value) this.instance).setStringValue(str);
            return this;
        }

        public com.google.protobuf.Value.Builder setStringValueBytes(com.google.protobuf.ByteString byteString) {
            copyOnWrite();
            ((com.google.protobuf.Value) this.instance).setStringValueBytes(byteString);
            return this;
        }

        public com.google.protobuf.Value.Builder setStructValue(com.google.protobuf.Struct struct) {
            copyOnWrite();
            ((com.google.protobuf.Value) this.instance).setStructValue(struct);
            return this;
        }

        private Builder() {
            super(com.google.protobuf.Value.DEFAULT_INSTANCE);
        }

        public com.google.protobuf.Value.Builder setListValue(com.google.protobuf.ListValue.Builder builder) {
            copyOnWrite();
            ((com.google.protobuf.Value) this.instance).setListValue(builder.build());
            return this;
        }

        public com.google.protobuf.Value.Builder setStructValue(com.google.protobuf.Struct.Builder builder) {
            copyOnWrite();
            ((com.google.protobuf.Value) this.instance).setStructValue(builder.build());
            return this;
        }
    }

    public enum KindCase {
        NULL_VALUE(1),
        NUMBER_VALUE(2),
        STRING_VALUE(3),
        BOOL_VALUE(4),
        STRUCT_VALUE(5),
        LIST_VALUE(6),
        KIND_NOT_SET(0);

        private final int value;

        KindCase(int i9) {
            this.value = i9;
        }

        public static com.google.protobuf.Value.KindCase forNumber(int i9) {
            switch (i9) {
                case 0:
                    return KIND_NOT_SET;
                case 1:
                    return NULL_VALUE;
                case 2:
                    return NUMBER_VALUE;
                case 3:
                    return STRING_VALUE;
                case 4:
                    return BOOL_VALUE;
                case 5:
                    return STRUCT_VALUE;
                case 6:
                    return LIST_VALUE;
                default:
                    return null;
            }
        }

        public int getNumber() {
            return this.value;
        }

        @java.lang.Deprecated
        public static com.google.protobuf.Value.KindCase valueOf(int i9) {
            return forNumber(i9);
        }
    }

    static {
        com.google.protobuf.Value value = new com.google.protobuf.Value();
        DEFAULT_INSTANCE = value;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.google.protobuf.Value.class, value);
    }

    private Value() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBoolValue() {
        if (this.kindCase_ == 4) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearKind() {
        this.kindCase_ = 0;
        this.kind_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearListValue() {
        if (this.kindCase_ == 6) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNullValue() {
        if (this.kindCase_ == 1) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNumberValue() {
        if (this.kindCase_ == 2) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStringValue() {
        if (this.kindCase_ == 3) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStructValue() {
        if (this.kindCase_ == 5) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    public static com.google.protobuf.Value getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeListValue(com.google.protobuf.ListValue listValue) {
        listValue.getClass();
        if (this.kindCase_ != 6 || this.kind_ == com.google.protobuf.ListValue.getDefaultInstance()) {
            this.kind_ = listValue;
        } else {
            this.kind_ = com.google.protobuf.ListValue.newBuilder((com.google.protobuf.ListValue) this.kind_).mergeFrom((com.google.protobuf.ListValue.Builder) listValue).buildPartial();
        }
        this.kindCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeStructValue(com.google.protobuf.Struct struct) {
        struct.getClass();
        if (this.kindCase_ != 5 || this.kind_ == com.google.protobuf.Struct.getDefaultInstance()) {
            this.kind_ = struct;
        } else {
            this.kind_ = com.google.protobuf.Struct.newBuilder((com.google.protobuf.Struct) this.kind_).mergeFrom((com.google.protobuf.Struct.Builder) struct).buildPartial();
        }
        this.kindCase_ = 5;
    }

    public static com.google.protobuf.Value.Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static com.google.protobuf.Value parseDelimitedFrom(java.io.InputStream inputStream) throws java.io.IOException {
        return (com.google.protobuf.Value) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static com.google.protobuf.Value parseFrom(java.nio.ByteBuffer byteBuffer) throws com.google.protobuf.InvalidProtocolBufferException {
        return (com.google.protobuf.Value) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static com.google.protobuf.Parser<com.google.protobuf.Value> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBoolValue(boolean z9) {
        this.kindCase_ = 4;
        this.kind_ = java.lang.Boolean.valueOf(z9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setListValue(com.google.protobuf.ListValue listValue) {
        listValue.getClass();
        this.kind_ = listValue;
        this.kindCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNullValue(com.google.protobuf.NullValue nullValue) {
        this.kind_ = java.lang.Integer.valueOf(nullValue.getNumber());
        this.kindCase_ = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNullValueValue(int i9) {
        this.kindCase_ = 1;
        this.kind_ = java.lang.Integer.valueOf(i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNumberValue(double d9) {
        this.kindCase_ = 2;
        this.kind_ = java.lang.Double.valueOf(d9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStringValue(java.lang.String str) {
        str.getClass();
        this.kindCase_ = 3;
        this.kind_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStringValueBytes(com.google.protobuf.ByteString byteString) {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.kind_ = byteString.toStringUtf8();
        this.kindCase_ = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStructValue(com.google.protobuf.Struct struct) {
        struct.getClass();
        this.kind_ = struct;
        this.kindCase_ = 5;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final java.lang.Object dynamicMethod(com.google.protobuf.GeneratedMessageLite.MethodToInvoke methodToInvoke, java.lang.Object obj, java.lang.Object obj2) {
        com.google.protobuf.Parser parser;
        com.google.protobuf.Value.AnonymousClass1 anonymousClass1 = null;
        switch (com.google.protobuf.Value.AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new com.google.protobuf.Value();
            case 2:
                return new com.google.protobuf.Value.Builder(anonymousClass1);
            case 3:
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001?\u0000\u00023\u0000\u0003Ȼ\u0000\u0004:\u0000\u0005<\u0000\u0006<\u0000", new java.lang.Object[]{"kind_", "kindCase_", com.google.protobuf.Struct.class, com.google.protobuf.ListValue.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.Parser<com.google.protobuf.Value> parser2 = PARSER;
                if (parser2 != null) {
                    return parser2;
                }
                synchronized (com.google.protobuf.Value.class) {
                    try {
                        parser = PARSER;
                        if (parser == null) {
                            parser = new com.google.protobuf.GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                            PARSER = parser;
                        }
                    } catch (java.lang.Throwable th) {
                        throw th;
                    }
                }
                return parser;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new java.lang.UnsupportedOperationException();
        }
    }

    @Override // com.google.protobuf.ValueOrBuilder
    public boolean getBoolValue() {
        if (this.kindCase_ == 4) {
            return ((java.lang.Boolean) this.kind_).booleanValue();
        }
        return false;
    }

    @Override // com.google.protobuf.ValueOrBuilder
    public com.google.protobuf.Value.KindCase getKindCase() {
        return com.google.protobuf.Value.KindCase.forNumber(this.kindCase_);
    }

    @Override // com.google.protobuf.ValueOrBuilder
    public com.google.protobuf.ListValue getListValue() {
        return this.kindCase_ == 6 ? (com.google.protobuf.ListValue) this.kind_ : com.google.protobuf.ListValue.getDefaultInstance();
    }

    @Override // com.google.protobuf.ValueOrBuilder
    public com.google.protobuf.NullValue getNullValue() {
        if (this.kindCase_ != 1) {
            return com.google.protobuf.NullValue.NULL_VALUE;
        }
        com.google.protobuf.NullValue forNumber = com.google.protobuf.NullValue.forNumber(((java.lang.Integer) this.kind_).intValue());
        return forNumber == null ? com.google.protobuf.NullValue.UNRECOGNIZED : forNumber;
    }

    @Override // com.google.protobuf.ValueOrBuilder
    public int getNullValueValue() {
        if (this.kindCase_ == 1) {
            return ((java.lang.Integer) this.kind_).intValue();
        }
        return 0;
    }

    @Override // com.google.protobuf.ValueOrBuilder
    public double getNumberValue() {
        if (this.kindCase_ == 2) {
            return ((java.lang.Double) this.kind_).doubleValue();
        }
        return 0.0d;
    }

    @Override // com.google.protobuf.ValueOrBuilder
    public java.lang.String getStringValue() {
        return this.kindCase_ == 3 ? (java.lang.String) this.kind_ : "";
    }

    @Override // com.google.protobuf.ValueOrBuilder
    public com.google.protobuf.ByteString getStringValueBytes() {
        return com.google.protobuf.ByteString.copyFromUtf8(this.kindCase_ == 3 ? (java.lang.String) this.kind_ : "");
    }

    @Override // com.google.protobuf.ValueOrBuilder
    public com.google.protobuf.Struct getStructValue() {
        return this.kindCase_ == 5 ? (com.google.protobuf.Struct) this.kind_ : com.google.protobuf.Struct.getDefaultInstance();
    }

    @Override // com.google.protobuf.ValueOrBuilder
    public boolean hasBoolValue() {
        return this.kindCase_ == 4;
    }

    @Override // com.google.protobuf.ValueOrBuilder
    public boolean hasListValue() {
        return this.kindCase_ == 6;
    }

    @Override // com.google.protobuf.ValueOrBuilder
    public boolean hasNullValue() {
        return this.kindCase_ == 1;
    }

    @Override // com.google.protobuf.ValueOrBuilder
    public boolean hasNumberValue() {
        return this.kindCase_ == 2;
    }

    @Override // com.google.protobuf.ValueOrBuilder
    public boolean hasStringValue() {
        return this.kindCase_ == 3;
    }

    @Override // com.google.protobuf.ValueOrBuilder
    public boolean hasStructValue() {
        return this.kindCase_ == 5;
    }

    public static com.google.protobuf.Value.Builder newBuilder(com.google.protobuf.Value value) {
        return DEFAULT_INSTANCE.createBuilder(value);
    }

    public static com.google.protobuf.Value parseDelimitedFrom(java.io.InputStream inputStream, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException {
        return (com.google.protobuf.Value) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static com.google.protobuf.Value parseFrom(java.nio.ByteBuffer byteBuffer, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws com.google.protobuf.InvalidProtocolBufferException {
        return (com.google.protobuf.Value) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static com.google.protobuf.Value parseFrom(com.google.protobuf.ByteString byteString) throws com.google.protobuf.InvalidProtocolBufferException {
        return (com.google.protobuf.Value) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static com.google.protobuf.Value parseFrom(com.google.protobuf.ByteString byteString, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws com.google.protobuf.InvalidProtocolBufferException {
        return (com.google.protobuf.Value) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static com.google.protobuf.Value parseFrom(byte[] bArr) throws com.google.protobuf.InvalidProtocolBufferException {
        return (com.google.protobuf.Value) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static com.google.protobuf.Value parseFrom(byte[] bArr, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws com.google.protobuf.InvalidProtocolBufferException {
        return (com.google.protobuf.Value) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static com.google.protobuf.Value parseFrom(java.io.InputStream inputStream) throws java.io.IOException {
        return (com.google.protobuf.Value) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static com.google.protobuf.Value parseFrom(java.io.InputStream inputStream, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException {
        return (com.google.protobuf.Value) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static com.google.protobuf.Value parseFrom(com.google.protobuf.CodedInputStream codedInputStream) throws java.io.IOException {
        return (com.google.protobuf.Value) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static com.google.protobuf.Value parseFrom(com.google.protobuf.CodedInputStream codedInputStream, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException {
        return (com.google.protobuf.Value) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
