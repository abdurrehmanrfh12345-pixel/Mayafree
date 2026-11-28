package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: Sd2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1888Sd2 {
    public static final C1888Sd2 a = new Object();
    public static final C4625he1 b = SN2.a();

    public static final Object a(MayaAccessibilityService mayaAccessibilityService, DS ds) {
        Object rk1;
        if (Build.VERSION.SDK_INT >= 31) {
            mayaAccessibilityService.performGlobalAction(15);
        } else {
            try {
                List<AccessibilityWindowInfo> windows = mayaAccessibilityService.getWindows();
                boolean z = false;
                if (!windows.isEmpty()) {
                    Iterator<T> it = windows.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        AccessibilityWindowInfo accessibilityWindowInfo = (AccessibilityWindowInfo) it.next();
                        if (accessibilityWindowInfo.getType() == 3 && accessibilityWindowInfo.isFocused()) {
                            z = true;
                            break;
                        }
                    }
                }
                rk1 = Boolean.valueOf(z);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            Object obj = Boolean.FALSE;
            if (rk1 instanceof RK1) {
                rk1 = obj;
            }
            if (((Boolean) rk1).booleanValue()) {
                mayaAccessibilityService.performGlobalAction(1);
            }
        }
        Object d = AbstractC4040fJ2.d(250L, ds);
        return d == EnumC7579tT.N ? d : C0589Fq2.a;
    }

    public static final boolean b(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo.isCheckable()) {
            return true;
        }
        CharSequence className = accessibilityNodeInfo.getClassName();
        String obj = className != null ? className.toString() : null;
        if (obj == null) {
            obj = "";
        }
        return AbstractC2396Xa2.m(obj, "Switch", false) || AbstractC2396Xa2.m(obj, "SwitchCompat", false) || AbstractC2396Xa2.m(obj, "ToggleButton", false) || AbstractC2396Xa2.m(obj, "CheckBox", false) || AbstractC2396Xa2.m(obj, "RadioButton", false);
    }

    public static final GX1 c(AccessibilityNodeInfo accessibilityNodeInfo) {
        C1937Sq e = MayaAccessibilityService.e(accessibilityNodeInfo);
        if (e != null) {
            return new GX1(e.a, e.b, e.c, e.d);
        }
        return null;
    }

    public static final boolean d(Context context, C3623de2 c3623de2) {
        Object rk1;
        try {
            context.startActivity((c3623de2.d.length() > 0 ? new Intent("android.intent.action.MAIN").setClassName(c3623de2.c, c3623de2.d) : new Intent(c3623de2.b)).addFlags(268435456));
            rk1 = C0589Fq2.a;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return !(rk1 instanceof RK1);
    }

    public static EnumC3372ce2 f(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null || !accessibilityNodeInfo.isCheckable()) {
            return EnumC3372ce2.P;
        }
        Boolean valueOf = Boolean.valueOf(accessibilityNodeInfo.isChecked());
        if (valueOf.equals(Boolean.TRUE)) {
            return EnumC3372ce2.N;
        }
        if (valueOf.equals(Boolean.FALSE)) {
            return EnumC3372ce2.O;
        }
        throw new RuntimeException();
    }

    public static void g(AccessibilityNodeInfo accessibilityNodeInfo, ArrayList arrayList) {
        Object rk1;
        if (accessibilityNodeInfo == null) {
            return;
        }
        arrayList.add(accessibilityNodeInfo);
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
            g((AccessibilityNodeInfo) rk1, arrayList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Context context, HX1 hx1, boolean z, String str, CS cs) {
        C1784Rd2 c1784Rd2;
        EnumC7579tT enumC7579tT;
        int i;
        C4625he1 c4625he1;
        InterfaceC3872ee1 interfaceC3872ee1;
        Object h;
        try {
            if (cs instanceof C1784Rd2) {
                c1784Rd2 = (C1784Rd2) cs;
                int i2 = c1784Rd2.X;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c1784Rd2.X = i2 - Integer.MIN_VALUE;
                    Object obj = c1784Rd2.V;
                    enumC7579tT = EnumC7579tT.N;
                    i = c1784Rd2.X;
                    if (i != 0) {
                        LX2.c(obj);
                        c1784Rd2.Q = context;
                        c1784Rd2.R = hx1;
                        c1784Rd2.S = str;
                        c4625he1 = b;
                        c1784Rd2.T = c4625he1;
                        c1784Rd2.U = z;
                        c1784Rd2.X = 1;
                        if (c4625he1.d(c1784Rd2, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC3872ee1 = (InterfaceC3872ee1) c1784Rd2.Q;
                            try {
                                LX2.c(obj);
                                AbstractC2871ae2 abstractC2871ae2 = (AbstractC2871ae2) obj;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                return abstractC2871ae2;
                            } catch (Throwable th) {
                                th = th;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                throw th;
                            }
                        }
                        z = c1784Rd2.U;
                        C4625he1 c4625he12 = c1784Rd2.T;
                        str = c1784Rd2.S;
                        hx1 = c1784Rd2.R;
                        Context context2 = (Context) c1784Rd2.Q;
                        LX2.c(obj);
                        c4625he1 = c4625he12;
                        context = context2;
                    }
                    C1680Qd2 c1680Qd2 = new C1680Qd2(context.getApplicationContext(), hx1, z, str);
                    c1784Rd2.Q = c4625he1;
                    c1784Rd2.R = null;
                    c1784Rd2.S = null;
                    c1784Rd2.T = null;
                    c1784Rd2.X = 2;
                    h = c1680Qd2.h(c1784Rd2);
                    if (h != enumC7579tT) {
                        return enumC7579tT;
                    }
                    C4625he1 c4625he13 = c4625he1;
                    obj = h;
                    interfaceC3872ee1 = c4625he13;
                    AbstractC2871ae2 abstractC2871ae22 = (AbstractC2871ae2) obj;
                    ((C4625he1) interfaceC3872ee1).f(null);
                    return abstractC2871ae22;
                }
            }
            C1680Qd2 c1680Qd22 = new C1680Qd2(context.getApplicationContext(), hx1, z, str);
            c1784Rd2.Q = c4625he1;
            c1784Rd2.R = null;
            c1784Rd2.S = null;
            c1784Rd2.T = null;
            c1784Rd2.X = 2;
            h = c1680Qd22.h(c1784Rd2);
            if (h != enumC7579tT) {
            }
        } catch (Throwable th2) {
            th = th2;
            interfaceC3872ee1 = c4625he1;
            ((C4625he1) interfaceC3872ee1).f(null);
            throw th;
        }
        c1784Rd2 = new C1784Rd2(this, cs);
        Object obj2 = c1784Rd2.V;
        enumC7579tT = EnumC7579tT.N;
        i = c1784Rd2.X;
        if (i != 0) {
        }
    }
}
