package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AFi1hSDK {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 1;
    private static int $12 = 0;
    private static int $13 = 1;
    public static final java.util.Map AFLogger;
    private static long afDebugLog;
    private static int afErrorLog;
    private static byte afErrorLogForExcManagerOnly;
    private static long afInfoLog;

    /* renamed from: d, reason: collision with root package name */
    public static final java.util.Map f13027d;

    /* renamed from: e, reason: collision with root package name */
    private static java.lang.Object f13028e;
    private static int force;

    /* renamed from: i, reason: collision with root package name */
    private static java.lang.Object f13029i;
    private static byte[] unregisterClient;

    /* renamed from: v, reason: collision with root package name */
    private static long f13030v;

    /* renamed from: w, reason: collision with root package name */
    private static byte[] f13031w;

    /* JADX WARN: Code restructure failed: missing block: B:4:0x001c, code lost:
    
        if (r8 == null) goto L11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v3, types: [int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [int] */
    /* JADX WARN: Type inference failed for: r6v8, types: [int] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String $$c(short r6, byte r7, short r8) {
        /*
            int r0 = com.appsflyer.internal.AFi1hSDK.$13
            int r0 = r0 + 123
            int r1 = r0 % 128
            com.appsflyer.internal.AFi1hSDK.$12 = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 == 0) goto L21
            r0 = 83
            int r7 = r0 >>> r7
            int r6 = r6 + 38
            r0 = 1355(0x54b, float:1.899E-42)
            int r0 = r0 % r8
            byte[] r8 = com.appsflyer.internal.AFi1hSDK.$$a
            byte[] r2 = new byte[r7]
            int r7 = r7 + 19
            if (r8 != 0) goto L1f
            goto L33
        L1f:
            r3 = 0
            goto L3c
        L21:
            int r0 = 49 - r7
            int r6 = r6 + 33
            int r8 = 1152 - r8
            byte[] r2 = com.appsflyer.internal.AFi1hSDK.$$a
            byte[] r0 = new byte[r0]
            int r7 = 48 - r7
            if (r2 != 0) goto L37
            r5 = r0
            r0 = r8
            r8 = r2
            r2 = r5
        L33:
            r3 = r2
            r4 = 0
            r2 = r0
            goto L50
        L37:
            r3 = r0
            r0 = r8
            r8 = r2
            r2 = r3
            goto L1f
        L3c:
            byte r4 = (byte) r6
            r2[r3] = r4
            if (r3 != r7) goto L47
            java.lang.String r6 = new java.lang.String
            r6.<init>(r2, r1)
            return r6
        L47:
            int r3 = r3 + 1
            r4 = r8[r0]
            r5 = r2
            r2 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L50:
            int r0 = r0 + 1
            int r2 = r2 + r6
            int r6 = r2 + (-3)
            int r2 = com.appsflyer.internal.AFi1hSDK.$13
            int r2 = r2 + 15
            int r2 = r2 % 128
            com.appsflyer.internal.AFi1hSDK.$12 = r2
            r2 = r3
            r3 = r4
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFi1hSDK.$$c(short, byte, short):java.lang.String");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(47:6|7|8|(1:10)(1:999)|11|12|(32:14|15|(34:17|18|19|20|21|22|(29:24|25|26|(26:966|967|29|(1:(1:955)(23:956|957|958|959|(3:33|(3:35|36|37)|42)(5:937|938|939|940|941)|(4:45|46|47|48)|55|56|57|58|(1:60)(1:934)|61|(1:65)(1:933)|66|67|(1:69)(1:931)|70|71|(1:73)(1:930)|74|75|(2:79|(6:81|(38:88|89|90|(1:92)(8:(11:884|885|886|887|888|889|890|891|892|893|894)(1:870)|871|872|873|874|875|876|878)|(17:715|716|717|718|719|720|721|722|723|724|725|726|727|728|(9:(1:731)(1:(1:844)(1:(1:846)(1:847)))|732|733|(2:(7:736|737|738|(3:740|741|742)(1:750)|743|744|745)(2:754|755)|746)|756|757|758|759|(6:761|762|763|764|765|766)(2:(6:774|775|776|777|778|779)(4:(4:787|788|789|790)(11:798|799|800|801|802|803|804|805|806|807|808)|791|778|779)|766))|848|849)(1:94)|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|(30:127|128|129|130|(4:132|133|134|135)|148|149|150|151|152|153|154|(10:600|601|602|603|604|605|606|607|608|609)(13:156|157|158|159|160|161|162|163|164|165|166|167|168)|169|170|171|172|173|174|175|176|(38:178|179|180|(1:182)(1:443)|(1:184)(1:442)|185|186|187|188|189|190|191|192|193|195|196|(5:398|399|400|401|402)(1:198)|199|200|201|(2:203|(1:205)(1:206))|395|207|208|209|210|211|212|213|214|215|216|217|218|219|220|221|(4:223|224|(5:226|227|228|229|230)|237)(3:347|348|349))(54:447|448|449|450|451|452|453|454|455|456|457|458|459|460|461|462|463|464|465|466|467|468|469|470|471|472|473|(5:474|475|476|477|(5:479|480|481|482|(5:484|485|486|487|488)(1:489))(1:557))|490|491|492|493|494|495|496|497|498|499|500|501|502|503|504|505|506|507|508|509|(3:511|512|513)|514|515|516|(2:518|519)|520)|(9:239|240|241|242|243|244|245|(2:247|248)|249)(6:327|328|329|330|331|332)|(20:260|261|262|263|264|265|266|267|268|269|270|271|272|273|274|275|276|277|278|279)(1:251)|667|311|140|141|143|144))(1:83)|84|85|86|87)(5:917|918|919|920|921))|926))|31|(0)(0)|(4:45|46|47|48)|55|56|57|58|(0)(0)|61|(13:63|65|66|67|(0)(0)|70|71|(0)(0)|74|75|(3:77|79|(0)(0))|927|928)|933|66|67|(0)(0)|70|71|(0)(0)|74|75|(0)|927|928)|28|29|(0)|31|(0)(0)|(0)|55|56|57|58|(0)(0)|61|(0)|933|66|67|(0)(0)|70|71|(0)(0)|74|75|(0)|927|928)|972|(0)|28|29|(0)|31|(0)(0)|(0)|55|56|57|58|(0)(0)|61|(0)|933|66|67|(0)(0)|70|71|(0)(0)|74|75|(0)|927|928)(1:979)|976|(0)|972|(0)|28|29|(0)|31|(0)(0)|(0)|55|56|57|58|(0)(0)|61|(0)|933|66|67|(0)(0)|70|71|(0)(0)|74|75|(0)|927|928)|980|981|982|983|984|985|986|987|988|15|(0)(0)|976|(0)|972|(0)|28|29|(0)|31|(0)(0)|(0)|55|56|57|58|(0)(0)|61|(0)|933|66|67|(0)(0)|70|71|(0)(0)|74|75|(0)|927|928) */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x1b86, code lost:
    
        r15 = r63 ? 1 : 0;
        r5 = r65;
        r25 = 4;
        r0 = r64.getDeclaredConstructor(java.lang.Object.class, java.lang.Boolean.TYPE);
        r0.setAccessible(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x1ba1, code lost:
    
        if (r40 != false) goto L584;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x1ba3, code lost:
    
        com.appsflyer.internal.AFi1hSDK.$10 = (com.appsflyer.internal.AFi1hSDK.$11 + 87) % 128;
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x1baf, code lost:
    
        com.appsflyer.internal.AFi1hSDK.f13029i = r0.newInstance(r1, java.lang.Boolean.valueOf(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x1bc2, code lost:
    
        r5.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x1bc5, code lost:
    
        r14 = 1;
        r15 = r15;
        r41 = r41;
        r57 = r57;
        r58 = r58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x1bae, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:711:0x1bd0, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:895:0x05fd, code lost:
    
        if (((java.lang.Boolean) r1.getMethod($$c((byte) r8, r43[232(0xe8, float:3.25E-43)], (short) (r8 | 801)), null).invoke(r0, null)).booleanValue() != false) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:936:0x0593, code lost:
    
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:994:0x0229, code lost:
    
        r27 = -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:996:0x022c, code lost:
    
        r18 = 348;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0492 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:678:0x1ead A[Catch: Exception -> 0x1f78, TRY_ENTER, TryCatch #55 {Exception -> 0x1f78, blocks: (B:8:0x0166, B:10:0x0176, B:37:0x03dd, B:45:0x0494, B:51:0x04dd, B:53:0x04e3, B:54:0x04e4, B:55:0x04e5, B:57:0x052d, B:67:0x0573, B:70:0x057c, B:74:0x058e, B:81:0x05b2, B:678:0x1ead, B:682:0x1eb1, B:87:0x1f36, B:680:0x1ebe, B:684:0x1ec6, B:691:0x1f11, B:693:0x1f17, B:694:0x1f18, B:918:0x1f51, B:921:0x1f59, B:937:0x03e6, B:944:0x1f5e, B:946:0x1f64, B:947:0x1f65, B:950:0x1f67, B:952:0x1f6d, B:953:0x1f6e, B:956:0x0383, B:962:0x1f70, B:964:0x1f76, B:965:0x1f77, B:941:0x046f, B:939:0x03fb, B:959:0x03ac, B:48:0x04a7, B:687:0x1ee1, B:688:0x1f0f), top: B:7:0x0166, inners: #20, #27, #31, #77, #109 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x05b2 A[Catch: Exception -> 0x1f78, TRY_ENTER, TRY_LEAVE, TryCatch #55 {Exception -> 0x1f78, blocks: (B:8:0x0166, B:10:0x0176, B:37:0x03dd, B:45:0x0494, B:51:0x04dd, B:53:0x04e3, B:54:0x04e4, B:55:0x04e5, B:57:0x052d, B:67:0x0573, B:70:0x057c, B:74:0x058e, B:81:0x05b2, B:678:0x1ead, B:682:0x1eb1, B:87:0x1f36, B:680:0x1ebe, B:684:0x1ec6, B:691:0x1f11, B:693:0x1f17, B:694:0x1f18, B:918:0x1f51, B:921:0x1f59, B:937:0x03e6, B:944:0x1f5e, B:946:0x1f64, B:947:0x1f65, B:950:0x1f67, B:952:0x1f6d, B:953:0x1f6e, B:956:0x0383, B:962:0x1f70, B:964:0x1f76, B:965:0x1f77, B:941:0x046f, B:939:0x03fb, B:959:0x03ac, B:48:0x04a7, B:687:0x1ee1, B:688:0x1f0f), top: B:7:0x0166, inners: #20, #27, #31, #77, #109 }] */
    /* JADX WARN: Removed duplicated region for block: B:858:0x09fb A[Catch: all -> 0x0948, TryCatch #12 {all -> 0x0948, blocks: (B:759:0x078c, B:811:0x0941, B:813:0x0947, B:814:0x095d, B:823:0x0967, B:831:0x09c5, B:833:0x09cb, B:834:0x09cc, B:817:0x095f, B:819:0x0965, B:820:0x0966, B:837:0x09ce, B:839:0x09d4, B:840:0x09d5, B:856:0x09f5, B:858:0x09fb, B:859:0x09fc, B:807:0x090d, B:826:0x0998, B:827:0x09c3, B:800:0x0889), top: B:758:0x078c, inners: #7, #58, #63, #66 }] */
    /* JADX WARN: Removed duplicated region for block: B:859:0x09fc A[Catch: all -> 0x0948, TRY_LEAVE, TryCatch #12 {all -> 0x0948, blocks: (B:759:0x078c, B:811:0x0941, B:813:0x0947, B:814:0x095d, B:823:0x0967, B:831:0x09c5, B:833:0x09cb, B:834:0x09cc, B:817:0x095f, B:819:0x0965, B:820:0x0966, B:837:0x09ce, B:839:0x09d4, B:840:0x09d5, B:856:0x09f5, B:858:0x09fb, B:859:0x09fc, B:807:0x090d, B:826:0x0998, B:827:0x09c3, B:800:0x0889), top: B:758:0x078c, inners: #7, #58, #63, #66 }] */
    /* JADX WARN: Removed duplicated region for block: B:902:0x1e26 A[Catch: all -> 0x1bd0, TryCatch #67 {all -> 0x1bd0, blocks: (B:147:0x1d72, B:146:0x1d6f, B:257:0x1bc2, B:698:0x1d96, B:700:0x1d9c, B:701:0x1d9d, B:707:0x1d9f, B:709:0x1db4, B:710:0x1db5, B:872:0x1e2f, B:880:0x1e83, B:882:0x1e89, B:883:0x1e8a, B:900:0x1e20, B:902:0x1e26, B:903:0x1e27, B:141:0x1d6a, B:875:0x1e60, B:876:0x1e81, B:100:0x0a29), top: B:256:0x1bc2, inners: #30, #43, #53 }] */
    /* JADX WARN: Removed duplicated region for block: B:903:0x1e27 A[Catch: all -> 0x1bd0, TryCatch #67 {all -> 0x1bd0, blocks: (B:147:0x1d72, B:146:0x1d6f, B:257:0x1bc2, B:698:0x1d96, B:700:0x1d9c, B:701:0x1d9d, B:707:0x1d9f, B:709:0x1db4, B:710:0x1db5, B:872:0x1e2f, B:880:0x1e83, B:882:0x1e89, B:883:0x1e8a, B:900:0x1e20, B:902:0x1e26, B:903:0x1e27, B:141:0x1d6a, B:875:0x1e60, B:876:0x1e81, B:100:0x0a29), top: B:256:0x1bc2, inners: #30, #43, #53 }] */
    /* JADX WARN: Removed duplicated region for block: B:917:0x1f51 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:930:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:931:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:934:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:937:0x03e6 A[Catch: Exception -> 0x1f78, TRY_ENTER, TRY_LEAVE, TryCatch #55 {Exception -> 0x1f78, blocks: (B:8:0x0166, B:10:0x0176, B:37:0x03dd, B:45:0x0494, B:51:0x04dd, B:53:0x04e3, B:54:0x04e4, B:55:0x04e5, B:57:0x052d, B:67:0x0573, B:70:0x057c, B:74:0x058e, B:81:0x05b2, B:678:0x1ead, B:682:0x1eb1, B:87:0x1f36, B:680:0x1ebe, B:684:0x1ec6, B:691:0x1f11, B:693:0x1f17, B:694:0x1f18, B:918:0x1f51, B:921:0x1f59, B:937:0x03e6, B:944:0x1f5e, B:946:0x1f64, B:947:0x1f65, B:950:0x1f67, B:952:0x1f6d, B:953:0x1f6e, B:956:0x0383, B:962:0x1f70, B:964:0x1f76, B:965:0x1f77, B:941:0x046f, B:939:0x03fb, B:959:0x03ac, B:48:0x04a7, B:687:0x1ee1, B:688:0x1f0f), top: B:7:0x0166, inners: #20, #27, #31, #77, #109 }] */
    /* JADX WARN: Removed duplicated region for block: B:954:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:966:0x0301 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:979:0x02c9  */
    /* JADX WARN: Type inference failed for: r0v191, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r0v211, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v258, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r0v93, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r11v144, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r13v113, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r15v107, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r15v120, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r15v131 */
    /* JADX WARN: Type inference failed for: r15v133 */
    /* JADX WARN: Type inference failed for: r15v146 */
    /* JADX WARN: Type inference failed for: r15v151 */
    /* JADX WARN: Type inference failed for: r15v152 */
    /* JADX WARN: Type inference failed for: r15v153 */
    /* JADX WARN: Type inference failed for: r15v156 */
    /* JADX WARN: Type inference failed for: r15v157 */
    /* JADX WARN: Type inference failed for: r15v158 */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v27 */
    /* JADX WARN: Type inference failed for: r15v28 */
    /* JADX WARN: Type inference failed for: r15v30 */
    /* JADX WARN: Type inference failed for: r15v31 */
    /* JADX WARN: Type inference failed for: r15v36 */
    /* JADX WARN: Type inference failed for: r15v37 */
    /* JADX WARN: Type inference failed for: r15v38 */
    /* JADX WARN: Type inference failed for: r15v39 */
    /* JADX WARN: Type inference failed for: r15v44 */
    /* JADX WARN: Type inference failed for: r15v46 */
    /* JADX WARN: Type inference failed for: r15v47 */
    /* JADX WARN: Type inference failed for: r15v52, types: [int] */
    /* JADX WARN: Type inference failed for: r15v55, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r15v59 */
    /* JADX WARN: Type inference failed for: r15v66 */
    /* JADX WARN: Type inference failed for: r15v70, types: [int] */
    /* JADX WARN: Type inference failed for: r15v72 */
    /* JADX WARN: Type inference failed for: r15v73 */
    /* JADX WARN: Type inference failed for: r15v75 */
    /* JADX WARN: Type inference failed for: r15v81 */
    /* JADX WARN: Type inference failed for: r15v85 */
    /* JADX WARN: Type inference failed for: r15v86 */
    /* JADX WARN: Type inference failed for: r15v87 */
    /* JADX WARN: Type inference failed for: r15v88 */
    /* JADX WARN: Type inference failed for: r15v89 */
    /* JADX WARN: Type inference failed for: r15v90 */
    /* JADX WARN: Type inference failed for: r15v92 */
    /* JADX WARN: Type inference failed for: r15v94 */
    /* JADX WARN: Type inference failed for: r15v96, types: [short] */
    /* JADX WARN: Type inference failed for: r15v97 */
    /* JADX WARN: Type inference failed for: r15v98 */
    /* JADX WARN: Type inference failed for: r1v155, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r1v213, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r1v236, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v107, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v123, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v141, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v145, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v39, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r41v0 */
    /* JADX WARN: Type inference failed for: r41v13 */
    /* JADX WARN: Type inference failed for: r41v14 */
    /* JADX WARN: Type inference failed for: r41v17 */
    /* JADX WARN: Type inference failed for: r41v2 */
    /* JADX WARN: Type inference failed for: r41v24 */
    /* JADX WARN: Type inference failed for: r41v3 */
    /* JADX WARN: Type inference failed for: r41v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r41v8 */
    /* JADX WARN: Type inference failed for: r41v9 */
    /* JADX WARN: Type inference failed for: r4v181, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r4v67, types: [int] */
    /* JADX WARN: Type inference failed for: r57v14 */
    /* JADX WARN: Type inference failed for: r57v21, types: [int] */
    /* JADX WARN: Type inference failed for: r58v1 */
    /* JADX WARN: Type inference failed for: r58v15 */
    /* JADX WARN: Type inference failed for: r58v16 */
    /* JADX WARN: Type inference failed for: r58v21 */
    /* JADX WARN: Type inference failed for: r58v22 */
    /* JADX WARN: Type inference failed for: r58v23 */
    /* JADX WARN: Type inference failed for: r58v24 */
    /* JADX WARN: Type inference failed for: r58v3 */
    /* JADX WARN: Type inference failed for: r58v32, types: [long] */
    /* JADX WARN: Type inference failed for: r58v4 */
    /* JADX WARN: Type inference failed for: r58v40 */
    /* JADX WARN: Type inference failed for: r58v41 */
    /* JADX WARN: Type inference failed for: r58v42 */
    /* JADX WARN: Type inference failed for: r58v43 */
    /* JADX WARN: Type inference failed for: r58v44 */
    /* JADX WARN: Type inference failed for: r58v45 */
    /* JADX WARN: Type inference failed for: r58v48 */
    /* JADX WARN: Type inference failed for: r58v49 */
    /* JADX WARN: Type inference failed for: r58v51 */
    /* JADX WARN: Type inference failed for: r58v52 */
    /* JADX WARN: Type inference failed for: r58v54 */
    /* JADX WARN: Type inference failed for: r58v76 */
    /* JADX WARN: Type inference failed for: r58v77 */
    /* JADX WARN: Type inference failed for: r58v78 */
    /* JADX WARN: Type inference failed for: r58v79 */
    /* JADX WARN: Type inference failed for: r58v8 */
    /* JADX WARN: Type inference failed for: r58v80 */
    /* JADX WARN: Type inference failed for: r58v81 */
    /* JADX WARN: Type inference failed for: r58v82 */
    /* JADX WARN: Type inference failed for: r58v83 */
    /* JADX WARN: Type inference failed for: r58v85 */
    /* JADX WARN: Type inference failed for: r58v86 */
    /* JADX WARN: Type inference failed for: r58v87 */
    /* JADX WARN: Type inference failed for: r58v88 */
    /* JADX WARN: Type inference failed for: r58v9 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v114, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v117 */
    /* JADX WARN: Type inference failed for: r5v118 */
    /* JADX WARN: Type inference failed for: r5v119 */
    /* JADX WARN: Type inference failed for: r5v121 */
    /* JADX WARN: Type inference failed for: r5v122 */
    /* JADX WARN: Type inference failed for: r5v123 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v18, types: [short] */
    /* JADX WARN: Type inference failed for: r5v32, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r5v38, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v4, types: [short] */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v50 */
    /* JADX WARN: Type inference failed for: r5v71 */
    /* JADX WARN: Type inference failed for: r5v72 */
    /* JADX WARN: Type inference failed for: r5v73 */
    /* JADX WARN: Type inference failed for: r5v82, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r5v83 */
    /* JADX WARN: Type inference failed for: r6v187, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r7v183, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r9v136, types: [java.lang.Class] */
    static {
        /*
            Method dump skipped, instructions count: 8112
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFi1hSDK.<clinit>():void");
    }

    private AFi1hSDK() {
    }

    public static int getCurrencyIso4217Code(int i9) {
        java.lang.Object obj;
        int i10 = $11;
        int i11 = i10 + 73;
        $10 = i11 % 128;
        if (i11 % 2 != 0) {
            obj = f13029i;
            int i12 = 67 / 0;
        } else {
            obj = f13029i;
        }
        $10 = (i10 + 95) % 128;
        try {
            java.lang.Object[] objArr = {java.lang.Integer.valueOf(i9)};
            int i13 = $$b;
            byte[] bArr = $$a;
            int intValue = ((java.lang.Integer) java.lang.Class.forName($$c((byte) i13, bArr[4], (short) (i13 | 512)), true, (java.lang.ClassLoader) f13028e).getMethod($$c(bArr[487], bArr[637], bArr[7]), java.lang.Integer.TYPE).invoke(obj, objArr)).intValue();
            int i14 = $10 + 25;
            $11 = i14 % 128;
            if (i14 % 2 != 0) {
                return intValue;
            }
            throw null;
        } catch (java.lang.Throwable th) {
            java.lang.Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    private static void getMediationNetwork(int i9, int i10) {
        $11 = ($10 + 121) % 128;
    }

    static void init$0() {
        int i9;
        int i10 = $11;
        int i11 = (i10 ^ 7) + ((i10 & 7) << 1);
        $10 = i11 % 128;
        if (i11 % 2 != 0) {
            byte[] bArr = new byte[1166];
            java.lang.System.arraycopy("@ÛÛ¡\u0010ù\u0011\u0000ýþÍ<\u000eò\u0012û\u0004ý\u0013¾\u0018/\u0000\u0006\u0006øþ\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ\u0015\b&Ë6òô\n\u000b\u0003\u000f\u0001Ä6\u0012\u0003\u0006ö\t\u0010ï\u0010\u0010ù\u0011\u0000ýþÍ6\u0012\u0003Á\u0016%\u0014ø\u0010ö\u000e\bÞ\u0017\röÿ\u0006\u0015\u0000\u0003ö\f\tÐ2\u0003ÿ\u0000ý\u0001\u0016ø\t\u0002\u0010ù\u0011\u0000ýþÍ6\u0012\u0003Á\u00162\u0003Ú(\u0006ö\u0002\u000e\n\u0001\u0012Ø(þ\u000eøû\u000eØ2\u0003ÿ\u0000ý\u0001\u0016ø\t\u0002\u0001\u0012Õ&\u0006ü\u0011Ô(\f\u0001\u0012Ò/ø\u0004á!\u0005\b\u0000â(\f\u0001\u0012Ò!\u0005\b\u0000â(\f8\u0000\u0016ðÑ8\u0000\u0016ðÑú\u0018îÐ>\tÂ\u001b&\u0006üú\u0018îÐ>\tÂIü\u0006÷\b\fú\u0018îÐAø\u0010üÊ()ý\u0004ô\u000b\u0001\u0012ß%\u0000\u0004ø\u0010\u0005\b\u000fø\u0004ý\u0007\u0001\u0005\b\u0000\u0010ù\u0011\u0000ýþÍD\u0007¾\u00176÷\u0006ûÃ5ò\u0010\u0004ù\t\u0002ô\n\u0017í\b\t\u0001\u0010ì\u001eú\u000eôî\tí\u000bú\u0018îÐ>\tÂ\u001e\tù6î\u0005\u000e\u0007ø\t\u0002\u0015\u0000\u0003ö\f\tã\u0018\u0007ûë\u001f\u0006\u0003\u0000\rú\u0018îÐ>\tÂ\u001b&\u0006üí)\u0002ÿ\b\u0002â$\u0001öÿ\u000f\f\u0006\u0007õî\u0006ð\u000b5\u0015\u0003õ\u0012\u0002¿7\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ5\u0004\u0004\u0003Ó\u00022\u0003Ö\u00070Ï\u000bý\b.Í\u0001\u0012á\u0016\u0011ÿ\t\u0000ô\u0005ú\u0018îÐCú\u0012½*\u0000ý\u0001\u0012ß\u0014\u0016÷ú\u0018îÐ>\tÂ\u00176ô\u0003\u0002\u0010ö\u0002è(\u0005\b\u0002â$\u0001öÿ\u000fú\u0018îÐ>\tÂ\u001e(\u0005\b\u0002â$\u0001öÿ\u000fú\u0018îÐ>\tÂ\u0019 \u0016ðë(\u0005\b\u0002â$\u0001öÿ\u000föÿ\u0006å2ú\u0003\u0010ú\u0018îÐ>\tÂ\u0017:þôß4\u0003ò\u001bÓ(\u0005\b\u0002â$\u0001öÿ\u000f\u0014\u0003ò\u001bí\u000f\u0004\f\u000f\u0001Ä6\u0012\u0003\u0006ö\t\u0010ï\u0010¿>\b\tô\u0010ÿö\u000eÅ\u0016\b(ÉBæô\n\u000f\u0001Ä6\u0012\u0003\u0006ö\t\u0010ï\u0010¿>\b\tô\u0010ÿö\u000eÅ\u0016\b&Ë6òô\n\u000b\u0003\u0001\u0012Ü\u001b\u0002\bû\u0016ø\t\u0002ã\u001a\u0012\u0006û\u0006üû\u0001\nöÿ\u0006õ\u0012á\u0016ÿ\u0006î\"\u0001\u0010î\u0007ï\u000bþú\u000eô\u0001\u0012Õ\u0001ú\u0018îÐ>\tÂ\u001b&\u0006üâ$\u0011ó\u0012ú\n\u0007þ\u0006\tøø\u0000\u000e\rö\u0005ÆH\tý\u0004ô\u000bÄ\u0019$\u0016Ñ&\u0006ü\u0006õ\u0006ã$\u0016\u0001\u0012Ð$\u0014ÿ\u0000\f\u0002ôî\u0014\u0016÷\u0004\nü\u0012ô\u0001\u0012Ò,ø\u0015\u0003Ü&õ\u0006\u0004\u0010ú\u0018îÐJ\u0002ø\u0006ÅOò\nÁ/\u0012\nÜ(\u0005\b\u0002â$\u0001öÿ\u000f\u0001\u0012Ý\u001a\u0016ÿÔ,\t\u0001\nú\u0018îÐJ\u0002ø\u0006ÅOò\nÁ/\u0012\nØ,\t\u0001\n\u0001\u0012â\u0019\u0014îú\u0018îÐ>\tÂ\u0017:þôß4\u0003ò\u001bÙ)\u0002ÿ\b\u0002â$\u0001öÿ\u000fþÖ:þôß4\u0003ò\u001bú\u0018îÐ>\tÂ\u0018,\u0006\u0007õÿ\u0004\rü\u0000\u000e\rö\u0005ÆH\tý\u0004ô\u000bÄ\u001e(â\u001b\u000b\u0005\u0006\nÎ$\u0016Î,ø\u0015\u0003Ü&õ\u0006\u0004\u0010ú\u0018îÐCþ\tÂ\u0017:þôà6ô\u0003\u0002\u0010ú\u0018îÐAø\u0010üÊ\u0018,ø\u0015\u0003Ü&õ\u0006\u0004\u0010þò\u0012\u0000\u000e\rö\u0005ÆH\tý\u0004ô\u000bÄ\u0017\"\u0015õâ$\u0016Î,ø\u0015\u0003Ü&õ\u0006\u0004\u0010ô\u0016÷ç \r\u0004ö\u0016ø\u0010òê ü\u0013ò\u0014\nÎ(\fö\u0001\u0014þ\u0006úÿ\u0011ö\u0016ø\u0010òê ü\u0013ò\u0014\nÚ\u0014\u0016÷à*ü\u000bû\f\t\u0002\u0001\u0012Ò/\u0001\u0006\u0002\u0002ú\f\tã(úøî\u000bë\u000b\u0006õ\u0006â,ø\u0015\u0003\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ\u0015\b&Ë:îô\nÜH5\u0015\u0003õ\u0012\u0002¿7\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ\b2Ó\u0003\u00072þ\u0004Ô\u0004\b\u0001\u00031Ñ\u00070Ìî\nì\u000bI\u0004´Iþ\u000e\u0003ù\u0002\u0005\u000b\u000b°Oü\u0004\u0011¸\u0001\u0012á\u0016\u0014ò\f\nó\bþ&ñ\u0016\u0014ò\f\nóâ \u0016ð".getBytes("ISO-8859-1"), 0, bArr, 0, 1166);
            $$a = bArr;
            i9 = 72;
        } else {
            byte[] bArr2 = new byte[1166];
            java.lang.System.arraycopy("@ÛÛ¡\u0010ù\u0011\u0000ýþÍ<\u000eò\u0012û\u0004ý\u0013¾\u0018/\u0000\u0006\u0006øþ\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ\u0015\b&Ë6òô\n\u000b\u0003\u000f\u0001Ä6\u0012\u0003\u0006ö\t\u0010ï\u0010\u0010ù\u0011\u0000ýþÍ6\u0012\u0003Á\u0016%\u0014ø\u0010ö\u000e\bÞ\u0017\röÿ\u0006\u0015\u0000\u0003ö\f\tÐ2\u0003ÿ\u0000ý\u0001\u0016ø\t\u0002\u0010ù\u0011\u0000ýþÍ6\u0012\u0003Á\u00162\u0003Ú(\u0006ö\u0002\u000e\n\u0001\u0012Ø(þ\u000eøû\u000eØ2\u0003ÿ\u0000ý\u0001\u0016ø\t\u0002\u0001\u0012Õ&\u0006ü\u0011Ô(\f\u0001\u0012Ò/ø\u0004á!\u0005\b\u0000â(\f\u0001\u0012Ò!\u0005\b\u0000â(\f8\u0000\u0016ðÑ8\u0000\u0016ðÑú\u0018îÐ>\tÂ\u001b&\u0006üú\u0018îÐ>\tÂIü\u0006÷\b\fú\u0018îÐAø\u0010üÊ()ý\u0004ô\u000b\u0001\u0012ß%\u0000\u0004ø\u0010\u0005\b\u000fø\u0004ý\u0007\u0001\u0005\b\u0000\u0010ù\u0011\u0000ýþÍD\u0007¾\u00176÷\u0006ûÃ5ò\u0010\u0004ù\t\u0002ô\n\u0017í\b\t\u0001\u0010ì\u001eú\u000eôî\tí\u000bú\u0018îÐ>\tÂ\u001e\tù6î\u0005\u000e\u0007ø\t\u0002\u0015\u0000\u0003ö\f\tã\u0018\u0007ûë\u001f\u0006\u0003\u0000\rú\u0018îÐ>\tÂ\u001b&\u0006üí)\u0002ÿ\b\u0002â$\u0001öÿ\u000f\f\u0006\u0007õî\u0006ð\u000b5\u0015\u0003õ\u0012\u0002¿7\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ5\u0004\u0004\u0003Ó\u00022\u0003Ö\u00070Ï\u000bý\b.Í\u0001\u0012á\u0016\u0011ÿ\t\u0000ô\u0005ú\u0018îÐCú\u0012½*\u0000ý\u0001\u0012ß\u0014\u0016÷ú\u0018îÐ>\tÂ\u00176ô\u0003\u0002\u0010ö\u0002è(\u0005\b\u0002â$\u0001öÿ\u000fú\u0018îÐ>\tÂ\u001e(\u0005\b\u0002â$\u0001öÿ\u000fú\u0018îÐ>\tÂ\u0019 \u0016ðë(\u0005\b\u0002â$\u0001öÿ\u000föÿ\u0006å2ú\u0003\u0010ú\u0018îÐ>\tÂ\u0017:þôß4\u0003ò\u001bÓ(\u0005\b\u0002â$\u0001öÿ\u000f\u0014\u0003ò\u001bí\u000f\u0004\f\u000f\u0001Ä6\u0012\u0003\u0006ö\t\u0010ï\u0010¿>\b\tô\u0010ÿö\u000eÅ\u0016\b(ÉBæô\n\u000f\u0001Ä6\u0012\u0003\u0006ö\t\u0010ï\u0010¿>\b\tô\u0010ÿö\u000eÅ\u0016\b&Ë6òô\n\u000b\u0003\u0001\u0012Ü\u001b\u0002\bû\u0016ø\t\u0002ã\u001a\u0012\u0006û\u0006üû\u0001\nöÿ\u0006õ\u0012á\u0016ÿ\u0006î\"\u0001\u0010î\u0007ï\u000bþú\u000eô\u0001\u0012Õ\u0001ú\u0018îÐ>\tÂ\u001b&\u0006üâ$\u0011ó\u0012ú\n\u0007þ\u0006\tøø\u0000\u000e\rö\u0005ÆH\tý\u0004ô\u000bÄ\u0019$\u0016Ñ&\u0006ü\u0006õ\u0006ã$\u0016\u0001\u0012Ð$\u0014ÿ\u0000\f\u0002ôî\u0014\u0016÷\u0004\nü\u0012ô\u0001\u0012Ò,ø\u0015\u0003Ü&õ\u0006\u0004\u0010ú\u0018îÐJ\u0002ø\u0006ÅOò\nÁ/\u0012\nÜ(\u0005\b\u0002â$\u0001öÿ\u000f\u0001\u0012Ý\u001a\u0016ÿÔ,\t\u0001\nú\u0018îÐJ\u0002ø\u0006ÅOò\nÁ/\u0012\nØ,\t\u0001\n\u0001\u0012â\u0019\u0014îú\u0018îÐ>\tÂ\u0017:þôß4\u0003ò\u001bÙ)\u0002ÿ\b\u0002â$\u0001öÿ\u000fþÖ:þôß4\u0003ò\u001bú\u0018îÐ>\tÂ\u0018,\u0006\u0007õÿ\u0004\rü\u0000\u000e\rö\u0005ÆH\tý\u0004ô\u000bÄ\u001e(â\u001b\u000b\u0005\u0006\nÎ$\u0016Î,ø\u0015\u0003Ü&õ\u0006\u0004\u0010ú\u0018îÐCþ\tÂ\u0017:þôà6ô\u0003\u0002\u0010ú\u0018îÐAø\u0010üÊ\u0018,ø\u0015\u0003Ü&õ\u0006\u0004\u0010þò\u0012\u0000\u000e\rö\u0005ÆH\tý\u0004ô\u000bÄ\u0017\"\u0015õâ$\u0016Î,ø\u0015\u0003Ü&õ\u0006\u0004\u0010ô\u0016÷ç \r\u0004ö\u0016ø\u0010òê ü\u0013ò\u0014\nÎ(\fö\u0001\u0014þ\u0006úÿ\u0011ö\u0016ø\u0010òê ü\u0013ò\u0014\nÚ\u0014\u0016÷à*ü\u000bû\f\t\u0002\u0001\u0012Ò/\u0001\u0006\u0002\u0002ú\f\tã(úøî\u000bë\u000b\u0006õ\u0006â,ø\u0015\u0003\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ\u0015\b&Ë:îô\nÜH5\u0015\u0003õ\u0012\u0002¿7\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ\b2Ó\u0003\u00072þ\u0004Ô\u0004\b\u0001\u00031Ñ\u00070Ìî\nì\u000bI\u0004´Iþ\u000e\u0003ù\u0002\u0005\u000b\u000b°Oü\u0004\u0011¸\u0001\u0012á\u0016\u0014ò\f\nó\bþ&ñ\u0016\u0014ò\f\nóâ \u0016ð".getBytes("ISO-8859-1"), 0, bArr2, 0, 1166);
            $$a = bArr2;
            i9 = 66;
        }
        $$b = i9;
        $11 = ($10 + 37) % 128;
    }

    public static int getCurrencyIso4217Code(java.lang.Object obj) {
        java.lang.System.currentTimeMillis();
        java.lang.System.currentTimeMillis();
        java.lang.Object obj2 = f13029i;
        $11 = ($10 + 65) % 128;
        try {
            java.lang.Object[] objArr = {obj};
            int i9 = $$b;
            byte[] bArr = $$a;
            int intValue = ((java.lang.Integer) java.lang.Class.forName($$c((byte) i9, bArr[4], (short) (i9 | 512)), true, (java.lang.ClassLoader) f13028e).getMethod($$c(bArr[487], bArr[637], bArr[7]), java.lang.Object.class).invoke(obj2, objArr)).intValue();
            int i10 = $10 + 55;
            $11 = i10 % 128;
            if (i10 % 2 != 0) {
                return intValue;
            }
            throw null;
        } catch (java.lang.Throwable th) {
            java.lang.Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public static java.lang.Object getCurrencyIso4217Code(char c9, int i9, int i10) {
        int i11 = ($10 + 107) % 128;
        java.lang.Object obj = f13029i;
        int i12 = ((i11 & 71) + (i11 | 71)) % 128;
        $10 = i12;
        $11 = (i12 + 71) % 128;
        try {
            java.lang.Object[] objArr = {java.lang.Character.valueOf(c9), java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(i10)};
            int i13 = $$b;
            byte[] bArr = $$a;
            java.lang.Class<?> cls = java.lang.Class.forName($$c((byte) i13, bArr[4], (short) (i13 | 512)), true, (java.lang.ClassLoader) f13028e);
            java.lang.String $$c = $$c((byte) (i13 + 4), (byte) (-bArr[815]), bArr[35]);
            java.lang.Class<?> cls2 = java.lang.Integer.TYPE;
            java.lang.Object invoke = cls.getMethod($$c, java.lang.Character.TYPE, cls2, cls2).invoke(obj, objArr);
            int i14 = $11 + 119;
            $10 = i14 % 128;
            if (i14 % 2 == 0) {
                return invoke;
            }
            throw null;
        } catch (java.lang.Throwable th) {
            java.lang.Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }
}
