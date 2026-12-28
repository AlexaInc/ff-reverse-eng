package o0;

import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: o0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2243a extends AbstractC2252j {

    /* renamed from: b, reason: collision with root package name */
    private final String f22666b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2243a(Fragment fragment, String str) {
        super(fragment, "Attempting to reuse fragment " + fragment + " with previous ID " + str);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(str, "previousFragmentId");
        this.f22666b = str;
    }
}
