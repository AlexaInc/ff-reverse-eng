package c;

import java.util.HashMap;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class E0 extends HashMap {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ P0 f9088a;

    public E0(P0 p02) {
        this.f9088a = p02;
        put("ping_req", new C0592i0(this));
        put("ready", new C0598l0(this));
        put("test_result", new C0602n0(this));
        put("clear_all_done", new C0606p0(this));
        put("on_touch", new C0611s0(this));
        put("on_configuration_changed", new C0613t0(this));
        put("send_to_unity", new C0617v0(this));
        put("update_status", new C0621x0(this));
        put("back_pressed", new C0(this));
        put("close_all", new C0590h0(this));
    }
}
