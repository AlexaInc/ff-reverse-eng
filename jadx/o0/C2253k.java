package o0;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: o0.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2253k extends AbstractC2252j {

    /* renamed from: b, reason: collision with root package name */
    private final ViewGroup f22686b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2253k(Fragment fragment, ViewGroup viewGroup) {
        super(fragment, "Attempting to add fragment " + fragment + " to container " + viewGroup + " which is not a FragmentContainerView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewGroup, "container");
        this.f22686b = viewGroup;
    }
}
