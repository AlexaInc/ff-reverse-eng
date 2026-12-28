package P0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: P0.m, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0292m {
    public abstract AbstractC0291l a(String str);

    public final AbstractC0291l b(String str) {
        Intrinsics.checkNotNullParameter(str, "className");
        AbstractC0291l a5 = a(str);
        return a5 == null ? AbstractC0293n.a(str) : a5;
    }
}
