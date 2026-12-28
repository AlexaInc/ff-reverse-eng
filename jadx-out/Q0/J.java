package Q0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class J {

    /* renamed from: a, reason: collision with root package name */
    public static final Q0.J f3380a = new Q0.J();

    private J() {
    }

    private final java.io.File c(android.content.Context context) {
        return new java.io.File(Q0.C0583a.f3457a.a(context), "androidx.work.workdb");
    }

    public static final void d(android.content.Context context) {
        java.lang.String str;
        java.lang.String str2;
        java.lang.String str3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        Q0.J j9 = f3380a;
        java.io.File b9 = j9.b(context);
        if (android.os.Build.VERSION.SDK_INT < 23 || !b9.exists()) {
            return;
        }
        P0.AbstractC0581u e9 = P0.AbstractC0581u.e();
        str = Q0.K.f3381a;
        e9.a(str, "Migrating WorkDatabase to the no-backup directory");
        for (java.util.Map.Entry entry : j9.e(context).entrySet()) {
            java.io.File file = (java.io.File) entry.getKey();
            java.io.File file2 = (java.io.File) entry.getValue();
            if (file.exists()) {
                if (file2.exists()) {
                    P0.AbstractC0581u e10 = P0.AbstractC0581u.e();
                    str3 = Q0.K.f3381a;
                    e10.k(str3, "Over-writing contents of " + file2);
                }
                java.lang.String str4 = file.renameTo(file2) ? "Migrated " + file + "to " + file2 : "Renaming " + file + " to " + file2 + " failed";
                P0.AbstractC0581u e11 = P0.AbstractC0581u.e();
                str2 = Q0.K.f3381a;
                e11.a(str2, str4);
            }
        }
    }

    public final java.io.File a(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return android.os.Build.VERSION.SDK_INT < 23 ? b(context) : c(context);
    }

    public final java.io.File b(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.io.File databasePath = context.getDatabasePath("androidx.work.workdb");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(databasePath, "context.getDatabasePath(WORK_DATABASE_NAME)");
        return databasePath;
    }

    public final java.util.Map e(android.content.Context context) {
        java.lang.String[] strArr;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        if (android.os.Build.VERSION.SDK_INT < 23) {
            return kotlin.collections.F.i();
        }
        java.io.File b9 = b(context);
        java.io.File a9 = a(context);
        strArr = Q0.K.f3382b;
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap(kotlin.ranges.d.b(kotlin.collections.F.e(strArr.length), 16));
        for (java.lang.String str : strArr) {
            kotlin.Pair a10 = s7.AbstractC3248u.a(new java.io.File(b9.getPath() + str), new java.io.File(a9.getPath() + str));
            linkedHashMap.put(a10.c(), a10.d());
        }
        return kotlin.collections.F.o(linkedHashMap, s7.AbstractC3248u.a(b9, a9));
    }
}
