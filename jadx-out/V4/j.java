package V4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    private static final V4.z f5099a = new V4.z("PhoneskyVerificationUtils");

    public static boolean a(android.content.Context context) {
        try {
            if (context.getPackageManager().getApplicationInfo(com.google.android.gms.common.GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE, 0).enabled) {
                if (b(context.getPackageManager().getPackageInfo(com.google.android.gms.common.GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE, 64).signatures)) {
                    return true;
                }
            }
        } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    private static boolean b(android.content.pm.Signature[] signatureArr) {
        if (signatureArr == null || (signatureArr.length) == 0) {
            f5099a.d("Phonesky package is not signed -- possibly self-built package. Could not verify.", new java.lang.Object[0]);
            return false;
        }
        for (android.content.pm.Signature signature : signatureArr) {
            java.lang.String a9 = V4.i.a(signature.toByteArray());
            if ("8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M".equals(a9)) {
                return true;
            }
            java.lang.String str = android.os.Build.TAGS;
            if ((str.contains("dev-keys") || str.contains("test-keys")) && "GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA".equals(a9)) {
                return true;
            }
        }
        return false;
    }
}
