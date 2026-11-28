package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: Mq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1315Mq1 {
    public static final C1315Mq1 a = new Object();
    public static final List b = TK.m("lockpatternview", "lockpattern", "pattern_view", "patternview");
    public static final List c = TK.m("systemui", "keyguard");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.ArrayList] */
    public static C0692Gq1 a(MayaAccessibilityService mayaAccessibilityService) {
        Object rk1;
        String rk12;
        ?? r2;
        Object rk13;
        CharSequence packageName;
        boolean z;
        Object next;
        String obj;
        ?? r22;
        Object rk14;
        H30 h30 = H30.N;
        C1937Sq K = mayaAccessibilityService.K();
        if (K.i()) {
            return null;
        }
        try {
            List<AccessibilityWindowInfo> windows = mayaAccessibilityService.getWindows();
            if (windows != null) {
                r22 = new ArrayList();
                Iterator it = windows.iterator();
                while (it.hasNext()) {
                    try {
                        rk14 = ((AccessibilityWindowInfo) it.next()).getRoot();
                    } catch (Throwable th) {
                        rk14 = new RK1(th);
                    }
                    if (rk14 instanceof RK1) {
                        rk14 = null;
                    }
                    AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) rk14;
                    if (accessibilityNodeInfo != null) {
                        r22.add(accessibilityNodeInfo);
                    }
                }
            } else {
                r22 = 0;
            }
            if (r22 == 0) {
                r22 = h30;
            }
            rk1 = SK.E(SK.d0(TK.n(mayaAccessibilityService.getRootInActiveWindow()), r22));
        } catch (Throwable th2) {
            rk1 = new RK1(th2);
        }
        if (rk1 instanceof RK1) {
            rk1 = h30;
        }
        List<AccessibilityNodeInfo> list = (List) rk1;
        if (list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(1);
        for (AccessibilityNodeInfo accessibilityNodeInfo2 : list) {
            CharSequence packageName2 = accessibilityNodeInfo2.getPackageName();
            if (packageName2 != null && (obj = packageName2.toString()) != null) {
                String lowerCase = obj.toLowerCase(Locale.ROOT);
                List list2 = c;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (AbstractC1564Pa2.x(lowerCase, (String) it2.next(), false)) {
                            z = true;
                            break;
                        }
                    }
                }
            }
            z = false;
            ArrayList arrayList2 = new ArrayList(1);
            d(accessibilityNodeInfo2, new YQ(mayaAccessibilityService, K, arrayList2, z, arrayList, 3));
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                C0692Gq1 c0692Gq1 = (C0692Gq1) next2;
                if (c0692Gq1.c() && c0692Gq1.a() <= 0.75f) {
                    arrayList3.add(next2);
                }
            }
            Iterator it4 = arrayList3.iterator();
            if (it4.hasNext()) {
                next = it4.next();
                if (it4.hasNext()) {
                    C0692Gq1 c0692Gq12 = (C0692Gq1) next;
                    float a2 = c0692Gq12.a() * c0692Gq12.b();
                    do {
                        Object next3 = it4.next();
                        C0692Gq1 c0692Gq13 = (C0692Gq1) next3;
                        float a3 = c0692Gq13.a() * c0692Gq13.b();
                        if (Float.compare(a2, a3) > 0) {
                            next = next3;
                            a2 = a3;
                        }
                    } while (it4.hasNext());
                }
            } else {
                next = null;
            }
            C0692Gq1 c0692Gq14 = (C0692Gq1) next;
            if (c0692Gq14 != null) {
                return c0692Gq14;
            }
        }
        C0692Gq1 c0692Gq15 = (C0692Gq1) SK.M(arrayList);
        if (c0692Gq15 != null) {
            W5.c("PATTERN grid guessed from shape");
            return c0692Gq15;
        }
        File file = W5.a;
        try {
            List<AccessibilityWindowInfo> windows2 = mayaAccessibilityService.getWindows();
            if (windows2 != null) {
                r2 = new ArrayList();
                Iterator it5 = windows2.iterator();
                while (it5.hasNext()) {
                    try {
                        AccessibilityNodeInfo root = ((AccessibilityWindowInfo) it5.next()).getRoot();
                        rk13 = (root == null || (packageName = root.getPackageName()) == null) ? null : packageName.toString();
                    } catch (Throwable th3) {
                        rk13 = new RK1(th3);
                    }
                    if (rk13 instanceof RK1) {
                        rk13 = null;
                    }
                    String str = (String) rk13;
                    if (str != null) {
                        r2.add(str);
                    }
                }
            } else {
                r2 = 0;
            }
            H30 h302 = r2 == 0 ? h30 : r2;
            rk12 = h302.isEmpty() ? "none" : SK.R(h302, ", ", null, null, null, 62);
        } catch (Throwable th4) {
            rk12 = new RK1(th4);
        }
        if (rk12 instanceof RK1) {
            rk12 = "unreadable";
        }
        W5.c("PATTERN no grid — windows: ".concat((String) rk12));
        return null;
    }

    public static void d(AccessibilityNodeInfo accessibilityNodeInfo, YQ yq) {
        Object rk1;
        if (accessibilityNodeInfo == null) {
            return;
        }
        yq.l(accessibilityNodeInfo);
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i = 0; i < childCount; i++) {
            try {
                rk1 = accessibilityNodeInfo.getChild(i);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (rk1 instanceof RK1) {
                rk1 = null;
            }
            d((AccessibilityNodeInfo) rk1, yq);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(MayaAccessibilityService mayaAccessibilityService, ArrayList arrayList, long j, CS cs) {
        C1004Jq1 c1004Jq1;
        int i;
        long j2;
        Boolean bool;
        boolean z;
        if (cs instanceof C1004Jq1) {
            c1004Jq1 = (C1004Jq1) cs;
            int i2 = c1004Jq1.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1004Jq1.T = i2 - Integer.MIN_VALUE;
                C1004Jq1 c1004Jq12 = c1004Jq1;
                Object obj = c1004Jq12.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1004Jq12.T;
                if (i != 0) {
                    LX2.c(obj);
                    C1108Kq1 c1108Kq1 = new C1108Kq1(mayaAccessibilityService, arrayList, j, null);
                    c1004Jq12.getClass();
                    c1004Jq12.Q = j;
                    c1004Jq12.T = 1;
                    obj = AbstractC6067nP2.e(j + 3000, c1108Kq1, c1004Jq12);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    j2 = j;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j2 = c1004Jq12.Q;
                    LX2.c(obj);
                }
                bool = (Boolean) obj;
                if (bool == null) {
                    z = bool.booleanValue();
                } else {
                    File file = W5.a;
                    W5.c("PATTERN gesture callback never came (" + j2 + "ms stroke)");
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }
        c1004Jq1 = new C1004Jq1(this, cs);
        C1004Jq1 c1004Jq122 = c1004Jq1;
        Object obj2 = c1004Jq122.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1004Jq122.T;
        if (i != 0) {
        }
        bool = (Boolean) obj2;
        if (bool == null) {
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x020f A[Catch: Exception -> 0x0223, TryCatch #0 {Exception -> 0x0223, blocks: (B:13:0x0205, B:15:0x020f, B:17:0x0216), top: B:12:0x0205 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0216 A[Catch: Exception -> 0x0223, TRY_LEAVE, TryCatch #0 {Exception -> 0x0223, blocks: (B:13:0x0205, B:15:0x020f, B:17:0x0216), top: B:12:0x0205 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum c(Context context, CS cs) {
        C1212Lq1 c1212Lq1;
        int i;
        C1315Mq1 c1315Mq1;
        MayaAccessibilityService mayaAccessibilityService;
        C0692Gq1 e;
        KeyguardManager keyguardManager;
        KeyguardManager keyguardManager2;
        Context context2 = context;
        if (cs instanceof C1212Lq1) {
            c1212Lq1 = (C1212Lq1) cs;
            int i2 = c1212Lq1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1212Lq1.U = i2 - Integer.MIN_VALUE;
                Object obj = c1212Lq1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1212Lq1.U;
                EnumC7262sC0 enumC7262sC0 = EnumC7262sC0.O;
                C0900Iq1 c0900Iq1 = C0900Iq1.a;
                if (i != 0) {
                    LX2.c(obj);
                    if (C0900Iq1.i(context) && c0900Iq1.a(context2) && c0900Iq1.k(context2) && c0900Iq1.f(context2)) {
                        if (c0900Iq1.j(context2)) {
                            return EnumC7262sC0.P;
                        }
                        C3707e c3707e = C3707e.a;
                        c1212Lq1.Q = this;
                        c1212Lq1.R = context2;
                        c1212Lq1.U = 1;
                        obj = C3707e.a.a(2500L, c1212Lq1);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c1315Mq1 = this;
                    }
                    return enumC7262sC0;
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        context2 = (Context) c1212Lq1.Q;
                        LX2.c(obj);
                        keyguardManager = null;
                        try {
                            Object systemService = context2.getSystemService("keyguard");
                            keyguardManager2 = !(systemService instanceof KeyguardManager) ? (KeyguardManager) systemService : keyguardManager;
                            if (keyguardManager2 != null) {
                                if (keyguardManager2.isKeyguardLocked()) {
                                    c0900Iq1.m(context2);
                                    return EnumC7262sC0.T;
                                }
                            }
                        } catch (Exception unused) {
                        }
                        c0900Iq1.n(context2);
                        W5.c("PATTERN unlocked");
                        return EnumC7262sC0.N;
                    }
                    context2 = (Context) c1212Lq1.Q;
                    LX2.c(obj);
                    keyguardManager = null;
                    if (((Boolean) obj).booleanValue()) {
                        W5.c("PATTERN gesture not delivered");
                        return EnumC7262sC0.S;
                    }
                    c1212Lq1.Q = context2;
                    c1212Lq1.U = 3;
                    if (AbstractC4040fJ2.d(900L, c1212Lq1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    Object systemService2 = context2.getSystemService("keyguard");
                    if (!(systemService2 instanceof KeyguardManager)) {
                    }
                    if (keyguardManager2 != null) {
                    }
                    c0900Iq1.n(context2);
                    W5.c("PATTERN unlocked");
                    return EnumC7262sC0.N;
                }
                context2 = c1212Lq1.R;
                c1315Mq1 = (C1315Mq1) c1212Lq1.Q;
                LX2.c(obj);
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService != null) {
                    return EnumC7262sC0.Q;
                }
                C1937Sq K = mayaAccessibilityService.K();
                boolean i3 = K.i();
                EnumC7262sC0 enumC7262sC02 = EnumC7262sC0.R;
                if (i3) {
                    return enumC7262sC02;
                }
                c1315Mq1.getClass();
                SharedPreferences r = c0900Iq1.r(context2);
                if (!(!((r == null || r.getBoolean("auto_grid", true)) ? false : true)) || (e = a(mayaAccessibilityService)) == null) {
                    e = c0900Iq1.e(context2);
                    if (!e.c()) {
                        e = null;
                    }
                } else {
                    File file = W5.a;
                    W5.c("PATTERN grid detected " + e);
                }
                if (e == null) {
                    return enumC7262sC02;
                }
                List o = c0900Iq1.o(context2);
                if (AbstractC8312wO2.c(o) == null) {
                    int g = K.g();
                    int f = K.f();
                    ArrayList arrayList = new ArrayList(UK.t(o, 10));
                    Iterator it = o.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Number) it.next()).intValue();
                        arrayList.add(new C0796Hq1(((((((intValue % 3) * 2) + 1) / 6.0f) * e.b()) + e.a) * g, ((((((intValue / 3) * 2) + 1) / 6.0f) * e.a()) + e.b) * f));
                    }
                    ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        C0796Hq1 c0796Hq1 = (C0796Hq1) it2.next();
                        arrayList2.add(new C1727Qp1(new Float(c0796Hq1.a), new Float(c0796Hq1.b)));
                    }
                    long i4 = BU2.i(Math.max(420L, Math.max(o.size() - 1, 1) * BU2.l(BU2.l(c0900Iq1.r(context2) != null ? r0.getInt("segment_ms", 150) : 150, 80, 400), 80, 400)), 6000L);
                    File file2 = W5.a;
                    int size = o.size();
                    StringBuilder sb = new StringBuilder("PATTERN draw ");
                    sb.append(size);
                    sb.append(" dots in ");
                    sb.append(i4);
                    AbstractC8195vw.y(sb, "ms");
                    c1212Lq1.Q = context2;
                    keyguardManager = null;
                    c1212Lq1.R = null;
                    c1212Lq1.U = 2;
                    obj = c1315Mq1.b(mayaAccessibilityService, arrayList2, i4, c1212Lq1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    if (((Boolean) obj).booleanValue()) {
                    }
                }
                return enumC7262sC0;
            }
        }
        c1212Lq1 = new C1212Lq1(this, cs);
        Object obj2 = c1212Lq1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1212Lq1.U;
        EnumC7262sC0 enumC7262sC03 = EnumC7262sC0.O;
        C0900Iq1 c0900Iq12 = C0900Iq1.a;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj2;
        if (mayaAccessibilityService != null) {
        }
    }
}
