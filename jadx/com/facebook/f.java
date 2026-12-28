package com.facebook;

import G7.G;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n2.W;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class f extends AsyncTask {

    /* renamed from: d, reason: collision with root package name */
    public static final a f11136d = new a(null);

    /* renamed from: e, reason: collision with root package name */
    private static final String f11137e = f.class.getCanonicalName();

    /* renamed from: a, reason: collision with root package name */
    private final HttpURLConnection f11138a;

    /* renamed from: b, reason: collision with root package name */
    private final g f11139b;

    /* renamed from: c, reason: collision with root package name */
    private Exception f11140c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public f(HttpURLConnection httpURLConnection, g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "requests");
        this.f11138a = httpURLConnection;
        this.f11139b = gVar;
    }

    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public List doInBackground(Void... voidArr) {
        Intrinsics.checkNotNullParameter(voidArr, "params");
        try {
            HttpURLConnection httpURLConnection = this.f11138a;
            return httpURLConnection == null ? this.f11139b.f() : GraphRequest.f11045n.o(httpURLConnection, this.f11139b);
        } catch (Exception e5) {
            this.f11140c = e5;
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(List list) {
        Intrinsics.checkNotNullParameter(list, "result");
        super.onPostExecute(list);
        Exception exc = this.f11140c;
        if (exc != null) {
            String str = f11137e;
            G g5 = G.a;
            String format = String.format("onPostExecute: exception encountered during request: %s", Arrays.copyOf(new Object[]{exc.getMessage()}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
            W.k0(str, format);
        }
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        super.onPreExecute();
        if (e.D()) {
            String str = f11137e;
            G g5 = G.a;
            String format = String.format("execute async task: %s", Arrays.copyOf(new Object[]{this}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
            W.k0(str, format);
        }
        if (this.f11139b.m() == null) {
            this.f11139b.z(Thread.currentThread() instanceof HandlerThread ? new Handler() : new Handler(Looper.getMainLooper()));
        }
    }

    public String toString() {
        String str = "{RequestAsyncTask:  connection: " + this.f11138a + ", requests: " + this.f11139b + "}";
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        this(null, gVar);
        Intrinsics.checkNotNullParameter(gVar, "requests");
    }
}
