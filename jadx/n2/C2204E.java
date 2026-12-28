package n2;

import kotlin.text.StringsKt;

/* renamed from: n2.E, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2204E {

    /* renamed from: a, reason: collision with root package name */
    public static final C2204E f22391a = new C2204E();

    /* renamed from: b, reason: collision with root package name */
    private static volatile String f22392b;

    private C2204E() {
    }

    public static final String a() {
        return f22392b;
    }

    public static final boolean b() {
        String str = f22392b;
        return str != null && StringsKt.J(str, "Unity.", false, 2, (Object) null);
    }
}
