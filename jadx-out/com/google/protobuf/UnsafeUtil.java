package com.google.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class UnsafeUtil {
    private static final long BOOLEAN_ARRAY_BASE_OFFSET;
    private static final long BOOLEAN_ARRAY_INDEX_SCALE;
    private static final long BUFFER_ADDRESS_OFFSET;
    private static final int BYTE_ARRAY_ALIGNMENT;
    static final long BYTE_ARRAY_BASE_OFFSET;
    private static final long DOUBLE_ARRAY_BASE_OFFSET;
    private static final long DOUBLE_ARRAY_INDEX_SCALE;
    private static final long FLOAT_ARRAY_BASE_OFFSET;
    private static final long FLOAT_ARRAY_INDEX_SCALE;
    private static final long INT_ARRAY_BASE_OFFSET;
    private static final long INT_ARRAY_INDEX_SCALE;
    static final boolean IS_BIG_ENDIAN;
    private static final long LONG_ARRAY_BASE_OFFSET;
    private static final long LONG_ARRAY_INDEX_SCALE;
    private static final long OBJECT_ARRAY_BASE_OFFSET;
    private static final long OBJECT_ARRAY_INDEX_SCALE;
    private static final int STRIDE = 8;
    private static final int STRIDE_ALIGNMENT_MASK = 7;
    private static final sun.misc.Unsafe UNSAFE = getUnsafe();
    private static final java.lang.Class<?> MEMORY_CLASS = com.google.protobuf.Android.getMemoryClass();
    private static final boolean IS_ANDROID_64 = determineAndroidSupportByAddressSize(java.lang.Long.TYPE);
    private static final boolean IS_ANDROID_32 = determineAndroidSupportByAddressSize(java.lang.Integer.TYPE);
    private static final com.google.protobuf.UnsafeUtil.MemoryAccessor MEMORY_ACCESSOR = getMemoryAccessor();
    private static final boolean HAS_UNSAFE_BYTEBUFFER_OPERATIONS = supportsUnsafeByteBufferOperations();
    private static final boolean HAS_UNSAFE_ARRAY_OPERATIONS = supportsUnsafeArrayOperations();

    private static final class Android32MemoryAccessor extends com.google.protobuf.UnsafeUtil.MemoryAccessor {
        private static final long SMALL_ADDRESS_MASK = -1;

        Android32MemoryAccessor(sun.misc.Unsafe unsafe) {
            super(unsafe);
        }

        private static int smallAddress(long j9) {
            return (int) j9;
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void copyMemory(long j9, byte[] bArr, long j10, long j11) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public boolean getBoolean(java.lang.Object obj, long j9) {
            return com.google.protobuf.UnsafeUtil.IS_BIG_ENDIAN ? com.google.protobuf.UnsafeUtil.getBooleanBigEndian(obj, j9) : com.google.protobuf.UnsafeUtil.getBooleanLittleEndian(obj, j9);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public byte getByte(java.lang.Object obj, long j9) {
            return com.google.protobuf.UnsafeUtil.IS_BIG_ENDIAN ? com.google.protobuf.UnsafeUtil.getByteBigEndian(obj, j9) : com.google.protobuf.UnsafeUtil.getByteLittleEndian(obj, j9);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public double getDouble(java.lang.Object obj, long j9) {
            return java.lang.Double.longBitsToDouble(getLong(obj, j9));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public float getFloat(java.lang.Object obj, long j9) {
            return java.lang.Float.intBitsToFloat(getInt(obj, j9));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public int getInt(long j9) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public long getLong(long j9) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public java.lang.Object getStaticObject(java.lang.reflect.Field field) {
            try {
                return field.get(null);
            } catch (java.lang.IllegalAccessException unused) {
                return null;
            }
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putBoolean(java.lang.Object obj, long j9, boolean z9) {
            if (com.google.protobuf.UnsafeUtil.IS_BIG_ENDIAN) {
                com.google.protobuf.UnsafeUtil.putBooleanBigEndian(obj, j9, z9);
            } else {
                com.google.protobuf.UnsafeUtil.putBooleanLittleEndian(obj, j9, z9);
            }
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putByte(java.lang.Object obj, long j9, byte b9) {
            if (com.google.protobuf.UnsafeUtil.IS_BIG_ENDIAN) {
                com.google.protobuf.UnsafeUtil.putByteBigEndian(obj, j9, b9);
            } else {
                com.google.protobuf.UnsafeUtil.putByteLittleEndian(obj, j9, b9);
            }
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putDouble(java.lang.Object obj, long j9, double d9) {
            putLong(obj, j9, java.lang.Double.doubleToLongBits(d9));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putFloat(java.lang.Object obj, long j9, float f9) {
            putInt(obj, j9, java.lang.Float.floatToIntBits(f9));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putInt(long j9, int i9) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putLong(long j9, long j10) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public boolean supportsUnsafeByteBufferOperations() {
            return false;
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void copyMemory(byte[] bArr, long j9, long j10, long j11) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public byte getByte(long j9) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putByte(long j9, byte b9) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    private static final class Android64MemoryAccessor extends com.google.protobuf.UnsafeUtil.MemoryAccessor {
        Android64MemoryAccessor(sun.misc.Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void copyMemory(long j9, byte[] bArr, long j10, long j11) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public boolean getBoolean(java.lang.Object obj, long j9) {
            return com.google.protobuf.UnsafeUtil.IS_BIG_ENDIAN ? com.google.protobuf.UnsafeUtil.getBooleanBigEndian(obj, j9) : com.google.protobuf.UnsafeUtil.getBooleanLittleEndian(obj, j9);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public byte getByte(java.lang.Object obj, long j9) {
            return com.google.protobuf.UnsafeUtil.IS_BIG_ENDIAN ? com.google.protobuf.UnsafeUtil.getByteBigEndian(obj, j9) : com.google.protobuf.UnsafeUtil.getByteLittleEndian(obj, j9);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public double getDouble(java.lang.Object obj, long j9) {
            return java.lang.Double.longBitsToDouble(getLong(obj, j9));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public float getFloat(java.lang.Object obj, long j9) {
            return java.lang.Float.intBitsToFloat(getInt(obj, j9));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public int getInt(long j9) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public long getLong(long j9) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public java.lang.Object getStaticObject(java.lang.reflect.Field field) {
            try {
                return field.get(null);
            } catch (java.lang.IllegalAccessException unused) {
                return null;
            }
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putBoolean(java.lang.Object obj, long j9, boolean z9) {
            if (com.google.protobuf.UnsafeUtil.IS_BIG_ENDIAN) {
                com.google.protobuf.UnsafeUtil.putBooleanBigEndian(obj, j9, z9);
            } else {
                com.google.protobuf.UnsafeUtil.putBooleanLittleEndian(obj, j9, z9);
            }
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putByte(java.lang.Object obj, long j9, byte b9) {
            if (com.google.protobuf.UnsafeUtil.IS_BIG_ENDIAN) {
                com.google.protobuf.UnsafeUtil.putByteBigEndian(obj, j9, b9);
            } else {
                com.google.protobuf.UnsafeUtil.putByteLittleEndian(obj, j9, b9);
            }
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putDouble(java.lang.Object obj, long j9, double d9) {
            putLong(obj, j9, java.lang.Double.doubleToLongBits(d9));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putFloat(java.lang.Object obj, long j9, float f9) {
            putInt(obj, j9, java.lang.Float.floatToIntBits(f9));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putInt(long j9, int i9) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putLong(long j9, long j10) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public boolean supportsUnsafeByteBufferOperations() {
            return false;
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void copyMemory(byte[] bArr, long j9, long j10, long j11) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public byte getByte(long j9) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putByte(long j9, byte b9) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    private static final class JvmMemoryAccessor extends com.google.protobuf.UnsafeUtil.MemoryAccessor {
        JvmMemoryAccessor(sun.misc.Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void copyMemory(long j9, byte[] bArr, long j10, long j11) {
            this.unsafe.copyMemory((java.lang.Object) null, j9, bArr, com.google.protobuf.UnsafeUtil.BYTE_ARRAY_BASE_OFFSET + j10, j11);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public boolean getBoolean(java.lang.Object obj, long j9) {
            return this.unsafe.getBoolean(obj, j9);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public byte getByte(java.lang.Object obj, long j9) {
            return this.unsafe.getByte(obj, j9);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public double getDouble(java.lang.Object obj, long j9) {
            return this.unsafe.getDouble(obj, j9);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public float getFloat(java.lang.Object obj, long j9) {
            return this.unsafe.getFloat(obj, j9);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public int getInt(long j9) {
            return this.unsafe.getInt(j9);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public long getLong(long j9) {
            return this.unsafe.getLong(j9);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public java.lang.Object getStaticObject(java.lang.reflect.Field field) {
            return getObject(this.unsafe.staticFieldBase(field), this.unsafe.staticFieldOffset(field));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putBoolean(java.lang.Object obj, long j9, boolean z9) {
            this.unsafe.putBoolean(obj, j9, z9);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putByte(java.lang.Object obj, long j9, byte b9) {
            this.unsafe.putByte(obj, j9, b9);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putDouble(java.lang.Object obj, long j9, double d9) {
            this.unsafe.putDouble(obj, j9, d9);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putFloat(java.lang.Object obj, long j9, float f9) {
            this.unsafe.putFloat(obj, j9, f9);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putInt(long j9, int i9) {
            this.unsafe.putInt(j9, i9);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putLong(long j9, long j10) {
            this.unsafe.putLong(j9, j10);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public boolean supportsUnsafeArrayOperations() {
            if (!super.supportsUnsafeArrayOperations()) {
                return false;
            }
            try {
                java.lang.Class<?> cls = this.unsafe.getClass();
                java.lang.Class<?> cls2 = java.lang.Long.TYPE;
                cls.getMethod("getByte", java.lang.Object.class, cls2);
                cls.getMethod("putByte", java.lang.Object.class, cls2, java.lang.Byte.TYPE);
                cls.getMethod("getBoolean", java.lang.Object.class, cls2);
                cls.getMethod("putBoolean", java.lang.Object.class, cls2, java.lang.Boolean.TYPE);
                cls.getMethod("getFloat", java.lang.Object.class, cls2);
                cls.getMethod("putFloat", java.lang.Object.class, cls2, java.lang.Float.TYPE);
                cls.getMethod("getDouble", java.lang.Object.class, cls2);
                cls.getMethod("putDouble", java.lang.Object.class, cls2, java.lang.Double.TYPE);
                return true;
            } catch (java.lang.Throwable th) {
                com.google.protobuf.UnsafeUtil.logMissingMethod(th);
                return false;
            }
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public boolean supportsUnsafeByteBufferOperations() {
            if (!super.supportsUnsafeByteBufferOperations()) {
                return false;
            }
            try {
                java.lang.Class<?> cls = this.unsafe.getClass();
                java.lang.Class<?> cls2 = java.lang.Long.TYPE;
                cls.getMethod("getByte", cls2);
                cls.getMethod("putByte", cls2, java.lang.Byte.TYPE);
                cls.getMethod("getInt", cls2);
                cls.getMethod("putInt", cls2, java.lang.Integer.TYPE);
                cls.getMethod("getLong", cls2);
                cls.getMethod("putLong", cls2, cls2);
                cls.getMethod("copyMemory", cls2, cls2, cls2);
                cls.getMethod("copyMemory", java.lang.Object.class, cls2, java.lang.Object.class, cls2, cls2);
                return true;
            } catch (java.lang.Throwable th) {
                com.google.protobuf.UnsafeUtil.logMissingMethod(th);
                return false;
            }
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void copyMemory(byte[] bArr, long j9, long j10, long j11) {
            this.unsafe.copyMemory(bArr, com.google.protobuf.UnsafeUtil.BYTE_ARRAY_BASE_OFFSET + j9, (java.lang.Object) null, j10, j11);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public byte getByte(long j9) {
            return this.unsafe.getByte(j9);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putByte(long j9, byte b9) {
            this.unsafe.putByte(j9, b9);
        }
    }

    private static abstract class MemoryAccessor {
        sun.misc.Unsafe unsafe;

        MemoryAccessor(sun.misc.Unsafe unsafe) {
            this.unsafe = unsafe;
        }

        public final int arrayBaseOffset(java.lang.Class<?> cls) {
            return this.unsafe.arrayBaseOffset(cls);
        }

        public final int arrayIndexScale(java.lang.Class<?> cls) {
            return this.unsafe.arrayIndexScale(cls);
        }

        public abstract void copyMemory(long j9, byte[] bArr, long j10, long j11);

        public abstract void copyMemory(byte[] bArr, long j9, long j10, long j11);

        public abstract boolean getBoolean(java.lang.Object obj, long j9);

        public abstract byte getByte(long j9);

        public abstract byte getByte(java.lang.Object obj, long j9);

        public abstract double getDouble(java.lang.Object obj, long j9);

        public abstract float getFloat(java.lang.Object obj, long j9);

        public abstract int getInt(long j9);

        public final int getInt(java.lang.Object obj, long j9) {
            return this.unsafe.getInt(obj, j9);
        }

        public abstract long getLong(long j9);

        public final long getLong(java.lang.Object obj, long j9) {
            return this.unsafe.getLong(obj, j9);
        }

        public final java.lang.Object getObject(java.lang.Object obj, long j9) {
            return this.unsafe.getObject(obj, j9);
        }

        public abstract java.lang.Object getStaticObject(java.lang.reflect.Field field);

        public final long objectFieldOffset(java.lang.reflect.Field field) {
            return this.unsafe.objectFieldOffset(field);
        }

        public abstract void putBoolean(java.lang.Object obj, long j9, boolean z9);

        public abstract void putByte(long j9, byte b9);

        public abstract void putByte(java.lang.Object obj, long j9, byte b9);

        public abstract void putDouble(java.lang.Object obj, long j9, double d9);

        public abstract void putFloat(java.lang.Object obj, long j9, float f9);

        public abstract void putInt(long j9, int i9);

        public final void putInt(java.lang.Object obj, long j9, int i9) {
            this.unsafe.putInt(obj, j9, i9);
        }

        public abstract void putLong(long j9, long j10);

        public final void putLong(java.lang.Object obj, long j9, long j10) {
            this.unsafe.putLong(obj, j9, j10);
        }

        public final void putObject(java.lang.Object obj, long j9, java.lang.Object obj2) {
            this.unsafe.putObject(obj, j9, obj2);
        }

        public boolean supportsUnsafeArrayOperations() {
            sun.misc.Unsafe unsafe = this.unsafe;
            if (unsafe == null) {
                return false;
            }
            try {
                java.lang.Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", java.lang.reflect.Field.class);
                cls.getMethod("arrayBaseOffset", java.lang.Class.class);
                cls.getMethod("arrayIndexScale", java.lang.Class.class);
                java.lang.Class<?> cls2 = java.lang.Long.TYPE;
                cls.getMethod("getInt", java.lang.Object.class, cls2);
                cls.getMethod("putInt", java.lang.Object.class, cls2, java.lang.Integer.TYPE);
                cls.getMethod("getLong", java.lang.Object.class, cls2);
                cls.getMethod("putLong", java.lang.Object.class, cls2, cls2);
                cls.getMethod("getObject", java.lang.Object.class, cls2);
                cls.getMethod("putObject", java.lang.Object.class, cls2, java.lang.Object.class);
                return true;
            } catch (java.lang.Throwable th) {
                com.google.protobuf.UnsafeUtil.logMissingMethod(th);
                return false;
            }
        }

        public boolean supportsUnsafeByteBufferOperations() {
            sun.misc.Unsafe unsafe = this.unsafe;
            if (unsafe == null) {
                return false;
            }
            try {
                java.lang.Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", java.lang.reflect.Field.class);
                cls.getMethod("getLong", java.lang.Object.class, java.lang.Long.TYPE);
                return com.google.protobuf.UnsafeUtil.bufferAddressField() != null;
            } catch (java.lang.Throwable th) {
                com.google.protobuf.UnsafeUtil.logMissingMethod(th);
                return false;
            }
        }
    }

    static {
        long arrayBaseOffset = arrayBaseOffset(byte[].class);
        BYTE_ARRAY_BASE_OFFSET = arrayBaseOffset;
        BOOLEAN_ARRAY_BASE_OFFSET = arrayBaseOffset(boolean[].class);
        BOOLEAN_ARRAY_INDEX_SCALE = arrayIndexScale(boolean[].class);
        INT_ARRAY_BASE_OFFSET = arrayBaseOffset(int[].class);
        INT_ARRAY_INDEX_SCALE = arrayIndexScale(int[].class);
        LONG_ARRAY_BASE_OFFSET = arrayBaseOffset(long[].class);
        LONG_ARRAY_INDEX_SCALE = arrayIndexScale(long[].class);
        FLOAT_ARRAY_BASE_OFFSET = arrayBaseOffset(float[].class);
        FLOAT_ARRAY_INDEX_SCALE = arrayIndexScale(float[].class);
        DOUBLE_ARRAY_BASE_OFFSET = arrayBaseOffset(double[].class);
        DOUBLE_ARRAY_INDEX_SCALE = arrayIndexScale(double[].class);
        OBJECT_ARRAY_BASE_OFFSET = arrayBaseOffset(java.lang.Object[].class);
        OBJECT_ARRAY_INDEX_SCALE = arrayIndexScale(java.lang.Object[].class);
        BUFFER_ADDRESS_OFFSET = fieldOffset(bufferAddressField());
        BYTE_ARRAY_ALIGNMENT = (int) (arrayBaseOffset & 7);
        IS_BIG_ENDIAN = java.nio.ByteOrder.nativeOrder() == java.nio.ByteOrder.BIG_ENDIAN;
    }

    private UnsafeUtil() {
    }

    static long addressOffset(java.nio.ByteBuffer byteBuffer) {
        return MEMORY_ACCESSOR.getLong(byteBuffer, BUFFER_ADDRESS_OFFSET);
    }

    static <T> T allocateInstance(java.lang.Class<T> cls) {
        try {
            return (T) UNSAFE.allocateInstance(cls);
        } catch (java.lang.InstantiationException e9) {
            throw new java.lang.IllegalStateException(e9);
        }
    }

    private static int arrayBaseOffset(java.lang.Class<?> cls) {
        if (HAS_UNSAFE_ARRAY_OPERATIONS) {
            return MEMORY_ACCESSOR.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int arrayIndexScale(java.lang.Class<?> cls) {
        if (HAS_UNSAFE_ARRAY_OPERATIONS) {
            return MEMORY_ACCESSOR.arrayIndexScale(cls);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.reflect.Field bufferAddressField() {
        java.lang.reflect.Field field;
        if (com.google.protobuf.Android.isOnAndroidDevice() && (field = field(java.nio.Buffer.class, "effectiveDirectAddress")) != null) {
            return field;
        }
        java.lang.reflect.Field field2 = field(java.nio.Buffer.class, "address");
        if (field2 == null || field2.getType() != java.lang.Long.TYPE) {
            return null;
        }
        return field2;
    }

    static void copyMemory(byte[] bArr, long j9, long j10, long j11) {
        MEMORY_ACCESSOR.copyMemory(bArr, j9, j10, j11);
    }

    static boolean determineAndroidSupportByAddressSize(java.lang.Class<?> cls) {
        if (!com.google.protobuf.Android.isOnAndroidDevice()) {
            return false;
        }
        try {
            java.lang.Class<?> cls2 = MEMORY_CLASS;
            java.lang.Class<?> cls3 = java.lang.Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, java.lang.Long.TYPE, cls3);
            java.lang.Class<?> cls4 = java.lang.Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, java.lang.Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (java.lang.Throwable unused) {
            return false;
        }
    }

    private static java.lang.reflect.Field field(java.lang.Class<?> cls, java.lang.String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (java.lang.Throwable unused) {
            return null;
        }
    }

    private static long fieldOffset(java.lang.reflect.Field field) {
        com.google.protobuf.UnsafeUtil.MemoryAccessor memoryAccessor;
        if (field == null || (memoryAccessor = MEMORY_ACCESSOR) == null) {
            return -1L;
        }
        return memoryAccessor.objectFieldOffset(field);
    }

    private static int firstDifferingByteIndexNativeEndian(long j9, long j10) {
        return (IS_BIG_ENDIAN ? java.lang.Long.numberOfLeadingZeros(j9 ^ j10) : java.lang.Long.numberOfTrailingZeros(j9 ^ j10)) >> 3;
    }

    static boolean getBoolean(java.lang.Object obj, long j9) {
        return MEMORY_ACCESSOR.getBoolean(obj, j9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean getBooleanBigEndian(java.lang.Object obj, long j9) {
        return getByteBigEndian(obj, j9) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean getBooleanLittleEndian(java.lang.Object obj, long j9) {
        return getByteLittleEndian(obj, j9) != 0;
    }

    static byte getByte(java.lang.Object obj, long j9) {
        return MEMORY_ACCESSOR.getByte(obj, j9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte getByteBigEndian(java.lang.Object obj, long j9) {
        return (byte) ((getInt(obj, (-4) & j9) >>> ((int) (((~j9) & 3) << 3))) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte getByteLittleEndian(java.lang.Object obj, long j9) {
        return (byte) ((getInt(obj, (-4) & j9) >>> ((int) ((j9 & 3) << 3))) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
    }

    static double getDouble(java.lang.Object obj, long j9) {
        return MEMORY_ACCESSOR.getDouble(obj, j9);
    }

    static float getFloat(java.lang.Object obj, long j9) {
        return MEMORY_ACCESSOR.getFloat(obj, j9);
    }

    static int getInt(java.lang.Object obj, long j9) {
        return MEMORY_ACCESSOR.getInt(obj, j9);
    }

    static long getLong(java.lang.Object obj, long j9) {
        return MEMORY_ACCESSOR.getLong(obj, j9);
    }

    private static com.google.protobuf.UnsafeUtil.MemoryAccessor getMemoryAccessor() {
        sun.misc.Unsafe unsafe = UNSAFE;
        if (unsafe == null) {
            return null;
        }
        if (!com.google.protobuf.Android.isOnAndroidDevice()) {
            return new com.google.protobuf.UnsafeUtil.JvmMemoryAccessor(unsafe);
        }
        if (IS_ANDROID_64) {
            return new com.google.protobuf.UnsafeUtil.Android64MemoryAccessor(unsafe);
        }
        if (IS_ANDROID_32) {
            return new com.google.protobuf.UnsafeUtil.Android32MemoryAccessor(unsafe);
        }
        return null;
    }

    static java.lang.Object getObject(java.lang.Object obj, long j9) {
        return MEMORY_ACCESSOR.getObject(obj, j9);
    }

    static java.lang.Object getStaticObject(java.lang.reflect.Field field) {
        return MEMORY_ACCESSOR.getStaticObject(field);
    }

    static sun.misc.Unsafe getUnsafe() {
        try {
            return (sun.misc.Unsafe) java.security.AccessController.doPrivileged(new java.security.PrivilegedExceptionAction<sun.misc.Unsafe>() { // from class: com.google.protobuf.UnsafeUtil.1
                @Override // java.security.PrivilegedExceptionAction
                public sun.misc.Unsafe run() throws java.lang.Exception {
                    for (java.lang.reflect.Field field : sun.misc.Unsafe.class.getDeclaredFields()) {
                        field.setAccessible(true);
                        java.lang.Object obj = field.get(null);
                        if (sun.misc.Unsafe.class.isInstance(obj)) {
                            return (sun.misc.Unsafe) sun.misc.Unsafe.class.cast(obj);
                        }
                    }
                    return null;
                }
            });
        } catch (java.lang.Throwable unused) {
            return null;
        }
    }

    static boolean hasUnsafeArrayOperations() {
        return HAS_UNSAFE_ARRAY_OPERATIONS;
    }

    static boolean hasUnsafeByteBufferOperations() {
        return HAS_UNSAFE_BYTEBUFFER_OPERATIONS;
    }

    static boolean isAndroid64() {
        return IS_ANDROID_64;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void logMissingMethod(java.lang.Throwable th) {
        java.util.logging.Logger.getLogger(com.google.protobuf.UnsafeUtil.class.getName()).log(java.util.logging.Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    static int mismatch(byte[] bArr, int i9, byte[] bArr2, int i10, int i11) {
        if (i9 < 0 || i10 < 0 || i11 < 0 || i9 + i11 > bArr.length || i10 + i11 > bArr2.length) {
            throw new java.lang.IndexOutOfBoundsException();
        }
        int i12 = 0;
        if (HAS_UNSAFE_ARRAY_OPERATIONS) {
            for (int i13 = (BYTE_ARRAY_ALIGNMENT + i9) & 7; i12 < i11 && (i13 & 7) != 0; i13++) {
                if (bArr[i9 + i12] != bArr2[i10 + i12]) {
                    return i12;
                }
                i12++;
            }
            int i14 = ((i11 - i12) & (-8)) + i12;
            while (i12 < i14) {
                long j9 = BYTE_ARRAY_BASE_OFFSET;
                long j10 = i12;
                long j11 = getLong((java.lang.Object) bArr, i9 + j9 + j10);
                long j12 = getLong((java.lang.Object) bArr2, j9 + i10 + j10);
                if (j11 != j12) {
                    return i12 + firstDifferingByteIndexNativeEndian(j11, j12);
                }
                i12 += 8;
            }
        }
        while (i12 < i11) {
            if (bArr[i9 + i12] != bArr2[i10 + i12]) {
                return i12;
            }
            i12++;
        }
        return -1;
    }

    static long objectFieldOffset(java.lang.reflect.Field field) {
        return MEMORY_ACCESSOR.objectFieldOffset(field);
    }

    static void putBoolean(java.lang.Object obj, long j9, boolean z9) {
        MEMORY_ACCESSOR.putBoolean(obj, j9, z9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void putBooleanBigEndian(java.lang.Object obj, long j9, boolean z9) {
        putByteBigEndian(obj, j9, z9 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void putBooleanLittleEndian(java.lang.Object obj, long j9, boolean z9) {
        putByteLittleEndian(obj, j9, z9 ? (byte) 1 : (byte) 0);
    }

    static void putByte(java.lang.Object obj, long j9, byte b9) {
        MEMORY_ACCESSOR.putByte(obj, j9, b9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void putByteBigEndian(java.lang.Object obj, long j9, byte b9) {
        long j10 = (-4) & j9;
        int i9 = getInt(obj, j10);
        int i10 = ((~((int) j9)) & 3) << 3;
        putInt(obj, j10, ((255 & b9) << i10) | (i9 & (~(com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE << i10))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void putByteLittleEndian(java.lang.Object obj, long j9, byte b9) {
        long j10 = (-4) & j9;
        int i9 = (((int) j9) & 3) << 3;
        putInt(obj, j10, ((255 & b9) << i9) | (getInt(obj, j10) & (~(com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE << i9))));
    }

    static void putDouble(java.lang.Object obj, long j9, double d9) {
        MEMORY_ACCESSOR.putDouble(obj, j9, d9);
    }

    static void putFloat(java.lang.Object obj, long j9, float f9) {
        MEMORY_ACCESSOR.putFloat(obj, j9, f9);
    }

    static void putInt(java.lang.Object obj, long j9, int i9) {
        MEMORY_ACCESSOR.putInt(obj, j9, i9);
    }

    static void putLong(java.lang.Object obj, long j9, long j10) {
        MEMORY_ACCESSOR.putLong(obj, j9, j10);
    }

    static void putObject(java.lang.Object obj, long j9, java.lang.Object obj2) {
        MEMORY_ACCESSOR.putObject(obj, j9, obj2);
    }

    private static boolean supportsUnsafeArrayOperations() {
        com.google.protobuf.UnsafeUtil.MemoryAccessor memoryAccessor = MEMORY_ACCESSOR;
        if (memoryAccessor == null) {
            return false;
        }
        return memoryAccessor.supportsUnsafeArrayOperations();
    }

    private static boolean supportsUnsafeByteBufferOperations() {
        com.google.protobuf.UnsafeUtil.MemoryAccessor memoryAccessor = MEMORY_ACCESSOR;
        if (memoryAccessor == null) {
            return false;
        }
        return memoryAccessor.supportsUnsafeByteBufferOperations();
    }

    static void copyMemory(long j9, byte[] bArr, long j10, long j11) {
        MEMORY_ACCESSOR.copyMemory(j9, bArr, j10, j11);
    }

    static boolean getBoolean(boolean[] zArr, long j9) {
        return MEMORY_ACCESSOR.getBoolean(zArr, BOOLEAN_ARRAY_BASE_OFFSET + (j9 * BOOLEAN_ARRAY_INDEX_SCALE));
    }

    static byte getByte(byte[] bArr, long j9) {
        return MEMORY_ACCESSOR.getByte(bArr, BYTE_ARRAY_BASE_OFFSET + j9);
    }

    static double getDouble(double[] dArr, long j9) {
        return MEMORY_ACCESSOR.getDouble(dArr, DOUBLE_ARRAY_BASE_OFFSET + (j9 * DOUBLE_ARRAY_INDEX_SCALE));
    }

    static float getFloat(float[] fArr, long j9) {
        return MEMORY_ACCESSOR.getFloat(fArr, FLOAT_ARRAY_BASE_OFFSET + (j9 * FLOAT_ARRAY_INDEX_SCALE));
    }

    static int getInt(int[] iArr, long j9) {
        return MEMORY_ACCESSOR.getInt(iArr, INT_ARRAY_BASE_OFFSET + (j9 * INT_ARRAY_INDEX_SCALE));
    }

    static long getLong(long[] jArr, long j9) {
        return MEMORY_ACCESSOR.getLong(jArr, LONG_ARRAY_BASE_OFFSET + (j9 * LONG_ARRAY_INDEX_SCALE));
    }

    static java.lang.Object getObject(java.lang.Object[] objArr, long j9) {
        return MEMORY_ACCESSOR.getObject(objArr, OBJECT_ARRAY_BASE_OFFSET + (j9 * OBJECT_ARRAY_INDEX_SCALE));
    }

    static void putBoolean(boolean[] zArr, long j9, boolean z9) {
        MEMORY_ACCESSOR.putBoolean(zArr, BOOLEAN_ARRAY_BASE_OFFSET + (j9 * BOOLEAN_ARRAY_INDEX_SCALE), z9);
    }

    static void putByte(byte[] bArr, long j9, byte b9) {
        MEMORY_ACCESSOR.putByte(bArr, BYTE_ARRAY_BASE_OFFSET + j9, b9);
    }

    static void putDouble(double[] dArr, long j9, double d9) {
        MEMORY_ACCESSOR.putDouble(dArr, DOUBLE_ARRAY_BASE_OFFSET + (j9 * DOUBLE_ARRAY_INDEX_SCALE), d9);
    }

    static void putFloat(float[] fArr, long j9, float f9) {
        MEMORY_ACCESSOR.putFloat(fArr, FLOAT_ARRAY_BASE_OFFSET + (j9 * FLOAT_ARRAY_INDEX_SCALE), f9);
    }

    static void putInt(int[] iArr, long j9, int i9) {
        MEMORY_ACCESSOR.putInt(iArr, INT_ARRAY_BASE_OFFSET + (j9 * INT_ARRAY_INDEX_SCALE), i9);
    }

    static void putLong(long[] jArr, long j9, long j10) {
        MEMORY_ACCESSOR.putLong(jArr, LONG_ARRAY_BASE_OFFSET + (j9 * LONG_ARRAY_INDEX_SCALE), j10);
    }

    static void putObject(java.lang.Object[] objArr, long j9, java.lang.Object obj) {
        MEMORY_ACCESSOR.putObject(objArr, OBJECT_ARRAY_BASE_OFFSET + (j9 * OBJECT_ARRAY_INDEX_SCALE), obj);
    }

    static void copyMemory(byte[] bArr, long j9, byte[] bArr2, long j10, long j11) {
        java.lang.System.arraycopy(bArr, (int) j9, bArr2, (int) j10, (int) j11);
    }

    static byte getByte(long j9) {
        return MEMORY_ACCESSOR.getByte(j9);
    }

    static int getInt(long j9) {
        return MEMORY_ACCESSOR.getInt(j9);
    }

    static long getLong(long j9) {
        return MEMORY_ACCESSOR.getLong(j9);
    }

    static void putByte(long j9, byte b9) {
        MEMORY_ACCESSOR.putByte(j9, b9);
    }

    static void putInt(long j9, int i9) {
        MEMORY_ACCESSOR.putInt(j9, i9);
    }

    static void putLong(long j9, long j10) {
        MEMORY_ACCESSOR.putLong(j9, j10);
    }
}
