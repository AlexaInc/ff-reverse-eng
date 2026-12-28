package androidx.core.app;

import android.os.Bundle;
import androidx.core.app.q;
import androidx.core.graphics.drawable.IconCompat;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class s {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f6220a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private static final Object f6221b = new Object();

    static Bundle a(q.a aVar) {
        Bundle bundle = new Bundle();
        IconCompat d5 = aVar.d();
        bundle.putInt("icon", d5 != null ? d5.e() : 0);
        bundle.putCharSequence("title", aVar.h());
        bundle.putParcelable("actionIntent", aVar.a());
        Bundle bundle2 = aVar.c() != null ? new Bundle(aVar.c()) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        bundle.putBundle("extras", bundle2);
        bundle.putParcelableArray("remoteInputs", c(aVar.e()));
        bundle.putBoolean("showsUserInterface", aVar.g());
        bundle.putInt("semanticAction", aVar.f());
        return bundle;
    }

    private static Bundle b(z zVar) {
        new Bundle();
        throw null;
    }

    private static Bundle[] c(z[] zVarArr) {
        if (zVarArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[zVarArr.length];
        for (int i5 = 0; i5 < zVarArr.length; i5++) {
            z zVar = zVarArr[i5];
            bundleArr[i5] = b(null);
        }
        return bundleArr;
    }
}
