package m4;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    private static final C2175d f21905a = new C2175d("PhoneskyVerificationUtils");

    public static boolean a(Context context) {
        try {
            if (context.getPackageManager().getApplicationInfo(GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE, 0).enabled) {
                try {
                    Signature[] signatureArr = context.getPackageManager().getPackageInfo(GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE, 64).signatures;
                    if (signatureArr == null || (signatureArr.length) == 0) {
                        f21905a.d("Play Store package is not signed -- possibly self-built package. Could not verify.", new Object[0]);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (Signature signature : signatureArr) {
                            String a5 = q.a(signature.toByteArray());
                            arrayList.add(a5);
                            if (!"8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M".equals(a5)) {
                                String str = Build.TAGS;
                                if ((!str.contains("dev-keys") && !str.contains("test-keys")) || !"GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA".equals(a5)) {
                                }
                            }
                            return true;
                        }
                        C2175d c2175d = f21905a;
                        StringBuilder sb = new StringBuilder();
                        Iterator it = arrayList.iterator();
                        if (it.hasNext()) {
                            while (true) {
                                sb.append((CharSequence) it.next());
                                if (!it.hasNext()) {
                                    break;
                                }
                                sb.append((CharSequence) ", ");
                            }
                        }
                        c2175d.d(String.format("Play Store package certs are not valid. Found these sha256 certs: [%s].", sb.toString()), new Object[0]);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    f21905a.d("Play Store package is not found.", new Object[0]);
                }
            } else {
                f21905a.d("Play Store package is disabled.", new Object[0]);
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            f21905a.d("Play Store package is not found.", new Object[0]);
        }
        return false;
    }
}
