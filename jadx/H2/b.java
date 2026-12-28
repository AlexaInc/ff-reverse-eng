package H2;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.s;
import com.garena.android.share.model.ShareImageContent;
import com.garena.android.share.model.ShareVideoContent;
import g2.o;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.Callable;
import o8.K;
import o8.f;
import o8.g;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b {
    private static String b() {
        return X.M().getFilesDir().getAbsolutePath();
    }

    public static Uri c(ShareImageContent shareImageContent, String str) {
        String i5 = shareImageContent.i();
        if (TextUtils.isEmpty(i5) && shareImageContent.l() != 0) {
            i5 = g(shareImageContent.l(), str);
        }
        if (TextUtils.isEmpty(i5)) {
            throw new IllegalArgumentException("Invalid image file path");
        }
        Uri b5 = s.b(X.M(), new File(i5));
        if (b5 != null) {
            return b5;
        }
        throw new IllegalArgumentException("Get file uri failed");
    }

    public static o d(final ShareImageContent shareImageContent, final String str) {
        return o.h(new Callable() { // from class: H2.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Uri c5;
                c5 = b.c(ShareImageContent.this, str);
                return c5;
            }
        });
    }

    public static Uri e(ShareVideoContent shareVideoContent, String str) {
        String i5 = shareVideoContent.i();
        if (TextUtils.isEmpty(i5) && shareVideoContent.l() != 0) {
            i5 = h(shareVideoContent.l(), str);
        }
        if (TextUtils.isEmpty(i5)) {
            throw new IllegalArgumentException("Invalid video file path");
        }
        Uri b5 = s.b(X.M(), new File(i5));
        if (b5 != null) {
            return b5;
        }
        throw new IllegalArgumentException("Get file uri failed");
    }

    private static String f(Bitmap bitmap, String str) {
        String b5 = b();
        FileOutputStream fileOutputStream = new FileOutputStream(s.a(b(), str));
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return b5 + File.separator + str;
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static String g(int i5, String str) {
        return f(BitmapFactory.decodeResource(X.M().getResources(), i5), str);
    }

    private static String h(int i5, String str) {
        i(X.M().getResources().openRawResource(i5), new FileOutputStream(s.a(b(), str)));
        return b() + File.separator + str;
    }

    private static void i(InputStream inputStream, OutputStream outputStream) {
        g d5 = K.d(K.k(inputStream));
        try {
            f c5 = K.c(K.g(outputStream));
            try {
                c5.j2(d5);
                c5.close();
                if (d5 != null) {
                    d5.close();
                }
            } finally {
            }
        } catch (Throwable th) {
            if (d5 != null) {
                try {
                    d5.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
