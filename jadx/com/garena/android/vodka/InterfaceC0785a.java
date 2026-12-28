package com.garena.android.vodka;

import com.garena.android.vodka.model.unity.BaseResult;
import com.garena.android.vodka.model.unity.MemberEventType;
import com.garena.android.vodka.model.unity.ReconnectResult;
import java.util.List;

/* renamed from: com.garena.android.vodka.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface InterfaceC0785a {
    void a(ReconnectResult reconnectResult);

    void b();

    void c(String str, String str2);

    void d(String str, MemberEventType memberEventType);

    void e(BaseResult baseResult);

    void f(String str, List list);

    void g(String str);

    void h(String str, List list);

    void i(int i5, String str);

    void j(BaseResult baseResult);

    void k(int i5, String str);

    void onError(int i5, String str);

    void onSpeakingStart();

    void onSpeakingStop();
}
