package com.garena.android.vodka.engine;

import P2.o;
import com.garena.android.vodka.engine.e;
import com.garena.android.vodka.model.VodkaNetConfigs;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.webrtc.audio.JavaAudioDeviceModule;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private final JavaAudioDeviceModule f11755a;

    /* renamed from: b, reason: collision with root package name */
    private final int f11756b;

    /* renamed from: c, reason: collision with root package name */
    private final int f11757c;

    /* renamed from: d, reason: collision with root package name */
    private final int f11758d;

    /* renamed from: e, reason: collision with root package name */
    private final a f11759e;

    /* renamed from: m, reason: collision with root package name */
    private final boolean f11767m;

    /* renamed from: g, reason: collision with root package name */
    private volatile int f11761g = VodkaNetConfigs.AudioVadMode.AGGRESSIVE.getValue();

    /* renamed from: h, reason: collision with root package name */
    private volatile int f11762h = 30;

    /* renamed from: i, reason: collision with root package name */
    private volatile int f11763i = 60;

    /* renamed from: j, reason: collision with root package name */
    private volatile int f11764j = 30;

    /* renamed from: k, reason: collision with root package name */
    private volatile int f11765k = 60;

    /* renamed from: l, reason: collision with root package name */
    private volatile boolean f11766l = false;

    /* renamed from: n, reason: collision with root package name */
    private volatile boolean f11768n = false;

    /* renamed from: f, reason: collision with root package name */
    private final e f11760f = new e(new e.c() { // from class: com.garena.android.vodka.engine.a
        @Override // com.garena.android.vodka.engine.e.c
        public final void a(boolean z5) {
            c.this.k(z5);
        }
    }, new e.b() { // from class: com.garena.android.vodka.engine.b
        @Override // com.garena.android.vodka.engine.e.b
        public final ScheduledFuture schedule(Runnable runnable, long j5, TimeUnit timeUnit) {
            return o.h(runnable, j5, timeUnit);
        }
    });

    public interface a {
        void onSignalingSpeakingStart();

        void onSignalingSpeakingStop();

        void onSpeakingStart();

        void onSpeakingStop();
    }

    public c(JavaAudioDeviceModule javaAudioDeviceModule, int i5, int i6, int i7, a aVar) {
        this.f11755a = javaAudioDeviceModule;
        this.f11756b = i5;
        this.f11757c = i6;
        this.f11758d = i7;
        this.f11759e = aVar;
        this.f11767m = r(javaAudioDeviceModule, i5, i6, i7);
    }

    private void e() {
        if (this.f11766l || !this.f11767m) {
            return;
        }
        q(true);
    }

    private static boolean i(int i5) {
        return i5 == 10 || i5 == 20 || i5 == 30;
    }

    private static boolean j(int i5) {
        return i5 == 8000 || i5 == 16000 || i5 == 32000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(boolean z5) {
        a aVar = this.f11759e;
        if (aVar == null) {
            return;
        }
        if (z5) {
            aVar.onSignalingSpeakingStart();
        } else {
            aVar.onSignalingSpeakingStop();
        }
    }

    private void l(boolean z5) {
        a aVar = this.f11759e;
        if (aVar == null) {
            return;
        }
        if (z5) {
            aVar.onSpeakingStart();
        } else {
            aVar.onSpeakingStop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(boolean z5) {
        if (this.f11766l) {
            return;
        }
        l(z5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(boolean z5) {
        if (this.f11766l) {
            return;
        }
        this.f11760f.i(z5);
    }

    private int p(int i5) {
        int i6;
        int i7;
        return (i5 <= 0 || (i6 = this.f11758d) <= 0 || (i7 = this.f11757c) <= 0) ? i5 : Math.max(1, (int) Math.round((i5 * i6) / i7));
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
            org.webrtc.audio.JavaAudioDeviceModule r2 = r13.f11755a
            r9 = 0
            java.lang.String r10 = "SpeakerDetectorBuiltin"
            if (r2 != 0) goto L14
            O8.a$c r14 = O8.a.f(r10)
            java.lang.String r0 = "setSpeakerDetector ignored: audioDeviceModule is null"
            java.lang.Object[] r1 = new java.lang.Object[r9]
            r14.o(r0, r1)
            return
        L14:
            int r4 = r13.f11756b     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            int r5 = r13.f11757c     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            int r6 = r13.f11758d     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            int r7 = r13.f11761g     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            if (r14 == 0) goto L49
            org.webrtc.audio.JavaAudioDeviceModule$SpeakerDetectorConfig r0 = new org.webrtc.audio.JavaAudioDeviceModule$SpeakerDetectorConfig     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            int r3 = r13.f11762h     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            int r8 = r13.f11763i     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            M2.n r11 = new M2.n     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            r11.<init>()     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            r0.<init>(r3, r8, r11)     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            org.webrtc.audio.JavaAudioDeviceModule$SpeakerDetectorConfig r3 = new org.webrtc.audio.JavaAudioDeviceModule$SpeakerDetectorConfig     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            int r8 = r13.f11764j     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
            int r11 = r13.f11765k     // Catch: java.lang.LinkageError -> L45 java.lang.RuntimeException -> L47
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
            r13.f11768n = r3     // Catch: java.lang.LinkageError -> L51 java.lang.RuntimeException -> L53
            return
        L51:
            r0 = move-exception
            goto L54
        L53:
            r0 = move-exception
        L54:
            r13.f11768n = r9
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

    private boolean r(JavaAudioDeviceModule javaAudioDeviceModule, int i5, int i6, int i7) {
        if (javaAudioDeviceModule == null) {
            O8.a.f("SpeakerDetectorBuiltin").o("Speaker detector disabled: audioDeviceModule is null", new Object[0]);
            return false;
        }
        if (!j(i5)) {
            O8.a.f("SpeakerDetectorBuiltin").o("Speaker detector disabled: unsupported sampleRate=%d, supported=8000/16000/32000", new Object[]{Integer.valueOf(i5)});
            return false;
        }
        if (!i(i6) || !i(i7)) {
            O8.a.f("SpeakerDetectorBuiltin").o("Speaker detector disabled: unsupported frameMs vad=%d input=%d, supported=10/20/30", new Object[]{Integer.valueOf(i6), Integer.valueOf(i7)});
            return false;
        }
        if (i6 % i7 == 0) {
            return true;
        }
        O8.a.f("SpeakerDetectorBuiltin").o("Speaker detector disabled: vadFrameMs(%d) must be a multiple of inputFrameMs(%d)", new Object[]{Integer.valueOf(i6), Integer.valueOf(i7)});
        return false;
    }

    public void d(VodkaNetConfigs vodkaNetConfigs) {
        VodkaNetConfigs.AudioVadMode audioVadMode = vodkaNetConfigs == null ? null : vodkaNetConfigs.getAudioVadMode();
        if (audioVadMode == null) {
            audioVadMode = VodkaNetConfigs.AudioVadMode.AGGRESSIVE;
        }
        this.f11761g = audioVadMode.getValue();
        this.f11762h = p(vodkaNetConfigs == null ? this.f11762h : vodkaNetConfigs.getAudioVadSpeechThreshold());
        this.f11763i = p(vodkaNetConfigs == null ? this.f11763i : vodkaNetConfigs.getAudioVadSilenceThreshold());
        this.f11764j = p(vodkaNetConfigs == null ? this.f11764j : vodkaNetConfigs.getAudioSignalingVadSpeechThreshold());
        this.f11765k = p(vodkaNetConfigs == null ? this.f11765k : vodkaNetConfigs.getAudioSignalingVadSilenceThreshold());
        this.f11760f.h(vodkaNetConfigs == null ? 500 : vodkaNetConfigs.getAudioSignalingSpeakingStatusHangoverMs());
        if (this.f11766l) {
            return;
        }
        e();
    }

    public void f() {
        if (this.f11766l) {
            return;
        }
        this.f11766l = true;
        this.f11760f.f();
        if (this.f11768n && this.f11767m) {
            q(false);
        }
        this.f11768n = false;
    }

    public boolean g() {
        return this.f11766l;
    }

    boolean h() {
        return this.f11760f.e();
    }

    public void o() {
        this.f11760f.f();
    }
}
