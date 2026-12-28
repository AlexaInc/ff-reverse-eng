package androidx.emoji2.text;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class m {

    private static class a implements c {

        /* renamed from: a, reason: collision with root package name */
        private final ByteBuffer f6821a;

        a(ByteBuffer byteBuffer) {
            this.f6821a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // androidx.emoji2.text.m.c
        public int a() {
            return this.f6821a.getInt();
        }

        @Override // androidx.emoji2.text.m.c
        public void b(int i5) {
            ByteBuffer byteBuffer = this.f6821a;
            byteBuffer.position(byteBuffer.position() + i5);
        }

        @Override // androidx.emoji2.text.m.c
        public long c() {
            return m.c(this.f6821a.getInt());
        }

        @Override // androidx.emoji2.text.m.c
        public long getPosition() {
            return this.f6821a.position();
        }

        @Override // androidx.emoji2.text.m.c
        public int readUnsignedShort() {
            return m.d(this.f6821a.getShort());
        }
    }

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        private final long f6822a;

        /* renamed from: b, reason: collision with root package name */
        private final long f6823b;

        b(long j5, long j6) {
            this.f6822a = j5;
            this.f6823b = j6;
        }

        long a() {
            return this.f6822a;
        }
    }

    private interface c {
        int a();

        void b(int i5);

        long c();

        long getPosition();

        int readUnsignedShort();
    }

    private static b a(c cVar) {
        long j5;
        cVar.b(4);
        int readUnsignedShort = cVar.readUnsignedShort();
        if (readUnsignedShort > 100) {
            throw new IOException("Cannot read metadata.");
        }
        cVar.b(6);
        int i5 = 0;
        while (true) {
            if (i5 >= readUnsignedShort) {
                j5 = -1;
                break;
            }
            int a5 = cVar.a();
            cVar.b(4);
            j5 = cVar.c();
            cVar.b(4);
            if (1835365473 == a5) {
                break;
            }
            i5++;
        }
        if (j5 != -1) {
            cVar.b((int) (j5 - cVar.getPosition()));
            cVar.b(12);
            long c5 = cVar.c();
            for (int i6 = 0; i6 < c5; i6++) {
                int a6 = cVar.a();
                long c6 = cVar.c();
                long c7 = cVar.c();
                if (1164798569 == a6 || 1701669481 == a6) {
                    return new b(c6 + j5, c7);
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    static l0.b b(ByteBuffer byteBuffer) {
        ByteBuffer duplicate = byteBuffer.duplicate();
        duplicate.position((int) a(new a(duplicate)).a());
        return l0.b.h(duplicate);
    }

    static long c(int i5) {
        return i5 & 4294967295L;
    }

    static int d(short s5) {
        return s5 & 65535;
    }
}
