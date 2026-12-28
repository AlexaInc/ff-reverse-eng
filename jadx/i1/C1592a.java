package i1;

import G7.D;
import android.app.Activity;
import android.os.Bundle;
import j$.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* renamed from: i1.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C1592a<T> {

    /* renamed from: b, reason: collision with root package name */
    public static final C0223a f19280b = new C0223a(null);

    /* renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap f19281a = new ConcurrentHashMap();

    @Metadata
    /* renamed from: i1.a$a, reason: collision with other inner class name */
    public static final class C0223a {
        public /* synthetic */ C0223a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0223a() {
        }
    }

    private final String b(Bundle bundle) {
        return bundle.getString("EXTRA_CALLBACK_KEY");
    }

    public final Object a(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return this.f19281a.get(b(bundle));
    }

    public final void c(Activity activity, Bundle bundle, Object obj) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String a5 = D.b(activity.getClass()).a();
        if (a5 == null) {
            a5 = "";
        }
        String str = a5 + ":" + activity.hashCode();
        this.f19281a.put(str, obj);
        bundle.putString("EXTRA_CALLBACK_KEY", str);
    }

    public final void d(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        kotlin.jvm.internal.a.b(this.f19281a).remove(b(bundle));
    }
}
