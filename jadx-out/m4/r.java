package m4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    private static final m4.C2937d f28823a = new m4.C2937d("PhoneskyVerificationUtils");

    public static boolean a(android.content.Context context) {
        try {
            if (context.getPackageManager().getApplicationInfo(com.google.android.gms.common.GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE, 0).enabled) {
                try {
                    android.content.pm.Signature[] signatureArr = context.getPackageManager().getPackageInfo(com.google.android.gms.common.GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE, 64).signatures;
                    if (signatureArr == null || (signatureArr.length) == 0) {
                        f28823a.d("Play Store package is not signed -- possibly self-built package. Could not verify.", new java.lang.Object[0]);
                    } else {
                        java.util.ArrayList arrayList = new java.util.ArrayList();
                        for (android.content.pm.Signature signature : signatureArr) {
                            java.lang.String a9 = m4.q.a(signature.toByteArray());
                            arrayList.add(a9);
                            if (!"8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M".equals(a9)) {
                                java.lang.String str = android.os.Build.TAGS;
                                if ((!str.contains("dev-keys") && !str.contains("test-keys")) || !"GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA".equals(a9)) {
                                }
                            }
                            return true;
                        }
                        m4.C2937d c2937d = f28823a;
                        java.lang.StringBuilder sb = new java.lang.StringBuilder();
                        java.util.Iterator it = arrayList.iterator();
                        if (it.hasNext()) {
                            while (true) {
                                sb.append((java.lang.CharSequence) it.next());
                                if (!it.hasNext()) {
                                    break;
                                }
                                sb.append((java.lang.CharSequence) ", ");
                            }
                        }
                        c2937d.d(java.lang.String.format("Play Store package certs are not valid. Found these sha256 certs: [%s].", sb.toString()), new java.lang.Object[0]);
                    }
                } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
                    f28823a.d("Play Store package is not found.", new java.lang.Object[0]);
                }
            } else {
                f28823a.d("Play Store package is disabled.", new java.lang.Object[0]);
            }
        } catch (android.content.pm.PackageManager.NameNotFoundException unused2) {
            f28823a.d("Play Store package is not found.", new java.lang.Object[0]);
        }
        return false;
    }
}
