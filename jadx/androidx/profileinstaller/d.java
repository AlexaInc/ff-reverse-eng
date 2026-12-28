package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import androidx.profileinstaller.i;
import com.FF.voiceengine.FFVoiceConst;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private final AssetManager f7647a;

    /* renamed from: b, reason: collision with root package name */
    private final Executor f7648b;

    /* renamed from: c, reason: collision with root package name */
    private final i.c f7649c;

    /* renamed from: e, reason: collision with root package name */
    private final File f7651e;

    /* renamed from: f, reason: collision with root package name */
    private final String f7652f;

    /* renamed from: g, reason: collision with root package name */
    private final String f7653g;

    /* renamed from: h, reason: collision with root package name */
    private final String f7654h;

    /* renamed from: j, reason: collision with root package name */
    private e[] f7656j;

    /* renamed from: k, reason: collision with root package name */
    private byte[] f7657k;

    /* renamed from: i, reason: collision with root package name */
    private boolean f7655i = false;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f7650d = d();

    public d(AssetManager assetManager, Executor executor, i.c cVar, String str, String str2, String str3, File file) {
        this.f7647a = assetManager;
        this.f7648b = executor;
        this.f7649c = cVar;
        this.f7652f = str;
        this.f7653g = str2;
        this.f7654h = str3;
        this.f7651e = file;
    }

    private d b(e[] eVarArr, byte[] bArr) {
        InputStream g5;
        try {
            g5 = g(this.f7647a, this.f7654h);
        } catch (FileNotFoundException e5) {
            this.f7649c.b(9, e5);
        } catch (IOException e6) {
            this.f7649c.b(7, e6);
        } catch (IllegalStateException e7) {
            this.f7656j = null;
            this.f7649c.b(8, e7);
        }
        if (g5 == null) {
            if (g5 != null) {
                g5.close();
            }
            return null;
        }
        try {
            this.f7656j = n.q(g5, n.o(g5, n.f7685b), bArr, eVarArr);
            g5.close();
            return this;
        } catch (Throwable th) {
            try {
                g5.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private void c() {
        if (!this.f7655i) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    private static byte[] d() {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 24 || i5 > 34) {
            return null;
        }
        switch (i5) {
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                return p.f7700e;
            case 26:
                return p.f7699d;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON /* 27 */:
                return p.f7698c;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
            case 29:
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF /* 30 */:
                return p.f7697b;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_OFF /* 32 */:
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_OK /* 33 */:
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_FAILED /* 34 */:
                return p.f7696a;
            default:
                return null;
        }
    }

    private InputStream f(AssetManager assetManager) {
        try {
            return g(assetManager, this.f7653g);
        } catch (FileNotFoundException e5) {
            this.f7649c.b(6, e5);
            return null;
        } catch (IOException e6) {
            this.f7649c.b(7, e6);
            return null;
        }
    }

    private InputStream g(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e5) {
            String message = e5.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f7649c.a(5, null);
            }
            return null;
        }
    }

    private e[] i(InputStream inputStream) {
        try {
            try {
                try {
                    try {
                        e[] w5 = n.w(inputStream, n.o(inputStream, n.f7684a), this.f7652f);
                        try {
                            inputStream.close();
                            return w5;
                        } catch (IOException e5) {
                            this.f7649c.b(7, e5);
                            return w5;
                        }
                    } catch (IOException e6) {
                        this.f7649c.b(7, e6);
                        return null;
                    }
                } catch (IllegalStateException e7) {
                    this.f7649c.b(8, e7);
                    inputStream.close();
                    return null;
                }
            } catch (IOException e8) {
                this.f7649c.b(7, e8);
                inputStream.close();
                return null;
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (IOException e9) {
                this.f7649c.b(7, e9);
            }
            throw th;
        }
    }

    private static boolean j() {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 24 || i5 > 34) {
            return false;
        }
        if (i5 != 24 && i5 != 25) {
            switch (i5) {
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_OFF /* 32 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_OK /* 33 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_FAILED /* 34 */:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }

    private void k(final int i5, final Object obj) {
        this.f7648b.execute(new Runnable() { // from class: androidx.profileinstaller.c
            @Override // java.lang.Runnable
            public final void run() {
                d.this.f7649c.b(i5, obj);
            }
        });
    }

    public boolean e() {
        if (this.f7650d == null) {
            k(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!this.f7651e.exists()) {
            try {
                this.f7651e.createNewFile();
            } catch (IOException unused) {
                k(4, null);
                return false;
            }
        } else if (!this.f7651e.canWrite()) {
            k(4, null);
            return false;
        }
        this.f7655i = true;
        return true;
    }

    public d h() {
        d b5;
        c();
        if (this.f7650d != null) {
            InputStream f5 = f(this.f7647a);
            if (f5 != null) {
                this.f7656j = i(f5);
            }
            e[] eVarArr = this.f7656j;
            if (eVarArr != null && j() && (b5 = b(eVarArr, this.f7650d)) != null) {
                return b5;
            }
        }
        return this;
    }

    public d l() {
        ByteArrayOutputStream byteArrayOutputStream;
        e[] eVarArr = this.f7656j;
        byte[] bArr = this.f7650d;
        if (eVarArr != null && bArr != null) {
            c();
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    n.E(byteArrayOutputStream, bArr);
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e5) {
                this.f7649c.b(7, e5);
            } catch (IllegalStateException e6) {
                this.f7649c.b(8, e6);
            }
            if (!n.B(byteArrayOutputStream, bArr, eVarArr)) {
                this.f7649c.b(5, null);
                this.f7656j = null;
                byteArrayOutputStream.close();
                return this;
            }
            this.f7657k = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            this.f7656j = null;
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean m() {
        byte[] bArr = this.f7657k;
        if (bArr == null) {
            return false;
        }
        c();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.f7651e);
                    try {
                        f.l(byteArrayInputStream, fileOutputStream);
                        k(1, null);
                        fileOutputStream.close();
                        byteArrayInputStream.close();
                        return true;
                    } finally {
                    }
                } catch (Throwable th) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } finally {
                this.f7657k = null;
                this.f7656j = null;
            }
        } catch (FileNotFoundException e5) {
            k(6, e5);
            return false;
        } catch (IOException e6) {
            k(7, e6);
            return false;
        }
    }
}
