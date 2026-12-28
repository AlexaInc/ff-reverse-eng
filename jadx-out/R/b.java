package R;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b {

    static class a {
        static java.lang.Object a(android.os.Bundle bundle, java.lang.String str, java.lang.Class cls) {
            return bundle.getParcelable(str, cls);
        }
    }

    public static java.lang.Object a(android.os.Bundle bundle, java.lang.String str, java.lang.Class cls) {
        if (android.os.Build.VERSION.SDK_INT >= 34) {
            return R.b.a.a(bundle, str, cls);
        }
        android.os.Parcelable parcelable = bundle.getParcelable(str);
        if (cls.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }
}
