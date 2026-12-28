package androidx.privacysandbox.ads.adservices.measurement;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.view.InputEvent;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import y0.C2506b;
import y0.C2507c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final a f7637a = new a(null);

    public static final class a {

        /* renamed from: androidx.privacysandbox.ads.adservices.measurement.b$a$a, reason: collision with other inner class name */
        static final class C0112a extends G7.n implements Function1 {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Context f7638b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0112a(Context context) {
                super(1);
                this.f7638b = context;
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final d invoke(Context context) {
                Intrinsics.checkNotNullParameter(context, "it");
                return new d(this.f7638b);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            StringBuilder sb = new StringBuilder();
            sb.append("AdServicesInfo.version=");
            C2506b c2506b = C2506b.f24062a;
            sb.append(c2506b.a());
            Log.d("MeasurementManager", sb.toString());
            if (c2506b.a() >= 5) {
                return new h(context);
            }
            if (c2506b.b() >= 9) {
                return (b) C2507c.f24065a.a(context, "MeasurementManager", new C0112a(context));
            }
            return null;
        }

        private a() {
        }
    }

    public abstract Object a(androidx.privacysandbox.ads.adservices.measurement.a aVar, v7.c cVar);

    public abstract Object b(v7.c cVar);

    public abstract Object c(Uri uri, InputEvent inputEvent, v7.c cVar);

    public abstract Object d(n nVar, v7.c cVar);

    public abstract Object e(Uri uri, v7.c cVar);

    public abstract Object f(o oVar, v7.c cVar);

    public abstract Object g(p pVar, v7.c cVar);
}
