package R;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class e {

    static class a {
        static android.os.LocaleList a(android.content.res.Configuration configuration) {
            return configuration.getLocales();
        }
    }

    public static R.i a(android.content.res.Configuration configuration) {
        return android.os.Build.VERSION.SDK_INT >= 24 ? R.i.i(R.e.a.a(configuration)) : R.i.a(configuration.locale);
    }
}
