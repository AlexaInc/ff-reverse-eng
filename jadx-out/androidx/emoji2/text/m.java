package androidx.emoji2.text;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class m {

    private static class a implements androidx.emoji2.text.m.c {

        /* renamed from: a, reason: collision with root package name */
        private final java.nio.ByteBuffer f9787a;

        a(java.nio.ByteBuffer byteBuffer) {
            this.f9787a = byteBuffer;
            byteBuffer.order(java.nio.ByteOrder.BIG_ENDIAN);
        }

        @Override // androidx.emoji2.text.m.c
        public int a() {
            return this.f9787a.getInt();
        }

        @Override // androidx.emoji2.text.m.c
        public void b(int i9) {
            java.nio.ByteBuffer byteBuffer = this.f9787a;
            byteBuffer.position(byteBuffer.position() + i9);
        }

        @Override // androidx.emoji2.text.m.c
        public long c() {
            return androidx.emoji2.text.m.c(this.f9787a.getInt());
        }

        @Override // androidx.emoji2.text.m.c
        public long getPosition() {
            return this.f9787a.position();
        }

        @Override // androidx.emoji2.text.m.c
        public int readUnsignedShort() {
            return androidx.emoji2.text.m.d(this.f9787a.getShort());
        }
    }

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        private final long f9788a;

        /* renamed from: b, reason: collision with root package name */
        private final long f9789b;

        b(long j9, long j10) {
            this.f9788a = j9;
            this.f9789b = j10;
        }

        long a() {
            return this.f9788a;
        }
    }

    private interface c {
        int a();

        void b(int i9);

        long c();

        long getPosition();

        int readUnsignedShort();
    }

    private static androidx.emoji2.text.m.b a(androidx.emoji2.text.m.c cVar) {
        long j9;
        cVar.b(4);
        int readUnsignedShort = cVar.readUnsignedShort();
        if (readUnsignedShort > 100) {
            throw new java.io.IOException("Cannot read metadata.");
        }
        cVar.b(6);
        int i9 = 0;
        while (true) {
            if (i9 >= readUnsignedShort) {
                j9 = -1;
                break;
            }
            int a9 = cVar.a();
            cVar.b(4);
            j9 = cVar.c();
            cVar.b(4);
            if (1835365473 == a9) {
                break;
            }
            i9++;
        }
        if (j9 != -1) {
            cVar.b((int) (j9 - cVar.getPosition()));
            cVar.b(12);
            long c9 = cVar.c();
            for (int i10 = 0; i10 < c9; i10++) {
                int a10 = cVar.a();
                long c10 = cVar.c();
                long c11 = cVar.c();
                if (1164798569 == a10 || 1701669481 == a10) {
                    return new androidx.emoji2.text.m.b(c10 + j9, c11);
                }
            }
        }
        throw new java.io.IOException("Cannot read metadata.");
    }

    static l0.b b(java.nio.ByteBuffer byteBuffer) {
        java.nio.ByteBuffer duplicate = byteBuffer.duplicate();
        duplicate.position((int) a(new androidx.emoji2.text.m.a(duplicate)).a());
        return l0.b.h(duplicate);
    }

    static long c(int i9) {
        return i9 & 4294967295L;
    }

    static int d(short s9) {
        return s9 & 65535;
    }
}
