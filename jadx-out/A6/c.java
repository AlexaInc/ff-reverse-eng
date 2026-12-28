package A6;

/* loaded from: /home/user/ff_apk/classes3.dex */
class c extends A6.a {
    c(com.twitter.sdk.android.core.TwitterAuthConfig twitterAuthConfig, com.twitter.sdk.android.core.b bVar, int i9) {
        super(twitterAuthConfig, bVar, i9);
    }

    @Override // A6.a
    public boolean a(android.app.Activity activity) {
        activity.startActivityForResult(e(activity), this.f76a);
        return true;
    }

    android.content.Intent e(android.app.Activity activity) {
        android.content.Intent intent = new android.content.Intent(activity, (java.lang.Class<?>) com.twitter.sdk.android.core.identity.OAuthActivity.class);
        intent.putExtra("auth_config", b());
        return intent;
    }
}
