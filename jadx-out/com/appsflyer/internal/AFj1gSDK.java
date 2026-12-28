package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFj1gSDK implements com.appsflyer.internal.AFj1jSDK {
    @Override // com.appsflyer.internal.AFj1jSDK
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getRevenue() {
        java.lang.Object obj;
        try {
            s7.C3243p.a aVar = s7.C3243p.f30730b;
            java.lang.reflect.Field declaredField = d1.C1894a.class.getDeclaredField("a");
            declaredField.setAccessible(true);
            java.lang.Object obj2 = declaredField.get(null);
            kotlin.jvm.internal.Intrinsics.d(obj2, "");
            obj = s7.C3243p.b((java.lang.String) obj2);
        } catch (java.lang.Throwable th) {
            s7.C3243p.a aVar2 = s7.C3243p.f30730b;
            obj = s7.C3243p.b(s7.AbstractC3244q.a(th));
        }
        return (java.lang.String) (s7.C3243p.f(obj) ? "" : obj);
    }
}
