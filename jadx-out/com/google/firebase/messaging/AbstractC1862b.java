package com.google.firebase.messaging;

/* renamed from: com.google.firebase.messaging.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class AbstractC1862b {
    private static byte[] a(java.util.Queue queue, int i9) {
        if (queue.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = (byte[]) queue.remove();
        if (bArr.length == i9) {
            return bArr;
        }
        int length = i9 - bArr.length;
        byte[] copyOf = java.util.Arrays.copyOf(bArr, i9);
        while (length > 0) {
            byte[] bArr2 = (byte[]) queue.remove();
            int min = java.lang.Math.min(length, bArr2.length);
            java.lang.System.arraycopy(bArr2, 0, copyOf, i9 - length, min);
            length -= min;
        }
        return copyOf;
    }

    public static java.io.InputStream b(java.io.InputStream inputStream, long j9) {
        return new com.google.firebase.messaging.AbstractC1862b.a(inputStream, j9);
    }

    private static int c(long j9) {
        if (j9 > 2147483647L) {
            return com.google.protobuf.Reader.READ_DONE;
        }
        if (j9 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j9;
    }

    public static byte[] d(java.io.InputStream inputStream) {
        return e(inputStream, new java.util.ArrayDeque(20), 0);
    }

    private static byte[] e(java.io.InputStream inputStream, java.util.Queue queue, int i9) {
        int min = java.lang.Math.min(8192, java.lang.Math.max(128, java.lang.Integer.highestOneBit(i9) * 2));
        while (i9 < 2147483639) {
            int min2 = java.lang.Math.min(min, 2147483639 - i9);
            byte[] bArr = new byte[min2];
            queue.add(bArr);
            int i10 = 0;
            while (i10 < min2) {
                int read = inputStream.read(bArr, i10, min2 - i10);
                if (read == -1) {
                    return a(queue, i9);
                }
                i10 += read;
                i9 += read;
            }
            min = c(min * (min < 4096 ? 4 : 2));
        }
        if (inputStream.read() == -1) {
            return a(queue, 2147483639);
        }
        throw new java.lang.OutOfMemoryError("input is too large to fit in a byte array");
    }

    /* renamed from: com.google.firebase.messaging.b$a */
    private static final class a extends java.io.FilterInputStream {

        /* renamed from: a, reason: collision with root package name */
        private long f22389a;

        /* renamed from: b, reason: collision with root package name */
        private long f22390b;

        a(java.io.InputStream inputStream, long j9) {
            super(inputStream);
            this.f22390b = -1L;
            this.f22389a = j9;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int available() {
            return (int) java.lang.Math.min(((java.io.FilterInputStream) this).in.available(), this.f22389a);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void mark(int i9) {
            ((java.io.FilterInputStream) this).in.mark(i9);
            this.f22390b = this.f22389a;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() {
            if (this.f22389a == 0) {
                return -1;
            }
            int read = ((java.io.FilterInputStream) this).in.read();
            if (read != -1) {
                this.f22389a--;
            }
            return read;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void reset() {
            if (!((java.io.FilterInputStream) this).in.markSupported()) {
                throw new java.io.IOException("Mark not supported");
            }
            if (this.f22390b == -1) {
                throw new java.io.IOException("Mark not set");
            }
            ((java.io.FilterInputStream) this).in.reset();
            this.f22389a = this.f22390b;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public long skip(long j9) {
            long skip = ((java.io.FilterInputStream) this).in.skip(java.lang.Math.min(j9, this.f22389a));
            this.f22389a -= skip;
            return skip;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i9, int i10) {
            long j9 = this.f22389a;
            if (j9 == 0) {
                return -1;
            }
            int read = ((java.io.FilterInputStream) this).in.read(bArr, i9, (int) java.lang.Math.min(i10, j9));
            if (read != -1) {
                this.f22389a -= read;
            }
            return read;
        }
    }
}
