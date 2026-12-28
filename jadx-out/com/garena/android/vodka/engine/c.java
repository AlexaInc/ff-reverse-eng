package com.garena.android.vodka.engine;

/* loaded from: /home/user/ff_apk/classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private final org.webrtc.audio.JavaAudioDeviceModule f14838a;

    /* renamed from: b, reason: collision with root package name */
    private final int f14839b;

    /* renamed from: c, reason: collision with root package name */
    private final int f14840c;

    /* renamed from: d, reason: collision with root package name */
    private final int f14841d;

    /* renamed from: e, reason: collision with root package name */
    private final com.garena.android.vodka.engine.c.a f14842e;

    /* renamed from: m, reason: collision with root package name */
    private final boolean f14850m;

    /* renamed from: g, reason: collision with root package name */
    private volatile int f14844g = com.garena.android.vodka.model.VodkaNetConfigs.AudioVadMode.AGGRESSIVE.getValue();

    /* renamed from: h, reason: collision with root package name */
    private volatile int f14845h = 30;

    /* renamed from: i, reason: collision with root package name */
    private volatile int f14846i = 60;

    /* renamed from: j, reason: collision with root package name */
    private volatile int f14847j = 30;

    /* renamed from: k, reason: collision with root package name */
    private volatile int f14848k = 60;

    /* renamed from: l, reason: collision with root package name */
    private volatile boolean f14849l = false;

    /* renamed from: n, reason: collision with root package name */
    private volatile boolean f14851n = false;

    /* renamed from: f, reason: collision with root package name */
    private final com.garena.android.vodka.engine.e f14843f = new com.garena.android.vodka.engine.e(new com.garena.android.vodka.engine.e.c() { // from class: com.garena.android.vodka.engine.a
        @Override // com.garena.android.vodka.engine.e.c
        public final void a(boolean z9) {
            com.garena.android.vodka.engine.c.this.k(z9);
        }
    }, new com.garena.android.vodka.engine.e.b() { // from class: com.garena.android.vodka.engine.b
        @Override // com.garena.android.vodka.engine.e.b
        public final java.util.concurrent.ScheduledFuture schedule(java.lang.Runnable runnable, long j9, java.util.concurrent.TimeUnit timeUnit) {
            return P2.o.h(runnable, j9, timeUnit);
        }
    });

    public interface a {
        void onSignalingSpeakingStart();

        void onSignalingSpeakingStop();

        void onSpeakingStart();

        void onSpeakingStop();
    }

    public c(org.webrtc.audio.JavaAudioDeviceModule javaAudioDeviceModule, int i9, int i10, int i11, com.garena.android.vodka.engine.c.a aVar) {
        this.f14838a = javaAudioDeviceModule;
        this.f14839b = i9;
        this.f14840c = i10;
        this.f14841d = i11;
        this.f14842e = aVar;
        this.f14850m = r(javaAudioDeviceModule, i9, i10, i11);
    }

    private void e() {
        if (this.f14849l || !this.f14850m) {
            return;
        }
        q(true);
    }

    private static boolean i(int i9) {
        return i9 == 10 || i9 == 20 || i9 == 30;
    }

    private static boolean j(int i9) {
        return i9 == 8000 || i9 == 16000 || i9 == 32000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(boolean z9) {
        com.garena.android.vodka.engine.c.a aVar = this.f14842e;
        if (aVar == null) {
            return;
        }
        if (z9) {
            aVar.onSignalingSpeakingStart();
        } else {
            aVar.onSignalingSpeakingStop();
        }
    }

    private void l(boolean z9) {
        com.garena.android.vodka.engine.c.a aVar = this.f14842e;
        if (aVar == null) {
            return;
        }
        if (z9) {
            aVar.onSpeakingStart();
        } else {
            aVar.onSpeakingStop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(boolean z9) {
        if (this.f14849l) {
            return;
        }
        l(z9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(boolean z9) {
        if (this.f14849l) {
            return;
        }
        this.f14843f.i(z9);
    }

    private int p(int i9) {
        int i10;
        int i11;
        return (i9 <= 0 || (i10 = this.f14841d) <= 0 || (i11 = this.f14840c) <= 0) ? i9 : java.lang.Math.max(1, (int) java.lang.Math.round((i9 * i10) / i11));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void q(boolean r14) {
        /*
            r13 = this;
            r1 = 1
            org.webrtc.audio.JavaAudioDeviceModule r2 = r13.f14838a
            r9 = 0
            java.lang.String r10 = "SpeakerDetectorBuiltin"
            if (r2 != 0) goto L14
            O8.a$c r14 = O8.a.f(r10)
            java.lang.String r0 = "setSpeakerDetector ignored: audioDeviceModule is null"
            java.lang.Object[] r1 = new java.lang.Object[r9]
            r14.o(r0, r1)
            return
        L14:
            int r4 = r13.f14839b     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            int r5 = r13.f14840c     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            int r6 = r13.f14841d     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            int r7 = r13.f14844g     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            if (r14 == 0) goto L49
            org.webrtc.audio.JavaAudioDeviceModule$SpeakerDetectorConfig r0 = new org.webrtc.audio.JavaAudioDeviceModule$SpeakerDetectorConfig     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            int r3 = r13.f14845h     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            int r8 = r13.f14846i     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            M2.n r11 = new M2.n     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            r11.<init>()     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            r0.<init>(r3, r8, r11)     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            org.webrtc.audio.JavaAudioDeviceModule$SpeakerDetectorConfig r3 = new org.webrtc.audio.JavaAudioDeviceModule$SpeakerDetectorConfig     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            int r8 = r13.f14847j     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            int r11 = r13.f14848k     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            M2.o r12 = new M2.o     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            r12.<init>()     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            r3.<init>(r8, r11, r12)     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            r8 = 2
            org.webrtc.audio.JavaAudioDeviceModule$SpeakerDetectorConfig[] r8 = new org.webrtc.audio.JavaAudioDeviceModule.SpeakerDetectorConfig[r8]     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            r8[r9] = r0     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            r8[r1] = r3     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
        L41:
            r3 = r14
            goto L4b
        L43:
            r3 = r14
            goto L54
        L45:
            r0 = move-exception
            goto L43
        L47:
            r0 = move-exception
            goto L43
        L49:
            r8 = 0
            goto L41
        L4b:
            r2.setSpeakerDetector(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.LinkageError -> L51 java.lang.RuntimeException -> L53
            r13.f14851n = r3     // Catch: java.lang.LinkageError -> L51 java.lang.RuntimeException -> L53
            return
        L51:
            r0 = move-exception
            goto L54
        L53:
            r0 = move-exception
        L54:
            r13.f14851n = r9
            O8.a$c r14 = O8.a.f(r10)
            if (r3 == 0) goto L5f
            java.lang.String r2 = "configure"
            goto L61
        L5f:
            java.lang.String r2 = "disable"
        L61:
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r1[r9] = r2
            java.lang.String r2 = "Failed to %s native speaker detector"
            r14.p(r0, r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.garena.android.vodka.engine.c.q(boolean):void");
    }

    private boolean r(org.webrtc.audio.JavaAudioDeviceModule javaAudioDeviceModule, int i9, int i10, int i11) {
        if (javaAudioDeviceModule == null) {
            O8.a.f("SpeakerDetectorBuiltin").o("Speaker detector disabled: audioDeviceModule is null", new java.lang.Object[0]);
            return false;
        }
        if (!j(i9)) {
            O8.a.f("SpeakerDetectorBuiltin").o("Speaker detector disabled: unsupported sampleRate=%d, supported=8000/16000/32000", java.lang.Integer.valueOf(i9));
            return false;
        }
        if (!i(i10) || !i(i11)) {
            O8.a.f("SpeakerDetectorBuiltin").o("Speaker detector disabled: unsupported frameMs vad=%d input=%d, supported=10/20/30", java.lang.Integer.valueOf(i10), java.lang.Integer.valueOf(i11));
            return false;
        }
        if (i10 % i11 == 0) {
            return true;
        }
        O8.a.f("SpeakerDetectorBuiltin").o("Speaker detector disabled: vadFrameMs(%d) must be a multiple of inputFrameMs(%d)", java.lang.Integer.valueOf(i10), java.lang.Integer.valueOf(i11));
        return false;
    }

    public void d(com.garena.android.vodka.model.VodkaNetConfigs vodkaNetConfigs) {
        com.garena.android.vodka.model.VodkaNetConfigs.AudioVadMode audioVadMode = vodkaNetConfigs == null ? null : vodkaNetConfigs.getAudioVadMode();
        if (audioVadMode == null) {
            audioVadMode = com.garena.android.vodka.model.VodkaNetConfigs.AudioVadMode.AGGRESSIVE;
        }
        this.f14844g = audioVadMode.getValue();
        this.f14845h = p(vodkaNetConfigs == null ? this.f14845h : vodkaNetConfigs.getAudioVadSpeechThreshold());
        this.f14846i = p(vodkaNetConfigs == null ? this.f14846i : vodkaNetConfigs.getAudioVadSilenceThreshold());
        this.f14847j = p(vodkaNetConfigs == null ? this.f14847j : vodkaNetConfigs.getAudioSignalingVadSpeechThreshold());
        this.f14848k = p(vodkaNetConfigs == null ? this.f14848k : vodkaNetConfigs.getAudioSignalingVadSilenceThreshold());
        this.f14843f.h(vodkaNetConfigs == null ? 500 : vodkaNetConfigs.getAudioSignalingSpeakingStatusHangoverMs());
        if (this.f14849l) {
            return;
        }
        e();
    }

    public void f() {
        if (this.f14849l) {
            return;
        }
        this.f14849l = true;
        this.f14843f.f();
        if (this.f14851n && this.f14850m) {
            q(false);
        }
        this.f14851n = false;
    }

    public boolean g() {
        return this.f14849l;
    }

    boolean h() {
        return this.f14843f.e();
    }

    public void o() {
        this.f14843f.f();
    }
}
