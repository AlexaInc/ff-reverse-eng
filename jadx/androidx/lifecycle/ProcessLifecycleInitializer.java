package androidx.lifecycle;

import android.content.Context;
import androidx.lifecycle.E;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ProcessLifecycleInitializer implements J0.a {
    @Override // J0.a
    public List a() {
        return CollectionsKt.k();
    }

    @Override // J0.a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public r b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        androidx.startup.a e5 = androidx.startup.a.e(context);
        Intrinsics.checkNotNullExpressionValue(e5, "getInstance(context)");
        if (!e5.g(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        C0518n.a(context);
        E.b bVar = E.f7254i;
        bVar.b(context);
        return bVar.a();
    }
}
