package com.beetalk.sdk.plugin.impl.vk.share.api;

import G7.C;
import H6.o;
import H6.p;
import H6.x;
import K6.h;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b extends M6.a {

    /* renamed from: a, reason: collision with root package name */
    private final String f10598a;

    /* renamed from: b, reason: collision with root package name */
    private final VKMediaAttachments f10599b;

    /* renamed from: c, reason: collision with root package name */
    private final String f10600c;

    /* renamed from: d, reason: collision with root package name */
    private final int f10601d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f10602e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f10603f;

    @Metadata
    private static final class a implements o {
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Integer a(JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(jSONObject, "responseJson");
            try {
                return Integer.valueOf(jSONObject.getJSONObject("response").getInt("post_id"));
            } catch (JSONException e5) {
                throw new h(e5);
            }
        }
    }

    public /* synthetic */ b(String str, VKMediaAttachments vKMediaAttachments, String str2, int i5, boolean z5, boolean z6, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i6 & 2) != 0 ? null : vKMediaAttachments, (i6 & 4) != 0 ? null : str2, (i6 & 8) != 0 ? 0 : i5, (i6 & 16) != 0 ? false : z5, (i6 & 32) != 0 ? false : z6);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer onExecute(p pVar) {
        Intrinsics.checkNotNullParameter(pVar, "manager");
        x.a z5 = new x.a().v("wall.post").c("message", this.f10598a).b("friends_only", Integer.valueOf(this.f10602e ? 1 : 0)).b("from_group", Integer.valueOf(this.f10603f ? 1 : 0)).z(pVar.h().u());
        int i5 = this.f10601d;
        if (i5 != 0) {
            z5.b("owner_id", Integer.valueOf(i5));
        }
        C c5 = new C();
        VKMediaAttachments vKMediaAttachments = this.f10599b;
        List i6 = vKMediaAttachments != null ? vKMediaAttachments.i(pVar) : null;
        if (i6 == null) {
            i6 = CollectionsKt.k();
        }
        c5.a = i6;
        String str = this.f10600c;
        if (str != null) {
            List o02 = CollectionsKt.o0(i6);
            o02.add(str);
            c5.a = o02;
        }
        z5.c("attachments", CollectionsKt.V((Iterable) c5.a, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        return (Integer) pVar.f(z5.e(), new a());
    }

    public b(@NotNull String str, VKMediaAttachments vKMediaAttachments, String str2, int i5, boolean z5, boolean z6) {
        Intrinsics.checkNotNullParameter(str, "message");
        this.f10598a = str;
        this.f10599b = vKMediaAttachments;
        this.f10600c = str2;
        this.f10601d = i5;
        this.f10602e = z5;
        this.f10603f = z6;
    }
}
