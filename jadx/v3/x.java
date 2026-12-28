package v3;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import com.appff.haptic.base.Utils;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    private final Context f23243a;

    /* renamed from: b, reason: collision with root package name */
    private int f23244b;

    /* renamed from: c, reason: collision with root package name */
    private int f23245c = 0;

    public x(Context context) {
        this.f23243a = context;
    }

    public final synchronized int a() {
        PackageInfo packageInfo;
        if (this.f23244b == 0) {
            try {
                packageInfo = I3.e.a(this.f23243a).e("com.google.android.gms", 0);
            } catch (PackageManager.NameNotFoundException e5) {
                Log.w(Utils.HE_META_DATA_KEY, "Failed to find package ".concat(e5.toString()));
                packageInfo = null;
            }
            if (packageInfo != null) {
                this.f23244b = packageInfo.versionCode;
            }
        }
        return this.f23244b;
    }

    public final synchronized int b() {
        int i5 = this.f23245c;
        if (i5 != 0) {
            return i5;
        }
        Context context = this.f23243a;
        PackageManager packageManager = context.getPackageManager();
        if (I3.e.a(context).b("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e(Utils.HE_META_DATA_KEY, "Google Play services missing or without correct permission.");
            return 0;
        }
        int i6 = 1;
        if (!com.google.android.gms.common.util.o.g()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (queryIntentServices != null && !queryIntentServices.isEmpty()) {
                this.f23245c = i6;
                return i6;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (queryBroadcastReceivers != null && !queryBroadcastReceivers.isEmpty()) {
            i6 = 2;
            this.f23245c = i6;
            return i6;
        }
        Log.w(Utils.HE_META_DATA_KEY, "Failed to resolve IID implementation package, falling back");
        if (true == com.google.android.gms.common.util.o.g()) {
            i6 = 2;
        }
        this.f23245c = i6;
        return i6;
    }
}
