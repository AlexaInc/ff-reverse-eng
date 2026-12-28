package com.google.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class ByteBufferWriter {
    private static final java.lang.ThreadLocal<java.lang.ref.SoftReference<byte[]>> BUFFER = new java.lang.ThreadLocal<>();
    private static final float BUFFER_REALLOCATION_THRESHOLD = 0.5f;
    private static final long CHANNEL_FIELD_OFFSET;
    private static final java.lang.Class<?> FILE_OUTPUT_STREAM_CLASS;
    private static final int MAX_CACHED_BUFFER_SIZE = 16384;
    private static final int MIN_CACHED_BUFFER_SIZE = 1024;

    static {
        java.lang.Class<?> safeGetClass = safeGetClass("java.io.FileOutputStream");
        FILE_OUTPUT_STREAM_CLASS = safeGetClass;
        CHANNEL_FIELD_OFFSET = getChannelFieldOffset(safeGetClass);
    }

    private ByteBufferWriter() {
    }

    static void clearCachedBuffer() {
        BUFFER.set(null);
    }

    private static byte[] getBuffer() {
        java.lang.ref.SoftReference<byte[]> softReference = BUFFER.get();
        if (softReference == null) {
            return null;
        }
        return softReference.get();
    }

    private static long getChannelFieldOffset(java.lang.Class<?> cls) {
        if (cls == null) {
            return -1L;
        }
        try {
            if (com.google.protobuf.UnsafeUtil.hasUnsafeArrayOperations()) {
                return com.google.protobuf.UnsafeUtil.objectFieldOffset(cls.getDeclaredField(com.appsflyer.AppsFlyerProperties.CHANNEL));
            }
            return -1L;
        } catch (java.lang.Throwable unused) {
            return -1L;
        }
    }

    private static byte[] getOrCreateBuffer(int i9) {
        int max = java.lang.Math.max(i9, MIN_CACHED_BUFFER_SIZE);
        byte[] buffer = getBuffer();
        if (buffer != null && !needToReallocate(max, buffer.length)) {
            return buffer;
        }
        byte[] bArr = new byte[max];
        if (max <= MAX_CACHED_BUFFER_SIZE) {
            setBuffer(bArr);
        }
        return bArr;
    }

    private static boolean needToReallocate(int i9, int i10) {
        return i10 < i9 && ((float) i10) < ((float) i9) * BUFFER_REALLOCATION_THRESHOLD;
    }

    private static java.lang.Class<?> safeGetClass(java.lang.String str) {
        try {
            return java.lang.Class.forName(str);
        } catch (java.lang.ClassNotFoundException unused) {
            return null;
        }
    }

    private static void setBuffer(byte[] bArr) {
        BUFFER.set(new java.lang.ref.SoftReference<>(bArr));
    }

    static void write(java.nio.ByteBuffer byteBuffer, java.io.OutputStream outputStream) throws java.io.IOException {
        int position = byteBuffer.position();
        try {
            if (byteBuffer.hasArray()) {
                outputStream.write(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            } else if (!writeToChannel(byteBuffer, outputStream)) {
                byte[] orCreateBuffer = getOrCreateBuffer(byteBuffer.remaining());
                while (byteBuffer.hasRemaining()) {
                    int min = java.lang.Math.min(byteBuffer.remaining(), orCreateBuffer.length);
                    byteBuffer.get(orCreateBuffer, 0, min);
                    outputStream.write(orCreateBuffer, 0, min);
                }
            }
            byteBuffer.position(position);
        } catch (java.lang.Throwable th) {
            byteBuffer.position(position);
            throw th;
        }
    }

    private static boolean writeToChannel(java.nio.ByteBuffer byteBuffer, java.io.OutputStream outputStream) throws java.io.IOException {
        java.nio.channels.WritableByteChannel writableByteChannel;
        long j9 = CHANNEL_FIELD_OFFSET;
        if (j9 < 0 || !FILE_OUTPUT_STREAM_CLASS.isInstance(outputStream)) {
            return false;
        }
        try {
            writableByteChannel = (java.nio.channels.WritableByteChannel) com.google.protobuf.UnsafeUtil.getObject(outputStream, j9);
        } catch (java.lang.ClassCastException unused) {
            writableByteChannel = null;
        }
        if (writableByteChannel == null) {
            return false;
        }
        writableByteChannel.write(byteBuffer);
        return true;
    }
}
