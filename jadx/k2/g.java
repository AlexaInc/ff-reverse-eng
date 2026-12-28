package k2;

import android.content.Context;
import android.content.Intent;
import com.facebook.FacebookRequestError;
import j$.util.concurrent.ConcurrentHashMap;
import j$.util.function.Consumer;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;
import java.util.function.Supplier;
import l2.C1978a;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private Context f19629a;

    /* renamed from: b, reason: collision with root package name */
    private JSONObject f19630b;

    /* renamed from: c, reason: collision with root package name */
    private c f19631c;

    /* renamed from: d, reason: collision with root package name */
    private ConcurrentHashMap f19632d;

    /* renamed from: e, reason: collision with root package name */
    private C1978a f19633e;

    class a implements Consumer {
        a() {
        }

        @Override // java.util.function.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(com.facebook.h hVar) {
            if (g.this.f19631c != null) {
                g.this.f19631c.a(hVar);
            }
        }

        @Override // java.util.function.Consumer
        public /* synthetic */ Consumer andThen(Consumer consumer) {
            return Consumer.-CC.$default$andThen(this, consumer);
        }
    }

    class b implements Supplier {
        b() {
        }

        @Override // java.util.function.Supplier
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.facebook.h get() {
            Object obj;
            String uuid = UUID.randomUUID().toString();
            try {
                g.this.f19630b.put("requestID", uuid);
                Intent intent = new Intent();
                String string = g.this.f19630b.getString("type");
                g.this.f19633e.e(string, uuid, g.this.f19630b);
                if (!string.equals(l2.b.GET_ACCESS_TOKEN.toString()) && !string.equals(l2.b.IS_ENV_READY.toString())) {
                    String string2 = g.this.f19629a.getSharedPreferences("com.facebook.gamingservices.cloudgaming:preferences", 0).getString("daemonPackageName", null);
                    if (string2 == null) {
                        return C1680b.d(new FacebookRequestError(-1, "DAEMON_REQUEST_EXECUTE_ASYNC_FAILED", "Unable to correctly create the request with a secure connection"), uuid);
                    }
                    intent.setPackage(string2);
                }
                intent.setAction("com.facebook.gamingservices.DAEMON_REQUEST");
                Iterator<String> keys = g.this.f19630b.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    intent.putExtra(next, g.this.f19630b.getString(next));
                }
                i.a();
                CompletableFuture a5 = h.a();
                g.this.f19632d.put(uuid, a5);
                g.this.f19629a.sendBroadcast(intent);
                g.this.f19633e.h(string, uuid, g.this.f19630b);
                obj = a5.get();
                return (com.facebook.h) obj;
            } catch (InterruptedException | ExecutionException | JSONException unused) {
                return C1680b.d(new FacebookRequestError(-1, "DAEMON_REQUEST_EXECUTE_ASYNC_FAILED", "Unable to correctly create the request or obtain response"), uuid);
            }
        }
    }

    public interface c {
        void a(com.facebook.h hVar);
    }

    g(Context context, JSONObject jSONObject, c cVar) {
        this.f19629a = context;
        this.f19630b = jSONObject;
        this.f19631c = cVar;
        this.f19632d = C1680b.g(context).h();
        this.f19633e = C1978a.b(context);
    }

    private CompletableFuture f() {
        CompletableFuture supplyAsync;
        supplyAsync = CompletableFuture.supplyAsync(new b());
        return supplyAsync;
    }

    private void g() {
        f().thenAccept((java.util.function.Consumer) new a());
    }

    public static void h(Context context, JSONObject jSONObject, c cVar, l2.b bVar) {
        try {
            new g(context, jSONObject == null ? new JSONObject().put("type", bVar.toString()) : jSONObject.put("type", bVar.toString()), cVar).g();
        } catch (InterruptedException | ExecutionException | JSONException unused) {
            if (cVar != null) {
                cVar.a(C1680b.d(new FacebookRequestError(-1, "DAEMON_REQUEST_EXECUTE_ASYNC_FAILED", "Unable to correctly create the request or obtain response"), null));
            }
        }
    }
}
