package A;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract /* synthetic */ class k {
    public static final i a() {
        f fVar = f.f8a;
        Intrinsics.d(fVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.neverEqualPolicy>");
        return fVar;
    }

    public static final i b() {
        g gVar = g.f9a;
        Intrinsics.d(gVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.referentialEqualityPolicy>");
        return gVar;
    }

    public static final i c() {
        m mVar = m.f14a;
        Intrinsics.d(mVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>");
        return mVar;
    }
}
