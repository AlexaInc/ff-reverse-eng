package com.linecorp.linesdk.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class LoginHandler {

    /* renamed from: b, reason: collision with root package name */
    private static int f22693b = 1;

    /* renamed from: a, reason: collision with root package name */
    private java.util.ArrayList f22694a = new java.util.ArrayList();

    private android.content.Intent b(android.app.Activity activity, boolean z9, java.lang.String str, com.linecorp.linesdk.auth.LineAuthenticationParams lineAuthenticationParams) {
        return z9 ? com.linecorp.linesdk.auth.a.b(activity, str, lineAuthenticationParams) : com.linecorp.linesdk.auth.a.c(activity, str, lineAuthenticationParams);
    }

    public void a(com.linecorp.linesdk.LoginListener loginListener) {
        this.f22694a.add(loginListener);
    }

    public void c(android.app.Activity activity, com.linecorp.linesdk.internal.FragmentWrapper fragmentWrapper, boolean z9, java.lang.String str, com.linecorp.linesdk.auth.LineAuthenticationParams lineAuthenticationParams) {
        fragmentWrapper.a(b(activity, z9, str, lineAuthenticationParams), f22693b);
    }

    public void d(android.app.Activity activity, boolean z9, java.lang.String str, com.linecorp.linesdk.auth.LineAuthenticationParams lineAuthenticationParams) {
        activity.startActivityForResult(b(activity, z9, str, lineAuthenticationParams), f22693b);
    }

    public void e(com.linecorp.linesdk.LoginListener loginListener) {
        this.f22694a.remove(loginListener);
    }
}
