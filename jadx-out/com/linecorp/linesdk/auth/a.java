package com.linecorp.linesdk.auth;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class a {
    public static android.content.Intent a(android.content.Context context, com.linecorp.linesdk.auth.LineAuthenticationConfig lineAuthenticationConfig, com.linecorp.linesdk.auth.LineAuthenticationParams lineAuthenticationParams) {
        if (!lineAuthenticationConfig.o()) {
            s6.AbstractC3221c.c(context);
        }
        return com.linecorp.linesdk.auth.internal.LineAuthenticationActivity.b(context, lineAuthenticationConfig, lineAuthenticationParams);
    }

    public static android.content.Intent b(android.content.Context context, java.lang.String str, com.linecorp.linesdk.auth.LineAuthenticationParams lineAuthenticationParams) {
        return a(context, new com.linecorp.linesdk.auth.LineAuthenticationConfig.b(str, context).g(), lineAuthenticationParams);
    }

    public static android.content.Intent c(android.content.Context context, java.lang.String str, com.linecorp.linesdk.auth.LineAuthenticationParams lineAuthenticationParams) {
        return a(context, new com.linecorp.linesdk.auth.LineAuthenticationConfig.b(str, context).h().g(), lineAuthenticationParams);
    }

    public static com.linecorp.linesdk.auth.LineLoginResult d(android.content.Intent intent) {
        return intent == null ? com.linecorp.linesdk.auth.LineLoginResult.B("Callback intent is null") : com.linecorp.linesdk.auth.internal.LineAuthenticationActivity.c(intent);
    }
}
