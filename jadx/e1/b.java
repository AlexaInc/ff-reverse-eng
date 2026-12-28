package e1;

import h1.AbstractC1527a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f18383a = new b();

    private b() {
    }

    private final void a(String str, String str2) {
        if (str == null || StringsKt.b0(str)) {
            throw new W2.b(com.garena.pay.android.l.ERROR_IN_PARAMS, str2);
        }
    }

    public final void b(String str) {
        a(str, "Invalid appId");
    }

    public final void c(AbstractC1527a abstractC1527a) {
        Intrinsics.checkNotNullParameter(abstractC1527a, "credential");
        a(abstractC1527a.a(), "Credential data cannot be empty");
    }

    public final void d(String str) {
        Intrinsics.checkNotNullParameter(str, "content");
        a(str, "Identity data not found. Please verify current account by OTP");
    }

    public final void e(h1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "recipient");
        a(cVar.b(), "OTPRecipient data cannot be empty");
    }

    public final void f(String str) {
        Intrinsics.checkNotNullParameter(str, "content");
        a(str, "Secondary password cannot be empty");
    }

    public final void g(String str) {
        Intrinsics.checkNotNullParameter(str, "content");
        a(str, "Verification data not found. Please verify current account by OTP");
    }

    public final void h(String str) {
        Intrinsics.checkNotNullParameter(str, "otp");
        a(str, "OTP cannot be empty");
    }
}
