package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: uG2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7780uG2 {
    public static final C7780uG2 a = new Object();
    public static final Set b = AbstractC7835uU1.h("com.google.android.youtube", "com.google.android.apps.youtube.music");
    public static final AS c = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.a));
    public static volatile F82 d;
    public static volatile F82 e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(InterfaceC7329sT interfaceC7329sT, CS cs) {
        C6781qG2 c6781qG2;
        int i;
        long currentTimeMillis;
        Object rk1;
        AccessibilityNodeInfo accessibilityNodeInfo;
        Object rk12;
        AccessibilityNodeInfo rootInActiveWindow;
        Object obj;
        C7780uG2 c7780uG2 = a;
        if (cs instanceof C6781qG2) {
            C6781qG2 c6781qG22 = (C6781qG2) cs;
            int i2 = c6781qG22.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6781qG22.U = i2 - Integer.MIN_VALUE;
                c6781qG2 = c6781qG22;
                Object obj2 = c6781qG2.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6781qG2.U;
                if (i != 0) {
                    LX2.c(obj2);
                    currentTimeMillis = System.currentTimeMillis();
                } else {
                    if (i != 1 && i != 2 && i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    currentTimeMillis = c6781qG2.S;
                    interfaceC7329sT = c6781qG2.R;
                    c7780uG2 = c6781qG2.Q;
                    LX2.c(obj2);
                }
                while (AbstractC5815mP0.d(interfaceC7329sT)) {
                    c7780uG2.getClass();
                    List list = AbstractC1031Jx0.a;
                    if (!AbstractC1031Jx0.m((EnumC5732m41) MayaForegroundService.G5.N.getValue())) {
                        synchronized (c7780uG2) {
                            if (d == interfaceC7329sT.i().P(C1779Rc1.S)) {
                                d = null;
                            }
                        }
                        W5.c("YT ad skipper stopped: Maya is off");
                        return C0589Fq2.a;
                    }
                    C3707e c3707e = C3707e.a;
                    MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
                    MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
                    String k = mayaAccessibilityService2 != null ? mayaAccessibilityService2.k() : null;
                    if (mayaAccessibilityService2 != null && SK.D(b, k)) {
                        currentTimeMillis = System.currentTimeMillis();
                        try {
                            rootInActiveWindow = mayaAccessibilityService2.getRootInActiveWindow();
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        if (rootInActiveWindow != null) {
                            List<AccessibilityNodeInfo> findAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId(k + ":id/skip_ad_button");
                            if (findAccessibilityNodeInfosByViewId != null) {
                                Iterator<T> it = findAccessibilityNodeInfosByViewId.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        obj = null;
                                        break;
                                    }
                                    obj = it.next();
                                    AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                                    if (accessibilityNodeInfo2.isClickable() && mayaAccessibilityService2.y(accessibilityNodeInfo2)) {
                                        break;
                                    }
                                }
                                rk1 = (AccessibilityNodeInfo) obj;
                                accessibilityNodeInfo = (AccessibilityNodeInfo) (rk1 instanceof RK1 ? null : rk1);
                                if (accessibilityNodeInfo == null) {
                                    try {
                                        rk12 = Boolean.valueOf(mayaAccessibilityService2.h(accessibilityNodeInfo));
                                    } catch (Throwable th2) {
                                        rk12 = new RK1(th2);
                                    }
                                    Object obj3 = Boolean.FALSE;
                                    if (rk12 instanceof RK1) {
                                        rk12 = obj3;
                                    }
                                    boolean booleanValue = ((Boolean) rk12).booleanValue();
                                    File file = W5.a;
                                    AT0.l("YT ad skip pressed ok=", booleanValue);
                                    c6781qG2.Q = c7780uG2;
                                    c6781qG2.R = interfaceC7329sT;
                                    c6781qG2.S = currentTimeMillis;
                                    c6781qG2.U = 2;
                                    if (AbstractC4040fJ2.d(1500L, c6781qG2) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                } else {
                                    c6781qG2.Q = c7780uG2;
                                    c6781qG2.R = interfaceC7329sT;
                                    c6781qG2.S = currentTimeMillis;
                                    c6781qG2.U = 3;
                                    if (AbstractC4040fJ2.d(500L, c6781qG2) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                }
                            }
                        }
                        rk1 = null;
                        accessibilityNodeInfo = (AccessibilityNodeInfo) (rk1 instanceof RK1 ? null : rk1);
                        if (accessibilityNodeInfo == null) {
                        }
                    } else {
                        if (System.currentTimeMillis() - currentTimeMillis > 60000) {
                            synchronized (c7780uG2) {
                                if (d == interfaceC7329sT.i().P(C1779Rc1.S)) {
                                    d = null;
                                }
                            }
                            W5.c("YT ad skipper stopped: YouTube away");
                            return C0589Fq2.a;
                        }
                        c6781qG2.Q = c7780uG2;
                        c6781qG2.R = interfaceC7329sT;
                        c6781qG2.S = currentTimeMillis;
                        c6781qG2.U = 1;
                        if (AbstractC4040fJ2.d(2000L, c6781qG2) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                }
                return C0589Fq2.a;
            }
        }
        c6781qG2 = new DS(cs);
        Object obj22 = c6781qG2.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6781qG2.U;
        if (i != 0) {
        }
        while (AbstractC5815mP0.d(interfaceC7329sT)) {
        }
        return C0589Fq2.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0011 A[Catch: all -> 0x003b, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0006, B:9:0x0011, B:12:0x0024), top: B:2:0x0001 }] */
    /* JADX WARN: Type inference failed for: r2v2, types: [vd2, Jf0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void b() {
        boolean z;
        F82 f82 = d;
        if (f82 != null) {
            z = true;
            if (f82.c()) {
                if (!z) {
                    List list = AbstractC1031Jx0.a;
                    if (AbstractC1031Jx0.m((EnumC5732m41) MayaForegroundService.G5.N.getValue())) {
                        d = KX2.d(c, null, 0, new AbstractC8122vd2(2, null), 3);
                        W5.c("YT ad skipper started");
                        return;
                    }
                }
            }
        }
        z = false;
        if (!z) {
        }
    }
}
