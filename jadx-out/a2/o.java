package a2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class o {

    /* renamed from: c, reason: collision with root package name */
    public static final a2.o.a f6586c = new a2.o.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f6587a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f6588b;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a() {
            android.content.SharedPreferences.Editor edit = android.preference.PreferenceManager.getDefaultSharedPreferences(com.facebook.e.l()).edit();
            edit.remove("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage");
            edit.remove("com.facebook.appevents.SourceApplicationInfo.openedByApplink");
            edit.apply();
        }

        public final a2.o b() {
            android.content.SharedPreferences defaultSharedPreferences = android.preference.PreferenceManager.getDefaultSharedPreferences(com.facebook.e.l());
            kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker = null;
            if (defaultSharedPreferences.contains("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage")) {
                return new a2.o(defaultSharedPreferences.getString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", null), defaultSharedPreferences.getBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", false), defaultConstructorMarker);
            }
            return null;
        }

        private a() {
        }
    }

    public /* synthetic */ o(java.lang.String str, boolean z9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z9);
    }

    public final void a() {
        android.content.SharedPreferences.Editor edit = android.preference.PreferenceManager.getDefaultSharedPreferences(com.facebook.e.l()).edit();
        edit.putString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", this.f6587a);
        edit.putBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", this.f6588b);
        edit.apply();
    }

    public java.lang.String toString() {
        java.lang.String str = this.f6588b ? "Applink" : "Unclassified";
        java.lang.String str2 = this.f6587a;
        if (str2 == null) {
            return str;
        }
        return str + "(" + str2 + ")";
    }

    private o(java.lang.String str, boolean z9) {
        this.f6587a = str;
        this.f6588b = z9;
    }
}
