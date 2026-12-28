package o0;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: o0.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2246d extends AbstractC2252j {

    /* renamed from: b, reason: collision with root package name */
    private final ViewGroup f22684b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2246d(Fragment fragment, ViewGroup viewGroup) {
        super(fragment, "Attempting to use <fragment> tag to add fragment " + fragment + " to container " + viewGroup);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f22684b = viewGroup;
    }
}
