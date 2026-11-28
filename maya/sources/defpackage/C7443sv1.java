package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: sv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7443sv1 {
    public static final C7443sv1 a = new Object();

    public static AccessibilityNodeInfo a(MayaAccessibilityService mayaAccessibilityService, int i) {
        List list = AbstractC2059Tu1.a;
        List m = TK.m(AbstractC4244g8.j("com.android.systemui:id/key", i), AbstractC4244g8.j("id/key", i));
        WT1 c = YT1.c(new C6694pv1(mayaAccessibilityService, null));
        while (c.hasNext()) {
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) c.next();
            String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
            if (viewIdResourceName != null && !m.isEmpty()) {
                Iterator it = m.iterator();
                while (it.hasNext()) {
                    if (AbstractC2396Xa2.m(viewIdResourceName, (String) it.next(), true)) {
                        return accessibilityNodeInfo;
                    }
                }
            }
        }
        WT1 c2 = YT1.c(new C6694pv1(mayaAccessibilityService, null));
        while (c2.hasNext()) {
            AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) c2.next();
            if (accessibilityNodeInfo2.isClickable()) {
                List list2 = AbstractC2059Tu1.a;
                mayaAccessibilityService.getClass();
                String A = MayaAccessibilityService.A(accessibilityNodeInfo2);
                if (i >= 0 && i < 10) {
                    String obj = AbstractC1564Pa2.s0(A).toString();
                    if (obj == null) {
                        obj = "";
                    }
                    if (obj.length() != 0 && Character.digit(obj.charAt(0), 10) == i && (obj.length() == 1 || AbstractC5857mZ2.c(obj.charAt(1)))) {
                        return accessibilityNodeInfo2;
                    }
                }
            }
        }
        return null;
    }

    public static boolean b(MayaAccessibilityService mayaAccessibilityService, AccessibilityNodeInfo accessibilityNodeInfo) {
        Object rk1;
        Object obj;
        Object rk12;
        try {
            accessibilityNodeInfo.refresh();
        } catch (Throwable unused) {
        }
        try {
            rk1 = Boolean.valueOf(accessibilityNodeInfo.performAction(16));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj2 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj2;
        }
        if (((Boolean) rk1).booleanValue()) {
            return true;
        }
        Iterator it = XT1.l(XT1.h(accessibilityNodeInfo, C5690lu1.X), 3).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((AccessibilityNodeInfo) obj).isClickable()) {
                break;
            }
        }
        AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
        if (accessibilityNodeInfo2 != null) {
            try {
                rk12 = Boolean.valueOf(accessibilityNodeInfo2.performAction(16));
            } catch (Throwable th2) {
                rk12 = new RK1(th2);
            }
            Object obj3 = Boolean.FALSE;
            if (rk12 instanceof RK1) {
                rk12 = obj3;
            }
            if (((Boolean) rk12).booleanValue()) {
                return true;
            }
        }
        return mayaAccessibilityService.W(accessibilityNodeInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01bc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0289 A[Catch: Exception -> 0x029d, TryCatch #0 {Exception -> 0x029d, blocks: (B:14:0x0281, B:16:0x0289, B:18:0x0290), top: B:13:0x0281 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0290 A[Catch: Exception -> 0x029d, TRY_LEAVE, TryCatch #0 {Exception -> 0x029d, blocks: (B:14:0x0281, B:16:0x0289, B:18:0x0290), top: B:13:0x0281 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01c7 A[Catch: Exception -> 0x02a6, TryCatch #1 {Exception -> 0x02a6, blocks: (B:33:0x01bf, B:35:0x01c7, B:37:0x01cd), top: B:32:0x01bf }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01cd A[Catch: Exception -> 0x02a6, TRY_LEAVE, TryCatch #1 {Exception -> 0x02a6, blocks: (B:33:0x01bf, B:35:0x01c7, B:37:0x01cd), top: B:32:0x01bf }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum c(Context context, CS cs) {
        C6944qv1 c6944qv1;
        int i;
        C7443sv1 c7443sv1;
        MayaAccessibilityService mayaAccessibilityService;
        Context context2;
        MayaAccessibilityService mayaAccessibilityService2;
        C7443sv1 c7443sv12;
        int i2;
        Iterator it;
        MayaAccessibilityService mayaAccessibilityService3;
        Context context3;
        KeyguardManager keyguardManager;
        AccessibilityNodeInfo accessibilityNodeInfo;
        KeyguardManager keyguardManager2;
        KeyguardManager keyguardManager3;
        Context context4 = context;
        if (cs instanceof C6944qv1) {
            c6944qv1 = (C6944qv1) cs;
            int i3 = c6944qv1.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c6944qv1.X = i3 - Integer.MIN_VALUE;
                Object obj = c6944qv1.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6944qv1.X;
                EnumC7262sC0 enumC7262sC0 = EnumC7262sC0.N;
                EnumC7262sC0 enumC7262sC02 = EnumC7262sC0.S;
                EnumC7262sC0 enumC7262sC03 = EnumC7262sC0.O;
                C0900Iq1 c0900Iq1 = C0900Iq1.a;
                if (i != 0) {
                    LX2.c(obj);
                    if (!C0900Iq1.i(context) || !c0900Iq1.a(context4) || !c0900Iq1.k(context4) || !c0900Iq1.g(context4)) {
                        return enumC7262sC03;
                    }
                    if (c0900Iq1.j(context4)) {
                        return EnumC7262sC0.P;
                    }
                    C3707e c3707e = C3707e.a;
                    c6944qv1.Q = this;
                    c6944qv1.R = context4;
                    c6944qv1.X = 1;
                    obj = C3707e.a.a(2500L, c6944qv1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c7443sv1 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            int i4 = c6944qv1.U;
                            it = c6944qv1.T;
                            MayaAccessibilityService mayaAccessibilityService4 = c6944qv1.S;
                            context2 = c6944qv1.R;
                            C7443sv1 c7443sv13 = (C7443sv1) c6944qv1.Q;
                            LX2.c(obj);
                            i2 = i4;
                            mayaAccessibilityService2 = mayaAccessibilityService4;
                            c7443sv12 = c7443sv13;
                            while (it.hasNext()) {
                                int i5 = i2 + 1;
                                int intValue = ((Number) it.next()).intValue();
                                c7443sv12.getClass();
                                AccessibilityNodeInfo a2 = a(mayaAccessibilityService2, intValue);
                                if (a2 == null) {
                                    File file = W5.a;
                                    W5.c("PIN key " + intValue + " not found at position " + i5 + " — aborting");
                                    return enumC7262sC02;
                                }
                                if (!b(mayaAccessibilityService2, a2)) {
                                    File file2 = W5.a;
                                    AbstractC8195vw.u("PIN key ", intValue, " would not press — aborting");
                                    return enumC7262sC02;
                                }
                                c6944qv1.Q = c7443sv12;
                                c6944qv1.R = context2;
                                c6944qv1.S = mayaAccessibilityService2;
                                c6944qv1.T = it;
                                c6944qv1.U = i5;
                                c6944qv1.X = 2;
                                if (AbstractC4040fJ2.d(90L, c6944qv1) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                i2 = i5;
                            }
                            c6944qv1.Q = c7443sv12;
                            c6944qv1.R = context2;
                            c6944qv1.S = mayaAccessibilityService2;
                            c6944qv1.T = null;
                            c6944qv1.X = 3;
                            if (AbstractC4040fJ2.d(600L, c6944qv1) != enumC7579tT) {
                                return enumC7579tT;
                            }
                            mayaAccessibilityService3 = mayaAccessibilityService2;
                            context3 = context2;
                            Object systemService = context3.getSystemService("keyguard");
                            if (!(systemService instanceof KeyguardManager)) {
                            }
                            if (keyguardManager != null) {
                            }
                            c0900Iq1.n(context3);
                            W5.c("PIN unlocked (auto-confirm)");
                            return enumC7262sC0;
                        }
                        if (i != 3) {
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            context3 = (Context) c6944qv1.Q;
                            LX2.c(obj);
                            keyguardManager2 = null;
                            try {
                                Object systemService2 = context3.getSystemService("keyguard");
                                keyguardManager3 = !(systemService2 instanceof KeyguardManager) ? (KeyguardManager) systemService2 : keyguardManager2;
                                if (keyguardManager3 != null) {
                                    if (keyguardManager3.isKeyguardLocked()) {
                                        c0900Iq1.m(context3);
                                        return EnumC7262sC0.T;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                            c0900Iq1.n(context3);
                            W5.c("PIN unlocked");
                            return enumC7262sC0;
                        }
                        MayaAccessibilityService mayaAccessibilityService5 = c6944qv1.S;
                        Context context5 = c6944qv1.R;
                        c7443sv12 = (C7443sv1) c6944qv1.Q;
                        LX2.c(obj);
                        mayaAccessibilityService3 = mayaAccessibilityService5;
                        context3 = context5;
                        try {
                            Object systemService3 = context3.getSystemService("keyguard");
                            keyguardManager = !(systemService3 instanceof KeyguardManager) ? (KeyguardManager) systemService3 : null;
                            if (keyguardManager != null) {
                                if (keyguardManager.isKeyguardLocked()) {
                                    c7443sv12.getClass();
                                    WT1 c = YT1.c(new C6694pv1(mayaAccessibilityService3, null));
                                    loop0: while (true) {
                                        if (!c.hasNext()) {
                                            WT1 c2 = YT1.c(new C6694pv1(mayaAccessibilityService3, null));
                                            while (true) {
                                                if (!c2.hasNext()) {
                                                    accessibilityNodeInfo = null;
                                                    break;
                                                }
                                                accessibilityNodeInfo = (AccessibilityNodeInfo) c2.next();
                                                if (accessibilityNodeInfo.isClickable()) {
                                                    List list = AbstractC2059Tu1.a;
                                                    mayaAccessibilityService3.getClass();
                                                    String obj2 = AbstractC1564Pa2.s0(MayaAccessibilityService.A(accessibilityNodeInfo)).toString();
                                                    String lowerCase = obj2 != null ? obj2.toLowerCase(Locale.ROOT) : null;
                                                    if (lowerCase == null) {
                                                        lowerCase = "";
                                                    }
                                                    if (lowerCase.length() > 0 && AbstractC2059Tu1.b.contains(lowerCase)) {
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            accessibilityNodeInfo = (AccessibilityNodeInfo) c.next();
                                            String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
                                            if (viewIdResourceName != null) {
                                                List list2 = AbstractC2059Tu1.a;
                                                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                                    Iterator it2 = list2.iterator();
                                                    while (it2.hasNext()) {
                                                        if (AbstractC2396Xa2.m(viewIdResourceName, (String) it2.next(), true)) {
                                                            break loop0;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (accessibilityNodeInfo == null) {
                                        W5.c("PIN entered but no confirm key found");
                                        return enumC7262sC02;
                                    }
                                    b(mayaAccessibilityService3, accessibilityNodeInfo);
                                    c6944qv1.Q = context3;
                                    keyguardManager2 = null;
                                    c6944qv1.R = null;
                                    c6944qv1.S = null;
                                    c6944qv1.X = 4;
                                    if (AbstractC4040fJ2.d(900L, c6944qv1) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    Object systemService22 = context3.getSystemService("keyguard");
                                    if (!(systemService22 instanceof KeyguardManager)) {
                                    }
                                    if (keyguardManager3 != null) {
                                    }
                                    c0900Iq1.n(context3);
                                    W5.c("PIN unlocked");
                                    return enumC7262sC0;
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        c0900Iq1.n(context3);
                        W5.c("PIN unlocked (auto-confirm)");
                        return enumC7262sC0;
                    }
                    context4 = c6944qv1.R;
                    c7443sv1 = (C7443sv1) c6944qv1.Q;
                    LX2.c(obj);
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService != null) {
                    return EnumC7262sC0.Q;
                }
                List list3 = AbstractC2059Tu1.a;
                String obj3 = AbstractC1564Pa2.s0(c0900Iq1.q(context4)).toString();
                ArrayList arrayList = new ArrayList(obj3.length());
                for (int i6 = 0; i6 < obj3.length(); i6++) {
                    arrayList.add(Integer.valueOf(Character.digit(obj3.charAt(i6), 10)));
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    Object next = it3.next();
                    int intValue2 = ((Number) next).intValue();
                    if (intValue2 >= 0 && intValue2 < 10) {
                        arrayList2.add(next);
                    }
                }
                if (arrayList2.size() < 4) {
                    return enumC7262sC03;
                }
                c7443sv1.getClass();
                if (a(mayaAccessibilityService, 1) == null) {
                    W5.c("PIN pad not on screen");
                    return EnumC7262sC0.R;
                }
                File file3 = W5.a;
                W5.c("PIN typing " + arrayList2.size() + " digits");
                context2 = context4;
                mayaAccessibilityService2 = mayaAccessibilityService;
                c7443sv12 = c7443sv1;
                i2 = 0;
                it = arrayList2.iterator();
                while (it.hasNext()) {
                }
                c6944qv1.Q = c7443sv12;
                c6944qv1.R = context2;
                c6944qv1.S = mayaAccessibilityService2;
                c6944qv1.T = null;
                c6944qv1.X = 3;
                if (AbstractC4040fJ2.d(600L, c6944qv1) != enumC7579tT) {
                }
            }
        }
        c6944qv1 = new C6944qv1(this, cs);
        Object obj4 = c6944qv1.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6944qv1.X;
        EnumC7262sC0 enumC7262sC04 = EnumC7262sC0.N;
        EnumC7262sC0 enumC7262sC022 = EnumC7262sC0.S;
        EnumC7262sC0 enumC7262sC032 = EnumC7262sC0.O;
        C0900Iq1 c0900Iq12 = C0900Iq1.a;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj4;
        if (mayaAccessibilityService != null) {
        }
    }
}
