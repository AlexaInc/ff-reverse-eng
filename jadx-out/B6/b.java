package B6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class b {
    static java.lang.String a(android.content.Context context) {
        int i9 = context.getApplicationContext().getApplicationInfo().icon;
        return i9 > 0 ? context.getResources().getResourcePackageName(i9) : context.getPackageName();
    }

    static int b(android.content.Context context, java.lang.String str, java.lang.String str2) {
        return context.getResources().getIdentifier(str, str2, a(context));
    }

    public static java.lang.String c(android.content.Context context, java.lang.String str, java.lang.String str2) {
        android.content.res.Resources resources;
        int b9;
        return (context == null || (resources = context.getResources()) == null || (b9 = b(context, str, "string")) <= 0) ? str2 : resources.getString(b9);
    }
}
