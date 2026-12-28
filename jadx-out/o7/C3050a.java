package o7;

/* renamed from: o7.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C3050a {

    /* renamed from: b, reason: collision with root package name */
    private android.media.MediaCodec f29865b;

    /* renamed from: e, reason: collision with root package name */
    private android.media.MediaCodec.BufferInfo f29868e;

    /* renamed from: h, reason: collision with root package name */
    private int f29871h;

    /* renamed from: i, reason: collision with root package name */
    private int f29872i;

    /* renamed from: r, reason: collision with root package name */
    private boolean f29881r;

    /* renamed from: s, reason: collision with root package name */
    private long f29882s;

    /* renamed from: t, reason: collision with root package name */
    private long f29883t;

    /* renamed from: u, reason: collision with root package name */
    private long f29884u;

    /* renamed from: v, reason: collision with root package name */
    private java.lang.String f29885v;

    /* renamed from: w, reason: collision with root package name */
    private n7.InterfaceC3021b f29886w;

    /* renamed from: x, reason: collision with root package name */
    private long f29887x;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f29864a = "AacEncode";

    /* renamed from: c, reason: collision with root package name */
    private java.nio.ByteBuffer[] f29866c = null;

    /* renamed from: d, reason: collision with root package name */
    private java.nio.ByteBuffer[] f29867d = null;

    /* renamed from: f, reason: collision with root package name */
    private java.io.FileOutputStream f29869f = null;

    /* renamed from: g, reason: collision with root package name */
    private long f29870g = 0;

    /* renamed from: j, reason: collision with root package name */
    private int f29873j = 16;

    /* renamed from: k, reason: collision with root package name */
    private int f29874k = 2;

    /* renamed from: l, reason: collision with root package name */
    private int f29875l = 192000;

    /* renamed from: m, reason: collision with root package name */
    private int f29876m = 2;

    /* renamed from: n, reason: collision with root package name */
    private final int f29877n = com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER;

    /* renamed from: o, reason: collision with root package name */
    private final int f29878o = org.webrtc.PeerConnection.PORTALLOCATOR_ENABLE_ANY_ADDRESS_PORTS;

    /* renamed from: p, reason: collision with root package name */
    private int f29879p = 3;

    /* renamed from: q, reason: collision with root package name */
    private java.util.ArrayList f29880q = new java.util.ArrayList();

    /* renamed from: o7.a$a, reason: collision with other inner class name */
    class RunnableC0370a implements java.lang.Runnable {
        RunnableC0370a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o7.C3050a.this.f();
        }
    }

    private void b(byte[] bArr, int i9, int i10) {
        int i11 = this.f29879p;
        int i12 = this.f29872i;
        bArr[i9] = -1;
        bArr[i9 + 1] = -15;
        bArr[i9 + 2] = (byte) (64 + (i11 << 2) + (i12 >> 2));
        bArr[i9 + 3] = (byte) (((i12 & 3) << 6) + (i10 >> 11));
        bArr[i9 + 4] = (byte) ((i10 & 2047) >> 3);
        bArr[i9 + 5] = (byte) (((i10 & 7) << 5) + 31);
        bArr[i9 + 6] = -4;
    }

    private void c(int i9) {
        this.f29870g += (i9 * 1000000) / this.f29875l;
    }

    private void d(int i9) {
        int[] iArr = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
        this.f29879p = 3;
        for (int i10 = 0; i10 < 13; i10++) {
            if (i9 == iArr[i10]) {
                this.f29879p = i10;
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0094, code lost:
    
        r15.f29883t++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009e, code lost:
    
        if (r15.f29876m != 4) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a0, code lost:
    
        r4 = r5.b(r3, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a4, code lost:
    
        r9 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ae, code lost:
    
        p7.AbstractC3122a.b(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b1, code lost:
    
        if (r9 > 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b5, code lost:
    
        r1 = r1 + r9;
        r7 = r15.f29865b.dequeueInputBuffer(10000);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00bf, code lost:
    
        if (r7 < 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c1, code lost:
    
        r4 = r15.f29866c[r7];
        r4.clear();
        r4.put(r3, 0, r9);
        r4.limit(r9);
        r15.f29865b.queueInputBuffer(r7, 0, r9, r15.f29870g, 0);
        c(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00da, code lost:
    
        r4 = r15.f29865b.dequeueOutputBuffer(r15.f29868e, 10000);
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e3, code lost:
    
        if (r4 < 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e5, code lost:
    
        r6 = r15.f29868e;
        r7 = r6.size;
        r8 = r7 + 7;
        r9 = r15.f29867d[r4];
        r9.position(r6.offset);
        r9.limit(r15.f29868e.offset + r7);
        b(r3, r5, r8);
        r9.get(r3, r5 + 7, r7);
        r9.position(r15.f29868e.offset);
        r5 = r5 + r8;
        r15.f29865b.releaseOutputBuffer(r4, false);
        r4 = r15.f29865b.dequeueOutputBuffer(r15.f29868e, 10000);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x011a, code lost:
    
        r15.f29869f.write(r3, 0, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a9, code lost:
    
        r4 = r5.a(r3, 0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void f() {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o7.C3050a.f():void");
    }

    public void e(float[] fArr, int i9) {
        if (this.f29881r) {
            this.f29882s++;
            m7.C2955a a9 = p7.AbstractC3122a.a();
            a9.d(fArr, 0, fArr.length);
            synchronized (this.f29880q) {
                this.f29880q.add(a9);
            }
        }
    }

    public void g(int i9) {
        android.util.Log.d("AacEncode", java.lang.String.format("setChannels :%d", java.lang.Integer.valueOf(i9)));
        this.f29872i = i9;
    }

    public void h(java.lang.String str) {
        this.f29885v = str;
        java.io.File file = new java.io.File(str);
        if (file.exists()) {
            file.delete();
        }
        try {
            this.f29869f = new java.io.FileOutputStream(file);
        } catch (java.io.IOException e9) {
            e9.printStackTrace();
        }
    }

    public void i(int i9) {
        this.f29871h = i9;
        android.util.Log.d("AacEncode", java.lang.String.format("setSampleRate :%d", java.lang.Integer.valueOf(i9)));
        d(i9);
    }

    public boolean j(int i9, n7.InterfaceC3021b interfaceC3021b) {
        this.f29883t = 0L;
        this.f29882s = 0L;
        this.f29886w = interfaceC3021b;
        try {
            this.f29865b = android.media.MediaCodec.createEncoderByType("audio/mp4a-latm");
            this.f29873j = 16;
            this.f29874k = 16 / 8;
            this.f29876m = 2;
            android.media.MediaFormat createAudioFormat = android.media.MediaFormat.createAudioFormat("audio/mp4a-latm", this.f29871h, this.f29872i);
            createAudioFormat.setInteger("aac-profile", 2);
            createAudioFormat.setInteger("pcm-encoding", this.f29876m);
            createAudioFormat.setInteger("max-input-size", org.webrtc.PeerConnection.PORTALLOCATOR_ENABLE_ANY_ADDRESS_PORTS);
            int i10 = this.f29871h * this.f29872i * this.f29874k;
            this.f29875l = i10;
            createAudioFormat.setInteger("bitrate", i10);
            android.util.Log.d("AacEncode", java.lang.String.format("start encode format %d  sampleRate %d  channels %d  bitDepth %d  bitsPerSample %d  bitRate %d ", java.lang.Integer.valueOf(this.f29876m), java.lang.Integer.valueOf(this.f29871h), java.lang.Integer.valueOf(this.f29872i), java.lang.Integer.valueOf(this.f29873j), java.lang.Integer.valueOf(this.f29874k), java.lang.Integer.valueOf(this.f29875l)));
            try {
                this.f29865b.configure(createAudioFormat, (android.view.Surface) null, (android.media.MediaCrypto) null, 1);
                this.f29880q.clear();
                this.f29865b.start();
                this.f29866c = this.f29865b.getInputBuffers();
                this.f29867d = this.f29865b.getOutputBuffers();
                this.f29868e = new android.media.MediaCodec.BufferInfo();
                this.f29881r = true;
                this.f29887x = java.lang.System.currentTimeMillis();
                new java.lang.Thread(new o7.C3050a.RunnableC0370a()).start();
                return true;
            } catch (java.lang.Exception e9) {
                e9.printStackTrace();
                return false;
            }
        } catch (java.io.IOException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public void k() {
        try {
            long currentTimeMillis = java.lang.System.currentTimeMillis() - this.f29887x;
            android.util.Log.d("AacEncode", java.lang.String.format("stop record audio record_duration %d theoretical recording times %d , actual recording times %d", java.lang.Long.valueOf(currentTimeMillis), java.lang.Long.valueOf(p7.AbstractC3122a.d(currentTimeMillis, this.f29871h, this.f29872i)), java.lang.Long.valueOf(this.f29882s)));
            this.f29881r = false;
            long j9 = this.f29882s - this.f29883t;
            this.f29884u = j9;
            if (j9 <= 0) {
                this.f29884u = 1L;
            }
        } catch (java.lang.Exception e9) {
            e9.printStackTrace();
        }
    }

    public void l(long j9) {
        if (this.f29881r) {
            java.util.ArrayList c9 = p7.AbstractC3122a.c(j9, this.f29871h, this.f29872i);
            int size = c9.size();
            android.util.Log.d("AacEncode", java.lang.String.format("pause time %d,fill audios count %d", java.lang.Long.valueOf(j9), java.lang.Integer.valueOf(size)));
            if (size > 0) {
                synchronized (this.f29880q) {
                    for (int i9 = 0; i9 < size; i9++) {
                        try {
                            this.f29882s++;
                            this.f29880q.add((m7.C2955a) c9.get(i9));
                        } catch (java.lang.Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        }
    }
}
