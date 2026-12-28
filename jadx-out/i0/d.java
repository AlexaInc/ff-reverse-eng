package i0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final i0.d.a f24798a = new i0.d.a(null);

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final i0.f a(java.io.InputStream input) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(input, "input");
            try {
                i0.f R8 = i0.f.R(input);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(R8, "{\n                Prefer…From(input)\n            }");
                return R8;
            } catch (androidx.datastore.preferences.protobuf.C0830v e9) {
                throw new f0.C1946c("Unable to parse preferences proto.", e9);
            }
        }

        private a() {
        }
    }
}
