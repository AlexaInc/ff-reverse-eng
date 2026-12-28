package com.google.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class Internal {
    private static final int DEFAULT_BUFFER_SIZE = 4096;
    public static final byte[] EMPTY_BYTE_ARRAY;
    public static final java.nio.ByteBuffer EMPTY_BYTE_BUFFER;
    public static final com.google.protobuf.CodedInputStream EMPTY_CODED_INPUT_STREAM;
    static final java.nio.charset.Charset US_ASCII = java.nio.charset.Charset.forName("US-ASCII");
    static final java.nio.charset.Charset UTF_8 = java.nio.charset.Charset.forName("UTF-8");
    static final java.nio.charset.Charset ISO_8859_1 = java.nio.charset.Charset.forName("ISO-8859-1");

    public interface BooleanList extends com.google.protobuf.Internal.ProtobufList<java.lang.Boolean> {
        void addBoolean(boolean z9);

        boolean getBoolean(int i9);

        @Override // 
        com.google.protobuf.Internal.ProtobufList<java.lang.Boolean> mutableCopyWithCapacity(int i9);

        boolean setBoolean(int i9, boolean z9);
    }

    public interface DoubleList extends com.google.protobuf.Internal.ProtobufList<java.lang.Double> {
        void addDouble(double d9);

        double getDouble(int i9);

        @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
        com.google.protobuf.Internal.ProtobufList<java.lang.Double> mutableCopyWithCapacity(int i9);

        double setDouble(int i9, double d9);
    }

    public interface EnumLite {
        int getNumber();
    }

    public interface EnumLiteMap<T extends com.google.protobuf.Internal.EnumLite> {
        T findValueByNumber(int i9);
    }

    public interface EnumVerifier {
        boolean isInRange(int i9);
    }

    public interface FloatList extends com.google.protobuf.Internal.ProtobufList<java.lang.Float> {
        void addFloat(float f9);

        float getFloat(int i9);

        @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
        com.google.protobuf.Internal.ProtobufList<java.lang.Float> mutableCopyWithCapacity(int i9);

        float setFloat(int i9, float f9);
    }

    public interface IntList extends com.google.protobuf.Internal.ProtobufList<java.lang.Integer> {
        void addInt(int i9);

        int getInt(int i9);

        @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
        com.google.protobuf.Internal.ProtobufList<java.lang.Integer> mutableCopyWithCapacity(int i9);

        int setInt(int i9, int i10);
    }

    public static class ListAdapter<F, T> extends java.util.AbstractList<T> {
        private final com.google.protobuf.Internal.ListAdapter.Converter<F, T> converter;
        private final java.util.List<F> fromList;

        public interface Converter<F, T> {
            T convert(F f9);
        }

        public ListAdapter(java.util.List<F> list, com.google.protobuf.Internal.ListAdapter.Converter<F, T> converter) {
            this.fromList = list;
            this.converter = converter;
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int i9) {
            return (T) this.converter.convert(this.fromList.get(i9));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.fromList.size();
        }
    }

    public interface LongList extends com.google.protobuf.Internal.ProtobufList<java.lang.Long> {
        void addLong(long j9);

        long getLong(int i9);

        @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
        com.google.protobuf.Internal.ProtobufList<java.lang.Long> mutableCopyWithCapacity(int i9);

        long setLong(int i9, long j9);
    }

    public static class MapAdapter<K, V, RealValue> extends java.util.AbstractMap<K, V> {
        private final java.util.Map<K, RealValue> realMap;
        private final com.google.protobuf.Internal.MapAdapter.Converter<RealValue, V> valueConverter;

        public interface Converter<A, B> {
            A doBackward(B b9);

            B doForward(A a9);
        }

        private class EntryAdapter implements java.util.Map.Entry<K, V> {
            private final java.util.Map.Entry<K, RealValue> realEntry;

            public EntryAdapter(java.util.Map.Entry<K, RealValue> entry) {
                this.realEntry = entry;
            }

            @Override // java.util.Map.Entry
            public boolean equals(java.lang.Object obj) {
                if (obj == this) {
                    return true;
                }
                return (obj instanceof java.util.Map.Entry) && getKey().equals(((java.util.Map.Entry) obj).getKey()) && getValue().equals(getValue());
            }

            @Override // java.util.Map.Entry
            public K getKey() {
                return this.realEntry.getKey();
            }

            @Override // java.util.Map.Entry
            public V getValue() {
                return (V) com.google.protobuf.Internal.MapAdapter.this.valueConverter.doForward(this.realEntry.getValue());
            }

            @Override // java.util.Map.Entry
            public int hashCode() {
                return this.realEntry.hashCode();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Map.Entry
            public V setValue(V v9) {
                java.lang.Object value = this.realEntry.setValue(com.google.protobuf.Internal.MapAdapter.this.valueConverter.doBackward(v9));
                if (value == null) {
                    return null;
                }
                return (V) com.google.protobuf.Internal.MapAdapter.this.valueConverter.doForward(value);
            }
        }

        private class IteratorAdapter implements java.util.Iterator<java.util.Map.Entry<K, V>> {
            private final java.util.Iterator<java.util.Map.Entry<K, RealValue>> realIterator;

            public IteratorAdapter(java.util.Iterator<java.util.Map.Entry<K, RealValue>> it) {
                this.realIterator = it;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.realIterator.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.realIterator.remove();
            }

            @Override // java.util.Iterator
            public java.util.Map.Entry<K, V> next() {
                return new com.google.protobuf.Internal.MapAdapter.EntryAdapter(this.realIterator.next());
            }
        }

        private class SetAdapter extends java.util.AbstractSet<java.util.Map.Entry<K, V>> {
            private final java.util.Set<java.util.Map.Entry<K, RealValue>> realSet;

            public SetAdapter(java.util.Set<java.util.Map.Entry<K, RealValue>> set) {
                this.realSet = set;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public java.util.Iterator<java.util.Map.Entry<K, V>> iterator() {
                return new com.google.protobuf.Internal.MapAdapter.IteratorAdapter(this.realSet.iterator());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.realSet.size();
            }
        }

        public MapAdapter(java.util.Map<K, RealValue> map, com.google.protobuf.Internal.MapAdapter.Converter<RealValue, V> converter) {
            this.realMap = map;
            this.valueConverter = converter;
        }

        public static <T extends com.google.protobuf.Internal.EnumLite> com.google.protobuf.Internal.MapAdapter.Converter<java.lang.Integer, T> newEnumConverter(final com.google.protobuf.Internal.EnumLiteMap<T> enumLiteMap, final T t9) {
            return (com.google.protobuf.Internal.MapAdapter.Converter<java.lang.Integer, T>) new com.google.protobuf.Internal.MapAdapter.Converter<java.lang.Integer, T>() { // from class: com.google.protobuf.Internal.MapAdapter.1
                /* JADX WARN: Incorrect types in method signature: (TT;)Ljava/lang/Integer; */
                @Override // com.google.protobuf.Internal.MapAdapter.Converter
                public java.lang.Integer doBackward(com.google.protobuf.Internal.EnumLite enumLite) {
                    return java.lang.Integer.valueOf(enumLite.getNumber());
                }

                /* JADX WARN: Incorrect return type in method signature: (Ljava/lang/Integer;)TT; */
                @Override // com.google.protobuf.Internal.MapAdapter.Converter
                public com.google.protobuf.Internal.EnumLite doForward(java.lang.Integer num) {
                    com.google.protobuf.Internal.EnumLite findValueByNumber = com.google.protobuf.Internal.EnumLiteMap.this.findValueByNumber(num.intValue());
                    return findValueByNumber == null ? t9 : findValueByNumber;
                }
            };
        }

        @Override // java.util.AbstractMap, java.util.Map
        public java.util.Set<java.util.Map.Entry<K, V>> entrySet() {
            return new com.google.protobuf.Internal.MapAdapter.SetAdapter(this.realMap.entrySet());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(java.lang.Object obj) {
            RealValue realvalue = this.realMap.get(obj);
            if (realvalue == null) {
                return null;
            }
            return this.valueConverter.doForward(realvalue);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V put(K k9, V v9) {
            java.lang.Object put = this.realMap.put(k9, this.valueConverter.doBackward(v9));
            if (put == null) {
                return null;
            }
            return (V) this.valueConverter.doForward(put);
        }
    }

    public interface ProtobufList<E> extends java.util.List<E>, java.util.RandomAccess {
        boolean isModifiable();

        void makeImmutable();

        com.google.protobuf.Internal.ProtobufList<E> mutableCopyWithCapacity(int i9);
    }

    static {
        byte[] bArr = new byte[0];
        EMPTY_BYTE_ARRAY = bArr;
        EMPTY_BYTE_BUFFER = java.nio.ByteBuffer.wrap(bArr);
        EMPTY_CODED_INPUT_STREAM = com.google.protobuf.CodedInputStream.newInstance(bArr);
    }

    private Internal() {
    }

    public static byte[] byteArrayDefaultValue(java.lang.String str) {
        return str.getBytes(ISO_8859_1);
    }

    public static java.nio.ByteBuffer byteBufferDefaultValue(java.lang.String str) {
        return java.nio.ByteBuffer.wrap(byteArrayDefaultValue(str));
    }

    public static com.google.protobuf.ByteString bytesDefaultValue(java.lang.String str) {
        return com.google.protobuf.ByteString.copyFrom(str.getBytes(ISO_8859_1));
    }

    static <T> T checkNotNull(T t9) {
        t9.getClass();
        return t9;
    }

    public static java.nio.ByteBuffer copyByteBuffer(java.nio.ByteBuffer byteBuffer) {
        java.nio.ByteBuffer duplicate = byteBuffer.duplicate();
        duplicate.clear();
        java.nio.ByteBuffer allocate = java.nio.ByteBuffer.allocate(duplicate.capacity());
        allocate.put(duplicate);
        allocate.clear();
        return allocate;
    }

    public static boolean equals(java.util.List<byte[]> list, java.util.List<byte[]> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i9 = 0; i9 < list.size(); i9++) {
            if (!java.util.Arrays.equals(list.get(i9), list2.get(i9))) {
                return false;
            }
        }
        return true;
    }

    public static boolean equalsByteBuffer(java.nio.ByteBuffer byteBuffer, java.nio.ByteBuffer byteBuffer2) {
        if (byteBuffer.capacity() != byteBuffer2.capacity()) {
            return false;
        }
        return byteBuffer.duplicate().clear().equals(byteBuffer2.duplicate().clear());
    }

    public static <T extends com.google.protobuf.MessageLite> T getDefaultInstance(java.lang.Class<T> cls) {
        try {
            java.lang.reflect.Method method = cls.getMethod("getDefaultInstance", null);
            return (T) method.invoke(method, null);
        } catch (java.lang.Exception e9) {
            throw new java.lang.RuntimeException("Failed to get default instance for " + cls, e9);
        }
    }

    public static int hashBoolean(boolean z9) {
        return z9 ? 1231 : 1237;
    }

    public static int hashCode(java.util.List<byte[]> list) {
        java.util.Iterator<byte[]> it = list.iterator();
        int i9 = 1;
        while (it.hasNext()) {
            i9 = (i9 * 31) + hashCode(it.next());
        }
        return i9;
    }

    public static int hashCodeByteBuffer(java.util.List<java.nio.ByteBuffer> list) {
        java.util.Iterator<java.nio.ByteBuffer> it = list.iterator();
        int i9 = 1;
        while (it.hasNext()) {
            i9 = (i9 * 31) + hashCodeByteBuffer(it.next());
        }
        return i9;
    }

    public static int hashEnum(com.google.protobuf.Internal.EnumLite enumLite) {
        return enumLite.getNumber();
    }

    public static int hashEnumList(java.util.List<? extends com.google.protobuf.Internal.EnumLite> list) {
        java.util.Iterator<? extends com.google.protobuf.Internal.EnumLite> it = list.iterator();
        int i9 = 1;
        while (it.hasNext()) {
            i9 = (i9 * 31) + hashEnum(it.next());
        }
        return i9;
    }

    public static int hashLong(long j9) {
        return (int) (j9 ^ (j9 >>> 32));
    }

    public static boolean isValidUtf8(com.google.protobuf.ByteString byteString) {
        return byteString.isValidUtf8();
    }

    static java.lang.Object mergeMessage(java.lang.Object obj, java.lang.Object obj2) {
        return ((com.google.protobuf.MessageLite) obj).toBuilder().mergeFrom((com.google.protobuf.MessageLite) obj2).buildPartial();
    }

    static int partialHash(int i9, byte[] bArr, int i10, int i11) {
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            i9 = (i9 * 31) + bArr[i12];
        }
        return i9;
    }

    public static java.lang.String stringDefaultValue(java.lang.String str) {
        return new java.lang.String(str.getBytes(ISO_8859_1), UTF_8);
    }

    public static byte[] toByteArray(java.lang.String str) {
        return str.getBytes(UTF_8);
    }

    public static java.lang.String toStringUtf8(byte[] bArr) {
        return new java.lang.String(bArr, UTF_8);
    }

    static <T> T checkNotNull(T t9, java.lang.String str) {
        if (t9 != null) {
            return t9;
        }
        throw new java.lang.NullPointerException(str);
    }

    public static boolean isValidUtf8(byte[] bArr) {
        return com.google.protobuf.Utf8.isValidUtf8(bArr);
    }

    public static boolean equalsByteBuffer(java.util.List<java.nio.ByteBuffer> list, java.util.List<java.nio.ByteBuffer> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i9 = 0; i9 < list.size(); i9++) {
            if (!equalsByteBuffer(list.get(i9), list2.get(i9))) {
                return false;
            }
        }
        return true;
    }

    public static int hashCode(byte[] bArr) {
        return hashCode(bArr, 0, bArr.length);
    }

    public static int hashCodeByteBuffer(java.nio.ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            int partialHash = partialHash(byteBuffer.capacity(), byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
            if (partialHash == 0) {
                return 1;
            }
            return partialHash;
        }
        int capacity = byteBuffer.capacity() <= 4096 ? byteBuffer.capacity() : 4096;
        byte[] bArr = new byte[capacity];
        java.nio.ByteBuffer duplicate = byteBuffer.duplicate();
        duplicate.clear();
        int capacity2 = byteBuffer.capacity();
        while (duplicate.remaining() > 0) {
            int remaining = duplicate.remaining() <= capacity ? duplicate.remaining() : capacity;
            duplicate.get(bArr, 0, remaining);
            capacity2 = partialHash(capacity2, bArr, 0, remaining);
        }
        if (capacity2 == 0) {
            return 1;
        }
        return capacity2;
    }

    static int hashCode(byte[] bArr, int i9, int i10) {
        int partialHash = partialHash(i10, bArr, i9, i10);
        if (partialHash == 0) {
            return 1;
        }
        return partialHash;
    }
}
