package S1;

import a2.h;
import android.content.Context;
import android.os.Bundle;
import com.FF.voiceengine.FFVoiceConst;
import com.facebook.GraphRequest;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n2.C2215b;
import n2.W;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class H {

    /* renamed from: f, reason: collision with root package name */
    public static final a f2377f = new a(null);

    /* renamed from: g, reason: collision with root package name */
    private static final String f2378g = H.class.getSimpleName();

    /* renamed from: h, reason: collision with root package name */
    private static final int f2379h = FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF;

    /* renamed from: a, reason: collision with root package name */
    private final C2215b f2380a;

    /* renamed from: b, reason: collision with root package name */
    private final String f2381b;

    /* renamed from: c, reason: collision with root package name */
    private List f2382c;

    /* renamed from: d, reason: collision with root package name */
    private final List f2383d;

    /* renamed from: e, reason: collision with root package name */
    private int f2384e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public H(C2215b c2215b, String str) {
        Intrinsics.checkNotNullParameter(c2215b, "attributionIdentifiers");
        Intrinsics.checkNotNullParameter(str, "anonymousAppDeviceGUID");
        this.f2380a = c2215b;
        this.f2381b = str;
        this.f2382c = new ArrayList();
        this.f2383d = new ArrayList();
    }

    private final void f(GraphRequest graphRequest, Context context, int i5, JSONArray jSONArray, boolean z5) {
        JSONObject jSONObject;
        try {
            jSONObject = a2.h.a(h.a.f3757b, this.f2380a, this.f2381b, z5, context);
            if (this.f2384e > 0) {
                jSONObject.put("num_skipped_events", i5);
            }
        } catch (JSONException unused) {
            jSONObject = new JSONObject();
        }
        graphRequest.F(jSONObject);
        Bundle u5 = graphRequest.u();
        String jSONArray2 = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(jSONArray2, "toString(...)");
        u5.putString("custom_events", jSONArray2);
        graphRequest.I(jSONArray2);
        graphRequest.H(u5);
    }

    public final synchronized void a(C0336e c0336e) {
        try {
            Intrinsics.checkNotNullParameter(c0336e, "event");
            if (this.f2382c.size() + this.f2383d.size() >= f2379h) {
                this.f2384e++;
            } else {
                this.f2382c.add(c0336e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(boolean z5) {
        if (z5) {
            try {
                this.f2382c.addAll(this.f2383d);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f2383d.clear();
        this.f2384e = 0;
    }

    public final synchronized int c() {
        return this.f2382c.size();
    }

    public final synchronized List d() {
        List list;
        list = this.f2382c;
        this.f2382c = new ArrayList();
        return list;
    }

    public final int e(GraphRequest graphRequest, Context context, boolean z5, boolean z6) {
        Throwable th;
        Intrinsics.checkNotNullParameter(graphRequest, "request");
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        synchronized (this) {
            try {
                int i5 = this.f2384e;
                X1.a.d(this.f2382c);
                this.f2383d.addAll(this.f2382c);
                this.f2382c.clear();
                JSONArray jSONArray = new JSONArray();
                for (C0336e c0336e : this.f2383d) {
                    try {
                        if (c0336e.g()) {
                            if (!z5 && c0336e.h()) {
                            }
                            jSONArray.put(c0336e.e());
                        } else {
                            W.k0(f2378g, "Event with invalid checksum: " + c0336e);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                if (jSONArray.length() == 0) {
                    return 0;
                }
                Unit unit = Unit.a;
                f(graphRequest, context, i5, jSONArray, z6);
                return jSONArray.length();
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }
}
