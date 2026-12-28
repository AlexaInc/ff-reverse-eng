package o0;

import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: o0.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC2252j extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    private final Fragment f22685a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2252j(Fragment fragment, String str) {
        super(str);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f22685a = fragment;
    }

    public final Fragment a() {
        return this.f22685a;
    }
}
