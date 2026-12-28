package H6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class z implements H6.w {

    /* renamed from: b, reason: collision with root package name */
    public static final H6.z.a f1541b = new H6.z.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final android.content.SharedPreferences f1542a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public z(android.content.Context context, java.lang.String prefsName) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(prefsName, "prefsName");
        this.f1542a = context.getSharedPreferences(prefsName, 0);
    }

    @Override // H6.w
    public java.lang.String a(java.lang.String key) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        return this.f1542a.getString(key, null);
    }

    @Override // H6.w
    public void b(java.lang.String key, java.lang.String value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        this.f1542a.edit().putString(key, value).apply();
    }

    @Override // H6.w
    public void c(java.lang.String str, java.lang.String str2) {
        H6.w.a.a(this, str, str2);
    }

    @Override // H6.w
    public void remove(java.lang.String key) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        this.f1542a.edit().remove(key).apply();
    }

    public /* synthetic */ z(android.content.Context context, java.lang.String str, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i9 & 2) != 0 ? "com.vkontakte.android_pref_name" : str);
    }
}
