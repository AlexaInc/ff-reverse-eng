package androidx.lifecycle;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ProcessLifecycleInitializer implements J0.a {
    @Override // J0.a
    public java.util.List a() {
        return kotlin.collections.CollectionsKt.k();
    }

    @Override // J0.a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r b(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        androidx.startup.a e9 = androidx.startup.a.e(context);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(e9, "getInstance(context)");
        if (!e9.g(androidx.lifecycle.ProcessLifecycleInitializer.class)) {
            throw new java.lang.IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        androidx.lifecycle.C0856n.a(context);
        androidx.lifecycle.E.b bVar = androidx.lifecycle.E.f10220i;
        bVar.b(context);
        return bVar.a();
    }
}
