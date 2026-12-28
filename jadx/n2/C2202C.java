package n2;

import android.net.Uri;
import android.os.Bundle;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: n2.C, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2202C extends C2219f {

    /* renamed from: c, reason: collision with root package name */
    public static final a f22387c = new a(null);

    /* renamed from: n2.C$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Uri a(String str, Bundle bundle) {
            Intrinsics.checkNotNullParameter(str, "action");
            if (Intrinsics.a(str, "oauth")) {
                return W.g(C2213N.k(), "oauth/authorize", bundle);
            }
            return W.g(C2213N.k(), com.facebook.e.w() + "/dialog/" + str, bundle);
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2202C(String str, Bundle bundle) {
        super(str, bundle);
        Intrinsics.checkNotNullParameter(str, "action");
        b(f22387c.a(str, bundle == null ? new Bundle() : bundle));
    }
}
