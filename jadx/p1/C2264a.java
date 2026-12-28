package p1;

import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.helper.A;
import java.io.Serializable;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* renamed from: p1.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2264a extends C2266c implements Serializable {

    /* renamed from: b, reason: collision with root package name */
    private final String f22787b;

    public C2264a() {
        super(C0755s.i.EMAIL);
        this.f22787b = a();
    }

    private final String a() {
        String a5 = A.a();
        Intrinsics.checkNotNullExpressionValue(a5, "getDefaultDeviceCountry(...)");
        String upperCase = a5.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public final String b() {
        return this.f22787b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001f, code lost:
    
        if (r2 == null) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2264a(@org.jetbrains.annotations.NotNull java.lang.String r2) {
        /*
            r1 = this;
            java.lang.String r0 = "region"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.beetalk.sdk.s$i r0 = com.beetalk.sdk.C0755s.i.EMAIL
            r1.<init>(r0)
            boolean r0 = kotlin.text.StringsKt.b0(r2)
            if (r0 != 0) goto L11
            goto L12
        L11:
            r2 = 0
        L12:
            if (r2 == 0) goto L21
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r2 = r2.toUpperCase(r0)
            java.lang.String r0 = "toUpperCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            if (r2 != 0) goto L25
        L21:
            java.lang.String r2 = r1.a()
        L25:
            r1.f22787b = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.C2264a.<init>(java.lang.String):void");
    }
}
