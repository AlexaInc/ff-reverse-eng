package w2;

/* renamed from: w2.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3357a {

    /* renamed from: a, reason: collision with root package name */
    public static final w2.C3357a f31179a = new w2.C3357a();

    private C3357a() {
    }

    public static final java.lang.String a(android.content.Context ctx) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            android.content.pm.Signature[] signatureArr = ctx.getPackageManager().getPackageInfo(ctx.getPackageName(), 64).signatures;
            if (signatureArr == null) {
                return "";
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("SHA1");
            for (android.content.pm.Signature signature : signatureArr) {
                messageDigest.update(signature.toByteArray());
                sb.append(android.util.Base64.encodeToString(messageDigest.digest(), 0));
                sb.append(":");
            }
            if (sb.length() > 0) {
                sb.setLength(sb.length() - 1);
            }
            java.lang.String sb2 = sb.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
            return sb2;
        } catch (android.content.pm.PackageManager.NameNotFoundException | java.security.NoSuchAlgorithmException unused) {
            return "";
        }
    }
}
