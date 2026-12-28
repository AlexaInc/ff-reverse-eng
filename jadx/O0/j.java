package O0;

import java.util.HashSet;
import java.util.Set;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class j {

    /* renamed from: c, reason: collision with root package name */
    private static final Set f1697c = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    private final String f1698a;

    /* renamed from: b, reason: collision with root package name */
    private final String f1699b;

    public static class a extends j {
        a(String str, String str2) {
            super(str, str2);
        }
    }

    public static class b extends j {
        b(String str, String str2) {
            super(str, str2);
        }
    }

    j(String str, String str2) {
        this.f1698a = str;
        this.f1699b = str2;
        f1697c.add(this);
    }
}
