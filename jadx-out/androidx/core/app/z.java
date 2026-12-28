package androidx.core.app;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class z {

    static class a {
        public static android.app.RemoteInput a(androidx.core.app.z zVar) {
            throw null;
        }
    }

    static android.app.RemoteInput a(androidx.core.app.z zVar) {
        return androidx.core.app.z.a.a(zVar);
    }

    static android.app.RemoteInput[] b(androidx.core.app.z[] zVarArr) {
        if (zVarArr == null) {
            return null;
        }
        android.app.RemoteInput[] remoteInputArr = new android.app.RemoteInput[zVarArr.length];
        for (int i9 = 0; i9 < zVarArr.length; i9++) {
            androidx.core.app.z zVar = zVarArr[i9];
            remoteInputArr[i9] = a(null);
        }
        return remoteInputArr;
    }
}
