package com.google.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class GeneratedMessageLite<MessageType extends com.google.protobuf.GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends com.google.protobuf.GeneratedMessageLite.Builder<MessageType, BuilderType>> extends com.google.protobuf.AbstractMessageLite<MessageType, BuilderType> {
    private static java.util.Map<java.lang.Object, com.google.protobuf.GeneratedMessageLite<?, ?>> defaultInstanceMap = new j$.util.concurrent.ConcurrentHashMap();
    protected com.google.protobuf.UnknownFieldSetLite unknownFields = com.google.protobuf.UnknownFieldSetLite.getDefaultInstance();
    protected int memoizedSerializedSize = -1;

    /* renamed from: com.google.protobuf.GeneratedMessageLite$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$JavaType;

        static {
            int[] iArr = new int[com.google.protobuf.WireFormat.JavaType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$JavaType = iArr;
            try {
                iArr[com.google.protobuf.WireFormat.JavaType.MESSAGE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[com.google.protobuf.WireFormat.JavaType.ENUM.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
        }
    }

    public static abstract class Builder<MessageType extends com.google.protobuf.GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends com.google.protobuf.GeneratedMessageLite.Builder<MessageType, BuilderType>> extends com.google.protobuf.AbstractMessageLite.Builder<MessageType, BuilderType> {
        private final MessageType defaultInstance;
        protected MessageType instance;
        protected boolean isBuilt = false;

        protected Builder(MessageType messagetype) {
            this.defaultInstance = messagetype;
            this.instance = (MessageType) messagetype.dynamicMethod(com.google.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE);
        }

        private void mergeFromInstance(MessageType messagetype, MessageType messagetype2) {
            com.google.protobuf.Protobuf.getInstance().schemaFor((com.google.protobuf.Protobuf) messagetype).mergeFrom(messagetype, messagetype2);
        }

        protected final void copyOnWrite() {
            if (this.isBuilt) {
                copyOnWriteInternal();
                this.isBuilt = false;
            }
        }

        protected void copyOnWriteInternal() {
            MessageType messagetype = (MessageType) this.instance.dynamicMethod(com.google.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE);
            mergeFromInstance(messagetype, this.instance);
            this.instance = messagetype;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return com.google.protobuf.GeneratedMessageLite.isInitialized(this.instance, false);
        }

        @Override // com.google.protobuf.MessageLite.Builder
        public final MessageType build() {
            MessageType buildPartial = buildPartial();
            if (buildPartial.isInitialized()) {
                return buildPartial;
            }
            throw com.google.protobuf.AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder
        public MessageType buildPartial() {
            if (this.isBuilt) {
                return this.instance;
            }
            this.instance.makeImmutable();
            this.isBuilt = true;
            return this.instance;
        }

        @Override // com.google.protobuf.MessageLite.Builder
        public final BuilderType clear() {
            this.instance = (MessageType) this.instance.dynamicMethod(com.google.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE);
            return this;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder
        public MessageType getDefaultInstanceForType() {
            return this.defaultInstance;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.AbstractMessageLite.Builder
        public BuilderType internalMergeFrom(MessageType messagetype) {
            return mergeFrom((com.google.protobuf.GeneratedMessageLite.Builder<MessageType, BuilderType>) messagetype);
        }

        @Override // com.google.protobuf.AbstractMessageLite.Builder
        /* renamed from: clone, reason: merged with bridge method [inline-methods] */
        public BuilderType mo3clone() {
            BuilderType buildertype = (BuilderType) getDefaultInstanceForType().newBuilderForType();
            buildertype.mergeFrom(buildPartial());
            return buildertype;
        }

        public BuilderType mergeFrom(MessageType messagetype) {
            copyOnWrite();
            mergeFromInstance(this.instance, messagetype);
            return this;
        }

        @Override // com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
        public BuilderType mergeFrom(byte[] bArr, int i9, int i10, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws com.google.protobuf.InvalidProtocolBufferException {
            copyOnWrite();
            try {
                com.google.protobuf.Protobuf.getInstance().schemaFor((com.google.protobuf.Protobuf) this.instance).mergeFrom(this.instance, bArr, i9, i9 + i10, new com.google.protobuf.ArrayDecoders.Registers(extensionRegistryLite));
                return this;
            } catch (com.google.protobuf.InvalidProtocolBufferException e9) {
                throw e9;
            } catch (java.io.IOException e10) {
                throw new java.lang.RuntimeException("Reading from byte array should not throw IOException.", e10);
            } catch (java.lang.IndexOutOfBoundsException unused) {
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
        }

        @Override // com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
        public BuilderType mergeFrom(byte[] bArr, int i9, int i10) throws com.google.protobuf.InvalidProtocolBufferException {
            return mergeFrom(bArr, i9, i10, com.google.protobuf.ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
        public BuilderType mergeFrom(com.google.protobuf.CodedInputStream codedInputStream, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException {
            copyOnWrite();
            try {
                com.google.protobuf.Protobuf.getInstance().schemaFor((com.google.protobuf.Protobuf) this.instance).mergeFrom(this.instance, com.google.protobuf.CodedInputStreamReader.forCodedInput(codedInputStream), extensionRegistryLite);
                return this;
            } catch (java.lang.RuntimeException e9) {
                if (e9.getCause() instanceof java.io.IOException) {
                    throw ((java.io.IOException) e9.getCause());
                }
                throw e9;
            }
        }
    }

    public static abstract class ExtendableBuilder<MessageType extends com.google.protobuf.GeneratedMessageLite.ExtendableMessage<MessageType, BuilderType>, BuilderType extends com.google.protobuf.GeneratedMessageLite.ExtendableBuilder<MessageType, BuilderType>> extends com.google.protobuf.GeneratedMessageLite.Builder<MessageType, BuilderType> implements com.google.protobuf.GeneratedMessageLite.ExtendableMessageOrBuilder<MessageType, BuilderType> {
        protected ExtendableBuilder(MessageType messagetype) {
            super(messagetype);
        }

        private com.google.protobuf.FieldSet<com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor> ensureExtensionsAreMutable() {
            com.google.protobuf.FieldSet<com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor> fieldSet = ((com.google.protobuf.GeneratedMessageLite.ExtendableMessage) this.instance).extensions;
            if (!fieldSet.isImmutable()) {
                return fieldSet;
            }
            com.google.protobuf.FieldSet<com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor> m4clone = fieldSet.m4clone();
            ((com.google.protobuf.GeneratedMessageLite.ExtendableMessage) this.instance).extensions = m4clone;
            return m4clone;
        }

        private void verifyExtensionContainingType(com.google.protobuf.GeneratedMessageLite.GeneratedExtension<MessageType, ?> generatedExtension) {
            if (generatedExtension.getContainingTypeDefaultInstance() != getDefaultInstanceForType()) {
                throw new java.lang.IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        public final <Type> BuilderType addExtension(com.google.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extensionLite, Type type) {
            com.google.protobuf.GeneratedMessageLite.GeneratedExtension<MessageType, ?> checkIsLite = com.google.protobuf.GeneratedMessageLite.checkIsLite(extensionLite);
            verifyExtensionContainingType(checkIsLite);
            copyOnWrite();
            ensureExtensionsAreMutable().addRepeatedField(checkIsLite.descriptor, checkIsLite.singularToFieldSetType(type));
            return this;
        }

        public final BuilderType clearExtension(com.google.protobuf.ExtensionLite<MessageType, ?> extensionLite) {
            com.google.protobuf.GeneratedMessageLite.GeneratedExtension<MessageType, ?> checkIsLite = com.google.protobuf.GeneratedMessageLite.checkIsLite(extensionLite);
            verifyExtensionContainingType(checkIsLite);
            copyOnWrite();
            ensureExtensionsAreMutable().clearField(checkIsLite.descriptor);
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageLite.Builder
        protected void copyOnWriteInternal() {
            super.copyOnWriteInternal();
            MessageType messagetype = this.instance;
            ((com.google.protobuf.GeneratedMessageLite.ExtendableMessage) messagetype).extensions = ((com.google.protobuf.GeneratedMessageLite.ExtendableMessage) messagetype).extensions.m4clone();
        }

        @Override // com.google.protobuf.GeneratedMessageLite.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.protobuf.ExtensionLite<MessageType, Type> extensionLite) {
            return (Type) ((com.google.protobuf.GeneratedMessageLite.ExtendableMessage) this.instance).getExtension(extensionLite);
        }

        @Override // com.google.protobuf.GeneratedMessageLite.ExtendableMessageOrBuilder
        public final <Type> int getExtensionCount(com.google.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extensionLite) {
            return ((com.google.protobuf.GeneratedMessageLite.ExtendableMessage) this.instance).getExtensionCount(extensionLite);
        }

        @Override // com.google.protobuf.GeneratedMessageLite.ExtendableMessageOrBuilder
        public final <Type> boolean hasExtension(com.google.protobuf.ExtensionLite<MessageType, Type> extensionLite) {
            return ((com.google.protobuf.GeneratedMessageLite.ExtendableMessage) this.instance).hasExtension(extensionLite);
        }

        void internalSetExtensionSet(com.google.protobuf.FieldSet<com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor> fieldSet) {
            copyOnWrite();
            ((com.google.protobuf.GeneratedMessageLite.ExtendableMessage) this.instance).extensions = fieldSet;
        }

        public final <Type> BuilderType setExtension(com.google.protobuf.ExtensionLite<MessageType, Type> extensionLite, Type type) {
            com.google.protobuf.GeneratedMessageLite.GeneratedExtension<MessageType, ?> checkIsLite = com.google.protobuf.GeneratedMessageLite.checkIsLite(extensionLite);
            verifyExtensionContainingType(checkIsLite);
            copyOnWrite();
            ensureExtensionsAreMutable().setField(checkIsLite.descriptor, checkIsLite.toFieldSetType(type));
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageLite.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extensionLite, int i9) {
            return (Type) ((com.google.protobuf.GeneratedMessageLite.ExtendableMessage) this.instance).getExtension(extensionLite, i9);
        }

        @Override // com.google.protobuf.GeneratedMessageLite.Builder, com.google.protobuf.MessageLite.Builder
        public final MessageType buildPartial() {
            if (this.isBuilt) {
                return (MessageType) this.instance;
            }
            ((com.google.protobuf.GeneratedMessageLite.ExtendableMessage) this.instance).extensions.makeImmutable();
            return (MessageType) super.buildPartial();
        }

        public final <Type> BuilderType setExtension(com.google.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extensionLite, int i9, Type type) {
            com.google.protobuf.GeneratedMessageLite.GeneratedExtension<MessageType, ?> checkIsLite = com.google.protobuf.GeneratedMessageLite.checkIsLite(extensionLite);
            verifyExtensionContainingType(checkIsLite);
            copyOnWrite();
            ensureExtensionsAreMutable().setRepeatedField(checkIsLite.descriptor, i9, checkIsLite.singularToFieldSetType(type));
            return this;
        }
    }

    public interface ExtendableMessageOrBuilder<MessageType extends com.google.protobuf.GeneratedMessageLite.ExtendableMessage<MessageType, BuilderType>, BuilderType extends com.google.protobuf.GeneratedMessageLite.ExtendableBuilder<MessageType, BuilderType>> extends com.google.protobuf.MessageLiteOrBuilder {
        <Type> Type getExtension(com.google.protobuf.ExtensionLite<MessageType, Type> extensionLite);

        <Type> Type getExtension(com.google.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extensionLite, int i9);

        <Type> int getExtensionCount(com.google.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extensionLite);

        <Type> boolean hasExtension(com.google.protobuf.ExtensionLite<MessageType, Type> extensionLite);
    }

    static final class ExtensionDescriptor implements com.google.protobuf.FieldSet.FieldDescriptorLite<com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor> {
        final com.google.protobuf.Internal.EnumLiteMap<?> enumTypeMap;
        final boolean isPacked;
        final boolean isRepeated;
        final int number;
        final com.google.protobuf.WireFormat.FieldType type;

        ExtensionDescriptor(com.google.protobuf.Internal.EnumLiteMap<?> enumLiteMap, int i9, com.google.protobuf.WireFormat.FieldType fieldType, boolean z9, boolean z10) {
            this.enumTypeMap = enumLiteMap;
            this.number = i9;
            this.type = fieldType;
            this.isRepeated = z9;
            this.isPacked = z10;
        }

        @Override // com.google.protobuf.FieldSet.FieldDescriptorLite
        public com.google.protobuf.Internal.EnumLiteMap<?> getEnumType() {
            return this.enumTypeMap;
        }

        @Override // com.google.protobuf.FieldSet.FieldDescriptorLite
        public com.google.protobuf.WireFormat.JavaType getLiteJavaType() {
            return this.type.getJavaType();
        }

        @Override // com.google.protobuf.FieldSet.FieldDescriptorLite
        public com.google.protobuf.WireFormat.FieldType getLiteType() {
            return this.type;
        }

        @Override // com.google.protobuf.FieldSet.FieldDescriptorLite
        public int getNumber() {
            return this.number;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.FieldSet.FieldDescriptorLite
        public com.google.protobuf.MessageLite.Builder internalMergeFrom(com.google.protobuf.MessageLite.Builder builder, com.google.protobuf.MessageLite messageLite) {
            return ((com.google.protobuf.GeneratedMessageLite.Builder) builder).mergeFrom((com.google.protobuf.GeneratedMessageLite.Builder) messageLite);
        }

        @Override // com.google.protobuf.FieldSet.FieldDescriptorLite
        public boolean isPacked() {
            return this.isPacked;
        }

        @Override // com.google.protobuf.FieldSet.FieldDescriptorLite
        public boolean isRepeated() {
            return this.isRepeated;
        }

        @Override // java.lang.Comparable
        public int compareTo(com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor extensionDescriptor) {
            return this.number - extensionDescriptor.number;
        }
    }

    public static class GeneratedExtension<ContainingType extends com.google.protobuf.MessageLite, Type> extends com.google.protobuf.ExtensionLite<ContainingType, Type> {
        final ContainingType containingTypeDefaultInstance;
        final Type defaultValue;
        final com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor descriptor;
        final com.google.protobuf.MessageLite messageDefaultInstance;

        GeneratedExtension(ContainingType containingtype, Type type, com.google.protobuf.MessageLite messageLite, com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor extensionDescriptor, java.lang.Class cls) {
            if (containingtype == null) {
                throw new java.lang.IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (extensionDescriptor.getLiteType() == com.google.protobuf.WireFormat.FieldType.MESSAGE && messageLite == null) {
                throw new java.lang.IllegalArgumentException("Null messageDefaultInstance");
            }
            this.containingTypeDefaultInstance = containingtype;
            this.defaultValue = type;
            this.messageDefaultInstance = messageLite;
            this.descriptor = extensionDescriptor;
        }

        java.lang.Object fromFieldSetType(java.lang.Object obj) {
            if (!this.descriptor.isRepeated()) {
                return singularFromFieldSetType(obj);
            }
            if (this.descriptor.getLiteJavaType() != com.google.protobuf.WireFormat.JavaType.ENUM) {
                return obj;
            }
            java.util.ArrayList arrayList = new java.util.ArrayList();
            java.util.Iterator it = ((java.util.List) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(singularFromFieldSetType(it.next()));
            }
            return arrayList;
        }

        public ContainingType getContainingTypeDefaultInstance() {
            return this.containingTypeDefaultInstance;
        }

        @Override // com.google.protobuf.ExtensionLite
        public Type getDefaultValue() {
            return this.defaultValue;
        }

        @Override // com.google.protobuf.ExtensionLite
        public com.google.protobuf.WireFormat.FieldType getLiteType() {
            return this.descriptor.getLiteType();
        }

        @Override // com.google.protobuf.ExtensionLite
        public com.google.protobuf.MessageLite getMessageDefaultInstance() {
            return this.messageDefaultInstance;
        }

        @Override // com.google.protobuf.ExtensionLite
        public int getNumber() {
            return this.descriptor.getNumber();
        }

        @Override // com.google.protobuf.ExtensionLite
        public boolean isRepeated() {
            return this.descriptor.isRepeated;
        }

        java.lang.Object singularFromFieldSetType(java.lang.Object obj) {
            return this.descriptor.getLiteJavaType() == com.google.protobuf.WireFormat.JavaType.ENUM ? this.descriptor.enumTypeMap.findValueByNumber(((java.lang.Integer) obj).intValue()) : obj;
        }

        java.lang.Object singularToFieldSetType(java.lang.Object obj) {
            return this.descriptor.getLiteJavaType() == com.google.protobuf.WireFormat.JavaType.ENUM ? java.lang.Integer.valueOf(((com.google.protobuf.Internal.EnumLite) obj).getNumber()) : obj;
        }

        java.lang.Object toFieldSetType(java.lang.Object obj) {
            if (!this.descriptor.isRepeated()) {
                return singularToFieldSetType(obj);
            }
            if (this.descriptor.getLiteJavaType() != com.google.protobuf.WireFormat.JavaType.ENUM) {
                return obj;
            }
            java.util.ArrayList arrayList = new java.util.ArrayList();
            java.util.Iterator it = ((java.util.List) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(singularToFieldSetType(it.next()));
            }
            return arrayList;
        }
    }

    public enum MethodToInvoke {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    protected static final class SerializedForm implements java.io.Serializable {
        private static final long serialVersionUID = 0;
        private final byte[] asBytes;
        private final java.lang.Class<?> messageClass;
        private final java.lang.String messageClassName;

        SerializedForm(com.google.protobuf.MessageLite messageLite) {
            java.lang.Class<?> cls = messageLite.getClass();
            this.messageClass = cls;
            this.messageClassName = cls.getName();
            this.asBytes = messageLite.toByteArray();
        }

        public static com.google.protobuf.GeneratedMessageLite.SerializedForm of(com.google.protobuf.MessageLite messageLite) {
            return new com.google.protobuf.GeneratedMessageLite.SerializedForm(messageLite);
        }

        @java.lang.Deprecated
        private java.lang.Object readResolveFallback() throws java.io.ObjectStreamException {
            try {
                java.lang.reflect.Field declaredField = resolveMessageClass().getDeclaredField("defaultInstance");
                declaredField.setAccessible(true);
                return ((com.google.protobuf.MessageLite) declaredField.get(null)).newBuilderForType().mergeFrom(this.asBytes).buildPartial();
            } catch (com.google.protobuf.InvalidProtocolBufferException e9) {
                throw new java.lang.RuntimeException("Unable to understand proto buffer", e9);
            } catch (java.lang.ClassNotFoundException e10) {
                throw new java.lang.RuntimeException("Unable to find proto buffer class: " + this.messageClassName, e10);
            } catch (java.lang.IllegalAccessException e11) {
                throw new java.lang.RuntimeException("Unable to call parsePartialFrom", e11);
            } catch (java.lang.NoSuchFieldException e12) {
                throw new java.lang.RuntimeException("Unable to find defaultInstance in " + this.messageClassName, e12);
            } catch (java.lang.SecurityException e13) {
                throw new java.lang.RuntimeException("Unable to call defaultInstance in " + this.messageClassName, e13);
            }
        }

        private java.lang.Class<?> resolveMessageClass() throws java.lang.ClassNotFoundException {
            java.lang.Class<?> cls = this.messageClass;
            return cls != null ? cls : java.lang.Class.forName(this.messageClassName);
        }

        protected java.lang.Object readResolve() throws java.io.ObjectStreamException {
            try {
                java.lang.reflect.Field declaredField = resolveMessageClass().getDeclaredField("DEFAULT_INSTANCE");
                declaredField.setAccessible(true);
                return ((com.google.protobuf.MessageLite) declaredField.get(null)).newBuilderForType().mergeFrom(this.asBytes).buildPartial();
            } catch (com.google.protobuf.InvalidProtocolBufferException e9) {
                throw new java.lang.RuntimeException("Unable to understand proto buffer", e9);
            } catch (java.lang.ClassNotFoundException e10) {
                throw new java.lang.RuntimeException("Unable to find proto buffer class: " + this.messageClassName, e10);
            } catch (java.lang.IllegalAccessException e11) {
                throw new java.lang.RuntimeException("Unable to call parsePartialFrom", e11);
            } catch (java.lang.NoSuchFieldException unused) {
                return readResolveFallback();
            } catch (java.lang.SecurityException e12) {
                throw new java.lang.RuntimeException("Unable to call DEFAULT_INSTANCE in " + this.messageClassName, e12);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <MessageType extends com.google.protobuf.GeneratedMessageLite.ExtendableMessage<MessageType, BuilderType>, BuilderType extends com.google.protobuf.GeneratedMessageLite.ExtendableBuilder<MessageType, BuilderType>, T> com.google.protobuf.GeneratedMessageLite.GeneratedExtension<MessageType, T> checkIsLite(com.google.protobuf.ExtensionLite<MessageType, T> extensionLite) {
        if (extensionLite.isLite()) {
            return (com.google.protobuf.GeneratedMessageLite.GeneratedExtension) extensionLite;
        }
        throw new java.lang.IllegalArgumentException("Expected a lite extension.");
    }

    private static <T extends com.google.protobuf.GeneratedMessageLite<T, ?>> T checkMessageInitialized(T t9) throws com.google.protobuf.InvalidProtocolBufferException {
        if (t9 == null || t9.isInitialized()) {
            return t9;
        }
        throw t9.newUninitializedMessageException().asInvalidProtocolBufferException().setUnfinishedMessage(t9);
    }

    protected static com.google.protobuf.Internal.BooleanList emptyBooleanList() {
        return com.google.protobuf.BooleanArrayList.emptyList();
    }

    protected static com.google.protobuf.Internal.DoubleList emptyDoubleList() {
        return com.google.protobuf.DoubleArrayList.emptyList();
    }

    protected static com.google.protobuf.Internal.FloatList emptyFloatList() {
        return com.google.protobuf.FloatArrayList.emptyList();
    }

    protected static com.google.protobuf.Internal.IntList emptyIntList() {
        return com.google.protobuf.IntArrayList.emptyList();
    }

    protected static com.google.protobuf.Internal.LongList emptyLongList() {
        return com.google.protobuf.LongArrayList.emptyList();
    }

    protected static <E> com.google.protobuf.Internal.ProtobufList<E> emptyProtobufList() {
        return com.google.protobuf.ProtobufArrayList.emptyList();
    }

    private final void ensureUnknownFieldsInitialized() {
        if (this.unknownFields == com.google.protobuf.UnknownFieldSetLite.getDefaultInstance()) {
            this.unknownFields = com.google.protobuf.UnknownFieldSetLite.newInstance();
        }
    }

    static <T extends com.google.protobuf.GeneratedMessageLite<?, ?>> T getDefaultInstance(java.lang.Class<T> cls) {
        T t9 = (T) defaultInstanceMap.get(cls);
        if (t9 == null) {
            try {
                java.lang.Class.forName(cls.getName(), true, cls.getClassLoader());
                t9 = (T) defaultInstanceMap.get(cls);
            } catch (java.lang.ClassNotFoundException e9) {
                throw new java.lang.IllegalStateException("Class initialization cannot fail.", e9);
            }
        }
        if (t9 != null) {
            return t9;
        }
        T t10 = (T) ((com.google.protobuf.GeneratedMessageLite) com.google.protobuf.UnsafeUtil.allocateInstance(cls)).getDefaultInstanceForType();
        if (t10 == null) {
            throw new java.lang.IllegalStateException();
        }
        defaultInstanceMap.put(cls, t10);
        return t10;
    }

    static java.lang.reflect.Method getMethodOrDie(java.lang.Class cls, java.lang.String str, java.lang.Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (java.lang.NoSuchMethodException e9) {
            throw new java.lang.RuntimeException("Generated message class \"" + cls.getName() + "\" missing method \"" + str + "\".", e9);
        }
    }

    static java.lang.Object invokeOrDie(java.lang.reflect.Method method, java.lang.Object obj, java.lang.Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (java.lang.IllegalAccessException e9) {
            throw new java.lang.RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e9);
        } catch (java.lang.reflect.InvocationTargetException e10) {
            java.lang.Throwable cause = e10.getCause();
            if (cause instanceof java.lang.RuntimeException) {
                throw ((java.lang.RuntimeException) cause);
            }
            if (cause instanceof java.lang.Error) {
                throw ((java.lang.Error) cause);
            }
            throw new java.lang.RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.protobuf.Internal$IntList] */
    protected static com.google.protobuf.Internal.IntList mutableCopy(com.google.protobuf.Internal.IntList intList) {
        int size = intList.size();
        return intList.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    protected static java.lang.Object newMessageInfo(com.google.protobuf.MessageLite messageLite, java.lang.String str, java.lang.Object[] objArr) {
        return new com.google.protobuf.RawMessageInfo(messageLite, str, objArr);
    }

    public static <ContainingType extends com.google.protobuf.MessageLite, Type> com.google.protobuf.GeneratedMessageLite.GeneratedExtension<ContainingType, Type> newRepeatedGeneratedExtension(ContainingType containingtype, com.google.protobuf.MessageLite messageLite, com.google.protobuf.Internal.EnumLiteMap<?> enumLiteMap, int i9, com.google.protobuf.WireFormat.FieldType fieldType, boolean z9, java.lang.Class cls) {
        return new com.google.protobuf.GeneratedMessageLite.GeneratedExtension<>(containingtype, java.util.Collections.EMPTY_LIST, messageLite, new com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor(enumLiteMap, i9, fieldType, true, z9), cls);
    }

    public static <ContainingType extends com.google.protobuf.MessageLite, Type> com.google.protobuf.GeneratedMessageLite.GeneratedExtension<ContainingType, Type> newSingularGeneratedExtension(ContainingType containingtype, Type type, com.google.protobuf.MessageLite messageLite, com.google.protobuf.Internal.EnumLiteMap<?> enumLiteMap, int i9, com.google.protobuf.WireFormat.FieldType fieldType, java.lang.Class cls) {
        return new com.google.protobuf.GeneratedMessageLite.GeneratedExtension<>(containingtype, type, messageLite, new com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor(enumLiteMap, i9, fieldType, false, false), cls);
    }

    protected static <T extends com.google.protobuf.GeneratedMessageLite<T, ?>> T parseDelimitedFrom(T t9, java.io.InputStream inputStream) throws com.google.protobuf.InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialDelimitedFrom(t9, inputStream, com.google.protobuf.ExtensionRegistryLite.getEmptyRegistry()));
    }

    protected static <T extends com.google.protobuf.GeneratedMessageLite<T, ?>> T parseFrom(T t9, java.nio.ByteBuffer byteBuffer, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws com.google.protobuf.InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parseFrom(t9, com.google.protobuf.CodedInputStream.newInstance(byteBuffer), extensionRegistryLite));
    }

    private static <T extends com.google.protobuf.GeneratedMessageLite<T, ?>> T parsePartialDelimitedFrom(T t9, java.io.InputStream inputStream, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws com.google.protobuf.InvalidProtocolBufferException {
        try {
            int read = inputStream.read();
            if (read == -1) {
                return null;
            }
            com.google.protobuf.CodedInputStream newInstance = com.google.protobuf.CodedInputStream.newInstance(new com.google.protobuf.AbstractMessageLite.Builder.LimitedInputStream(inputStream, com.google.protobuf.CodedInputStream.readRawVarint32(read, inputStream)));
            T t10 = (T) parsePartialFrom(t9, newInstance, extensionRegistryLite);
            try {
                newInstance.checkLastTagWas(0);
                return t10;
            } catch (com.google.protobuf.InvalidProtocolBufferException e9) {
                throw e9.setUnfinishedMessage(t10);
            }
        } catch (com.google.protobuf.InvalidProtocolBufferException e10) {
            if (e10.getThrownFromInputStream()) {
                throw new com.google.protobuf.InvalidProtocolBufferException((java.io.IOException) e10);
            }
            throw e10;
        } catch (java.io.IOException e11) {
            throw new com.google.protobuf.InvalidProtocolBufferException(e11);
        }
    }

    static <T extends com.google.protobuf.GeneratedMessageLite<T, ?>> T parsePartialFrom(T t9, com.google.protobuf.CodedInputStream codedInputStream, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws com.google.protobuf.InvalidProtocolBufferException {
        T t10 = (T) t9.dynamicMethod(com.google.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE);
        try {
            com.google.protobuf.Schema schemaFor = com.google.protobuf.Protobuf.getInstance().schemaFor((com.google.protobuf.Protobuf) t10);
            schemaFor.mergeFrom(t10, com.google.protobuf.CodedInputStreamReader.forCodedInput(codedInputStream), extensionRegistryLite);
            schemaFor.makeImmutable(t10);
            return t10;
        } catch (com.google.protobuf.InvalidProtocolBufferException e9) {
            e = e9;
            if (e.getThrownFromInputStream()) {
                e = new com.google.protobuf.InvalidProtocolBufferException((java.io.IOException) e);
            }
            throw e.setUnfinishedMessage(t10);
        } catch (com.google.protobuf.UninitializedMessageException e10) {
            throw e10.asInvalidProtocolBufferException().setUnfinishedMessage(t10);
        } catch (java.io.IOException e11) {
            if (e11.getCause() instanceof com.google.protobuf.InvalidProtocolBufferException) {
                throw ((com.google.protobuf.InvalidProtocolBufferException) e11.getCause());
            }
            throw new com.google.protobuf.InvalidProtocolBufferException(e11).setUnfinishedMessage(t10);
        } catch (java.lang.RuntimeException e12) {
            if (e12.getCause() instanceof com.google.protobuf.InvalidProtocolBufferException) {
                throw ((com.google.protobuf.InvalidProtocolBufferException) e12.getCause());
            }
            throw e12;
        }
    }

    protected static <T extends com.google.protobuf.GeneratedMessageLite<?, ?>> void registerDefaultInstance(java.lang.Class<T> cls, T t9) {
        defaultInstanceMap.put(cls, t9);
    }

    java.lang.Object buildMessageInfo() throws java.lang.Exception {
        return dynamicMethod(com.google.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO);
    }

    protected final <MessageType extends com.google.protobuf.GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends com.google.protobuf.GeneratedMessageLite.Builder<MessageType, BuilderType>> BuilderType createBuilder() {
        return (BuilderType) dynamicMethod(com.google.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER);
    }

    @com.google.protobuf.CanIgnoreReturnValue
    protected java.lang.Object dynamicMethod(com.google.protobuf.GeneratedMessageLite.MethodToInvoke methodToInvoke, java.lang.Object obj) {
        return dynamicMethod(methodToInvoke, obj, null);
    }

    protected abstract java.lang.Object dynamicMethod(com.google.protobuf.GeneratedMessageLite.MethodToInvoke methodToInvoke, java.lang.Object obj, java.lang.Object obj2);

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return com.google.protobuf.Protobuf.getInstance().schemaFor((com.google.protobuf.Protobuf) this).equals(this, (com.google.protobuf.GeneratedMessageLite) obj);
        }
        return false;
    }

    @Override // com.google.protobuf.AbstractMessageLite
    int getMemoizedSerializedSize() {
        return this.memoizedSerializedSize;
    }

    @Override // com.google.protobuf.MessageLite
    public final com.google.protobuf.Parser<MessageType> getParserForType() {
        return (com.google.protobuf.Parser) dynamicMethod(com.google.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER);
    }

    @Override // com.google.protobuf.MessageLite
    public int getSerializedSize() {
        if (this.memoizedSerializedSize == -1) {
            this.memoizedSerializedSize = com.google.protobuf.Protobuf.getInstance().schemaFor((com.google.protobuf.Protobuf) this).getSerializedSize(this);
        }
        return this.memoizedSerializedSize;
    }

    public int hashCode() {
        int i9 = this.memoizedHashCode;
        if (i9 != 0) {
            return i9;
        }
        int hashCode = com.google.protobuf.Protobuf.getInstance().schemaFor((com.google.protobuf.Protobuf) this).hashCode(this);
        this.memoizedHashCode = hashCode;
        return hashCode;
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        return isInitialized(this, true);
    }

    protected void makeImmutable() {
        com.google.protobuf.Protobuf.getInstance().schemaFor((com.google.protobuf.Protobuf) this).makeImmutable(this);
    }

    protected void mergeLengthDelimitedField(int i9, com.google.protobuf.ByteString byteString) {
        ensureUnknownFieldsInitialized();
        this.unknownFields.mergeLengthDelimitedField(i9, byteString);
    }

    protected final void mergeUnknownFields(com.google.protobuf.UnknownFieldSetLite unknownFieldSetLite) {
        this.unknownFields = com.google.protobuf.UnknownFieldSetLite.mutableCopyOf(this.unknownFields, unknownFieldSetLite);
    }

    protected void mergeVarintField(int i9, int i10) {
        ensureUnknownFieldsInitialized();
        this.unknownFields.mergeVarintField(i9, i10);
    }

    protected boolean parseUnknownField(int i9, com.google.protobuf.CodedInputStream codedInputStream) throws java.io.IOException {
        if (com.google.protobuf.WireFormat.getTagWireType(i9) == 4) {
            return false;
        }
        ensureUnknownFieldsInitialized();
        return this.unknownFields.mergeFieldFrom(i9, codedInputStream);
    }

    @Override // com.google.protobuf.AbstractMessageLite
    void setMemoizedSerializedSize(int i9) {
        this.memoizedSerializedSize = i9;
    }

    public java.lang.String toString() {
        return com.google.protobuf.MessageLiteToString.toString(this, super.toString());
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(com.google.protobuf.CodedOutputStream codedOutputStream) throws java.io.IOException {
        com.google.protobuf.Protobuf.getInstance().schemaFor((com.google.protobuf.Protobuf) this).writeTo(this, com.google.protobuf.CodedOutputStreamWriter.forCodedOutput(codedOutputStream));
    }

    protected static final <T extends com.google.protobuf.GeneratedMessageLite<T, ?>> boolean isInitialized(T t9, boolean z9) {
        byte byteValue = ((java.lang.Byte) t9.dynamicMethod(com.google.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean isInitialized = com.google.protobuf.Protobuf.getInstance().schemaFor((com.google.protobuf.Protobuf) t9).isInitialized(t9);
        if (z9) {
            t9.dynamicMethod(com.google.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED, isInitialized ? t9 : null);
        }
        return isInitialized;
    }

    protected final <MessageType extends com.google.protobuf.GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends com.google.protobuf.GeneratedMessageLite.Builder<MessageType, BuilderType>> BuilderType createBuilder(MessageType messagetype) {
        return (BuilderType) createBuilder().mergeFrom(messagetype);
    }

    protected java.lang.Object dynamicMethod(com.google.protobuf.GeneratedMessageLite.MethodToInvoke methodToInvoke) {
        return dynamicMethod(methodToInvoke, null, null);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder
    public final MessageType getDefaultInstanceForType() {
        return (MessageType) dynamicMethod(com.google.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE);
    }

    @Override // com.google.protobuf.MessageLite
    public final BuilderType newBuilderForType() {
        return (BuilderType) dynamicMethod(com.google.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER);
    }

    @Override // com.google.protobuf.MessageLite
    public final BuilderType toBuilder() {
        BuilderType buildertype = (BuilderType) dynamicMethod(com.google.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER);
        buildertype.mergeFrom(this);
        return buildertype;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static class DefaultInstanceBasedParser<T extends com.google.protobuf.GeneratedMessageLite<T, ?>> extends com.google.protobuf.AbstractParser<T> {
        private final T defaultInstance;

        public DefaultInstanceBasedParser(T t9) {
            this.defaultInstance = t9;
        }

        @Override // com.google.protobuf.Parser
        public T parsePartialFrom(com.google.protobuf.CodedInputStream codedInputStream, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws com.google.protobuf.InvalidProtocolBufferException {
            return (T) com.google.protobuf.GeneratedMessageLite.parsePartialFrom(this.defaultInstance, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.AbstractParser, com.google.protobuf.Parser
        public T parsePartialFrom(byte[] bArr, int i9, int i10, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws com.google.protobuf.InvalidProtocolBufferException {
            return (T) com.google.protobuf.GeneratedMessageLite.parsePartialFrom(this.defaultInstance, bArr, i9, i10, extensionRegistryLite);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.protobuf.Internal$LongList] */
    protected static com.google.protobuf.Internal.LongList mutableCopy(com.google.protobuf.Internal.LongList longList) {
        int size = longList.size();
        return longList.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    protected static <T extends com.google.protobuf.GeneratedMessageLite<T, ?>> T parseFrom(T t9, java.nio.ByteBuffer byteBuffer) throws com.google.protobuf.InvalidProtocolBufferException {
        return (T) parseFrom(t9, byteBuffer, com.google.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    protected static <T extends com.google.protobuf.GeneratedMessageLite<T, ?>> T parseDelimitedFrom(T t9, java.io.InputStream inputStream, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws com.google.protobuf.InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialDelimitedFrom(t9, inputStream, extensionRegistryLite));
    }

    protected static <T extends com.google.protobuf.GeneratedMessageLite<T, ?>> T parseFrom(T t9, com.google.protobuf.ByteString byteString) throws com.google.protobuf.InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parseFrom(t9, byteString, com.google.protobuf.ExtensionRegistryLite.getEmptyRegistry()));
    }

    public static abstract class ExtendableMessage<MessageType extends com.google.protobuf.GeneratedMessageLite.ExtendableMessage<MessageType, BuilderType>, BuilderType extends com.google.protobuf.GeneratedMessageLite.ExtendableBuilder<MessageType, BuilderType>> extends com.google.protobuf.GeneratedMessageLite<MessageType, BuilderType> implements com.google.protobuf.GeneratedMessageLite.ExtendableMessageOrBuilder<MessageType, BuilderType> {
        protected com.google.protobuf.FieldSet<com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor> extensions = com.google.protobuf.FieldSet.emptySet();

        protected class ExtensionWriter {
            private final java.util.Iterator<java.util.Map.Entry<com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor, java.lang.Object>> iter;
            private final boolean messageSetWireFormat;
            private java.util.Map.Entry<com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor, java.lang.Object> next;

            /* synthetic */ ExtensionWriter(com.google.protobuf.GeneratedMessageLite.ExtendableMessage extendableMessage, boolean z9, com.google.protobuf.GeneratedMessageLite.AnonymousClass1 anonymousClass1) {
                this(z9);
            }

            public void writeUntil(int i9, com.google.protobuf.CodedOutputStream codedOutputStream) throws java.io.IOException {
                while (true) {
                    java.util.Map.Entry<com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor, java.lang.Object> entry = this.next;
                    if (entry == null || entry.getKey().getNumber() >= i9) {
                        return;
                    }
                    com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor key = this.next.getKey();
                    if (this.messageSetWireFormat && key.getLiteJavaType() == com.google.protobuf.WireFormat.JavaType.MESSAGE && !key.isRepeated()) {
                        codedOutputStream.writeMessageSetExtension(key.getNumber(), (com.google.protobuf.MessageLite) this.next.getValue());
                    } else {
                        com.google.protobuf.FieldSet.writeField(key, this.next.getValue(), codedOutputStream);
                    }
                    if (this.iter.hasNext()) {
                        this.next = this.iter.next();
                    } else {
                        this.next = null;
                    }
                }
            }

            private ExtensionWriter(boolean z9) {
                java.util.Iterator<java.util.Map.Entry<com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor, java.lang.Object>> it = com.google.protobuf.GeneratedMessageLite.ExtendableMessage.this.extensions.iterator();
                this.iter = it;
                if (it.hasNext()) {
                    this.next = it.next();
                }
                this.messageSetWireFormat = z9;
            }
        }

        private void eagerlyMergeMessageSetExtension(com.google.protobuf.CodedInputStream codedInputStream, com.google.protobuf.GeneratedMessageLite.GeneratedExtension<?, ?> generatedExtension, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite, int i9) throws java.io.IOException {
            parseExtension(codedInputStream, extensionRegistryLite, generatedExtension, com.google.protobuf.WireFormat.makeTag(i9, 2), i9);
        }

        private void mergeMessageSetExtensionFromBytes(com.google.protobuf.ByteString byteString, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite, com.google.protobuf.GeneratedMessageLite.GeneratedExtension<?, ?> generatedExtension) throws java.io.IOException {
            com.google.protobuf.MessageLite messageLite = (com.google.protobuf.MessageLite) this.extensions.getField(generatedExtension.descriptor);
            com.google.protobuf.MessageLite.Builder builder = messageLite != null ? messageLite.toBuilder() : null;
            if (builder == null) {
                builder = generatedExtension.getMessageDefaultInstance().newBuilderForType();
            }
            builder.mergeFrom(byteString, extensionRegistryLite);
            ensureExtensionsAreMutable().setField(generatedExtension.descriptor, generatedExtension.singularToFieldSetType(builder.build()));
        }

        private <MessageType extends com.google.protobuf.MessageLite> void mergeMessageSetExtensionFromCodedStream(MessageType messagetype, com.google.protobuf.CodedInputStream codedInputStream, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException {
            int i9 = 0;
            com.google.protobuf.ByteString byteString = null;
            com.google.protobuf.GeneratedMessageLite.GeneratedExtension<?, ?> generatedExtension = null;
            while (true) {
                int readTag = codedInputStream.readTag();
                if (readTag == 0) {
                    break;
                }
                if (readTag == com.google.protobuf.WireFormat.MESSAGE_SET_TYPE_ID_TAG) {
                    i9 = codedInputStream.readUInt32();
                    if (i9 != 0) {
                        generatedExtension = extensionRegistryLite.findLiteExtensionByNumber(messagetype, i9);
                    }
                } else if (readTag == com.google.protobuf.WireFormat.MESSAGE_SET_MESSAGE_TAG) {
                    if (i9 == 0 || generatedExtension == null) {
                        byteString = codedInputStream.readBytes();
                    } else {
                        eagerlyMergeMessageSetExtension(codedInputStream, generatedExtension, extensionRegistryLite, i9);
                        byteString = null;
                    }
                } else if (!codedInputStream.skipField(readTag)) {
                    break;
                }
            }
            codedInputStream.checkLastTagWas(com.google.protobuf.WireFormat.MESSAGE_SET_ITEM_END_TAG);
            if (byteString == null || i9 == 0) {
                return;
            }
            if (generatedExtension != null) {
                mergeMessageSetExtensionFromBytes(byteString, extensionRegistryLite, generatedExtension);
            } else {
                mergeLengthDelimitedField(i9, byteString);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:6:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x003c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private boolean parseExtension(com.google.protobuf.CodedInputStream r6, com.google.protobuf.ExtensionRegistryLite r7, com.google.protobuf.GeneratedMessageLite.GeneratedExtension<?, ?> r8, int r9, int r10) throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 292
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.GeneratedMessageLite.ExtendableMessage.parseExtension(com.google.protobuf.CodedInputStream, com.google.protobuf.ExtensionRegistryLite, com.google.protobuf.GeneratedMessageLite$GeneratedExtension, int, int):boolean");
        }

        private void verifyExtensionContainingType(com.google.protobuf.GeneratedMessageLite.GeneratedExtension<MessageType, ?> generatedExtension) {
            if (generatedExtension.getContainingTypeDefaultInstance() != getDefaultInstanceForType()) {
                throw new java.lang.IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        @com.google.protobuf.CanIgnoreReturnValue
        com.google.protobuf.FieldSet<com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor> ensureExtensionsAreMutable() {
            if (this.extensions.isImmutable()) {
                this.extensions = this.extensions.m4clone();
            }
            return this.extensions;
        }

        protected boolean extensionsAreInitialized() {
            return this.extensions.isInitialized();
        }

        protected int extensionsSerializedSize() {
            return this.extensions.getSerializedSize();
        }

        protected int extensionsSerializedSizeAsMessageSet() {
            return this.extensions.getMessageSetSerializedSize();
        }

        @Override // com.google.protobuf.GeneratedMessageLite, com.google.protobuf.MessageLiteOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.MessageLite getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        @Override // com.google.protobuf.GeneratedMessageLite.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.protobuf.ExtensionLite<MessageType, Type> extensionLite) {
            com.google.protobuf.GeneratedMessageLite.GeneratedExtension<MessageType, ?> checkIsLite = com.google.protobuf.GeneratedMessageLite.checkIsLite(extensionLite);
            verifyExtensionContainingType(checkIsLite);
            java.lang.Object field = this.extensions.getField(checkIsLite.descriptor);
            return field == null ? checkIsLite.defaultValue : (Type) checkIsLite.fromFieldSetType(field);
        }

        @Override // com.google.protobuf.GeneratedMessageLite.ExtendableMessageOrBuilder
        public final <Type> int getExtensionCount(com.google.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extensionLite) {
            com.google.protobuf.GeneratedMessageLite.GeneratedExtension<MessageType, ?> checkIsLite = com.google.protobuf.GeneratedMessageLite.checkIsLite(extensionLite);
            verifyExtensionContainingType(checkIsLite);
            return this.extensions.getRepeatedFieldCount(checkIsLite.descriptor);
        }

        @Override // com.google.protobuf.GeneratedMessageLite.ExtendableMessageOrBuilder
        public final <Type> boolean hasExtension(com.google.protobuf.ExtensionLite<MessageType, Type> extensionLite) {
            com.google.protobuf.GeneratedMessageLite.GeneratedExtension<MessageType, ?> checkIsLite = com.google.protobuf.GeneratedMessageLite.checkIsLite(extensionLite);
            verifyExtensionContainingType(checkIsLite);
            return this.extensions.hasField(checkIsLite.descriptor);
        }

        protected final void mergeExtensionFields(MessageType messagetype) {
            if (this.extensions.isImmutable()) {
                this.extensions = this.extensions.m4clone();
            }
            this.extensions.mergeFrom(messagetype.extensions);
        }

        @Override // com.google.protobuf.GeneratedMessageLite, com.google.protobuf.MessageLite
        public /* bridge */ /* synthetic */ com.google.protobuf.MessageLite.Builder newBuilderForType() {
            return super.newBuilderForType();
        }

        protected com.google.protobuf.GeneratedMessageLite.ExtendableMessage<MessageType, BuilderType>.ExtensionWriter newExtensionWriter() {
            return new com.google.protobuf.GeneratedMessageLite.ExtendableMessage.ExtensionWriter(this, false, null);
        }

        protected com.google.protobuf.GeneratedMessageLite.ExtendableMessage<MessageType, BuilderType>.ExtensionWriter newMessageSetExtensionWriter() {
            return new com.google.protobuf.GeneratedMessageLite.ExtendableMessage.ExtensionWriter(this, true, null);
        }

        protected <MessageType extends com.google.protobuf.MessageLite> boolean parseUnknownField(MessageType messagetype, com.google.protobuf.CodedInputStream codedInputStream, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite, int i9) throws java.io.IOException {
            int tagFieldNumber = com.google.protobuf.WireFormat.getTagFieldNumber(i9);
            return parseExtension(codedInputStream, extensionRegistryLite, extensionRegistryLite.findLiteExtensionByNumber(messagetype, tagFieldNumber), i9, tagFieldNumber);
        }

        protected <MessageType extends com.google.protobuf.MessageLite> boolean parseUnknownFieldAsMessageSet(MessageType messagetype, com.google.protobuf.CodedInputStream codedInputStream, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite, int i9) throws java.io.IOException {
            if (i9 != com.google.protobuf.WireFormat.MESSAGE_SET_ITEM_TAG) {
                return com.google.protobuf.WireFormat.getTagWireType(i9) == 2 ? parseUnknownField(messagetype, codedInputStream, extensionRegistryLite, i9) : codedInputStream.skipField(i9);
            }
            mergeMessageSetExtensionFromCodedStream(messagetype, codedInputStream, extensionRegistryLite);
            return true;
        }

        @Override // com.google.protobuf.GeneratedMessageLite, com.google.protobuf.MessageLite
        public /* bridge */ /* synthetic */ com.google.protobuf.MessageLite.Builder toBuilder() {
            return super.toBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageLite.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extensionLite, int i9) {
            com.google.protobuf.GeneratedMessageLite.GeneratedExtension<MessageType, ?> checkIsLite = com.google.protobuf.GeneratedMessageLite.checkIsLite(extensionLite);
            verifyExtensionContainingType(checkIsLite);
            return (Type) checkIsLite.singularFromFieldSetType(this.extensions.getRepeatedField(checkIsLite.descriptor, i9));
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.protobuf.Internal$FloatList] */
    protected static com.google.protobuf.Internal.FloatList mutableCopy(com.google.protobuf.Internal.FloatList floatList) {
        int size = floatList.size();
        return floatList.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    protected static <T extends com.google.protobuf.GeneratedMessageLite<T, ?>> T parseFrom(T t9, com.google.protobuf.ByteString byteString, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws com.google.protobuf.InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(t9, byteString, extensionRegistryLite));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.protobuf.Internal$DoubleList] */
    protected static com.google.protobuf.Internal.DoubleList mutableCopy(com.google.protobuf.Internal.DoubleList doubleList) {
        int size = doubleList.size();
        return doubleList.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    protected static <T extends com.google.protobuf.GeneratedMessageLite<T, ?>> T parseFrom(T t9, byte[] bArr) throws com.google.protobuf.InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(t9, bArr, 0, bArr.length, com.google.protobuf.ExtensionRegistryLite.getEmptyRegistry()));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.protobuf.Internal$BooleanList] */
    protected static com.google.protobuf.Internal.BooleanList mutableCopy(com.google.protobuf.Internal.BooleanList booleanList) {
        int size = booleanList.size();
        return booleanList.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    protected static <T extends com.google.protobuf.GeneratedMessageLite<T, ?>> T parseFrom(T t9, byte[] bArr, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws com.google.protobuf.InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(t9, bArr, 0, bArr.length, extensionRegistryLite));
    }

    protected static <E> com.google.protobuf.Internal.ProtobufList<E> mutableCopy(com.google.protobuf.Internal.ProtobufList<E> protobufList) {
        int size = protobufList.size();
        return protobufList.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    protected static <T extends com.google.protobuf.GeneratedMessageLite<T, ?>> T parseFrom(T t9, java.io.InputStream inputStream) throws com.google.protobuf.InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(t9, com.google.protobuf.CodedInputStream.newInstance(inputStream), com.google.protobuf.ExtensionRegistryLite.getEmptyRegistry()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends com.google.protobuf.GeneratedMessageLite<T, ?>> T parsePartialFrom(T t9, byte[] bArr, int i9, int i10, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws com.google.protobuf.InvalidProtocolBufferException {
        T t10 = (T) t9.dynamicMethod(com.google.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE);
        try {
            com.google.protobuf.Schema schemaFor = com.google.protobuf.Protobuf.getInstance().schemaFor((com.google.protobuf.Protobuf) t10);
            schemaFor.mergeFrom(t10, bArr, i9, i9 + i10, new com.google.protobuf.ArrayDecoders.Registers(extensionRegistryLite));
            schemaFor.makeImmutable(t10);
            if (t10.memoizedHashCode == 0) {
                return t10;
            }
            throw new java.lang.RuntimeException();
        } catch (com.google.protobuf.InvalidProtocolBufferException e9) {
            com.google.protobuf.InvalidProtocolBufferException invalidProtocolBufferException = e9;
            if (invalidProtocolBufferException.getThrownFromInputStream()) {
                invalidProtocolBufferException = new com.google.protobuf.InvalidProtocolBufferException((java.io.IOException) invalidProtocolBufferException);
            }
            throw invalidProtocolBufferException.setUnfinishedMessage(t10);
        } catch (com.google.protobuf.UninitializedMessageException e10) {
            throw e10.asInvalidProtocolBufferException().setUnfinishedMessage(t10);
        } catch (java.io.IOException e11) {
            if (e11.getCause() instanceof com.google.protobuf.InvalidProtocolBufferException) {
                throw ((com.google.protobuf.InvalidProtocolBufferException) e11.getCause());
            }
            throw new com.google.protobuf.InvalidProtocolBufferException(e11).setUnfinishedMessage(t10);
        } catch (java.lang.IndexOutOfBoundsException unused) {
            throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage().setUnfinishedMessage(t10);
        }
    }

    protected static <T extends com.google.protobuf.GeneratedMessageLite<T, ?>> T parseFrom(T t9, java.io.InputStream inputStream, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws com.google.protobuf.InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(t9, com.google.protobuf.CodedInputStream.newInstance(inputStream), extensionRegistryLite));
    }

    protected static <T extends com.google.protobuf.GeneratedMessageLite<T, ?>> T parseFrom(T t9, com.google.protobuf.CodedInputStream codedInputStream) throws com.google.protobuf.InvalidProtocolBufferException {
        return (T) parseFrom(t9, codedInputStream, com.google.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    protected static <T extends com.google.protobuf.GeneratedMessageLite<T, ?>> T parseFrom(T t9, com.google.protobuf.CodedInputStream codedInputStream, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws com.google.protobuf.InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(t9, codedInputStream, extensionRegistryLite));
    }

    protected static <T extends com.google.protobuf.GeneratedMessageLite<T, ?>> T parsePartialFrom(T t9, com.google.protobuf.CodedInputStream codedInputStream) throws com.google.protobuf.InvalidProtocolBufferException {
        return (T) parsePartialFrom(t9, codedInputStream, com.google.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    private static <T extends com.google.protobuf.GeneratedMessageLite<T, ?>> T parsePartialFrom(T t9, com.google.protobuf.ByteString byteString, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws com.google.protobuf.InvalidProtocolBufferException {
        com.google.protobuf.CodedInputStream newCodedInput = byteString.newCodedInput();
        T t10 = (T) parsePartialFrom(t9, newCodedInput, extensionRegistryLite);
        try {
            newCodedInput.checkLastTagWas(0);
            return t10;
        } catch (com.google.protobuf.InvalidProtocolBufferException e9) {
            throw e9.setUnfinishedMessage(t10);
        }
    }
}
