package com.google.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class FieldSet<T extends com.google.protobuf.FieldSet.FieldDescriptorLite<T>> {
    private static final int DEFAULT_FIELD_MAP_ARRAY_SIZE = 16;
    private static final com.google.protobuf.FieldSet DEFAULT_INSTANCE = new com.google.protobuf.FieldSet(true);
    private final com.google.protobuf.SmallSortedMap<T, java.lang.Object> fields;
    private boolean hasLazyField;
    private boolean isImmutable;

    /* renamed from: com.google.protobuf.FieldSet$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$JavaType;

        static {
            int[] iArr = new int[com.google.protobuf.WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[com.google.protobuf.WireFormat.FieldType.DOUBLE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.FLOAT.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.INT64.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.UINT64.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.INT32.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.FIXED32.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.BOOL.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.GROUP.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.MESSAGE.ordinal()] = 10;
            } catch (java.lang.NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.STRING.ordinal()] = 11;
            } catch (java.lang.NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.BYTES.ordinal()] = 12;
            } catch (java.lang.NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.UINT32.ordinal()] = 13;
            } catch (java.lang.NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.SFIXED32.ordinal()] = 14;
            } catch (java.lang.NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.SFIXED64.ordinal()] = 15;
            } catch (java.lang.NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.SINT32.ordinal()] = 16;
            } catch (java.lang.NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.SINT64.ordinal()] = 17;
            } catch (java.lang.NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.ENUM.ordinal()] = 18;
            } catch (java.lang.NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[com.google.protobuf.WireFormat.JavaType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$JavaType = iArr2;
            try {
                iArr2[com.google.protobuf.WireFormat.JavaType.INT.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[com.google.protobuf.WireFormat.JavaType.LONG.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[com.google.protobuf.WireFormat.JavaType.FLOAT.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[com.google.protobuf.WireFormat.JavaType.DOUBLE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[com.google.protobuf.WireFormat.JavaType.BOOLEAN.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused23) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[com.google.protobuf.WireFormat.JavaType.STRING.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused24) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[com.google.protobuf.WireFormat.JavaType.BYTE_STRING.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused25) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[com.google.protobuf.WireFormat.JavaType.ENUM.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError unused26) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[com.google.protobuf.WireFormat.JavaType.MESSAGE.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError unused27) {
            }
        }
    }

    static final class Builder<T extends com.google.protobuf.FieldSet.FieldDescriptorLite<T>> {
        private com.google.protobuf.SmallSortedMap<T, java.lang.Object> fields;
        private boolean hasLazyField;
        private boolean hasNestedBuilders;
        private boolean isMutable;

        /* synthetic */ Builder(com.google.protobuf.FieldSet.AnonymousClass1 anonymousClass1) {
            this();
        }

        private void ensureIsMutable() {
            if (this.isMutable) {
                return;
            }
            this.fields = com.google.protobuf.FieldSet.cloneAllFieldsMap(this.fields, true);
            this.isMutable = true;
        }

        public static <T extends com.google.protobuf.FieldSet.FieldDescriptorLite<T>> com.google.protobuf.FieldSet.Builder<T> fromFieldSet(com.google.protobuf.FieldSet<T> fieldSet) {
            com.google.protobuf.FieldSet.Builder<T> builder = new com.google.protobuf.FieldSet.Builder<>(com.google.protobuf.FieldSet.cloneAllFieldsMap(((com.google.protobuf.FieldSet) fieldSet).fields, true));
            ((com.google.protobuf.FieldSet.Builder) builder).hasLazyField = ((com.google.protobuf.FieldSet) fieldSet).hasLazyField;
            return builder;
        }

        private void mergeFromField(java.util.Map.Entry<T, java.lang.Object> entry) {
            T key = entry.getKey();
            java.lang.Object value = entry.getValue();
            if (value instanceof com.google.protobuf.LazyField) {
                value = ((com.google.protobuf.LazyField) value).getValue();
            }
            if (key.isRepeated()) {
                java.util.List list = (java.util.List) getFieldAllowBuilders(key);
                if (list == null) {
                    list = new java.util.ArrayList();
                    this.fields.put((com.google.protobuf.SmallSortedMap<T, java.lang.Object>) key, (T) list);
                }
                java.util.Iterator it = ((java.util.List) value).iterator();
                while (it.hasNext()) {
                    list.add(com.google.protobuf.FieldSet.cloneIfMutable(it.next()));
                }
                return;
            }
            if (key.getLiteJavaType() != com.google.protobuf.WireFormat.JavaType.MESSAGE) {
                this.fields.put((com.google.protobuf.SmallSortedMap<T, java.lang.Object>) key, (T) com.google.protobuf.FieldSet.cloneIfMutable(value));
                return;
            }
            java.lang.Object fieldAllowBuilders = getFieldAllowBuilders(key);
            if (fieldAllowBuilders == null) {
                this.fields.put((com.google.protobuf.SmallSortedMap<T, java.lang.Object>) key, (T) com.google.protobuf.FieldSet.cloneIfMutable(value));
            } else if (fieldAllowBuilders instanceof com.google.protobuf.MessageLite.Builder) {
                key.internalMergeFrom((com.google.protobuf.MessageLite.Builder) fieldAllowBuilders, (com.google.protobuf.MessageLite) value);
            } else {
                this.fields.put((com.google.protobuf.SmallSortedMap<T, java.lang.Object>) key, (T) key.internalMergeFrom(((com.google.protobuf.MessageLite) fieldAllowBuilders).toBuilder(), (com.google.protobuf.MessageLite) value).build());
            }
        }

        private static java.lang.Object replaceBuilder(java.lang.Object obj) {
            return obj instanceof com.google.protobuf.MessageLite.Builder ? ((com.google.protobuf.MessageLite.Builder) obj).build() : obj;
        }

        private static <T extends com.google.protobuf.FieldSet.FieldDescriptorLite<T>> void replaceBuilders(com.google.protobuf.SmallSortedMap<T, java.lang.Object> smallSortedMap) {
            for (int i9 = 0; i9 < smallSortedMap.getNumArrayEntries(); i9++) {
                replaceBuilders(smallSortedMap.getArrayEntryAt(i9));
            }
            java.util.Iterator<java.util.Map.Entry<T, java.lang.Object>> it = smallSortedMap.getOverflowEntries().iterator();
            while (it.hasNext()) {
                replaceBuilders(it.next());
            }
        }

        private void verifyType(T t9, java.lang.Object obj) {
            if (com.google.protobuf.FieldSet.isValidType(t9.getLiteType(), obj)) {
                return;
            }
            if (t9.getLiteType().getJavaType() != com.google.protobuf.WireFormat.JavaType.MESSAGE || !(obj instanceof com.google.protobuf.MessageLite.Builder)) {
                throw new java.lang.IllegalArgumentException(java.lang.String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", java.lang.Integer.valueOf(t9.getNumber()), t9.getLiteType().getJavaType(), obj.getClass().getName()));
            }
        }

        public void addRepeatedField(T t9, java.lang.Object obj) {
            java.util.List list;
            ensureIsMutable();
            if (!t9.isRepeated()) {
                throw new java.lang.IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
            }
            this.hasNestedBuilders = this.hasNestedBuilders || (obj instanceof com.google.protobuf.MessageLite.Builder);
            verifyType(t9, obj);
            java.lang.Object fieldAllowBuilders = getFieldAllowBuilders(t9);
            if (fieldAllowBuilders == null) {
                list = new java.util.ArrayList();
                this.fields.put((com.google.protobuf.SmallSortedMap<T, java.lang.Object>) t9, (T) list);
            } else {
                list = (java.util.List) fieldAllowBuilders;
            }
            list.add(obj);
        }

        public com.google.protobuf.FieldSet<T> build() {
            if (this.fields.isEmpty()) {
                return com.google.protobuf.FieldSet.emptySet();
            }
            this.isMutable = false;
            com.google.protobuf.SmallSortedMap<T, java.lang.Object> smallSortedMap = this.fields;
            if (this.hasNestedBuilders) {
                smallSortedMap = com.google.protobuf.FieldSet.cloneAllFieldsMap(smallSortedMap, false);
                replaceBuilders(smallSortedMap);
            }
            com.google.protobuf.FieldSet<T> fieldSet = new com.google.protobuf.FieldSet<>(smallSortedMap, null);
            ((com.google.protobuf.FieldSet) fieldSet).hasLazyField = this.hasLazyField;
            return fieldSet;
        }

        public void clearField(T t9) {
            ensureIsMutable();
            this.fields.remove(t9);
            if (this.fields.isEmpty()) {
                this.hasLazyField = false;
            }
        }

        public java.util.Map<T, java.lang.Object> getAllFields() {
            if (!this.hasLazyField) {
                return this.fields.isImmutable() ? this.fields : j$.util.DesugarCollections.unmodifiableMap(this.fields);
            }
            com.google.protobuf.SmallSortedMap cloneAllFieldsMap = com.google.protobuf.FieldSet.cloneAllFieldsMap(this.fields, false);
            if (this.fields.isImmutable()) {
                cloneAllFieldsMap.makeImmutable();
                return cloneAllFieldsMap;
            }
            replaceBuilders(cloneAllFieldsMap);
            return cloneAllFieldsMap;
        }

        public java.lang.Object getField(T t9) {
            return replaceBuilders(t9, getFieldAllowBuilders(t9));
        }

        java.lang.Object getFieldAllowBuilders(T t9) {
            java.lang.Object obj = this.fields.get(t9);
            return obj instanceof com.google.protobuf.LazyField ? ((com.google.protobuf.LazyField) obj).getValue() : obj;
        }

        public java.lang.Object getRepeatedField(T t9, int i9) {
            if (this.hasNestedBuilders) {
                ensureIsMutable();
            }
            return replaceBuilder(getRepeatedFieldAllowBuilders(t9, i9));
        }

        java.lang.Object getRepeatedFieldAllowBuilders(T t9, int i9) {
            if (!t9.isRepeated()) {
                throw new java.lang.IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            java.lang.Object fieldAllowBuilders = getFieldAllowBuilders(t9);
            if (fieldAllowBuilders != null) {
                return ((java.util.List) fieldAllowBuilders).get(i9);
            }
            throw new java.lang.IndexOutOfBoundsException();
        }

        public int getRepeatedFieldCount(T t9) {
            if (!t9.isRepeated()) {
                throw new java.lang.IllegalArgumentException("getRepeatedFieldCount() can only be called on repeated fields.");
            }
            java.lang.Object fieldAllowBuilders = getFieldAllowBuilders(t9);
            if (fieldAllowBuilders == null) {
                return 0;
            }
            return ((java.util.List) fieldAllowBuilders).size();
        }

        public boolean hasField(T t9) {
            if (t9.isRepeated()) {
                throw new java.lang.IllegalArgumentException("hasField() can only be called on non-repeated fields.");
            }
            return this.fields.get(t9) != null;
        }

        public boolean isInitialized() {
            for (int i9 = 0; i9 < this.fields.getNumArrayEntries(); i9++) {
                if (!com.google.protobuf.FieldSet.isInitialized(this.fields.getArrayEntryAt(i9))) {
                    return false;
                }
            }
            java.util.Iterator<java.util.Map.Entry<T, java.lang.Object>> it = this.fields.getOverflowEntries().iterator();
            while (it.hasNext()) {
                if (!com.google.protobuf.FieldSet.isInitialized(it.next())) {
                    return false;
                }
            }
            return true;
        }

        public void mergeFrom(com.google.protobuf.FieldSet<T> fieldSet) {
            ensureIsMutable();
            for (int i9 = 0; i9 < ((com.google.protobuf.FieldSet) fieldSet).fields.getNumArrayEntries(); i9++) {
                mergeFromField(((com.google.protobuf.FieldSet) fieldSet).fields.getArrayEntryAt(i9));
            }
            java.util.Iterator it = ((com.google.protobuf.FieldSet) fieldSet).fields.getOverflowEntries().iterator();
            while (it.hasNext()) {
                mergeFromField((java.util.Map.Entry) it.next());
            }
        }

        public void setField(T t9, java.lang.Object obj) {
            ensureIsMutable();
            if (!t9.isRepeated()) {
                verifyType(t9, obj);
            } else {
                if (!(obj instanceof java.util.List)) {
                    throw new java.lang.IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                java.util.ArrayList arrayList = new java.util.ArrayList((java.util.List) obj);
                int size = arrayList.size();
                int i9 = 0;
                while (i9 < size) {
                    java.lang.Object obj2 = arrayList.get(i9);
                    i9++;
                    verifyType(t9, obj2);
                    this.hasNestedBuilders = this.hasNestedBuilders || (obj2 instanceof com.google.protobuf.MessageLite.Builder);
                }
                obj = arrayList;
            }
            if (obj instanceof com.google.protobuf.LazyField) {
                this.hasLazyField = true;
            }
            this.hasNestedBuilders = this.hasNestedBuilders || (obj instanceof com.google.protobuf.MessageLite.Builder);
            this.fields.put((com.google.protobuf.SmallSortedMap<T, java.lang.Object>) t9, (T) obj);
        }

        public void setRepeatedField(T t9, int i9, java.lang.Object obj) {
            ensureIsMutable();
            if (!t9.isRepeated()) {
                throw new java.lang.IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            this.hasNestedBuilders = this.hasNestedBuilders || (obj instanceof com.google.protobuf.MessageLite.Builder);
            java.lang.Object fieldAllowBuilders = getFieldAllowBuilders(t9);
            if (fieldAllowBuilders == null) {
                throw new java.lang.IndexOutOfBoundsException();
            }
            verifyType(t9, obj);
            ((java.util.List) fieldAllowBuilders).set(i9, obj);
        }

        private Builder() {
            this(com.google.protobuf.SmallSortedMap.newFieldMap(16));
        }

        private Builder(com.google.protobuf.SmallSortedMap<T, java.lang.Object> smallSortedMap) {
            this.fields = smallSortedMap;
            this.isMutable = true;
        }

        private static <T extends com.google.protobuf.FieldSet.FieldDescriptorLite<T>> void replaceBuilders(java.util.Map.Entry<T, java.lang.Object> entry) {
            entry.setValue(replaceBuilders(entry.getKey(), entry.getValue()));
        }

        private static <T extends com.google.protobuf.FieldSet.FieldDescriptorLite<T>> java.lang.Object replaceBuilders(T t9, java.lang.Object obj) {
            if (obj == null || t9.getLiteJavaType() != com.google.protobuf.WireFormat.JavaType.MESSAGE) {
                return obj;
            }
            if (t9.isRepeated()) {
                if (obj instanceof java.util.List) {
                    java.util.List list = (java.util.List) obj;
                    for (int i9 = 0; i9 < list.size(); i9++) {
                        java.lang.Object obj2 = list.get(i9);
                        java.lang.Object replaceBuilder = replaceBuilder(obj2);
                        if (replaceBuilder != obj2) {
                            if (list == obj) {
                                list = new java.util.ArrayList(list);
                            }
                            list.set(i9, replaceBuilder);
                        }
                    }
                    return list;
                }
                throw new java.lang.IllegalStateException("Repeated field should contains a List but actually contains type: " + obj.getClass());
            }
            return replaceBuilder(obj);
        }
    }

    public interface FieldDescriptorLite<T extends com.google.protobuf.FieldSet.FieldDescriptorLite<T>> extends java.lang.Comparable<T> {
        com.google.protobuf.Internal.EnumLiteMap<?> getEnumType();

        com.google.protobuf.WireFormat.JavaType getLiteJavaType();

        com.google.protobuf.WireFormat.FieldType getLiteType();

        int getNumber();

        com.google.protobuf.MessageLite.Builder internalMergeFrom(com.google.protobuf.MessageLite.Builder builder, com.google.protobuf.MessageLite messageLite);

        boolean isPacked();

        boolean isRepeated();
    }

    /* synthetic */ FieldSet(com.google.protobuf.SmallSortedMap smallSortedMap, com.google.protobuf.FieldSet.AnonymousClass1 anonymousClass1) {
        this(smallSortedMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends com.google.protobuf.FieldSet.FieldDescriptorLite<T>> com.google.protobuf.SmallSortedMap<T, java.lang.Object> cloneAllFieldsMap(com.google.protobuf.SmallSortedMap<T, java.lang.Object> smallSortedMap, boolean z9) {
        com.google.protobuf.SmallSortedMap<T, java.lang.Object> newFieldMap = com.google.protobuf.SmallSortedMap.newFieldMap(16);
        for (int i9 = 0; i9 < smallSortedMap.getNumArrayEntries(); i9++) {
            cloneFieldEntry(newFieldMap, smallSortedMap.getArrayEntryAt(i9), z9);
        }
        java.util.Iterator<java.util.Map.Entry<T, java.lang.Object>> it = smallSortedMap.getOverflowEntries().iterator();
        while (it.hasNext()) {
            cloneFieldEntry(newFieldMap, it.next(), z9);
        }
        return newFieldMap;
    }

    private static <T extends com.google.protobuf.FieldSet.FieldDescriptorLite<T>> void cloneFieldEntry(java.util.Map<T, java.lang.Object> map, java.util.Map.Entry<T, java.lang.Object> entry, boolean z9) {
        T key = entry.getKey();
        java.lang.Object value = entry.getValue();
        if (value instanceof com.google.protobuf.LazyField) {
            map.put(key, ((com.google.protobuf.LazyField) value).getValue());
        } else if (z9 && (value instanceof java.util.List)) {
            map.put(key, new java.util.ArrayList((java.util.List) value));
        } else {
            map.put(key, value);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.Object cloneIfMutable(java.lang.Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        java.lang.System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    static int computeElementSize(com.google.protobuf.WireFormat.FieldType fieldType, int i9, java.lang.Object obj) {
        int computeTagSize = com.google.protobuf.CodedOutputStream.computeTagSize(i9);
        if (fieldType == com.google.protobuf.WireFormat.FieldType.GROUP) {
            computeTagSize *= 2;
        }
        return computeTagSize + computeElementSizeNoTag(fieldType, obj);
    }

    static int computeElementSizeNoTag(com.google.protobuf.WireFormat.FieldType fieldType, java.lang.Object obj) {
        switch (com.google.protobuf.FieldSet.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()]) {
            case 1:
                return com.google.protobuf.CodedOutputStream.computeDoubleSizeNoTag(((java.lang.Double) obj).doubleValue());
            case 2:
                return com.google.protobuf.CodedOutputStream.computeFloatSizeNoTag(((java.lang.Float) obj).floatValue());
            case 3:
                return com.google.protobuf.CodedOutputStream.computeInt64SizeNoTag(((java.lang.Long) obj).longValue());
            case 4:
                return com.google.protobuf.CodedOutputStream.computeUInt64SizeNoTag(((java.lang.Long) obj).longValue());
            case 5:
                return com.google.protobuf.CodedOutputStream.computeInt32SizeNoTag(((java.lang.Integer) obj).intValue());
            case 6:
                return com.google.protobuf.CodedOutputStream.computeFixed64SizeNoTag(((java.lang.Long) obj).longValue());
            case 7:
                return com.google.protobuf.CodedOutputStream.computeFixed32SizeNoTag(((java.lang.Integer) obj).intValue());
            case 8:
                return com.google.protobuf.CodedOutputStream.computeBoolSizeNoTag(((java.lang.Boolean) obj).booleanValue());
            case 9:
                return com.google.protobuf.CodedOutputStream.computeGroupSizeNoTag((com.google.protobuf.MessageLite) obj);
            case 10:
                return obj instanceof com.google.protobuf.LazyField ? com.google.protobuf.CodedOutputStream.computeLazyFieldSizeNoTag((com.google.protobuf.LazyField) obj) : com.google.protobuf.CodedOutputStream.computeMessageSizeNoTag((com.google.protobuf.MessageLite) obj);
            case 11:
                return obj instanceof com.google.protobuf.ByteString ? com.google.protobuf.CodedOutputStream.computeBytesSizeNoTag((com.google.protobuf.ByteString) obj) : com.google.protobuf.CodedOutputStream.computeStringSizeNoTag((java.lang.String) obj);
            case 12:
                return obj instanceof com.google.protobuf.ByteString ? com.google.protobuf.CodedOutputStream.computeBytesSizeNoTag((com.google.protobuf.ByteString) obj) : com.google.protobuf.CodedOutputStream.computeByteArraySizeNoTag((byte[]) obj);
            case 13:
                return com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(((java.lang.Integer) obj).intValue());
            case 14:
                return com.google.protobuf.CodedOutputStream.computeSFixed32SizeNoTag(((java.lang.Integer) obj).intValue());
            case 15:
                return com.google.protobuf.CodedOutputStream.computeSFixed64SizeNoTag(((java.lang.Long) obj).longValue());
            case 16:
                return com.google.protobuf.CodedOutputStream.computeSInt32SizeNoTag(((java.lang.Integer) obj).intValue());
            case 17:
                return com.google.protobuf.CodedOutputStream.computeSInt64SizeNoTag(((java.lang.Long) obj).longValue());
            case 18:
                return obj instanceof com.google.protobuf.Internal.EnumLite ? com.google.protobuf.CodedOutputStream.computeEnumSizeNoTag(((com.google.protobuf.Internal.EnumLite) obj).getNumber()) : com.google.protobuf.CodedOutputStream.computeEnumSizeNoTag(((java.lang.Integer) obj).intValue());
            default:
                throw new java.lang.RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int computeFieldSize(com.google.protobuf.FieldSet.FieldDescriptorLite<?> fieldDescriptorLite, java.lang.Object obj) {
        com.google.protobuf.WireFormat.FieldType liteType = fieldDescriptorLite.getLiteType();
        int number = fieldDescriptorLite.getNumber();
        if (!fieldDescriptorLite.isRepeated()) {
            return computeElementSize(liteType, number, obj);
        }
        int i9 = 0;
        if (fieldDescriptorLite.isPacked()) {
            java.util.Iterator it = ((java.util.List) obj).iterator();
            while (it.hasNext()) {
                i9 += computeElementSizeNoTag(liteType, it.next());
            }
            return com.google.protobuf.CodedOutputStream.computeTagSize(number) + i9 + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(i9);
        }
        java.util.Iterator it2 = ((java.util.List) obj).iterator();
        while (it2.hasNext()) {
            i9 += computeElementSize(liteType, number, it2.next());
        }
        return i9;
    }

    public static <T extends com.google.protobuf.FieldSet.FieldDescriptorLite<T>> com.google.protobuf.FieldSet<T> emptySet() {
        return DEFAULT_INSTANCE;
    }

    static int getWireFormatForFieldType(com.google.protobuf.WireFormat.FieldType fieldType, boolean z9) {
        if (z9) {
            return 2;
        }
        return fieldType.getWireType();
    }

    private static boolean isMessageFieldValueInitialized(java.lang.Object obj) {
        if (obj instanceof com.google.protobuf.MessageLiteOrBuilder) {
            return ((com.google.protobuf.MessageLiteOrBuilder) obj).isInitialized();
        }
        if (obj instanceof com.google.protobuf.LazyField) {
            return true;
        }
        throw new java.lang.IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isValidType(com.google.protobuf.WireFormat.FieldType fieldType, java.lang.Object obj) {
        com.google.protobuf.Internal.checkNotNull(obj);
        switch (com.google.protobuf.FieldSet.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$JavaType[fieldType.getJavaType().ordinal()]) {
            case 7:
                if ((obj instanceof com.google.protobuf.ByteString) || (obj instanceof byte[])) {
                }
                break;
            case 8:
                if ((obj instanceof java.lang.Integer) || (obj instanceof com.google.protobuf.Internal.EnumLite)) {
                }
                break;
            case 9:
                if ((obj instanceof com.google.protobuf.MessageLite) || (obj instanceof com.google.protobuf.LazyField)) {
                }
                break;
        }
        return false;
    }

    private void mergeFromField(java.util.Map.Entry<T, java.lang.Object> entry) {
        T key = entry.getKey();
        java.lang.Object value = entry.getValue();
        if (value instanceof com.google.protobuf.LazyField) {
            value = ((com.google.protobuf.LazyField) value).getValue();
        }
        if (key.isRepeated()) {
            java.lang.Object field = getField(key);
            if (field == null) {
                field = new java.util.ArrayList();
            }
            java.util.Iterator it = ((java.util.List) value).iterator();
            while (it.hasNext()) {
                ((java.util.List) field).add(cloneIfMutable(it.next()));
            }
            this.fields.put((com.google.protobuf.SmallSortedMap<T, java.lang.Object>) key, (T) field);
            return;
        }
        if (key.getLiteJavaType() != com.google.protobuf.WireFormat.JavaType.MESSAGE) {
            this.fields.put((com.google.protobuf.SmallSortedMap<T, java.lang.Object>) key, (T) cloneIfMutable(value));
            return;
        }
        java.lang.Object field2 = getField(key);
        if (field2 == null) {
            this.fields.put((com.google.protobuf.SmallSortedMap<T, java.lang.Object>) key, (T) cloneIfMutable(value));
        } else {
            this.fields.put((com.google.protobuf.SmallSortedMap<T, java.lang.Object>) key, (T) key.internalMergeFrom(((com.google.protobuf.MessageLite) field2).toBuilder(), (com.google.protobuf.MessageLite) value).build());
        }
    }

    public static <T extends com.google.protobuf.FieldSet.FieldDescriptorLite<T>> com.google.protobuf.FieldSet.Builder<T> newBuilder() {
        return new com.google.protobuf.FieldSet.Builder<>((com.google.protobuf.FieldSet.AnonymousClass1) null);
    }

    public static <T extends com.google.protobuf.FieldSet.FieldDescriptorLite<T>> com.google.protobuf.FieldSet<T> newFieldSet() {
        return new com.google.protobuf.FieldSet<>();
    }

    public static java.lang.Object readPrimitiveField(com.google.protobuf.CodedInputStream codedInputStream, com.google.protobuf.WireFormat.FieldType fieldType, boolean z9) throws java.io.IOException {
        return z9 ? com.google.protobuf.WireFormat.readPrimitiveField(codedInputStream, fieldType, com.google.protobuf.WireFormat.Utf8Validation.STRICT) : com.google.protobuf.WireFormat.readPrimitiveField(codedInputStream, fieldType, com.google.protobuf.WireFormat.Utf8Validation.LOOSE);
    }

    private void verifyType(T t9, java.lang.Object obj) {
        if (!isValidType(t9.getLiteType(), obj)) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", java.lang.Integer.valueOf(t9.getNumber()), t9.getLiteType().getJavaType(), obj.getClass().getName()));
        }
    }

    static void writeElement(com.google.protobuf.CodedOutputStream codedOutputStream, com.google.protobuf.WireFormat.FieldType fieldType, int i9, java.lang.Object obj) throws java.io.IOException {
        if (fieldType == com.google.protobuf.WireFormat.FieldType.GROUP) {
            codedOutputStream.writeGroup(i9, (com.google.protobuf.MessageLite) obj);
        } else {
            codedOutputStream.writeTag(i9, getWireFormatForFieldType(fieldType, false));
            writeElementNoTag(codedOutputStream, fieldType, obj);
        }
    }

    static void writeElementNoTag(com.google.protobuf.CodedOutputStream codedOutputStream, com.google.protobuf.WireFormat.FieldType fieldType, java.lang.Object obj) throws java.io.IOException {
        switch (com.google.protobuf.FieldSet.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()]) {
            case 1:
                codedOutputStream.writeDoubleNoTag(((java.lang.Double) obj).doubleValue());
                break;
            case 2:
                codedOutputStream.writeFloatNoTag(((java.lang.Float) obj).floatValue());
                break;
            case 3:
                codedOutputStream.writeInt64NoTag(((java.lang.Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.writeUInt64NoTag(((java.lang.Long) obj).longValue());
                break;
            case 5:
                codedOutputStream.writeInt32NoTag(((java.lang.Integer) obj).intValue());
                break;
            case 6:
                codedOutputStream.writeFixed64NoTag(((java.lang.Long) obj).longValue());
                break;
            case 7:
                codedOutputStream.writeFixed32NoTag(((java.lang.Integer) obj).intValue());
                break;
            case 8:
                codedOutputStream.writeBoolNoTag(((java.lang.Boolean) obj).booleanValue());
                break;
            case 9:
                codedOutputStream.writeGroupNoTag((com.google.protobuf.MessageLite) obj);
                break;
            case 10:
                codedOutputStream.writeMessageNoTag((com.google.protobuf.MessageLite) obj);
                break;
            case 11:
                if (!(obj instanceof com.google.protobuf.ByteString)) {
                    codedOutputStream.writeStringNoTag((java.lang.String) obj);
                    break;
                } else {
                    codedOutputStream.writeBytesNoTag((com.google.protobuf.ByteString) obj);
                    break;
                }
            case 12:
                if (!(obj instanceof com.google.protobuf.ByteString)) {
                    codedOutputStream.writeByteArrayNoTag((byte[]) obj);
                    break;
                } else {
                    codedOutputStream.writeBytesNoTag((com.google.protobuf.ByteString) obj);
                    break;
                }
            case 13:
                codedOutputStream.writeUInt32NoTag(((java.lang.Integer) obj).intValue());
                break;
            case 14:
                codedOutputStream.writeSFixed32NoTag(((java.lang.Integer) obj).intValue());
                break;
            case 15:
                codedOutputStream.writeSFixed64NoTag(((java.lang.Long) obj).longValue());
                break;
            case 16:
                codedOutputStream.writeSInt32NoTag(((java.lang.Integer) obj).intValue());
                break;
            case 17:
                codedOutputStream.writeSInt64NoTag(((java.lang.Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof com.google.protobuf.Internal.EnumLite)) {
                    codedOutputStream.writeEnumNoTag(((java.lang.Integer) obj).intValue());
                    break;
                } else {
                    codedOutputStream.writeEnumNoTag(((com.google.protobuf.Internal.EnumLite) obj).getNumber());
                    break;
                }
        }
    }

    public static void writeField(com.google.protobuf.FieldSet.FieldDescriptorLite<?> fieldDescriptorLite, java.lang.Object obj, com.google.protobuf.CodedOutputStream codedOutputStream) throws java.io.IOException {
        com.google.protobuf.WireFormat.FieldType liteType = fieldDescriptorLite.getLiteType();
        int number = fieldDescriptorLite.getNumber();
        if (!fieldDescriptorLite.isRepeated()) {
            if (obj instanceof com.google.protobuf.LazyField) {
                writeElement(codedOutputStream, liteType, number, ((com.google.protobuf.LazyField) obj).getValue());
                return;
            } else {
                writeElement(codedOutputStream, liteType, number, obj);
                return;
            }
        }
        java.util.List list = (java.util.List) obj;
        if (!fieldDescriptorLite.isPacked()) {
            java.util.Iterator it = list.iterator();
            while (it.hasNext()) {
                writeElement(codedOutputStream, liteType, number, it.next());
            }
            return;
        }
        codedOutputStream.writeTag(number, 2);
        java.util.Iterator it2 = list.iterator();
        int i9 = 0;
        while (it2.hasNext()) {
            i9 += computeElementSizeNoTag(liteType, it2.next());
        }
        codedOutputStream.writeUInt32NoTag(i9);
        java.util.Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            writeElementNoTag(codedOutputStream, liteType, it3.next());
        }
    }

    public void addRepeatedField(T t9, java.lang.Object obj) {
        java.util.List list;
        if (!t9.isRepeated()) {
            throw new java.lang.IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        verifyType(t9, obj);
        java.lang.Object field = getField(t9);
        if (field == null) {
            list = new java.util.ArrayList();
            this.fields.put((com.google.protobuf.SmallSortedMap<T, java.lang.Object>) t9, (T) list);
        } else {
            list = (java.util.List) field;
        }
        list.add(obj);
    }

    public void clear() {
        this.fields.clear();
        this.hasLazyField = false;
    }

    public void clearField(T t9) {
        this.fields.remove(t9);
        if (this.fields.isEmpty()) {
            this.hasLazyField = false;
        }
    }

    java.util.Iterator<java.util.Map.Entry<T, java.lang.Object>> descendingIterator() {
        return this.hasLazyField ? new com.google.protobuf.LazyField.LazyIterator(this.fields.descendingEntrySet().iterator()) : this.fields.descendingEntrySet().iterator();
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof com.google.protobuf.FieldSet) {
            return this.fields.equals(((com.google.protobuf.FieldSet) obj).fields);
        }
        return false;
    }

    public java.util.Map<T, java.lang.Object> getAllFields() {
        if (!this.hasLazyField) {
            return this.fields.isImmutable() ? this.fields : j$.util.DesugarCollections.unmodifiableMap(this.fields);
        }
        com.google.protobuf.SmallSortedMap cloneAllFieldsMap = cloneAllFieldsMap(this.fields, false);
        if (this.fields.isImmutable()) {
            cloneAllFieldsMap.makeImmutable();
        }
        return cloneAllFieldsMap;
    }

    public java.lang.Object getField(T t9) {
        java.lang.Object obj = this.fields.get(t9);
        return obj instanceof com.google.protobuf.LazyField ? ((com.google.protobuf.LazyField) obj).getValue() : obj;
    }

    public int getMessageSetSerializedSize() {
        int i9 = 0;
        for (int i10 = 0; i10 < this.fields.getNumArrayEntries(); i10++) {
            i9 += getMessageSetSerializedSize(this.fields.getArrayEntryAt(i10));
        }
        java.util.Iterator<java.util.Map.Entry<T, java.lang.Object>> it = this.fields.getOverflowEntries().iterator();
        while (it.hasNext()) {
            i9 += getMessageSetSerializedSize(it.next());
        }
        return i9;
    }

    public java.lang.Object getRepeatedField(T t9, int i9) {
        if (!t9.isRepeated()) {
            throw new java.lang.IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        java.lang.Object field = getField(t9);
        if (field != null) {
            return ((java.util.List) field).get(i9);
        }
        throw new java.lang.IndexOutOfBoundsException();
    }

    public int getRepeatedFieldCount(T t9) {
        if (!t9.isRepeated()) {
            throw new java.lang.IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        java.lang.Object field = getField(t9);
        if (field == null) {
            return 0;
        }
        return ((java.util.List) field).size();
    }

    public int getSerializedSize() {
        int i9 = 0;
        for (int i10 = 0; i10 < this.fields.getNumArrayEntries(); i10++) {
            java.util.Map.Entry<T, java.lang.Object> arrayEntryAt = this.fields.getArrayEntryAt(i10);
            i9 += computeFieldSize(arrayEntryAt.getKey(), arrayEntryAt.getValue());
        }
        for (java.util.Map.Entry<T, java.lang.Object> entry : this.fields.getOverflowEntries()) {
            i9 += computeFieldSize(entry.getKey(), entry.getValue());
        }
        return i9;
    }

    public boolean hasField(T t9) {
        if (t9.isRepeated()) {
            throw new java.lang.IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.fields.get(t9) != null;
    }

    public int hashCode() {
        return this.fields.hashCode();
    }

    boolean isEmpty() {
        return this.fields.isEmpty();
    }

    public boolean isImmutable() {
        return this.isImmutable;
    }

    public boolean isInitialized() {
        for (int i9 = 0; i9 < this.fields.getNumArrayEntries(); i9++) {
            if (!isInitialized(this.fields.getArrayEntryAt(i9))) {
                return false;
            }
        }
        java.util.Iterator<java.util.Map.Entry<T, java.lang.Object>> it = this.fields.getOverflowEntries().iterator();
        while (it.hasNext()) {
            if (!isInitialized(it.next())) {
                return false;
            }
        }
        return true;
    }

    public java.util.Iterator<java.util.Map.Entry<T, java.lang.Object>> iterator() {
        return this.hasLazyField ? new com.google.protobuf.LazyField.LazyIterator(this.fields.entrySet().iterator()) : this.fields.entrySet().iterator();
    }

    public void makeImmutable() {
        if (this.isImmutable) {
            return;
        }
        this.fields.makeImmutable();
        this.isImmutable = true;
    }

    public void mergeFrom(com.google.protobuf.FieldSet<T> fieldSet) {
        for (int i9 = 0; i9 < fieldSet.fields.getNumArrayEntries(); i9++) {
            mergeFromField(fieldSet.fields.getArrayEntryAt(i9));
        }
        java.util.Iterator<java.util.Map.Entry<T, java.lang.Object>> it = fieldSet.fields.getOverflowEntries().iterator();
        while (it.hasNext()) {
            mergeFromField(it.next());
        }
    }

    public void setField(T t9, java.lang.Object obj) {
        if (!t9.isRepeated()) {
            verifyType(t9, obj);
        } else {
            if (!(obj instanceof java.util.List)) {
                throw new java.lang.IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            java.util.ArrayList arrayList = new java.util.ArrayList();
            arrayList.addAll((java.util.List) obj);
            int size = arrayList.size();
            int i9 = 0;
            while (i9 < size) {
                java.lang.Object obj2 = arrayList.get(i9);
                i9++;
                verifyType(t9, obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof com.google.protobuf.LazyField) {
            this.hasLazyField = true;
        }
        this.fields.put((com.google.protobuf.SmallSortedMap<T, java.lang.Object>) t9, (T) obj);
    }

    public void setRepeatedField(T t9, int i9, java.lang.Object obj) {
        if (!t9.isRepeated()) {
            throw new java.lang.IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        java.lang.Object field = getField(t9);
        if (field == null) {
            throw new java.lang.IndexOutOfBoundsException();
        }
        verifyType(t9, obj);
        ((java.util.List) field).set(i9, obj);
    }

    public void writeMessageSetTo(com.google.protobuf.CodedOutputStream codedOutputStream) throws java.io.IOException {
        for (int i9 = 0; i9 < this.fields.getNumArrayEntries(); i9++) {
            writeMessageSetTo(this.fields.getArrayEntryAt(i9), codedOutputStream);
        }
        java.util.Iterator<java.util.Map.Entry<T, java.lang.Object>> it = this.fields.getOverflowEntries().iterator();
        while (it.hasNext()) {
            writeMessageSetTo(it.next(), codedOutputStream);
        }
    }

    public void writeTo(com.google.protobuf.CodedOutputStream codedOutputStream) throws java.io.IOException {
        for (int i9 = 0; i9 < this.fields.getNumArrayEntries(); i9++) {
            java.util.Map.Entry<T, java.lang.Object> arrayEntryAt = this.fields.getArrayEntryAt(i9);
            writeField(arrayEntryAt.getKey(), arrayEntryAt.getValue(), codedOutputStream);
        }
        for (java.util.Map.Entry<T, java.lang.Object> entry : this.fields.getOverflowEntries()) {
            writeField(entry.getKey(), entry.getValue(), codedOutputStream);
        }
    }

    private FieldSet() {
        this.fields = com.google.protobuf.SmallSortedMap.newFieldMap(16);
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public com.google.protobuf.FieldSet<T> m4clone() {
        com.google.protobuf.FieldSet<T> newFieldSet = newFieldSet();
        for (int i9 = 0; i9 < this.fields.getNumArrayEntries(); i9++) {
            java.util.Map.Entry<T, java.lang.Object> arrayEntryAt = this.fields.getArrayEntryAt(i9);
            newFieldSet.setField(arrayEntryAt.getKey(), arrayEntryAt.getValue());
        }
        for (java.util.Map.Entry<T, java.lang.Object> entry : this.fields.getOverflowEntries()) {
            newFieldSet.setField(entry.getKey(), entry.getValue());
        }
        newFieldSet.hasLazyField = this.hasLazyField;
        return newFieldSet;
    }

    private FieldSet(boolean z9) {
        this(com.google.protobuf.SmallSortedMap.newFieldMap(0));
        makeImmutable();
    }

    private int getMessageSetSerializedSize(java.util.Map.Entry<T, java.lang.Object> entry) {
        T key = entry.getKey();
        java.lang.Object value = entry.getValue();
        if (key.getLiteJavaType() == com.google.protobuf.WireFormat.JavaType.MESSAGE && !key.isRepeated() && !key.isPacked()) {
            if (value instanceof com.google.protobuf.LazyField) {
                return com.google.protobuf.CodedOutputStream.computeLazyFieldMessageSetExtensionSize(entry.getKey().getNumber(), (com.google.protobuf.LazyField) value);
            }
            return com.google.protobuf.CodedOutputStream.computeMessageSetExtensionSize(entry.getKey().getNumber(), (com.google.protobuf.MessageLite) value);
        }
        return computeFieldSize(key, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends com.google.protobuf.FieldSet.FieldDescriptorLite<T>> boolean isInitialized(java.util.Map.Entry<T, java.lang.Object> entry) {
        T key = entry.getKey();
        if (key.getLiteJavaType() != com.google.protobuf.WireFormat.JavaType.MESSAGE) {
            return true;
        }
        if (key.isRepeated()) {
            java.util.Iterator it = ((java.util.List) entry.getValue()).iterator();
            while (it.hasNext()) {
                if (!isMessageFieldValueInitialized(it.next())) {
                    return false;
                }
            }
            return true;
        }
        return isMessageFieldValueInitialized(entry.getValue());
    }

    private void writeMessageSetTo(java.util.Map.Entry<T, java.lang.Object> entry, com.google.protobuf.CodedOutputStream codedOutputStream) throws java.io.IOException {
        T key = entry.getKey();
        if (key.getLiteJavaType() == com.google.protobuf.WireFormat.JavaType.MESSAGE && !key.isRepeated() && !key.isPacked()) {
            java.lang.Object value = entry.getValue();
            if (value instanceof com.google.protobuf.LazyField) {
                value = ((com.google.protobuf.LazyField) value).getValue();
            }
            codedOutputStream.writeMessageSetExtension(entry.getKey().getNumber(), (com.google.protobuf.MessageLite) value);
            return;
        }
        writeField(key, entry.getValue(), codedOutputStream);
    }

    private FieldSet(com.google.protobuf.SmallSortedMap<T, java.lang.Object> smallSortedMap) {
        this.fields = smallSortedMap;
        makeImmutable();
    }
}
