package z3;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.gms.common.AbstractC0824n;

/* renamed from: z3.m, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C2548m {

    /* renamed from: a, reason: collision with root package name */
    private final Resources f24162a;

    /* renamed from: b, reason: collision with root package name */
    private final String f24163b;

    public C2548m(Context context) {
        AbstractC2546k.l(context);
        Resources resources = context.getResources();
        this.f24162a = resources;
        this.f24163b = resources.getResourcePackageName(AbstractC0824n.f12973a);
    }

    public String a(String str) {
        String str2 = this.f24163b;
        Resources resources = this.f24162a;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }
}
