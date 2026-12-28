package E7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class a {
    public static final java.lang.Class a(L7.b bVar) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bVar, "<this>");
        java.lang.Class d9 = ((G7.InterfaceC0494e) bVar).d();
        kotlin.jvm.internal.Intrinsics.d(d9, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return d9;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final java.lang.Class b(L7.b bVar) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bVar, "<this>");
        java.lang.Class d9 = ((G7.InterfaceC0494e) bVar).d();
        if (!d9.isPrimitive()) {
            kotlin.jvm.internal.Intrinsics.d(d9, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
            return d9;
        }
        java.lang.String name = d9.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    d9 = java.lang.Double.class;
                    break;
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    d9 = java.lang.Integer.class;
                    break;
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    d9 = java.lang.Byte.class;
                    break;
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    d9 = java.lang.Character.class;
                    break;
                }
                break;
            case 3327612:
                if (name.equals("long")) {
                    d9 = java.lang.Long.class;
                    break;
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    d9 = java.lang.Void.class;
                    break;
                }
                break;
            case 64711720:
                if (name.equals("boolean")) {
                    d9 = java.lang.Boolean.class;
                    break;
                }
                break;
            case 97526364:
                if (name.equals("float")) {
                    d9 = java.lang.Float.class;
                    break;
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    d9 = java.lang.Short.class;
                    break;
                }
                break;
        }
        kotlin.jvm.internal.Intrinsics.d(d9, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
        return d9;
    }

    public static final L7.b c(java.lang.Class cls) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cls, "<this>");
        return G7.D.b(cls);
    }
}
