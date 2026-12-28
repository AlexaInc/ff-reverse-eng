package O2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b implements java.io.Closeable, java.lang.AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final java.io.FileOutputStream f3010a;

    /* renamed from: b, reason: collision with root package name */
    private final l6.c f3011b;

    /* renamed from: c, reason: collision with root package name */
    private final l6.C2922b f3012c;

    /* renamed from: d, reason: collision with root package name */
    private final l6.C2921a f3013d;

    /* renamed from: e, reason: collision with root package name */
    private int f3014e;

    /* renamed from: f, reason: collision with root package name */
    private int f3015f;

    /* renamed from: g, reason: collision with root package name */
    private final int f3016g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f3017h;

    /* renamed from: i, reason: collision with root package name */
    private final O2.b.a f3018i;

    static class a {

        /* renamed from: a, reason: collision with root package name */
        private final int f3019a;

        /* renamed from: b, reason: collision with root package name */
        private final int f3020b;

        /* renamed from: c, reason: collision with root package name */
        private final java.util.Deque f3021c;

        /* renamed from: d, reason: collision with root package name */
        private long f3022d = 0;

        /* renamed from: O2.b$a$a, reason: collision with other inner class name */
        static final class C0053a {

            /* renamed from: a, reason: collision with root package name */
            final byte[] f3023a;

            /* renamed from: b, reason: collision with root package name */
            final long f3024b;

            /* renamed from: c, reason: collision with root package name */
            final boolean f3025c;

            C0053a(byte[] bArr, long j9, boolean z9) {
                this.f3023a = bArr;
                this.f3024b = j9;
                this.f3025c = z9;
            }
        }

        a(int i9, int i10, int i11, int i12) {
            if (i9 <= 0) {
                throw new java.lang.IllegalArgumentException("sampleRate");
            }
            if (i10 <= 0 || com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF % i10 != 0) {
                throw new java.lang.IllegalArgumentException("frameMs must divide 1000");
            }
            if (i11 <= 0) {
                throw new java.lang.IllegalArgumentException("channelCount");
            }
            if (i12 <= 0) {
                throw new java.lang.IllegalArgumentException("seconds");
            }
            this.f3019a = (i9 * i10) / com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF;
            int i13 = i12 * (com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF / i10);
            this.f3020b = i13;
            this.f3021c = new java.util.ArrayDeque(i13);
        }

        synchronized void a() {
            this.f3021c.clear();
            this.f3022d = 0L;
        }

        synchronized void b(byte[] bArr, long j9, boolean z9) {
            if (bArr != null) {
                if (bArr.length != 0) {
                    byte[] bArr2 = new byte[bArr.length];
                    java.lang.System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f3021c.addLast(new O2.b.a.C0053a(bArr2, j9, z9));
                    while (this.f3021c.size() > this.f3020b) {
                        this.f3021c.removeFirst();
                    }
                }
            }
        }

        synchronized O2.b.a.C0053a[] c() {
            return (O2.b.a.C0053a[]) this.f3021c.toArray(new O2.b.a.C0053a[0]);
        }
    }

    public b(java.io.File file, int i9, int i10, int i11) {
        l6.c cVar = new l6.c();
        this.f3011b = cVar;
        this.f3012c = new l6.C2922b();
        this.f3013d = new l6.C2921a();
        this.f3014e = 48000;
        this.f3015f = 1;
        this.f3016g = 10;
        this.f3017h = false;
        this.f3010a = new java.io.FileOutputStream(file);
        this.f3015f = i9;
        this.f3014e = i10;
        this.f3018i = new O2.b.a(i10, 10, i9, i11);
        cVar.e(new java.util.Random().nextInt());
        e(312);
        f("JoggOggOpusWriter");
    }

    private synchronized void a(byte[] bArr, long j9, boolean z9) {
        if (bArr != null) {
            if (bArr.length != 0) {
                l6.C2921a c2921a = this.f3013d;
                c2921a.f28722a = bArr;
                c2921a.f28723b = 0;
                c2921a.f28724c = bArr.length;
                c2921a.f28725d = 0;
                c2921a.f28726e = z9 ? 1 : 0;
                c2921a.f28727f = j9;
                c2921a.f28728g++;
                this.f3011b.g(c2921a);
                b(false);
            }
        }
    }

    private void b(boolean z9) {
        while (true) {
            l6.c cVar = this.f3011b;
            l6.C2922b c2922b = this.f3012c;
            if ((z9 ? cVar.c(c2922b) : cVar.h(c2922b)) == 0) {
                return;
            }
            java.io.FileOutputStream fileOutputStream = this.f3010a;
            l6.C2922b c2922b2 = this.f3012c;
            fileOutputStream.write(c2922b2.f28730a, c2922b2.f28731b, c2922b2.f28732c);
            java.io.FileOutputStream fileOutputStream2 = this.f3010a;
            l6.C2922b c2922b3 = this.f3012c;
            fileOutputStream2.write(c2922b3.f28733d, c2922b3.f28734e, c2922b3.f28735f);
        }
    }

    private static byte[] c(int i9, int i10, int i11) {
        java.nio.ByteBuffer order = java.nio.ByteBuffer.allocate(19).order(java.nio.ByteOrder.LITTLE_ENDIAN);
        order.put("OpusHead".getBytes(java.nio.charset.StandardCharsets.US_ASCII));
        order.put((byte) 1);
        order.put((byte) i9);
        order.putShort((short) i10);
        order.putInt(i11);
        order.putShort((short) 0);
        order.put((byte) 0);
        return order.array();
    }

    private static byte[] d(java.lang.String str) {
        byte[] bytes = "OpusTags".getBytes(java.nio.charset.StandardCharsets.US_ASCII);
        byte[] bytes2 = str.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        java.nio.ByteBuffer order = java.nio.ByteBuffer.allocate(bytes.length + 4 + bytes2.length + 4).order(java.nio.ByteOrder.LITTLE_ENDIAN);
        order.put(bytes);
        order.putInt(bytes2.length);
        order.put(bytes2);
        order.putInt(0);
        return order.array();
    }

    private void e(int i9) {
        byte[] c9 = c(this.f3015f, i9, this.f3014e);
        l6.C2921a c2921a = this.f3013d;
        c2921a.f28722a = c9;
        c2921a.f28723b = 0;
        c2921a.f28724c = c9.length;
        c2921a.f28725d = 1;
        c2921a.f28726e = 0;
        c2921a.f28727f = 0L;
        c2921a.f28728g = 0L;
        this.f3011b.g(c2921a);
        b(true);
    }

    private void f(java.lang.String str) {
        byte[] d9 = d(str);
        l6.C2921a c2921a = this.f3013d;
        c2921a.f28722a = d9;
        c2921a.f28723b = 0;
        c2921a.f28724c = d9.length;
        c2921a.f28725d = 0;
        c2921a.f28726e = 0;
        c2921a.f28727f = 0L;
        c2921a.f28728g++;
        this.f3011b.g(c2921a);
        b(true);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.f3017h) {
                return;
            }
            this.f3017h = true;
            for (O2.b.a.C0053a c0053a : this.f3018i.c()) {
                a(c0053a.f3023a, c0053a.f3024b, c0053a.f3025c);
            }
            b(true);
            this.f3018i.a();
            this.f3011b.b();
            this.f3010a.flush();
            this.f3010a.close();
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    public synchronized void g(byte[] bArr, long j9, boolean z9) {
        if (this.f3017h) {
            throw new java.lang.IllegalStateException("writer closed");
        }
        this.f3018i.b(bArr, j9, z9);
    }
}
