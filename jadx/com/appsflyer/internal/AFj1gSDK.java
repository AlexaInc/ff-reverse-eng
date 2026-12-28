package com.appsflyer.internal;

import d1.C1453a;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s7.p;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFj1gSDK implements AFj1jSDK {
    @Override // com.appsflyer.internal.AFj1jSDK
    @NotNull
    public final String getRevenue() {
        Object obj;
        try {
            p.a aVar = s7.p.b;
            Field declaredField = C1453a.class.getDeclaredField("a");
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(null);
            Intrinsics.d(obj2, "");
            obj = s7.p.b((String) obj2);
        } catch (Throwable th) {
            p.a aVar2 = s7.p.b;
            obj = s7.p.b(s7.q.a(th));
        }
        return (String) (s7.p.f(obj) ? "" : obj);
    }
}
