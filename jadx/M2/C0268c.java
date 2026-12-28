package M2;

import android.content.Context;
import com.FF.voiceengine.FFVoiceConst;
import com.garena.android.vodka.model.VodkaNetConfigs;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import org.webrtc.audio.JavaAudioDeviceModule;

/* renamed from: M2.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0268c {

    /* renamed from: a, reason: collision with root package name */
    private final Context f1348a;

    /* renamed from: b, reason: collision with root package name */
    private final JavaAudioDeviceModule f1349b;

    /* renamed from: c, reason: collision with root package name */
    private final int f1350c;

    /* renamed from: d, reason: collision with root package name */
    private final int f1351d;

    /* renamed from: e, reason: collision with root package name */
    private final int f1352e;

    /* renamed from: f, reason: collision with root package name */
    private final int f1353f;

    /* renamed from: g, reason: collision with root package name */
    private final int f1354g;

    /* renamed from: h, reason: collision with root package name */
    private final int f1355h;

    /* renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f1356i = new AtomicBoolean(false);

    /* renamed from: j, reason: collision with root package name */
    private volatile boolean f1357j = false;

    public C0268c(Context context, JavaAudioDeviceModule javaAudioDeviceModule, VodkaNetConfigs vodkaNetConfigs) {
        if (javaAudioDeviceModule == null) {
            throw new IllegalArgumentException("audioDeviceModule is null");
        }
        this.f1348a = context;
        this.f1349b = javaAudioDeviceModule;
        this.f1350c = vodkaNetConfigs.getAudioOpusSampleRate();
        this.f1351d = vodkaNetConfigs.getAudioChannelCount();
        this.f1352e = vodkaNetConfigs.getAudioFrameSizeMs();
        this.f1353f = vodkaNetConfigs.getAudioOpusComplexity();
        this.f1354g = vodkaNetConfigs.getAudioBitRate();
        this.f1355h = Math.max(1, vodkaNetConfigs.getAudioBufferDuration() / FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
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
    public static /* synthetic */ void a(M2.C0268c r17, java.io.File r18, byte[] r19, O2.a r20) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: M2.C0268c.a(M2.c, java.io.File, byte[], O2.a):void");
    }

    private File c() {
        File externalFilesDir = this.f1348a.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            externalFilesDir = this.f1348a.getFilesDir();
        }
        if (externalFilesDir == null) {
            O8.a.f("AudioStreamProcessor").o("Cannot create audio export directory because base dir is null", new Object[0]);
            return null;
        }
        File file = new File(externalFilesDir, "audio_records");
        if (!file.exists() && !file.mkdirs()) {
            O8.a.f("AudioStreamProcessor").o("Failed to create directory: %s", new Object[]{file.getAbsolutePath()});
        }
        return file;
    }

    private boolean e(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            for (byte b5 : bArr) {
                if (b5 != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    private void h(final byte[] bArr, final File file, final O2.a aVar) {
        int length = bArr == null ? 0 : bArr.length;
        O8.a.f("AudioStreamProcessor").a("startAudioProcessingTaskWithEasyOpus exportData.length=%d outputFile=%s", new Object[]{Integer.valueOf(length), file});
        if (length != 0 && file != null) {
            P2.o.g(new Runnable() { // from class: M2.b
                @Override // java.lang.Runnable
                public final void run() {
                    C0268c.a(C0268c.this, file, bArr, aVar);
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
            java.util.concurrent.atomic.AtomicBoolean r3 = r9.f1356i     // Catch: java.lang.Exception -> L20
            boolean r3 = r3.get()     // Catch: java.lang.Exception -> L20
            if (r3 != 0) goto L96
            boolean r3 = r9.f1357j     // Catch: java.lang.Exception -> L20
            if (r3 != 0) goto L12
            goto L96
        L12:
            org.webrtc.audio.JavaAudioDeviceModule r3 = r9.f1349b     // Catch: java.lang.Exception -> L20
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
            org.webrtc.audio.JavaAudioDeviceModule r4 = r9.f1349b     // Catch: java.lang.Exception -> L20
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
        throw new UnsupportedOperationException("Method not decompiled: M2.C0268c.b(O2.a):void");
    }

    public void d() {
        if (this.f1356i.get()) {
            return;
        }
        this.f1349b.enableReportCacheRecording(this.f1355h);
        this.f1357j = true;
        O8.a.f("AudioStreamProcessor").a("AudioStreamProcessor init: native ring buffer enabled for %d s", new Object[]{Integer.valueOf(this.f1355h)});
    }

    public void f() {
        O8.a.f("AudioStreamProcessor").a("release()", new Object[0]);
        this.f1357j = false;
        try {
            this.f1349b.disableReportCacheRecording();
        } catch (RuntimeException e5) {
            O8.a.f("AudioStreamProcessor").p(e5, "Failed to disable native report cache", new Object[0]);
        }
    }

    public void g() {
        if (this.f1356i.compareAndSet(false, true)) {
            f();
        }
    }
}
