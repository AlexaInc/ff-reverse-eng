package r4;

/* renamed from: r4.v, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC3194v {
    public static java.lang.String a(android.content.Context context) {
        try {
            return context.getResources().getResourcePackageName(com.google.android.gms.common.AbstractC1184n.f16056a);
        } catch (android.content.res.Resources.NotFoundException unused) {
            return context.getPackageName();
        }
    }

    public static final java.lang.String b(java.lang.String str, android.content.res.Resources resources, java.lang.String str2) {
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        try {
            return resources.getString(identifier);
        } catch (android.content.res.Resources.NotFoundException unused) {
            return null;
        }
    }
}
