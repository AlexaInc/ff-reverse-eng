package org.fmod;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class FMODAudioDevice implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    private volatile java.lang.Thread f30021a = null;

    /* renamed from: b, reason: collision with root package name */
    private volatile boolean f30022b = false;

    /* renamed from: c, reason: collision with root package name */
    private android.media.AudioTrack f30023c = null;

    /* renamed from: d, reason: collision with root package name */
    private boolean f30024d = false;

    /* renamed from: e, reason: collision with root package name */
    private java.nio.ByteBuffer f30025e = null;

    /* renamed from: f, reason: collision with root package name */
    private byte[] f30026f = null;

    /* renamed from: g, reason: collision with root package name */
    private volatile org.fmod.a f30027g;

    private native int fmodGetInfo(int i9);

    private native int fmodProcess(java.nio.ByteBuffer byteBuffer);

    private void releaseAudioTrack() {
        android.media.AudioTrack audioTrack = this.f30023c;
        if (audioTrack != null) {
            if (audioTrack.getState() == 1) {
                this.f30023c.stop();
            }
            this.f30023c.release();
            this.f30023c = null;
        }
        this.f30025e = null;
        this.f30026f = null;
        this.f30024d = false;
    }

    public synchronized void close() {
        stop();
    }

    native int fmodProcessMicData(java.nio.ByteBuffer byteBuffer, int i9);

    public boolean isRunning() {
        return this.f30021a != null && this.f30021a.isAlive();
    }

    @Override // java.lang.Runnable
    public void run() {
        int i9 = 3;
        while (this.f30022b) {
            if (!this.f30024d && i9 > 0) {
                releaseAudioTrack();
                int fmodGetInfo = fmodGetInfo(0);
                int i10 = fmodGetInfo(4) == 1 ? 4 : 12;
                int minBufferSize = android.media.AudioTrack.getMinBufferSize(fmodGetInfo, i10, 2);
                int fmodGetInfo2 = fmodGetInfo(4) * 2;
                int round = java.lang.Math.round(minBufferSize * 1.1f) & (~(fmodGetInfo2 - 1));
                int fmodGetInfo3 = fmodGetInfo(1);
                int fmodGetInfo4 = fmodGetInfo(2) * fmodGetInfo3 * fmodGetInfo2;
                android.media.AudioTrack audioTrack = new android.media.AudioTrack(3, fmodGetInfo, i10, 2, fmodGetInfo4 > round ? fmodGetInfo4 : round, 1);
                this.f30023c = audioTrack;
                boolean z9 = audioTrack.getState() == 1;
                this.f30024d = z9;
                if (z9) {
                    java.nio.ByteBuffer allocateDirect = java.nio.ByteBuffer.allocateDirect(fmodGetInfo3 * fmodGetInfo2);
                    this.f30025e = allocateDirect;
                    this.f30026f = new byte[allocateDirect.capacity()];
                    this.f30023c.play();
                    i9 = 3;
                } else {
                    android.util.Log.e("FMOD", "AudioTrack failed to initialize (status " + this.f30023c.getState() + ")");
                    releaseAudioTrack();
                    i9 += -1;
                }
            }
            if (this.f30024d) {
                if (fmodGetInfo(3) == 1) {
                    fmodProcess(this.f30025e);
                    java.nio.ByteBuffer byteBuffer = this.f30025e;
                    byteBuffer.get(this.f30026f, 0, byteBuffer.capacity());
                    this.f30023c.write(this.f30026f, 0, this.f30025e.capacity());
                    this.f30025e.position(0);
                } else {
                    releaseAudioTrack();
                }
            }
        }
        releaseAudioTrack();
    }

    public synchronized void start() {
        try {
            if (this.f30021a != null) {
                stop();
            }
            this.f30021a = new java.lang.Thread(this, "FMODAudioDevice");
            this.f30021a.setPriority(10);
            this.f30022b = true;
            this.f30021a.start();
            if (this.f30027g != null) {
                org.fmod.a aVar = this.f30027g;
                if (aVar.f30032e != null) {
                    aVar.b();
                }
                aVar.f30033f = true;
                aVar.f30032e = new java.lang.Thread(aVar);
                aVar.f30032e.start();
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    public synchronized int startAudioRecord(int i9, int i10, int i11) {
        try {
            if (this.f30027g == null) {
                this.f30027g = new org.fmod.a(this, i9, i10);
                org.fmod.a aVar = this.f30027g;
                if (aVar.f30032e != null) {
                    aVar.b();
                }
                aVar.f30033f = true;
                aVar.f30032e = new java.lang.Thread(aVar);
                aVar.f30032e.start();
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.f30027g.f30029b.capacity();
    }

    public synchronized void stop() {
        while (this.f30021a != null) {
            this.f30022b = false;
            try {
                this.f30021a.join();
                this.f30021a = null;
            } catch (java.lang.InterruptedException unused) {
            }
        }
        if (this.f30027g != null) {
            this.f30027g.b();
        }
    }

    public synchronized void stopAudioRecord() {
        if (this.f30027g != null) {
            this.f30027g.b();
            this.f30027g = null;
        }
    }
}
