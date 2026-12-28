package com.garena.sdkunity;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import c1.i;
import com.beetalk.sdk.C0688a0;
import com.beetalk.sdk.N;
import com.beetalk.sdk.X;
import com.beetalk.sdk.plugin.f;
import com.beetalk.sdk.tiktok.TiktokVideoShareContent;
import com.beetalk.sdk.vk.e;
import com.garena.android.share.model.ShareImageContent;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.concurrent.Callable;
import n1.C2199b;
import q1.C2290b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class Share {

    /* renamed from: a, reason: collision with root package name */
    private static Exception f12352a;

    public static void SendGameRequestToFacebookUser(long j5, String str, String str2, String str3) {
        X.v(SdkUnity.getGameActivity(), String.valueOf(j5), str, str2, str3, new com.beetalk.sdk.plugin.b<f>() { // from class: com.garena.sdkunity.Share.7
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(f fVar) {
                UnityMessage.getInstance().sendToUnity("SendGameRequestToFacebookUserCallback", fVar);
            }
        });
    }

    public static void SendGameToSession(int i5, String str, String str2, String str3, String str4, String str5, String str6, int i6) {
        SdkUnity.Log("SendGameToSession");
        byte[] b5 = b(str6, Bitmap.CompressFormat.JPEG, i6);
        if (b5 == null) {
            UnityMessage.getInstance().sendToUnity("SendGameToSessionException", f12352a.getMessage());
            return;
        }
        C0688a0.a aVar = new C0688a0.a(b5, Integer.parseInt(SdkUnity.appId));
        aVar.e(Integer.valueOf(i5)).f(str).c(str2).d(str3).b(str4).g(str5);
        X.w(SdkUnity.getGameActivity(), aVar.a(), new com.beetalk.sdk.plugin.b<f>() { // from class: com.garena.sdkunity.Share.1
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(f fVar) {
                UnityMessage.getInstance().sendToUnity("SendGameToSessionCallback", fVar);
            }
        });
    }

    public static void SendLinkToFacebook(String str, String str2, String str3, String str4, String str5) {
        X.x(SdkUnity.getGameActivity(), (str5 == null || str5.length() == 0) ? new C2199b(str, str2, str3, str4) : new C2199b(str, str2, str3, str4, str5), new com.beetalk.sdk.plugin.b<f>() { // from class: com.garena.sdkunity.Share.5
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(f fVar) {
                UnityMessage.getInstance().sendToUnity("SendLinkToFacebookCallback", fVar);
            }
        });
    }

    public static void SendLinkToSession(int i5, String str, String str2, String str3, String str4, String str5, String str6) {
        X.y(SdkUnity.getGameActivity(), i5, str, str2, str3, str4, str5, str6, new X.i() { // from class: com.garena.sdkunity.Share.3
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(C2290b c2290b) {
                UnityMessage.getInstance().sendToUnity("SendLinkToSessionCallback", c2290b);
            }
        });
    }

    public static void SendMediaToSession(int i5, String str, String str2, String str3) {
        N.a aVar = new N.a(i5, str3, Integer.parseInt(SdkUnity.appId));
        aVar.b(str).d(str2).c("");
        X.z(SdkUnity.getGameActivity(), aVar.a(), new com.beetalk.sdk.plugin.b<f>() { // from class: com.garena.sdkunity.Share.2
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(f fVar) {
                UnityMessage.getInstance().sendToUnity("SendMediaToSessionCallback", fVar);
            }
        });
    }

    public static void SendRequestInvitationToFacebook(String str, String str2) {
        X.A(SdkUnity.getGameActivity(), str, str2, new com.beetalk.sdk.plugin.b<f>() { // from class: com.garena.sdkunity.Share.6
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(f fVar) {
                UnityMessage.getInstance().sendToUnity("SendRequestInvitationToFacebookCallback", fVar);
            }
        });
    }

    public static void ShareToFacebook(String str, String str2, String str3, String str4, String str5, int i5, String str6) {
        String str7;
        SdkUnity.Log(String.format("@Share.ShareToFacebook(%s, %s, %s, %s, %s, %d, %s", str, str2, str3, str4, str5, Integer.valueOf(i5), str6));
        C2199b c2199b = (str6 == null || str6.length() == 0) ? new C2199b(str, str2, str3, str4) : new C2199b(str, str2, str3, str4, str6);
        byte[] b5 = b(str5, Bitmap.CompressFormat.JPEG, i5);
        if (b5 == null) {
            str7 = "null";
        } else {
            str7 = "" + b5.length;
        }
        SdkUnity.Log(String.format("@Share.ShareToFacebook() imageBytes: %s", str7));
        if (b5 == null) {
            UnityMessage.getInstance().sendToUnity("ShareToFacebookException", f12352a.getMessage());
        } else {
            c2199b.f22366f = b5;
            X.C(SdkUnity.getGameActivity(), c2199b, new com.beetalk.sdk.plugin.b<f>() { // from class: com.garena.sdkunity.Share.4
                @Override // com.beetalk.sdk.plugin.b
                public void onPluginResult(f fVar) {
                    UnityMessage.getInstance().sendToUnity("ShareToFacebookCallback", fVar);
                }
            });
        }
    }

    public static void ShareToVKontakte(String str, String str2, String str3, int i5) {
        e.a f5 = new e.a().g(str).f(str2);
        if (str3 != null && str3.length() > 0) {
            f5.e(new ShareImageContent.b().b(str3).a());
        }
        X.E(SdkUnity.getGameActivity(), f5.d(), new com.beetalk.sdk.plugin.b<f>() { // from class: com.garena.sdkunity.Share.8
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(f fVar) {
                UnityMessage.getInstance().sendToUnity("ShareToVkCallback", fVar);
            }
        });
    }

    public static void ShareVideoToTikTok(final String str) {
        i.f(new Callable() { // from class: com.garena.sdkunity.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Share.a(str);
            }
        });
    }

    public static /* synthetic */ Object a(String str) {
        TiktokVideoShareContent.b bVar = new TiktokVideoShareContent.b();
        bVar.a(str);
        X.D(SdkUnity.getGameActivity(), bVar.b(), new com.beetalk.sdk.plugin.b<f>() { // from class: com.garena.sdkunity.Share.9
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(f fVar) {
                UnityMessage.getInstance().sendToUnity("ShareVideoToTikTokCallback", fVar);
            }
        });
        return null;
    }

    private static byte[] b(String str, Bitmap.CompressFormat compressFormat, int i5) {
        try {
            FileInputStream fileInputStream = new FileInputStream(new File(str));
            Bitmap decodeStream = BitmapFactory.decodeStream(fileInputStream);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            decodeStream.compress(compressFormat, i5, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            fileInputStream.close();
            return byteArray;
        } catch (Exception e5) {
            SdkUnity.LogError("Exception in GetImageBytes(): " + e5.getMessage());
            f12352a = e5;
            return null;
        }
    }
}
