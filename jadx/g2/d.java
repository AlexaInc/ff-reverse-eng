package g2;

import G7.G;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final e f18861a;

    public d(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "tokenSource");
        this.f18861a = eVar;
    }

    public final boolean a() {
        return this.f18861a.d();
    }

    public String toString() {
        G g5 = G.a;
        String format = String.format(Locale.US, "%s@%s[cancellationRequested=%s]", Arrays.copyOf(new Object[]{d.class.getName(), Integer.toHexString(hashCode()), Boolean.toString(this.f18861a.d())}, 3));
        Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(locale, format, *args)");
        return format;
    }
}
