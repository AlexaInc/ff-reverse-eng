package M2;

/* renamed from: M2.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C0504c {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f2396a;

    /* renamed from: b, reason: collision with root package name */
    private final org.webrtc.audio.JavaAudioDeviceModule f2397b;

    /* renamed from: c, reason: collision with root package name */
    private final int f2398c;

    /* renamed from: d, reason: collision with root package name */
    private final int f2399d;

    /* renamed from: e, reason: collision with root package name */
    private final int f2400e;

    /* renamed from: f, reason: collision with root package name */
    private final int f2401f;

    /* renamed from: g, reason: collision with root package name */
    private final int f2402g;

    /* renamed from: h, reason: collision with root package name */
    private final int f2403h;

    /* renamed from: i, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicBoolean f2404i = new java.util.concurrent.atomic.AtomicBoolean(false);

    /* renamed from: j, reason: collision with root package name */
    private volatile boolean f2405j = false;

    public C0504c(android.content.Context context, org.webrtc.audio.JavaAudioDeviceModule javaAudioDeviceModule, com.garena.android.vodka.model.VodkaNetConfigs vodkaNetConfigs) {
        if (javaAudioDeviceModule == null) {
            throw new java.lang.IllegalArgumentException("audioDeviceModule is null");
        }
        this.f2396a = context;
        this.f2397b = javaAudioDeviceModule;
        this.f2398c = vodkaNetConfigs.getAudioOpusSampleRate();
        this.f2399d = vodkaNetConfigs.getAudioChannelCount();
        this.f2400e = vodkaNetConfigs.getAudioFrameSizeMs();
        this.f2401f = vodkaNetConfigs.getAudioOpusComplexity();
        this.f2402g = vodkaNetConfigs.getAudioBitRate();
        this.f2403h = java.lang.Math.max(1, vodkaNetConfigs.getAudioBufferDuration() / com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void a(M2.C0504c r17, java.io.File r18, byte[] r19, O2.a r20) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: M2.C0504c.a(M2.c, java.io.File, byte[], O2.a):void");
    }

    private java.io.File c() {
        java.io.File externalFilesDir = this.f2396a.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            externalFilesDir = this.f2396a.getFilesDir();
        }
        if (externalFilesDir == null) {
            O8.a.f("AudioStreamProcessor").o("Cannot create audio export directory because base dir is null", new java.lang.Object[0]);
            return null;
        }
        java.io.File file = new java.io.File(externalFilesDir, "audio_records");
        if (!file.exists() && !file.mkdirs()) {
            O8.a.f("AudioStreamProcessor").o("Failed to create directory: %s", file.getAbsolutePath());
        }
        return file;
    }

    private boolean e(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            for (byte b9 : bArr) {
                if (b9 != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    private void h(final byte[] bArr, final java.io.File file, final O2.a aVar) {
        int length = bArr == null ? 0 : bArr.length;
        O8.a.f("AudioStreamProcessor").a("startAudioProcessingTaskWithEasyOpus exportData.length=%d outputFile=%s", java.lang.Integer.valueOf(length), file);
        if (length != 0 && file != null) {
            P2.o.g(new java.lang.Runnable() { // from class: M2.b
                @Override // java.lang.Runnable
                public final void run() {
                    M2.C0504c.a(M2.C0504c.this, file, bArr, aVar);
                }
            });
        } else if (aVar != null) {
            aVar.a(false, null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0098, code lost:
    
        r10.a(false, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009b, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(O2.a r10) {
        /*
            r9 = this;
            java.lang.String r0 = "AudioStreamProcessor"
            r1 = 0
            r2 = 0
            java.util.concurrent.atomic.AtomicBoolean r3 = r9.f2404i     // Catch: java.lang.Exception -> L20
            boolean r3 = r3.get()     // Catch: java.lang.Exception -> L20
            if (r3 != 0) goto L96
            boolean r3 = r9.f2405j     // Catch: java.lang.Exception -> L20
            if (r3 != 0) goto L12
            goto L96
        L12:
            org.webrtc.audio.JavaAudioDeviceModule r3 = r9.f2397b     // Catch: java.lang.Exception -> L20
            int r3 = r3.getCachedPcmSize()     // Catch: java.lang.Exception -> L20
            if (r3 > 0) goto L23
            if (r10 == 0) goto Lac
            r10.a(r2, r1)     // Catch: java.lang.Exception -> L20
            return
        L20:
            r3 = move-exception
            goto L9c
        L23:
            java.nio.ByteBuffer r3 = java.nio.ByteBuffer.allocateDirect(r3)     // Catch: java.lang.Exception -> L20
            org.webrtc.audio.JavaAudioDeviceModule r4 = r9.f2397b     // Catch: java.lang.Exception -> L20
            int r4 = r4.exportCachedPcm(r3)     // Catch: java.lang.Exception -> L20
            if (r4 > 0) goto L35
            if (r10 == 0) goto Lac
            r10.a(r2, r1)     // Catch: java.lang.Exception -> L20
            return
        L35:
            byte[] r5 = new byte[r4]     // Catch: java.lang.Exception -> L20
            r3.position(r2)     // Catch: java.lang.Exception -> L20
            r3.limit(r4)     // Catch: java.lang.Exception -> L20
            r3.get(r5)     // Catch: java.lang.Exception -> L20
            boolean r3 = r9.e(r5)     // Catch: java.lang.Exception -> L20
            if (r3 == 0) goto L57
            O8.a$c r3 = O8.a.f(r0)     // Catch: java.lang.Exception -> L20
            java.lang.String r4 = "Skip audio export because cached PCM is empty."
            java.lang.Object[] r5 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> L20
            r3.h(r4, r5)     // Catch: java.lang.Exception -> L20
            if (r10 == 0) goto Lac
            r10.a(r2, r1)     // Catch: java.lang.Exception -> L20
            return
        L57:
            java.text.SimpleDateFormat r3 = new java.text.SimpleDateFormat     // Catch: java.lang.Exception -> L20
            java.lang.String r4 = "yyyyMMdd_HHmmss"
            java.util.Locale r6 = java.util.Locale.getDefault()     // Catch: java.lang.Exception -> L20
            r3.<init>(r4, r6)     // Catch: java.lang.Exception -> L20
            java.util.Date r4 = new java.util.Date     // Catch: java.lang.Exception -> L20
            r4.<init>()     // Catch: java.lang.Exception -> L20
            java.lang.String r3 = r3.format(r4)     // Catch: java.lang.Exception -> L20
            java.io.File r4 = r9.c()     // Catch: java.lang.Exception -> L20
            if (r4 != 0) goto L77
            if (r10 == 0) goto Lac
            r10.a(r2, r1)     // Catch: java.lang.Exception -> L20
            return
        L77:
            java.io.File r6 = new java.io.File     // Catch: java.lang.Exception -> L20
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L20
            r7.<init>()     // Catch: java.lang.Exception -> L20
            java.lang.String r8 = "memory_export_"
            r7.append(r8)     // Catch: java.lang.Exception -> L20
            r7.append(r3)     // Catch: java.lang.Exception -> L20
            java.lang.String r3 = ".ogg"
            r7.append(r3)     // Catch: java.lang.Exception -> L20
            java.lang.String r3 = r7.toString()     // Catch: java.lang.Exception -> L20
            r6.<init>(r4, r3)     // Catch: java.lang.Exception -> L20
            r9.h(r5, r6, r10)     // Catch: java.lang.Exception -> L20
            return
        L96:
            if (r10 == 0) goto Lac
            r10.a(r2, r1)     // Catch: java.lang.Exception -> L20
            return
        L9c:
            O8.a$c r0 = O8.a.f(r0)
            java.lang.String r4 = "getLastRecordedFile failed"
            java.lang.Object[] r5 = new java.lang.Object[r2]
            r0.p(r3, r4, r5)
            if (r10 == 0) goto Lac
            r10.a(r2, r1)
        Lac:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: M2.C0504c.b(O2.a):void");
    }

    public void d() {
        if (this.f2404i.get()) {
            return;
        }
        this.f2397b.enableReportCacheRecording(this.f2403h);
        this.f2405j = true;
        O8.a.f("AudioStreamProcessor").a("AudioStreamProcessor init: native ring buffer enabled for %d s", java.lang.Integer.valueOf(this.f2403h));
    }

    public void f() {
        O8.a.f("AudioStreamProcessor").a("release()", new java.lang.Object[0]);
        this.f2405j = false;
        try {
            this.f2397b.disableReportCacheRecording();
        } catch (java.lang.RuntimeException e9) {
            O8.a.f("AudioStreamProcessor").p(e9, "Failed to disable native report cache", new java.lang.Object[0]);
        }
    }

    public void g() {
        if (this.f2404i.compareAndSet(false, true)) {
            f();
        }
    }
}
