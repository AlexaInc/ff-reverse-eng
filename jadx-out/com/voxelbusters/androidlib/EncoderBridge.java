package com.voxelbusters.androidlib;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class EncoderBridge {

    /* renamed from: a, reason: collision with root package name */
    private final android.app.Activity f23206a;

    /* renamed from: b, reason: collision with root package name */
    private android.media.MediaCodec f23207b;

    /* renamed from: c, reason: collision with root package name */
    private android.view.Surface f23208c;

    /* renamed from: d, reason: collision with root package name */
    private java.lang.Thread f23209d;

    /* renamed from: e, reason: collision with root package name */
    private volatile boolean f23210e;

    /* renamed from: f, reason: collision with root package name */
    private android.media.MediaMuxer f23211f;

    /* renamed from: g, reason: collision with root package name */
    private int f23212g = -1;

    /* renamed from: h, reason: collision with root package name */
    private boolean f23213h = false;

    class a implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ android.media.MediaCodec.BufferInfo f23214a;

        a(android.media.MediaCodec.BufferInfo bufferInfo) {
            this.f23214a = bufferInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            int dequeueOutputBuffer;
            while (com.voxelbusters.androidlib.EncoderBridge.this.f23210e) {
                int dequeueOutputBuffer2 = com.voxelbusters.androidlib.EncoderBridge.this.f23207b.dequeueOutputBuffer(this.f23214a, 10000L);
                if (dequeueOutputBuffer2 != -1) {
                    if (dequeueOutputBuffer2 == -2) {
                        android.media.MediaFormat outputFormat = com.voxelbusters.androidlib.EncoderBridge.this.f23207b.getOutputFormat();
                        com.voxelbusters.androidlib.EncoderBridge encoderBridge = com.voxelbusters.androidlib.EncoderBridge.this;
                        encoderBridge.f23212g = encoderBridge.f23211f.addTrack(outputFormat);
                        com.voxelbusters.androidlib.EncoderBridge.this.f23211f.start();
                        com.voxelbusters.androidlib.EncoderBridge.this.f23213h = true;
                    } else if (dequeueOutputBuffer2 >= 0) {
                        java.nio.ByteBuffer outputBuffer = com.voxelbusters.androidlib.EncoderBridge.this.f23207b.getOutputBuffer(dequeueOutputBuffer2);
                        if (outputBuffer != null && this.f23214a.size > 0 && com.voxelbusters.androidlib.EncoderBridge.this.f23213h) {
                            outputBuffer.position(this.f23214a.offset);
                            android.media.MediaCodec.BufferInfo bufferInfo = this.f23214a;
                            outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                            com.voxelbusters.androidlib.EncoderBridge.this.f23211f.writeSampleData(com.voxelbusters.androidlib.EncoderBridge.this.f23212g, outputBuffer, this.f23214a);
                        }
                        com.voxelbusters.androidlib.EncoderBridge.this.f23207b.releaseOutputBuffer(dequeueOutputBuffer2, false);
                    }
                }
            }
            try {
                com.voxelbusters.androidlib.EncoderBridge.this.f23207b.signalEndOfInputStream();
            } catch (java.lang.Throwable unused) {
            }
            long currentTimeMillis = java.lang.System.currentTimeMillis() + 500;
            while (java.lang.System.currentTimeMillis() < currentTimeMillis && (dequeueOutputBuffer = com.voxelbusters.androidlib.EncoderBridge.this.f23207b.dequeueOutputBuffer(this.f23214a, 10000L)) >= 0) {
                java.nio.ByteBuffer outputBuffer2 = com.voxelbusters.androidlib.EncoderBridge.this.f23207b.getOutputBuffer(dequeueOutputBuffer);
                if (outputBuffer2 != null && this.f23214a.size > 0 && com.voxelbusters.androidlib.EncoderBridge.this.f23213h) {
                    outputBuffer2.position(this.f23214a.offset);
                    android.media.MediaCodec.BufferInfo bufferInfo2 = this.f23214a;
                    outputBuffer2.limit(bufferInfo2.offset + bufferInfo2.size);
                    com.voxelbusters.androidlib.EncoderBridge.this.f23211f.writeSampleData(com.voxelbusters.androidlib.EncoderBridge.this.f23212g, outputBuffer2, this.f23214a);
                }
                com.voxelbusters.androidlib.EncoderBridge.this.f23207b.releaseOutputBuffer(dequeueOutputBuffer, false);
            }
        }
    }

    static {
        java.lang.System.loadLibrary("unity_encoder_plugin");
    }

    public EncoderBridge(android.app.Activity activity) {
        this.f23206a = activity;
    }

    private void i() {
        this.f23210e = true;
        java.lang.Thread thread = new java.lang.Thread(new com.voxelbusters.androidlib.EncoderBridge.a(new android.media.MediaCodec.BufferInfo()), "EncoderDrain");
        this.f23209d = thread;
        thread.start();
    }

    private static native void nativeClearInputSurface();

    private static native void nativeSetInputSurface(android.view.Surface surface);

    private static native void nativeSetSourceSize(int i9, int i10);

    public void h(int i9, int i10, int i11, int i12, java.lang.String str) {
        android.media.MediaFormat createVideoFormat = android.media.MediaFormat.createVideoFormat("video/avc", i9, i10);
        createVideoFormat.setInteger("color-format", 2130708361);
        createVideoFormat.setInteger("bitrate", i11);
        createVideoFormat.setInteger("frame-rate", i12);
        createVideoFormat.setInteger("i-frame-interval", 1);
        android.media.MediaCodec createEncoderByType = android.media.MediaCodec.createEncoderByType("video/avc");
        this.f23207b = createEncoderByType;
        createEncoderByType.configure(createVideoFormat, (android.view.Surface) null, (android.media.MediaCrypto) null, 1);
        this.f23208c = this.f23207b.createInputSurface();
        nativeSetSourceSize(i9, i10);
        nativeSetInputSurface(this.f23208c);
        this.f23207b.start();
        java.io.File parentFile = new java.io.File(str).getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        this.f23211f = new android.media.MediaMuxer(str, 0);
        i();
    }

    public void j() {
        this.f23210e = false;
        java.lang.Thread thread = this.f23209d;
        if (thread != null) {
            try {
                thread.join(800L);
            } catch (java.lang.InterruptedException unused) {
            }
            this.f23209d = null;
        }
        android.media.MediaCodec mediaCodec = this.f23207b;
        if (mediaCodec != null) {
            try {
                mediaCodec.signalEndOfInputStream();
            } catch (java.lang.Throwable unused2) {
            }
            try {
                this.f23207b.stop();
            } catch (java.lang.Throwable unused3) {
            }
            try {
                this.f23207b.release();
            } catch (java.lang.Throwable unused4) {
            }
            this.f23207b = null;
        }
        if (this.f23208c != null) {
            nativeClearInputSurface();
            try {
                this.f23208c.release();
            } catch (java.lang.Throwable unused5) {
            }
            this.f23208c = null;
        }
        android.media.MediaMuxer mediaMuxer = this.f23211f;
        if (mediaMuxer != null) {
            try {
                if (this.f23213h) {
                    mediaMuxer.stop();
                }
            } catch (java.lang.Throwable unused6) {
            }
            try {
                this.f23211f.release();
            } catch (java.lang.Throwable unused7) {
            }
            this.f23211f = null;
            this.f23213h = false;
            this.f23212g = -1;
        }
    }
}
