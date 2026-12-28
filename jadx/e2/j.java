package e2;

import G7.G;
import S1.F;
import android.os.Bundle;
import android.view.View;
import b2.f;
import com.facebook.GraphRequest;
import e2.j;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n2.W;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class j implements View.OnClickListener {

    /* renamed from: e, reason: collision with root package name */
    public static final a f18443e = new a(null);

    /* renamed from: f, reason: collision with root package name */
    private static final Set f18444f = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    private final View.OnClickListener f18445a;

    /* renamed from: b, reason: collision with root package name */
    private final WeakReference f18446b;

    /* renamed from: c, reason: collision with root package name */
    private final WeakReference f18447c;

    /* renamed from: d, reason: collision with root package name */
    private final String f18448d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(String str, String str2, float[] fArr) {
            if (e.f(str)) {
                new F(com.facebook.e.l()).e(str, str2);
            } else if (e.e(str)) {
                h(str, str2, fArr);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean f(String str, final String str2) {
            final String d5 = b.d(str);
            if (d5 == null) {
                return false;
            }
            if (Intrinsics.a(d5, "other")) {
                return true;
            }
            W.E0(new Runnable() { // from class: e2.i
                @Override // java.lang.Runnable
                public final void run() {
                    j.a.g(d5, str2);
                }
            });
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "$queriedEvent");
            Intrinsics.checkNotNullParameter(str2, "$buttonText");
            j.f18443e.e(str, str2, new float[0]);
        }

        private final void h(String str, String str2, float[] fArr) {
            Bundle bundle = new Bundle();
            try {
                bundle.putString("event_name", str);
                JSONObject jSONObject = new JSONObject();
                StringBuilder sb = new StringBuilder();
                for (float f5 : fArr) {
                    sb.append(f5);
                    sb.append(",");
                }
                jSONObject.put("dense", sb.toString());
                jSONObject.put("button_text", str2);
                bundle.putString("metadata", jSONObject.toString());
                GraphRequest.c cVar = GraphRequest.f11045n;
                G g5 = G.a;
                String format = String.format(Locale.US, "%s/suggested_events", Arrays.copyOf(new Object[]{com.facebook.e.m()}, 1));
                Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
                GraphRequest A5 = cVar.A(null, format, null, null);
                A5.H(bundle);
                A5.k();
            } catch (JSONException unused) {
            }
        }

        public final void d(View view, View view2, String str) {
            Intrinsics.checkNotNullParameter(view, "hostView");
            Intrinsics.checkNotNullParameter(view2, "rootView");
            Intrinsics.checkNotNullParameter(str, "activityName");
            int hashCode = view.hashCode();
            if (j.f18444f.contains(Integer.valueOf(hashCode))) {
                return;
            }
            W1.f.r(view, new j(view, view2, str, null));
            j.f18444f.add(Integer.valueOf(hashCode));
        }

        private a() {
        }
    }

    public /* synthetic */ j(View view, View view2, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, view2, str);
    }

    private final void c(final String str, final String str2, final JSONObject jSONObject) {
        W.E0(new Runnable() { // from class: e2.h
            @Override // java.lang.Runnable
            public final void run() {
                j.d(jSONObject, str2, this, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(JSONObject jSONObject, String str, j jVar, String str2) {
        String[] q5;
        Intrinsics.checkNotNullParameter(jSONObject, "$viewData");
        Intrinsics.checkNotNullParameter(str, "$buttonText");
        Intrinsics.checkNotNullParameter(jVar, "this$0");
        Intrinsics.checkNotNullParameter(str2, "$pathID");
        try {
            String lowerCase = W.u(com.facebook.e.l()).toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
            float[] a5 = C1463a.a(jSONObject, lowerCase);
            String c5 = C1463a.c(str, jVar.f18448d, lowerCase);
            if (a5 != null && (q5 = b2.f.q(f.a.f8949b, new float[][]{a5}, new String[]{c5})) != null) {
                String str3 = q5[0];
                b.a(str2, str3);
                if (Intrinsics.a(str3, "other")) {
                    return;
                }
                f18443e.e(str3, str, a5);
            }
        } catch (Exception unused) {
        }
    }

    private final void e() {
        View view = (View) this.f18446b.get();
        View view2 = (View) this.f18447c.get();
        if (view == null || view2 == null) {
            return;
        }
        try {
            String d5 = c.d(view2);
            String b5 = b.b(view2, d5);
            if (b5 != null && !f18443e.f(b5, d5)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("view", c.b(view, view2));
                jSONObject.put("screenname", this.f18448d);
                c(b5, d5, jSONObject);
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View.OnClickListener onClickListener = this.f18445a;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        e();
    }

    private j(View view, View view2, String str) {
        this.f18445a = W1.f.g(view);
        this.f18446b = new WeakReference(view2);
        this.f18447c = new WeakReference(view);
        String lowerCase = str.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
        this.f18448d = StringsKt.F(lowerCase, "activity", "", false, 4, (Object) null);
    }
}
