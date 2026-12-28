package androidx.profileinstaller;

/* loaded from: /home/user/ff_apk/classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.res.AssetManager f10613a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.concurrent.Executor f10614b;

    /* renamed from: c, reason: collision with root package name */
    private final androidx.profileinstaller.i.c f10615c;

    /* renamed from: e, reason: collision with root package name */
    private final java.io.File f10617e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f10618f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.String f10619g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f10620h;

    /* renamed from: j, reason: collision with root package name */
    private androidx.profileinstaller.e[] f10622j;

    /* renamed from: k, reason: collision with root package name */
    private byte[] f10623k;

    /* renamed from: i, reason: collision with root package name */
    private boolean f10621i = false;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f10616d = d();

    public d(android.content.res.AssetManager assetManager, java.util.concurrent.Executor executor, androidx.profileinstaller.i.c cVar, java.lang.String str, java.lang.String str2, java.lang.String str3, java.io.File file) {
        this.f10613a = assetManager;
        this.f10614b = executor;
        this.f10615c = cVar;
        this.f10618f = str;
        this.f10619g = str2;
        this.f10620h = str3;
        this.f10617e = file;
    }

    private androidx.profileinstaller.d b(androidx.profileinstaller.e[] eVarArr, byte[] bArr) {
        java.io.InputStream g9;
        try {
            g9 = g(this.f10613a, this.f10620h);
        } catch (java.io.FileNotFoundException e9) {
            this.f10615c.b(9, e9);
        } catch (java.io.IOException e10) {
            this.f10615c.b(7, e10);
        } catch (java.lang.IllegalStateException e11) {
            this.f10622j = null;
            this.f10615c.b(8, e11);
        }
        if (g9 == null) {
            if (g9 != null) {
                g9.close();
            }
            return null;
        }
        try {
            this.f10622j = androidx.profileinstaller.n.q(g9, androidx.profileinstaller.n.o(g9, androidx.profileinstaller.n.f10651b), bArr, eVarArr);
            g9.close();
            return this;
        } catch (java.lang.Throwable th) {
            try {
                g9.close();
            } catch (java.lang.Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private void c() {
        if (!this.f10621i) {
            throw new java.lang.IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    private static byte[] d() {
        int i9 = android.os.Build.VERSION.SDK_INT;
        if (i9 < 24 || i9 > 34) {
            return null;
        }
        switch (i9) {
            case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
            case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                return androidx.profileinstaller.p.f10666e;
            case 26:
                return androidx.profileinstaller.p.f10665d;
            case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON /* 27 */:
                return androidx.profileinstaller.p.f10664c;
            case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
            case 29:
            case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF /* 30 */:
                return androidx.profileinstaller.p.f10663b;
            case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
            case 32:
            case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_OK /* 33 */:
            case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_FAILED /* 34 */:
                return androidx.profileinstaller.p.f10662a;
            default:
                return null;
        }
    }

    private java.io.InputStream f(android.content.res.AssetManager assetManager) {
        try {
            return g(assetManager, this.f10619g);
        } catch (java.io.FileNotFoundException e9) {
            this.f10615c.b(6, e9);
            return null;
        } catch (java.io.IOException e10) {
            this.f10615c.b(7, e10);
            return null;
        }
    }

    private java.io.InputStream g(android.content.res.AssetManager assetManager, java.lang.String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (java.io.FileNotFoundException e9) {
            java.lang.String message = e9.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f10615c.a(5, null);
            }
            return null;
        }
    }

    private androidx.profileinstaller.e[] i(java.io.InputStream inputStream) {
        try {
            try {
                try {
                    try {
                        androidx.profileinstaller.e[] w9 = androidx.profileinstaller.n.w(inputStream, androidx.profileinstaller.n.o(inputStream, androidx.profileinstaller.n.f10650a), this.f10618f);
                        try {
                            inputStream.close();
                            return w9;
                        } catch (java.io.IOException e9) {
                            this.f10615c.b(7, e9);
                            return w9;
                        }
                    } catch (java.io.IOException e10) {
                        this.f10615c.b(7, e10);
                        return null;
                    }
                } catch (java.lang.IllegalStateException e11) {
                    this.f10615c.b(8, e11);
                    inputStream.close();
                    return null;
                }
            } catch (java.io.IOException e12) {
                this.f10615c.b(7, e12);
                inputStream.close();
                return null;
            }
        } catch (java.lang.Throwable th) {
            try {
                inputStream.close();
            } catch (java.io.IOException e13) {
                this.f10615c.b(7, e13);
            }
            throw th;
        }
    }

    private static boolean j() {
        int i9 = android.os.Build.VERSION.SDK_INT;
        if (i9 < 24 || i9 > 34) {
            return false;
        }
        if (i9 != 24 && i9 != 25) {
            switch (i9) {
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
                case 32:
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_OK /* 33 */:
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_FAILED /* 34 */:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }

    private void k(final int i9, final java.lang.Object obj) {
        this.f10614b.execute(new java.lang.Runnable() { // from class: androidx.profileinstaller.c
            @Override // java.lang.Runnable
            public final void run() {
                androidx.profileinstaller.d.this.f10615c.b(i9, obj);
            }
        });
    }

    public boolean e() {
        if (this.f10616d == null) {
            k(3, java.lang.Integer.valueOf(android.os.Build.VERSION.SDK_INT));
            return false;
        }
        if (!this.f10617e.exists()) {
            try {
                this.f10617e.createNewFile();
            } catch (java.io.IOException unused) {
                k(4, null);
                return false;
            }
        } else if (!this.f10617e.canWrite()) {
            k(4, null);
            return false;
        }
        this.f10621i = true;
        return true;
    }

    public androidx.profileinstaller.d h() {
        androidx.profileinstaller.d b9;
        c();
        if (this.f10616d != null) {
            java.io.InputStream f9 = f(this.f10613a);
            if (f9 != null) {
                this.f10622j = i(f9);
            }
            androidx.profileinstaller.e[] eVarArr = this.f10622j;
            if (eVarArr != null && j() && (b9 = b(eVarArr, this.f10616d)) != null) {
                return b9;
            }
        }
        return this;
    }

    public androidx.profileinstaller.d l() {
        java.io.ByteArrayOutputStream byteArrayOutputStream;
        androidx.profileinstaller.e[] eVarArr = this.f10622j;
        byte[] bArr = this.f10616d;
        if (eVarArr != null && bArr != null) {
            c();
            try {
                byteArrayOutputStream = new java.io.ByteArrayOutputStream();
                try {
                    androidx.profileinstaller.n.E(byteArrayOutputStream, bArr);
                } catch (java.lang.Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (java.lang.Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (java.io.IOException e9) {
                this.f10615c.b(7, e9);
            } catch (java.lang.IllegalStateException e10) {
                this.f10615c.b(8, e10);
            }
            if (!androidx.profileinstaller.n.B(byteArrayOutputStream, bArr, eVarArr)) {
                this.f10615c.b(5, null);
                this.f10622j = null;
                byteArrayOutputStream.close();
                return this;
            }
            this.f10623k = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            this.f10622j = null;
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean m() {
        byte[] bArr = this.f10623k;
        if (bArr == null) {
            return false;
        }
        c();
        try {
            try {
                java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(bArr);
                try {
                    java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(this.f10617e);
                    try {
                        androidx.profileinstaller.f.l(byteArrayInputStream, fileOutputStream);
                        k(1, null);
                        fileOutputStream.close();
                        byteArrayInputStream.close();
                        return true;
                    } finally {
                    }
                } catch (java.lang.Throwable th) {
                    try {
                        byteArrayInputStream.close();
                    } catch (java.lang.Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } finally {
                this.f10623k = null;
                this.f10622j = null;
            }
        } catch (java.io.FileNotFoundException e9) {
            k(6, e9);
            return false;
        } catch (java.io.IOException e10) {
            k(7, e10);
            return false;
        }
    }
}
