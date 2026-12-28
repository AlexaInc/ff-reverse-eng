package o6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    private java.lang.String f29859a;

    /* renamed from: b, reason: collision with root package name */
    private o6.n.a f29860b;

    public enum a {
        OK,
        DISCARDED
    }

    public n(java.lang.String str, o6.n.a aVar) {
        this.f29859a = str;
        this.f29860b = aVar;
    }

    public static o6.n a(org.json.JSONObject jSONObject) {
        java.lang.Object obj = jSONObject.get("status");
        o6.n.a aVar = o6.n.a.OK;
        if (!obj.equals(aVar.name().toLowerCase())) {
            aVar = o6.n.a.DISCARDED;
        }
        return new o6.n(jSONObject.getString("to"), aVar);
    }

    public java.lang.String toString() {
        return "SendMessageResponse{receiverId='" + this.f29859a + "', status='" + this.f29860b + "'}";
    }
}
