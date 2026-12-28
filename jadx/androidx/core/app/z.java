package androidx.core.app;

import android.app.RemoteInput;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class z {

    static class a {
        public static RemoteInput a(z zVar) {
            throw null;
        }
    }

    static RemoteInput a(z zVar) {
        return a.a(zVar);
    }

    static RemoteInput[] b(z[] zVarArr) {
        if (zVarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[zVarArr.length];
        for (int i5 = 0; i5 < zVarArr.length; i5++) {
            z zVar = zVarArr[i5];
            remoteInputArr[i5] = a(null);
        }
        return remoteInputArr;
    }
}
