package Q0;

import P0.AbstractC0299u;
import android.content.Context;
import android.os.Build;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class J {

    /* renamed from: a, reason: collision with root package name */
    public static final J f1980a = new J();

    private J() {
    }

    private final File c(Context context) {
        return new File(C0301a.f2057a.a(context), "androidx.work.workdb");
    }

    public static final void d(Context context) {
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(context, "context");
        J j5 = f1980a;
        File b5 = j5.b(context);
        if (Build.VERSION.SDK_INT < 23 || !b5.exists()) {
            return;
        }
        AbstractC0299u e5 = AbstractC0299u.e();
        str = K.f1981a;
        e5.a(str, "Migrating WorkDatabase to the no-backup directory");
        for (Map.Entry entry : j5.e(context).entrySet()) {
            File file = (File) entry.getKey();
            File file2 = (File) entry.getValue();
            if (file.exists()) {
                if (file2.exists()) {
                    AbstractC0299u e6 = AbstractC0299u.e();
                    str3 = K.f1981a;
                    e6.k(str3, "Over-writing contents of " + file2);
                }
                String str4 = file.renameTo(file2) ? "Migrated " + file + "to " + file2 : "Renaming " + file + " to " + file2 + " failed";
                AbstractC0299u e7 = AbstractC0299u.e();
                str2 = K.f1981a;
                e7.a(str2, str4);
            }
        }
    }

    public final File a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Build.VERSION.SDK_INT < 23 ? b(context) : c(context);
    }

    public final File b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        Intrinsics.checkNotNullExpressionValue(databasePath, "context.getDatabasePath(WORK_DATABASE_NAME)");
        return databasePath;
    }

    public final Map e(Context context) {
        String[] strArr;
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT < 23) {
            return kotlin.collections.F.i();
        }
        File b5 = b(context);
        File a5 = a(context);
        strArr = K.f1982b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.d.b(kotlin.collections.F.e(strArr.length), 16));
        for (String str : strArr) {
            Pair a6 = s7.u.a(new File(b5.getPath() + str), new File(a5.getPath() + str));
            linkedHashMap.put(a6.c(), a6.d());
        }
        return kotlin.collections.F.o(linkedHashMap, s7.u.a(b5, a5));
    }
}
