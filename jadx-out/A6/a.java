package A6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    protected final int f76a;

    /* renamed from: b, reason: collision with root package name */
    private final com.twitter.sdk.android.core.TwitterAuthConfig f77b;

    /* renamed from: c, reason: collision with root package name */
    private final com.twitter.sdk.android.core.b f78c;

    a(com.twitter.sdk.android.core.TwitterAuthConfig twitterAuthConfig, com.twitter.sdk.android.core.b bVar, int i9) {
        this.f77b = twitterAuthConfig;
        this.f78c = bVar;
        this.f76a = i9;
    }

    public abstract boolean a(android.app.Activity activity);

    com.twitter.sdk.android.core.TwitterAuthConfig b() {
        return this.f77b;
    }

    com.twitter.sdk.android.core.b c() {
        return this.f78c;
    }

    public boolean d(int i9, int i10, android.content.Intent intent) {
        if (this.f76a != i9) {
            return false;
        }
        com.twitter.sdk.android.core.b c9 = c();
        if (c9 == null) {
            return true;
        }
        if (i10 == -1) {
            java.lang.String stringExtra = intent.getStringExtra("tk");
            java.lang.String stringExtra2 = intent.getStringExtra("ts");
            java.lang.String stringExtra3 = intent.getStringExtra("screen_name");
            c9.d(new com.twitter.sdk.android.core.i(new com.twitter.sdk.android.core.x(new com.twitter.sdk.android.core.TwitterAuthToken(stringExtra, stringExtra2), intent.getLongExtra("user_id", 0L), stringExtra3), null));
            return true;
        }
        if (i10 == 0) {
            c9.c(new com.twitter.sdk.android.core.p("Authorize canceled."));
            return true;
        }
        if (intent == null || !intent.hasExtra("auth_error")) {
            c9.c(new com.twitter.sdk.android.core.p("Authorize failed."));
            return true;
        }
        c9.c((com.twitter.sdk.android.core.p) intent.getSerializableExtra("auth_error"));
        return true;
    }
}
