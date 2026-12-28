package com.garena.android.vodka;

import com.garena.android.vodka.model.ChannelState;
import com.garena.android.vodka.model.LoginResponseData;
import com.garena.android.vodka.model.VodkaNetConfigs;
import com.garena.android.vodka.model.VoiceAccountInfo;
import com.garena.android.vodka.model.unity.ChannelEnvType;
import com.garena.android.vodka.model.unity.ChannelType;
import com.garena.android.vodka.model.unity.MemberInfo;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import protocommon.Common;
import prototcp.Signalingservice;

/* renamed from: com.garena.android.vodka.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class C0789e {

    /* renamed from: a, reason: collision with root package name */
    private String f11653a;

    /* renamed from: e, reason: collision with root package name */
    private InterfaceC0785a f11657e;

    /* renamed from: g, reason: collision with root package name */
    private Signalingservice.JoinChannelResp f11659g;

    /* renamed from: j, reason: collision with root package name */
    private volatile Set f11662j;

    /* renamed from: k, reason: collision with root package name */
    private volatile boolean f11663k;

    /* renamed from: l, reason: collision with root package name */
    private volatile Set f11664l;

    /* renamed from: m, reason: collision with root package name */
    private String f11665m;

    /* renamed from: n, reason: collision with root package name */
    private String f11666n;

    /* renamed from: o, reason: collision with root package name */
    private int f11667o;

    /* renamed from: p, reason: collision with root package name */
    private String f11668p;

    /* renamed from: q, reason: collision with root package name */
    private VodkaNetConfigs f11669q;

    /* renamed from: r, reason: collision with root package name */
    private long f11670r;

    /* renamed from: b, reason: collision with root package name */
    private ChannelType f11654b = ChannelType.SFU;

    /* renamed from: c, reason: collision with root package name */
    private ChannelEnvType f11655c = ChannelEnvType.SIMPLE;

    /* renamed from: d, reason: collision with root package name */
    private volatile ChannelState f11656d = ChannelState.CHANNEL_STATE_IDLE;

    /* renamed from: f, reason: collision with root package name */
    private boolean f11658f = false;

    /* renamed from: h, reason: collision with root package name */
    private final List f11660h = new CopyOnWriteArrayList();

    /* renamed from: i, reason: collision with root package name */
    private volatile List f11661i = Collections.EMPTY_LIST;

    C0789e() {
        Set set = Collections.EMPTY_SET;
        this.f11662j = set;
        this.f11663k = true;
        this.f11664l = set;
        this.f11665m = "";
    }

    private void C() {
        if (this.f11660h.isEmpty()) {
            this.f11661i = Collections.EMPTY_LIST;
            return;
        }
        ArrayList arrayList = new ArrayList(this.f11660h.size());
        Iterator it = this.f11660h.iterator();
        while (it.hasNext()) {
            String memberID = ((MemberInfo) it.next()).getMemberID();
            if (!memberID.equals(this.f11665m)) {
                arrayList.add(memberID);
            }
        }
        this.f11661i = arrayList.isEmpty() ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList);
    }

    private void N(List list, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet(this.f11662j);
        Iterator it = list.iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str != null && !str.isEmpty() && !str.equals(this.f11665m)) {
                z6 |= z5 ? hashSet.add(str) : hashSet.remove(str);
            }
        }
        if (z6) {
            this.f11662j = hashSet.isEmpty() ? Collections.EMPTY_SET : DesugarCollections.unmodifiableSet(hashSet);
        }
    }

    void A(String str) {
        N(Collections.singletonList(str), true);
    }

    void B(String str) {
        N(Collections.singletonList(str), false);
    }

    void D(String str) {
        MemberInfo memberInfo;
        Iterator it = this.f11660h.iterator();
        while (true) {
            if (!it.hasNext()) {
                memberInfo = null;
                break;
            } else {
                memberInfo = (MemberInfo) it.next();
                if (memberInfo.getMemberID().equals(str)) {
                    break;
                }
            }
        }
        if (memberInfo != null) {
            this.f11660h.remove(memberInfo);
            C();
        }
    }

    void E(InterfaceC0785a interfaceC0785a) {
        this.f11657e = interfaceC0785a;
    }

    void F(ChannelEnvType channelEnvType) {
        if (channelEnvType == null) {
            channelEnvType = ChannelEnvType.SIMPLE;
        }
        this.f11655c = channelEnvType;
    }

    void G(String str) {
        this.f11653a = str;
    }

    void H(ChannelState channelState) {
        this.f11656d = channelState;
    }

    void I(ChannelType channelType) {
        this.f11654b = channelType;
    }

    void J(Signalingservice.JoinChannelResp joinChannelResp) {
        this.f11659g = joinChannelResp;
    }

    void K(boolean z5) {
        this.f11658f = z5;
    }

    void L(String str, LoginResponseData loginResponseData) {
        if (str == null) {
            str = "";
        }
        this.f11665m = str;
        C();
        if (loginResponseData == null) {
            return;
        }
        this.f11666n = loginResponseData.signalingIP;
        this.f11667o = loginResponseData.signalingPort;
        this.f11668p = loginResponseData.token;
        this.f11669q = loginResponseData.netConfigs;
    }

    void M(Signalingservice.ChannelInfo channelInfo) {
        this.f11660h.clear();
        Iterator it = channelInfo.getAccountIdsList().iterator();
        while (it.hasNext()) {
            this.f11660h.add(new MemberInfo((String) it.next()));
        }
        C();
    }

    void O(List list, boolean z5) {
        if (z5) {
            this.f11663k = true;
            this.f11664l = Collections.EMPTY_SET;
            return;
        }
        HashSet hashSet = new HashSet();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str != null && !str.isEmpty() && !str.equals(this.f11665m)) {
                    hashSet.add(str);
                }
            }
        }
        this.f11663k = false;
        this.f11664l = hashSet.isEmpty() ? Collections.EMPTY_SET : DesugarCollections.unmodifiableSet(hashSet);
    }

    void a(String str) {
        Iterator it = this.f11660h.iterator();
        while (it.hasNext()) {
            if (((MemberInfo) it.next()).getMemberID().equals(str)) {
                return;
            }
        }
        this.f11660h.add(new MemberInfo(str));
        C();
    }

    List b(Signalingservice.ChannelInfo channelInfo) {
        ArrayList arrayList = new ArrayList();
        if (channelInfo != null) {
            HashSet hashSet = new HashSet();
            if (channelInfo.getAccountInfosCount() > 0) {
                for (Common.VoiceAccountInfo voiceAccountInfo : channelInfo.getAccountInfosList()) {
                    String accountId = voiceAccountInfo.getAccountId();
                    arrayList.add(new VoiceAccountInfo(accountId, voiceAccountInfo.getPlatform()));
                    hashSet.add(accountId);
                }
            }
            for (String str : channelInfo.getAccountIdsList()) {
                if (!hashSet.contains(str)) {
                    arrayList.add(new VoiceAccountInfo(str, ""));
                }
            }
        }
        return arrayList;
    }

    void c() {
        this.f11657e = null;
    }

    long d(long j5) {
        long j6 = this.f11670r;
        this.f11670r = 0L;
        if (j6 > 0) {
            return Math.max(0L, j5 - j6);
        }
        return 0L;
    }

    String e() {
        return this.f11665m;
    }

    InterfaceC0785a f() {
        return this.f11657e;
    }

    ChannelEnvType g() {
        return this.f11655c;
    }

    String h() {
        return this.f11653a;
    }

    ChannelState i() {
        return this.f11656d;
    }

    ChannelType j() {
        return this.f11654b;
    }

    Signalingservice.JoinChannelResp k() {
        return this.f11659g;
    }

    VodkaNetConfigs l() {
        return this.f11669q;
    }

    String m() {
        return this.f11668p;
    }

    List n() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f11660h.iterator();
        while (it.hasNext()) {
            arrayList.add(((MemberInfo) it.next()).getMemberID());
        }
        return arrayList;
    }

    List o() {
        return this.f11660h;
    }

    String p() {
        VodkaNetConfigs vodkaNetConfigs = this.f11669q;
        if (vodkaNetConfigs == null) {
            return null;
        }
        List<String> reportAddresses = vodkaNetConfigs.getReportAddresses();
        if (reportAddresses.isEmpty()) {
            return null;
        }
        return reportAddresses.get(0);
    }

    String q() {
        return this.f11666n;
    }

    int r() {
        return this.f11667o;
    }

    List s() {
        return new ArrayList(this.f11664l);
    }

    List t() {
        List<String> list = this.f11661i;
        if (!list.isEmpty()) {
            Set set = this.f11662j;
            boolean z5 = this.f11663k;
            Set set2 = this.f11664l;
            if (!set.isEmpty() || !z5) {
                ArrayList arrayList = new ArrayList(list.size());
                for (String str : list) {
                    if (!set.contains(str) && (z5 || set2.contains(str))) {
                        arrayList.add(str);
                    }
                }
                return arrayList.isEmpty() ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList);
            }
        }
        return list;
    }

    boolean u() {
        String str;
        String str2 = this.f11666n;
        return (str2 == null || str2.isEmpty() || (str = this.f11668p) == null || str.isEmpty()) ? false : true;
    }

    boolean v() {
        VodkaNetConfigs vodkaNetConfigs = this.f11669q;
        return vodkaNetConfigs != null && vodkaNetConfigs.isEventReportEnable();
    }

    boolean w() {
        return this.f11658f;
    }

    boolean x() {
        VodkaNetConfigs vodkaNetConfigs = this.f11669q;
        return vodkaNetConfigs != null && vodkaNetConfigs.isReportEnable();
    }

    boolean y() {
        return this.f11663k;
    }

    void z(long j5) {
        this.f11670r = j5;
    }
}
