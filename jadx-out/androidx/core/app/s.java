package androidx.core.app;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class s {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.Object f9186a = new java.lang.Object();

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.Object f9187b = new java.lang.Object();

    static android.os.Bundle a(androidx.core.app.q.a aVar) {
        android.os.Bundle bundle = new android.os.Bundle();
        androidx.core.graphics.drawable.IconCompat d9 = aVar.d();
        bundle.putInt("icon", d9 != null ? d9.e() : 0);
        bundle.putCharSequence("title", aVar.h());
        bundle.putParcelable("actionIntent", aVar.a());
        android.os.Bundle bundle2 = aVar.c() != null ? new android.os.Bundle(aVar.c()) : new android.os.Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        bundle.putBundle("extras", bundle2);
        bundle.putParcelableArray("remoteInputs", c(aVar.e()));
        bundle.putBoolean("showsUserInterface", aVar.g());
        bundle.putInt("semanticAction", aVar.f());
        return bundle;
    }

    private static android.os.Bundle b(androidx.core.app.z zVar) {
        new android.os.Bundle();
        throw null;
    }

    private static android.os.Bundle[] c(androidx.core.app.z[] zVarArr) {
        if (zVarArr == null) {
            return null;
        }
        android.os.Bundle[] bundleArr = new android.os.Bundle[zVarArr.length];
        for (int i9 = 0; i9 < zVarArr.length; i9++) {
            androidx.core.app.z zVar = zVarArr[i9];
            bundleArr[i9] = b(null);
        }
        return bundleArr;
    }
}
