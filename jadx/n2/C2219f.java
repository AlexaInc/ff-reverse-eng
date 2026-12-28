package n2;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.d;
import com.facebook.login.C0783c;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: n2.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C2219f {

    /* renamed from: b, reason: collision with root package name */
    public static final a f22541b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private Uri f22542a;

    /* renamed from: n2.f$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Uri a(String str, Bundle bundle) {
            Intrinsics.checkNotNullParameter(str, "action");
            return W.g(C2213N.b(), com.facebook.e.w() + "/dialog/" + str, bundle);
        }

        private a() {
        }
    }

    public C2219f(String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "action");
        bundle = bundle == null ? new Bundle() : bundle;
        EnumC2201B[] values = EnumC2201B.values();
        ArrayList arrayList = new ArrayList(values.length);
        for (EnumC2201B enumC2201B : values) {
            arrayList.add(enumC2201B.b());
        }
        this.f22542a = arrayList.contains(str) ? W.g(C2213N.g(), "/dialog/" + str, bundle) : f22541b.a(str, bundle);
    }

    public final boolean a(Activity activity, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        androidx.browser.customtabs.d b5 = new d.C0085d(C0783c.f11320a.b()).b();
        b5.f5380a.setPackage(str);
        try {
            b5.a(activity, this.f22542a);
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    protected final void b(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<set-?>");
        this.f22542a = uri;
    }
}
