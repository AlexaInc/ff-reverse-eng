package j;

/* renamed from: j.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2291c extends j.AbstractC2289a {

    /* renamed from: a, reason: collision with root package name */
    public static final j.C2291c.a f25896a = new j.C2291c.a(null);

    /* renamed from: j.c$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Override // j.AbstractC2289a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public android.content.Intent a(android.content.Context context, android.content.Intent input) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(input, "input");
        return input;
    }

    @Override // j.AbstractC2289a
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public androidx.activity.result.ActivityResult c(int i9, android.content.Intent intent) {
        return new androidx.activity.result.ActivityResult(i9, intent);
    }
}
