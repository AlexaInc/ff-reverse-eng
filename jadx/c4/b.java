package c4;

import android.util.Base64;
import java.security.SecureRandom;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final SecureRandom f9392a = new SecureRandom();

    public static String a() {
        byte[] bArr = new byte[16];
        f9392a.nextBytes(bArr);
        return Base64.encodeToString(bArr, 11);
    }
}
