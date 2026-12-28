package Z0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class z {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.String f5939a = P0.AbstractC0581u.i("PackageManagerHelper");

    private static int a(android.content.Context context, java.lang.String str) {
        return context.getPackageManager().getComponentEnabledSetting(new android.content.ComponentName(context, str));
    }

    private static boolean b(int i9, boolean z9) {
        return i9 == 0 ? z9 : i9 == 1;
    }

    public static void c(android.content.Context context, java.lang.Class cls, boolean z9) {
        try {
            if (z9 == b(a(context, cls.getName()), false)) {
                P0.AbstractC0581u.e().a(f5939a, "Skipping component enablement for " + cls.getName());
                return;
            }
            context.getPackageManager().setComponentEnabledSetting(new android.content.ComponentName(context, cls.getName()), z9 ? 1 : 2, 1);
            P0.AbstractC0581u e9 = P0.AbstractC0581u.e();
            java.lang.String str = f5939a;
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append(cls.getName());
            sb.append(" ");
            sb.append(z9 ? "enabled" : "disabled");
            e9.a(str, sb.toString());
        } catch (java.lang.Exception e10) {
            P0.AbstractC0581u e11 = P0.AbstractC0581u.e();
            java.lang.String str2 = f5939a;
            java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
            sb2.append(cls.getName());
            sb2.append("could not be ");
            sb2.append(z9 ? "enabled" : "disabled");
            e11.b(str2, sb2.toString(), e10);
        }
    }
}
