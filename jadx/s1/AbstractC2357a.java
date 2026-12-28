package s1;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import com.beetalk.sdk.N;
import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.plugin.f;
import com.garena.pay.android.l;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* renamed from: s1.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC2357a extends com.beetalk.sdk.plugin.a<N, f> {
    private static byte[] l(Bitmap bitmap, int i5, int i6) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, i6, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        while (byteArray.length > i5 && i6 >= 30) {
            byteArrayOutputStream.reset();
            i6 = (int) (i6 * 0.85d);
            bitmap.compress(Bitmap.CompressFormat.JPEG, i6, byteArrayOutputStream);
            byteArray = byteArrayOutputStream.toByteArray();
        }
        try {
            byteArrayOutputStream.close();
            return byteArray;
        } catch (IOException e5) {
            C0713k.b(e5);
            return byteArray;
        }
    }

    @Override // com.beetalk.sdk.plugin.a
    public boolean f(Activity activity, int i5, Intent intent) {
        h(activity, (i5 == -1 ? l.SUCCESS : l.UNKNOWN_ERROR).b().intValue(), "");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void k(android.app.Activity r13, com.beetalk.sdk.N r14) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s1.AbstractC2357a.k(android.app.Activity, com.beetalk.sdk.N):void");
    }

    protected abstract String m();
}
