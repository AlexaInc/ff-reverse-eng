package org.fmod;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class a implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final org.fmod.FMODAudioDevice f30028a;

    /* renamed from: b, reason: collision with root package name */
    public final java.nio.ByteBuffer f30029b;

    /* renamed from: c, reason: collision with root package name */
    public final int f30030c;

    /* renamed from: d, reason: collision with root package name */
    public final int f30031d;

    /* renamed from: e, reason: collision with root package name */
    public volatile java.lang.Thread f30032e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f30033f;

    /* renamed from: g, reason: collision with root package name */
    public android.media.AudioRecord f30034g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f30035h;

    public a(org.fmod.FMODAudioDevice fMODAudioDevice, int i9, int i10) {
        this.f30028a = fMODAudioDevice;
        this.f30030c = i9;
        this.f30031d = i10;
        this.f30029b = java.nio.ByteBuffer.allocateDirect(android.media.AudioRecord.getMinBufferSize(i9, i10, 2));
    }

    public final void a() {
        android.media.AudioRecord audioRecord = this.f30034g;
        if (audioRecord != null) {
            if (audioRecord.getState() == 1) {
                this.f30034g.stop();
            }
            this.f30034g.release();
            this.f30034g = null;
        }
        this.f30029b.position(0);
        this.f30035h = false;
    }

    public final void b() {
        while (this.f30032e != null) {
            this.f30033f = false;
            try {
                this.f30032e.join();
                this.f30032e = null;
            } catch (java.lang.InterruptedException unused) {
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = 3;
        while (this.f30033f) {
            if (!this.f30035h && i9 > 0) {
                a();
                android.media.AudioRecord audioRecord = new android.media.AudioRecord(1, this.f30030c, this.f30031d, 2, this.f30029b.capacity());
                this.f30034g = audioRecord;
                boolean z9 = audioRecord.getState() == 1;
                this.f30035h = z9;
                if (z9) {
                    this.f30029b.position(0);
                    this.f30034g.startRecording();
                    i9 = 3;
                } else {
                    android.util.Log.e("FMOD", "AudioRecord failed to initialize (status " + this.f30034g.getState() + ")");
                    i9 += -1;
                    a();
                }
            }
            if (this.f30035h && this.f30034g.getRecordingState() == 3) {
                android.media.AudioRecord audioRecord2 = this.f30034g;
                java.nio.ByteBuffer byteBuffer = this.f30029b;
                this.f30028a.fmodProcessMicData(this.f30029b, audioRecord2.read(byteBuffer, byteBuffer.capacity()));
                this.f30029b.position(0);
            }
        }
        a();
    }
}
