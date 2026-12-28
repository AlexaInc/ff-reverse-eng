package i0;

import androidx.datastore.preferences.protobuf.C0492v;
import f0.C1476c;
import java.io.InputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final a f19266a = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final f a(InputStream inputStream) {
            Intrinsics.checkNotNullParameter(inputStream, "input");
            try {
                f R5 = f.R(inputStream);
                Intrinsics.checkNotNullExpressionValue(R5, "{\n                Prefer…From(input)\n            }");
                return R5;
            } catch (C0492v e5) {
                throw new C1476c("Unable to parse preferences proto.", e5);
            }
        }

        private a() {
        }
    }
}
