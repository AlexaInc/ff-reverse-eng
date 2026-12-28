package com.google.protobuf;

@com.google.protobuf.CheckReturnValue
/* loaded from: /home/user/ff_apk/classes3.dex */
final class StructuralMessageInfo implements com.google.protobuf.MessageInfo {
    private final int[] checkInitialized;
    private final com.google.protobuf.MessageLite defaultInstance;
    private final com.google.protobuf.FieldInfo[] fields;
    private final boolean messageSetWireFormat;
    private final com.google.protobuf.ProtoSyntax syntax;

    StructuralMessageInfo(com.google.protobuf.ProtoSyntax protoSyntax, boolean z9, int[] iArr, com.google.protobuf.FieldInfo[] fieldInfoArr, java.lang.Object obj) {
        this.syntax = protoSyntax;
        this.messageSetWireFormat = z9;
        this.checkInitialized = iArr;
        this.fields = fieldInfoArr;
        this.defaultInstance = (com.google.protobuf.MessageLite) com.google.protobuf.Internal.checkNotNull(obj, "defaultInstance");
    }

    public static com.google.protobuf.StructuralMessageInfo.Builder newBuilder() {
        return new com.google.protobuf.StructuralMessageInfo.Builder();
    }

    public int[] getCheckInitialized() {
        return this.checkInitialized;
    }

    @Override // com.google.protobuf.MessageInfo
    public com.google.protobuf.MessageLite getDefaultInstance() {
        return this.defaultInstance;
    }

    public com.google.protobuf.FieldInfo[] getFields() {
        return this.fields;
    }

    @Override // com.google.protobuf.MessageInfo
    public com.google.protobuf.ProtoSyntax getSyntax() {
        return this.syntax;
    }

    @Override // com.google.protobuf.MessageInfo
    public boolean isMessageSetWireFormat() {
        return this.messageSetWireFormat;
    }

    public static com.google.protobuf.StructuralMessageInfo.Builder newBuilder(int i9) {
        return new com.google.protobuf.StructuralMessageInfo.Builder(i9);
    }

    public static final class Builder {
        private int[] checkInitialized;
        private java.lang.Object defaultInstance;
        private final java.util.List<com.google.protobuf.FieldInfo> fields;
        private boolean messageSetWireFormat;
        private com.google.protobuf.ProtoSyntax syntax;
        private boolean wasBuilt;

        public Builder() {
            this.checkInitialized = null;
            this.fields = new java.util.ArrayList();
        }

        public com.google.protobuf.StructuralMessageInfo build() {
            if (this.wasBuilt) {
                throw new java.lang.IllegalStateException("Builder can only build once");
            }
            if (this.syntax == null) {
                throw new java.lang.IllegalStateException("Must specify a proto syntax");
            }
            this.wasBuilt = true;
            java.util.Collections.sort(this.fields);
            return new com.google.protobuf.StructuralMessageInfo(this.syntax, this.messageSetWireFormat, this.checkInitialized, (com.google.protobuf.FieldInfo[]) this.fields.toArray(new com.google.protobuf.FieldInfo[0]), this.defaultInstance);
        }

        public void withCheckInitialized(int[] iArr) {
            this.checkInitialized = iArr;
        }

        public void withDefaultInstance(java.lang.Object obj) {
            this.defaultInstance = obj;
        }

        public void withField(com.google.protobuf.FieldInfo fieldInfo) {
            if (this.wasBuilt) {
                throw new java.lang.IllegalStateException("Builder can only build once");
            }
            this.fields.add(fieldInfo);
        }

        public void withMessageSetWireFormat(boolean z9) {
            this.messageSetWireFormat = z9;
        }

        public void withSyntax(com.google.protobuf.ProtoSyntax protoSyntax) {
            this.syntax = (com.google.protobuf.ProtoSyntax) com.google.protobuf.Internal.checkNotNull(protoSyntax, "syntax");
        }

        public Builder(int i9) {
            this.checkInitialized = null;
            this.fields = new java.util.ArrayList(i9);
        }
    }
}
