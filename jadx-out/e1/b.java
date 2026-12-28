package e1;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final e1.b f23428a = new e1.b();

    private b() {
    }

    private final void a(java.lang.String str, java.lang.String str2) {
        if (str == null || kotlin.text.StringsKt.b0(str)) {
            throw new W2.b(com.garena.pay.android.l.ERROR_IN_PARAMS, str2);
        }
    }

    public final void b(java.lang.String str) {
        a(str, "Invalid appId");
    }

    public final void c(h1.AbstractC2021a credential) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(credential, "credential");
        a(credential.a(), "Credential data cannot be empty");
    }

    public final void d(java.lang.String content) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(content, "content");
        a(content, "Identity data not found. Please verify current account by OTP");
    }

    public final void e(h1.c recipient) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(recipient, "recipient");
        a(recipient.b(), "OTPRecipient data cannot be empty");
    }

    public final void f(java.lang.String content) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(content, "content");
        a(content, "Secondary password cannot be empty");
    }

    public final void g(java.lang.String content) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(content, "content");
        a(content, "Verification data not found. Please verify current account by OTP");
    }

    public final void h(java.lang.String otp) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(otp, "otp");
        a(otp, "OTP cannot be empty");
    }
}
