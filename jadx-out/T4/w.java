package T4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    private static final T4.i f4408a = new T4.i("PhoneskyVerificationUtils");

    public static boolean a(android.content.Context context) {
        try {
            if (context.getPackageManager().getApplicationInfo(com.google.android.gms.common.GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE, 0).enabled) {
                android.content.pm.Signature[] signatureArr = context.getPackageManager().getPackageInfo(com.google.android.gms.common.GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE, 64).signatures;
                if (signatureArr == null || (signatureArr.length) == 0) {
                    f4408a.e("Phonesky package is not signed -- possibly self-built package. Could not verify.", new java.lang.Object[0]);
                } else {
                    for (android.content.pm.Signature signature : signatureArr) {
                        java.lang.String a9 = T4.v.a(signature.toByteArray());
                        if ("8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M".equals(a9)) {
                            return true;
                        }
                        java.lang.String str = android.os.Build.TAGS;
                        if ((str.contains("dev-keys") || str.contains("test-keys")) && "GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA".equals(a9)) {
                            return true;
                        }
                    }
                }
            }
        } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
        }
        return false;
    }
}
