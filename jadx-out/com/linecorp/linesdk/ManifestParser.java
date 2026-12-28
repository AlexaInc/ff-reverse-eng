package com.linecorp.linesdk;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class ManifestParser {
    private final com.linecorp.linesdk.api.LineEnvConfig a(java.lang.String str) {
        try {
            java.lang.Class<?> cls = java.lang.Class.forName(str);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(cls, "forName(className)");
            try {
                java.lang.Object newInstance = cls.newInstance();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(newInstance, "clazz.newInstance()");
                if (newInstance instanceof com.linecorp.linesdk.api.LineEnvConfig) {
                    return (com.linecorp.linesdk.api.LineEnvConfig) newInstance;
                }
                throw new java.lang.RuntimeException("Expected instanceof LineEnvConfig, but found: " + newInstance);
            } catch (java.lang.ReflectiveOperationException e9) {
                throw new java.lang.RuntimeException("Unable to instantiate LineEnvConfig implementation for " + cls, e9);
            }
        } catch (java.lang.ClassNotFoundException e10) {
            throw new java.lang.IllegalArgumentException("Unable to find LineEnvConfig implementation", e10);
        }
    }

    public final com.linecorp.linesdk.api.LineEnvConfig parse(@org.jetbrains.annotations.NotNull android.content.Context context) {
        java.lang.Object b9;
        java.lang.String string;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        try {
            s7.C3243p.a aVar = s7.C3243p.f30730b;
            android.os.Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            b9 = s7.C3243p.b((bundle == null || (string = bundle.getString("LineEnvConfig")) == null) ? null : a(string));
        } catch (java.lang.Throwable th) {
            s7.C3243p.a aVar2 = s7.C3243p.f30730b;
            b9 = s7.C3243p.b(s7.AbstractC3244q.a(th));
        }
        return (com.linecorp.linesdk.api.LineEnvConfig) (s7.C3243p.f(b9) ? null : b9);
    }
}
