package com.garena.sdkunity;

import com.beetalk.sdk.account.security.model.SecurityVerifierBindInfo;
import com.beetalk.sdk.account.security.model.SwapTokenInfo;
import com.beetalk.sdk.plugin.f;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.unity3d.player.UnityPlayer;
import java.lang.reflect.Type;
import java.util.Hashtable;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class UnityMessage {

    /* renamed from: c, reason: collision with root package name */
    private static final UnityMessage f12360c = new UnityMessage();

    /* renamed from: a, reason: collision with root package name */
    private final String f12361a = "GarenaMSDK";

    /* renamed from: b, reason: collision with root package name */
    private Gson f12362b = new GsonBuilder().registerTypeAdapter(SecurityVerifierBindInfo.class, new JsonSerializer<SecurityVerifierBindInfo>() { // from class: com.garena.sdkunity.UnityMessage.2
        public JsonElement serialize(SecurityVerifierBindInfo securityVerifierBindInfo, Type type, JsonSerializationContext jsonSerializationContext) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("mobile", securityVerifierBindInfo.c());
            jsonObject.addProperty("email", securityVerifierBindInfo.a());
            jsonObject.addProperty("mobileToBe", securityVerifierBindInfo.d());
            jsonObject.addProperty("emailToBe", securityVerifierBindInfo.b());
            jsonObject.addProperty("remainingCoolDownTime", Long.valueOf(securityVerifierBindInfo.e()));
            jsonObject.addProperty("isInCoolDown", Boolean.valueOf(securityVerifierBindInfo.f()));
            return jsonObject;
        }
    }).registerTypeAdapter(SwapTokenInfo.class, new JsonSerializer<SwapTokenInfo>() { // from class: com.garena.sdkunity.UnityMessage.1
        public JsonElement serialize(SwapTokenInfo swapTokenInfo, Type type, JsonSerializationContext jsonSerializationContext) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("token", swapTokenInfo.b());
            jsonObject.addProperty("openId", swapTokenInfo.a());
            return jsonObject;
        }
    }).create();

    private UnityMessage() {
    }

    public static UnityMessage getInstance() {
        return f12360c;
    }

    public void sendToUnity(String str, Object obj) {
        if (obj instanceof f) {
            f fVar = (f) obj;
            Hashtable hashtable = new Hashtable();
            hashtable.put("flag", Integer.valueOf(fVar.f10496d));
            hashtable.put("status", Integer.valueOf(fVar.f10493a));
            hashtable.put("message", fVar.f10494b);
            hashtable.put("source", fVar.f10495c);
            obj = hashtable;
        }
        sendToUnity(str, this.f12362b.toJson(obj));
    }

    public String toJson(Object obj) {
        return this.f12362b.toJson(obj);
    }

    public void sendToUnity(String str, JSONObject jSONObject) {
        sendToUnity(str, jSONObject.toString());
    }

    public void sendToUnity(String str, String str2) {
        SdkUnity.Log("@UnityMessage.sendToUnity(): " + str + ": " + str2);
        UnityPlayer.UnitySendMessage("GarenaMSDK", str, str2);
    }
}
