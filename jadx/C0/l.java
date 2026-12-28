package C0;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    private final r f232a;

    /* renamed from: b, reason: collision with root package name */
    private final Set f233b;

    public l(r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "database");
        this.f232a = rVar;
        Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        Intrinsics.checkNotNullExpressionValue(newSetFromMap, "newSetFromMap(IdentityHashMap())");
        this.f233b = newSetFromMap;
    }
}
