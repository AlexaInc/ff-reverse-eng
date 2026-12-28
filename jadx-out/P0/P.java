package P0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class P {
    private static final androidx.work.c c(android.content.Context context, java.lang.String str, androidx.work.WorkerParameters workerParameters) {
        java.lang.String str2;
        try {
            java.lang.Object newInstance = d(str).getDeclaredConstructor(android.content.Context.class, androidx.work.WorkerParameters.class).newInstance(context, workerParameters);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(newInstance, "{\n                val co…Parameters)\n            }");
            return (androidx.work.c) newInstance;
        } catch (java.lang.Throwable th) {
            P0.AbstractC0581u e9 = P0.AbstractC0581u.e();
            str2 = P0.Q.f3223a;
            e9.d(str2, "Could not instantiate " + str, th);
            throw th;
        }
    }

    private static final java.lang.Class d(java.lang.String str) {
        java.lang.String str2;
        try {
            java.lang.Class<? extends U> asSubclass = java.lang.Class.forName(str).asSubclass(androidx.work.c.class);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(asSubclass, "{\n                Class.…class.java)\n            }");
            return asSubclass;
        } catch (java.lang.Throwable th) {
            P0.AbstractC0581u e9 = P0.AbstractC0581u.e();
            str2 = P0.Q.f3223a;
            e9.d(str2, "Invalid class: " + str, th);
            throw th;
        }
    }

    public abstract androidx.work.c a(android.content.Context context, java.lang.String str, androidx.work.WorkerParameters workerParameters);

    public final androidx.work.c b(android.content.Context appContext, java.lang.String workerClassName, androidx.work.WorkerParameters workerParameters) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appContext, "appContext");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        androidx.work.c a9 = a(appContext, workerClassName, workerParameters);
        if (a9 == null) {
            a9 = c(appContext, workerClassName, workerParameters);
        }
        if (!a9.i()) {
            return a9;
        }
        throw new java.lang.IllegalStateException("WorkerFactory (" + getClass().getName() + ") returned an instance of a ListenableWorker (" + workerClassName + ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.");
    }
}
