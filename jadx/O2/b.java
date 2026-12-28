package O2;

import com.FF.voiceengine.FFVoiceConst;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Random;
import l6.c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b implements Closeable, AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final FileOutputStream f1785a;

    /* renamed from: b, reason: collision with root package name */
    private final c f1786b;

    /* renamed from: c, reason: collision with root package name */
    private final l6.b f1787c;

    /* renamed from: d, reason: collision with root package name */
    private final l6.a f1788d;

    /* renamed from: e, reason: collision with root package name */
    private int f1789e;

    /* renamed from: f, reason: collision with root package name */
    private int f1790f;

    /* renamed from: g, reason: collision with root package name */
    private final int f1791g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f1792h;

    /* renamed from: i, reason: collision with root package name */
    private final a f1793i;

    static class a {

        /* renamed from: a, reason: collision with root package name */
        private final int f1794a;

        /* renamed from: b, reason: collision with root package name */
        private final int f1795b;

        /* renamed from: c, reason: collision with root package name */
        private final Deque f1796c;

        /* renamed from: d, reason: collision with root package name */
        private long f1797d = 0;

        /* renamed from: O2.b$a$a, reason: collision with other inner class name */
        static final class C0035a {

            /* renamed from: a, reason: collision with root package name */
            final byte[] f1798a;

            /* renamed from: b, reason: collision with root package name */
            final long f1799b;

            /* renamed from: c, reason: collision with root package name */
            final boolean f1800c;

            C0035a(byte[] bArr, long j5, boolean z5) {
                this.f1798a = bArr;
                this.f1799b = j5;
                this.f1800c = z5;
            }
        }

        a(int i5, int i6, int i7, int i8) {
            if (i5 <= 0) {
                throw new IllegalArgumentException("sampleRate");
            }
            if (i6 <= 0 || FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF % i6 != 0) {
                throw new IllegalArgumentException("frameMs must divide 1000");
            }
            if (i7 <= 0) {
                throw new IllegalArgumentException("channelCount");
            }
            if (i8 <= 0) {
                throw new IllegalArgumentException("seconds");
            }
            this.f1794a = (i5 * i6) / FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF;
            int i9 = i8 * (FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF / i6);
            this.f1795b = i9;
            this.f1796c = new ArrayDeque(i9);
        }

        synchronized void a() {
            this.f1796c.clear();
            this.f1797d = 0L;
        }

        synchronized void b(byte[] bArr, long j5, boolean z5) {
            if (bArr != null) {
                if (bArr.length != 0) {
                    byte[] bArr2 = new byte[bArr.length];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f1796c.addLast(new C0035a(bArr2, j5, z5));
                    while (this.f1796c.size() > this.f1795b) {
                        this.f1796c.removeFirst();
                    }
                }
            }
        }

        synchronized C0035a[] c() {
            return (C0035a[]) this.f1796c.toArray(new C0035a[0]);
        }
    }

    public b(File file, int i5, int i6, int i7) {
        c cVar = new c();
        this.f1786b = cVar;
        this.f1787c = new l6.b();
        this.f1788d = new l6.a();
        this.f1789e = 48000;
        this.f1790f = 1;
        this.f1791g = 10;
        this.f1792h = false;
        this.f1785a = new FileOutputStream(file);
        this.f1790f = i5;
        this.f1789e = i6;
        this.f1793i = new a(i6, 10, i5, i7);
        cVar.e(new Random().nextInt());
        e(312);
        f("JoggOggOpusWriter");
    }

    private synchronized void a(byte[] bArr, long j5, boolean z5) {
        if (bArr != null) {
            if (bArr.length != 0) {
                l6.a aVar = this.f1788d;
                aVar.a = bArr;
                aVar.b = 0;
                aVar.c = bArr.length;
                aVar.d = 0;
                aVar.e = z5 ? 1 : 0;
                aVar.f = j5;
                aVar.g++;
                this.f1786b.g(aVar);
                b(false);
            }
        }
    }

    private void b(boolean z5) {
        while (true) {
            c cVar = this.f1786b;
            l6.b bVar = this.f1787c;
            if ((z5 ? cVar.c(bVar) : cVar.h(bVar)) == 0) {
                return;
            }
            FileOutputStream fileOutputStream = this.f1785a;
            l6.b bVar2 = this.f1787c;
            fileOutputStream.write(bVar2.a, bVar2.b, bVar2.c);
            FileOutputStream fileOutputStream2 = this.f1785a;
            l6.b bVar3 = this.f1787c;
            fileOutputStream2.write(bVar3.d, bVar3.e, bVar3.f);
        }
    }

    private static byte[] c(int i5, int i6, int i7) {
        ByteBuffer order = ByteBuffer.allocate(19).order(ByteOrder.LITTLE_ENDIAN);
        order.put("OpusHead".getBytes(StandardCharsets.US_ASCII));
        order.put((byte) 1);
        order.put((byte) i5);
        order.putShort((short) i6);
        order.putInt(i7);
        order.putShort((short) 0);
        order.put((byte) 0);
        return order.array();
    }

    private static byte[] d(String str) {
        byte[] bytes = "OpusTags".getBytes(StandardCharsets.US_ASCII);
        byte[] bytes2 = str.getBytes(StandardCharsets.UTF_8);
        ByteBuffer order = ByteBuffer.allocate(bytes.length + 4 + bytes2.length + 4).order(ByteOrder.LITTLE_ENDIAN);
        order.put(bytes);
        order.putInt(bytes2.length);
        order.put(bytes2);
        order.putInt(0);
        return order.array();
    }

    private void e(int i5) {
        byte[] c5 = c(this.f1790f, i5, this.f1789e);
        l6.a aVar = this.f1788d;
        aVar.a = c5;
        aVar.b = 0;
        aVar.c = c5.length;
        aVar.d = 1;
        aVar.e = 0;
        aVar.f = 0L;
        aVar.g = 0L;
        this.f1786b.g(aVar);
        b(true);
    }

    private void f(String str) {
        byte[] d5 = d(str);
        l6.a aVar = this.f1788d;
        aVar.a = d5;
        aVar.b = 0;
        aVar.c = d5.length;
        aVar.d = 0;
        aVar.e = 0;
        aVar.f = 0L;
        aVar.g++;
        this.f1786b.g(aVar);
        b(true);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.f1792h) {
                return;
            }
            this.f1792h = true;
            for (a.C0035a c0035a : this.f1793i.c()) {
                a(c0035a.f1798a, c0035a.f1799b, c0035a.f1800c);
            }
            b(true);
            this.f1793i.a();
            this.f1786b.b();
            this.f1785a.flush();
            this.f1785a.close();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void g(byte[] bArr, long j5, boolean z5) {
        if (this.f1792h) {
            throw new IllegalStateException("writer closed");
        }
        this.f1793i.b(bArr, j5, z5);
    }
}
