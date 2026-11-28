package com.getmaya.android.automation;

import android.R;
import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import defpackage.AbstractC1564Pa2;
import defpackage.AbstractC2396Xa2;
import defpackage.AbstractC4040fJ2;
import defpackage.AbstractC4244g8;
import defpackage.AbstractC4797iK2;
import defpackage.AbstractC5543lJ2;
import defpackage.AbstractC6467p03;
import defpackage.AbstractC7381sg;
import defpackage.AbstractC8122vd2;
import defpackage.C0021Ae2;
import defpackage.C1446Nx0;
import defpackage.C1477Of;
import defpackage.C1727Qp1;
import defpackage.C1865Ry;
import defpackage.C1937Sq;
import defpackage.C2177Uy;
import defpackage.C4634hg2;
import defpackage.C4696hw0;
import defpackage.C4831iT0;
import defpackage.C5080jT0;
import defpackage.C5331kT0;
import defpackage.C5581lT0;
import defpackage.C5831mT0;
import defpackage.C6331oT0;
import defpackage.C6581pT0;
import defpackage.C6831qT0;
import defpackage.C7294sK0;
import defpackage.C7330sT0;
import defpackage.C7580tT0;
import defpackage.C7780uG2;
import defpackage.C7830uT0;
import defpackage.C8080vT0;
import defpackage.C8307wN1;
import defpackage.C8330wT0;
import defpackage.C8580xT0;
import defpackage.C8830yT0;
import defpackage.C9135zh;
import defpackage.CS;
import defpackage.DE1;
import defpackage.DS;
import defpackage.EnumC3921eq2;
import defpackage.EnumC7579tT;
import defpackage.F82;
import defpackage.FU2;
import defpackage.H30;
import defpackage.InterfaceC0439Ef0;
import defpackage.InterfaceC0543Ff0;
import defpackage.KG1;
import defpackage.KL;
import defpackage.KX2;
import defpackage.LX2;
import defpackage.M30;
import defpackage.PG1;
import defpackage.RK1;
import defpackage.RO1;
import defpackage.RunnableC3631dg2;
import defpackage.RunnableC3881eg2;
import defpackage.SG1;
import defpackage.SK;
import defpackage.TX2;
import defpackage.UG1;
import defpackage.UK;
import defpackage.UX2;
import defpackage.W5;
import defpackage.XO;
import defpackage.YP1;
import defpackage.ZR0;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b"}, d2 = {"Lcom/getmaya/android/automation/MayaAccessibilityService;", "Landroid/accessibilityservice/AccessibilityService;", "<init>", "()V", "iT0", "jT0", "kT0", "lT0", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class MayaAccessibilityService extends AccessibilityService {
    public static volatile MayaAccessibilityService U;
    public static volatile String V;
    public static final CopyOnWriteArrayList W = new CopyOnWriteArrayList();
    public volatile boolean Q;
    public volatile long S;
    public final C0021Ae2 N = new C0021Ae2(C7294sK0.b0);
    public final C0021Ae2 O = new C0021Ae2(new C1477Of(this, 3));
    public final C9135zh P = new C9135zh(1);
    public volatile Set R = M30.N;
    public final C0021Ae2 T = new C0021Ae2(new C1477Of(this, 2));

    public static String A(AccessibilityNodeInfo accessibilityNodeInfo) {
        String obj;
        String obj2;
        String obj3;
        String obj4;
        if (accessibilityNodeInfo == null) {
            return "(no label)";
        }
        CharSequence text = accessibilityNodeInfo.getText();
        String str = null;
        if (text != null && (obj3 = text.toString()) != null && (obj4 = AbstractC1564Pa2.s0(obj3).toString()) != null) {
            if (obj4.length() == 0) {
                obj4 = null;
            }
            if (obj4 != null) {
                return obj4;
            }
        }
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        if (contentDescription != null && (obj = contentDescription.toString()) != null && (obj2 = AbstractC1564Pa2.s0(obj).toString()) != null && obj2.length() != 0) {
            str = obj2;
        }
        return str == null ? "(no label)" : str;
    }

    public static String C(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        String str;
        String obj;
        if (accessibilityNodeInfo == null) {
            return null;
        }
        try {
            z = accessibilityNodeInfo.refresh();
        } catch (Exception unused) {
            z = false;
        }
        if (!z) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(accessibilityNodeInfo.isChecked());
        sb.append('|');
        sb.append(accessibilityNodeInfo.isSelected());
        sb.append('|');
        sb.append(accessibilityNodeInfo.isFocused());
        sb.append('|');
        sb.append(accessibilityNodeInfo.isEnabled());
        sb.append('|');
        CharSequence text = accessibilityNodeInfo.getText();
        if (text == null || (obj = text.toString()) == null || (str = AbstractC1564Pa2.s0(obj).toString()) == null) {
            str = "-";
        }
        sb.append(str);
        return sb.toString();
    }

    public static final void G(UG1 ug1, StringBuilder sb, CharSequence charSequence) {
        String obj;
        String obj2 = (charSequence == null || (obj = charSequence.toString()) == null) ? null : AbstractC1564Pa2.s0(obj).toString();
        if (obj2 == null) {
            obj2 = "";
        }
        if (obj2.length() == 0 || obj2.equals(ug1.N)) {
            return;
        }
        ug1.N = obj2;
        sb.append(obj2);
        sb.append('\n');
    }

    public static final void H(SG1 sg1, MayaAccessibilityService mayaAccessibilityService, SG1 sg12, UG1 ug1, StringBuilder sb, AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null) {
            return;
        }
        sg1.N++;
        if (mayaAccessibilityService.y(accessibilityNodeInfo)) {
            sg12.N++;
            CharSequence text = accessibilityNodeInfo.getText();
            G(ug1, sb, (text == null || text.length() == 0) ? accessibilityNodeInfo.getContentDescription() : accessibilityNodeInfo.getText());
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i = 0; i < childCount; i++) {
            H(sg1, mayaAccessibilityService, sg12, ug1, sb, accessibilityNodeInfo.getChild(i));
        }
    }

    public static final void M(SG1 sg1, MayaAccessibilityService mayaAccessibilityService, StringBuilder sb, AccessibilityNodeInfo accessibilityNodeInfo) {
        String obj;
        String obj2;
        if (accessibilityNodeInfo != null && sg1.N <= 400) {
            CharSequence text = accessibilityNodeInfo.getText();
            String str = null;
            String obj3 = (text == null || (obj2 = text.toString()) == null) ? null : AbstractC1564Pa2.s0(obj2).toString();
            if (obj3 == null) {
                obj3 = "";
            }
            CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
            if (contentDescription != null && (obj = contentDescription.toString()) != null) {
                str = AbstractC1564Pa2.s0(obj).toString();
            }
            String str2 = str != null ? str : "";
            if ((obj3.length() > 0 || str2.length() > 0) && mayaAccessibilityService.y(accessibilityNodeInfo)) {
                Rect rect = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect);
                sb.append(obj3);
                sb.append('|');
                sb.append(str2);
                sb.append('|');
                sb.append(rect.left);
                sb.append(',');
                sb.append(rect.top);
                sb.append(';');
                sg1.N++;
            }
            int childCount = accessibilityNodeInfo.getChildCount();
            for (int i = 0; i < childCount; i++) {
                M(sg1, mayaAccessibilityService, sb, accessibilityNodeInfo.getChild(i));
            }
        }
    }

    public static Object N(MayaAccessibilityService mayaAccessibilityService, DS ds) {
        mayaAccessibilityService.getClass();
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        C1865Ry c1865Ry = new C1865Ry(1, UX2.b(ds));
        c1865Ry.w();
        try {
            mayaAccessibilityService.takeScreenshot(0, (ExecutorService) mayaAccessibilityService.N.getValue(), new C6831qT0(c1865Ry, 70));
        } catch (Exception unused) {
            if (c1865Ry.c()) {
                c1865Ry.k(null);
            }
        }
        return c1865Ry.u();
    }

    public static boolean Q(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        if (accessibilityNodeInfo == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", str);
        accessibilityNodeInfo.performAction(1);
        return accessibilityNodeInfo.performAction(2097152, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0062 -> B:10:0x0065). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object V(long j, MayaAccessibilityService mayaAccessibilityService, String str, AccessibilityNodeInfo accessibilityNodeInfo, String str2, CS cs) {
        C8330wT0 c8330wT0;
        int i;
        long currentTimeMillis;
        if (cs instanceof C8330wT0) {
            C8330wT0 c8330wT02 = (C8330wT0) cs;
            int i2 = c8330wT02.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8330wT02.W = i2 - Integer.MIN_VALUE;
                c8330wT0 = c8330wT02;
                Object obj = c8330wT0.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8330wT0.W;
                if (i != 0) {
                    LX2.c(obj);
                    currentTimeMillis = System.currentTimeMillis() + j;
                    if (System.currentTimeMillis() < currentTimeMillis) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    currentTimeMillis = c8330wT0.U;
                    String str3 = c8330wT0.T;
                    AccessibilityNodeInfo accessibilityNodeInfo2 = c8330wT0.S;
                    String str4 = c8330wT0.R;
                    MayaAccessibilityService mayaAccessibilityService2 = c8330wT0.Q;
                    LX2.c(obj);
                    str2 = str3;
                    mayaAccessibilityService = mayaAccessibilityService2;
                    accessibilityNodeInfo = accessibilityNodeInfo2;
                    str = str4;
                    if (!mayaAccessibilityService.L().equals(str)) {
                        String C = C(accessibilityNodeInfo);
                        if (C == null || !C.equals(str2)) {
                            return Boolean.TRUE;
                        }
                        if (System.currentTimeMillis() < currentTimeMillis) {
                            return Boolean.FALSE;
                        }
                        c8330wT0.Q = mayaAccessibilityService;
                        c8330wT0.R = str;
                        c8330wT0.S = accessibilityNodeInfo;
                        c8330wT0.T = str2;
                        c8330wT0.U = currentTimeMillis;
                        c8330wT0.W = 1;
                        if (AbstractC4040fJ2.d(120L, c8330wT0) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        if (!mayaAccessibilityService.L().equals(str)) {
                            return Boolean.TRUE;
                        }
                    }
                }
            }
        }
        c8330wT0 = new DS(cs);
        Object obj2 = c8330wT0.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8330wT0.W;
        if (i != 0) {
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, SG1] */
    public static int X(MayaAccessibilityService mayaAccessibilityService) {
        mayaAccessibilityService.getClass();
        ?? obj = new Object();
        try {
            Y(obj, 64, mayaAccessibilityService.getRootInActiveWindow());
        } catch (Throwable unused) {
        }
        return obj.N;
    }

    public static final void Y(SG1 sg1, int i, AccessibilityNodeInfo accessibilityNodeInfo) {
        int i2;
        if (accessibilityNodeInfo != null && (i2 = sg1.N) < i) {
            sg1.N = i2 + 1;
            int childCount = accessibilityNodeInfo.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                Y(sg1, i, accessibilityNodeInfo.getChild(i3));
            }
        }
    }

    public static final boolean a(MayaAccessibilityService mayaAccessibilityService, AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence contentDescription;
        mayaAccessibilityService.getClass();
        CharSequence text = accessibilityNodeInfo.getText();
        return ((text == null || AbstractC2396Xa2.p(text)) && ((contentDescription = accessibilityNodeInfo.getContentDescription()) == null || AbstractC2396Xa2.p(contentDescription))) ? false : true;
    }

    public static Rect d(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null) {
            return null;
        }
        Rect rect = new Rect();
        accessibilityNodeInfo.getBoundsInScreen(rect);
        return rect;
    }

    public static C1937Sq e(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null) {
            return null;
        }
        Rect rect = new Rect();
        accessibilityNodeInfo.getBoundsInScreen(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return null;
        }
        return new C1937Sq(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static final void j(InterfaceC0543Ff0 interfaceC0543Ff0, ArrayList arrayList, AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null) {
            return;
        }
        if (((Boolean) interfaceC0543Ff0.l(accessibilityNodeInfo)).booleanValue()) {
            arrayList.add(accessibilityNodeInfo);
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i = 0; i < childCount; i++) {
            j(interfaceC0543Ff0, arrayList, accessibilityNodeInfo.getChild(i));
        }
    }

    public static final void p(UG1 ug1, String str, MayaAccessibilityService mayaAccessibilityService, UG1 ug12, UG1 ug13, UG1 ug14, AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean equalsIgnoreCase;
        String obj;
        if (accessibilityNodeInfo != null && ug1.N == null) {
            CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
            String obj2 = (contentDescription == null || (obj = contentDescription.toString()) == null) ? null : AbstractC1564Pa2.s0(obj).toString();
            if (obj2 != null && ((equalsIgnoreCase = obj2.equalsIgnoreCase(str)) || AbstractC1564Pa2.x(obj2, str, true))) {
                boolean y = mayaAccessibilityService.y(accessibilityNodeInfo);
                if (equalsIgnoreCase && y) {
                    ug1.N = accessibilityNodeInfo;
                    return;
                }
                if (equalsIgnoreCase) {
                    if (ug12.N == null) {
                        ug12.N = accessibilityNodeInfo;
                    }
                } else if (y) {
                    if (ug13.N == null) {
                        ug13.N = accessibilityNodeInfo;
                    }
                } else if (ug14.N == null) {
                    ug14.N = accessibilityNodeInfo;
                }
            }
            int childCount = accessibilityNodeInfo.getChildCount();
            for (int i = 0; i < childCount; i++) {
                p(ug1, str, mayaAccessibilityService, ug12, ug13, ug14, accessibilityNodeInfo.getChild(i));
            }
        }
    }

    public static String u(AccessibilityNodeInfo accessibilityNodeInfo) {
        String viewIdResourceName;
        String obj;
        if (accessibilityNodeInfo == null || (viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName()) == null || (obj = AbstractC1564Pa2.s0(AbstractC1564Pa2.j0(viewIdResourceName, '/', viewIdResourceName)).toString()) == null || obj.length() <= 0 || obj.equals("0")) {
            return null;
        }
        return obj;
    }

    public static boolean v(AccessibilityNodeInfo accessibilityNodeInfo) {
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction;
        Object rk1;
        if (accessibilityNodeInfo == null || Build.VERSION.SDK_INT < 30) {
            return false;
        }
        accessibilityAction = AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER;
        if (!w(accessibilityNodeInfo, accessibilityAction)) {
            try {
                accessibilityNodeInfo.performAction(1);
            } catch (Throwable unused) {
            }
            if (!w(accessibilityNodeInfo, accessibilityAction)) {
                return false;
            }
        }
        try {
            rk1 = Boolean.valueOf(accessibilityNodeInfo.performAction(accessibilityAction.getId()));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return ((Boolean) rk1).booleanValue();
    }

    public static final boolean w(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityNodeInfo.AccessibilityAction accessibilityAction) {
        Object rk1;
        try {
            accessibilityNodeInfo.refresh();
            List<AccessibilityNodeInfo.AccessibilityAction> actionList = accessibilityNodeInfo.getActionList();
            boolean z = false;
            if (!actionList.isEmpty()) {
                Iterator<T> it = actionList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((AccessibilityNodeInfo.AccessibilityAction) it.next()).getId() == accessibilityAction.getId()) {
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
        return ((Boolean) rk1).booleanValue();
    }

    public final void B(AccessibilityNodeInfo accessibilityNodeInfo) {
        C1937Sq e;
        if (XO.l && (e = e(accessibilityNodeInfo)) != null) {
            C1937Sq a = e.a(K());
            if (a.i()) {
                return;
            }
            C4634hg2 c4634hg2 = (C4634hg2) this.O.getValue();
            float d = a.d();
            float e2 = a.e();
            if (XO.l) {
                c4634hg2.b.post(new RunnableC3881eg2(c4634hg2, d, e2));
            } else {
                c4634hg2.getClass();
            }
        }
    }

    public final List D(List list) {
        if (list == null) {
            return H30.N;
        }
        if (list.size() <= 1) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (y((AccessibilityNodeInfo) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList.isEmpty() ? list : arrayList;
    }

    public final ArrayList E(String str, boolean z) {
        ArrayList arrayList = new ArrayList();
        Iterator it = i(new C1446Nx0(this, 1)).iterator();
        while (it.hasNext()) {
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) it.next();
            if (!z || y(accessibilityNodeInfo)) {
                C2177Uy f = f(accessibilityNodeInfo, arrayList.size());
                if (f != null) {
                    arrayList.add(new C4831iT0(accessibilityNodeInfo, f));
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C4831iT0) it2.next()).b);
        }
        List d = AbstractC5543lJ2.d(str, arrayList2);
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = d.iterator();
        while (it3.hasNext()) {
            C4831iT0 c4831iT0 = (C4831iT0) SK.N(((RO1) it3.next()).a.a, arrayList);
            if (c4831iT0 != null) {
                arrayList3.add(c4831iT0);
            }
        }
        return arrayList3;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, SG1] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, SG1] */
    public final C5080jT0 F() {
        StringBuilder sb = new StringBuilder();
        ?? obj = new Object();
        ?? obj2 = new Object();
        ?? obj3 = new Object();
        obj3.N = "";
        H(obj2, this, obj, obj3, sb, getRootInActiveWindow());
        return new C5080jT0(AbstractC4244g8.l(sb), obj.N, obj2.N);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
    
        if (r6.isEditable() != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean I(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        boolean z;
        if (accessibilityNodeInfo != null) {
            try {
                z = accessibilityNodeInfo.refresh();
            } catch (Exception unused) {
                z = false;
            }
            if (z) {
                CharSequence text = accessibilityNodeInfo.getText();
                String obj = text != null ? text.toString() : null;
                if (obj == null) {
                    obj = "";
                }
                if (AbstractC4797iK2.b(obj, str, accessibilityNodeInfo.isPassword())) {
                    return true;
                }
            }
        }
        try {
            AccessibilityNodeInfo rootInActiveWindow = getRootInActiveWindow();
            if (rootInActiveWindow != null && (r6 = rootInActiveWindow.findFocus(1)) != null) {
            }
        } catch (Exception unused2) {
        }
        AccessibilityNodeInfo accessibilityNodeInfo2 = null;
        if (accessibilityNodeInfo2 == null) {
            accessibilityNodeInfo2 = r();
        }
        if (accessibilityNodeInfo2 == null) {
            return false;
        }
        CharSequence text2 = accessibilityNodeInfo2.getText();
        String obj2 = text2 != null ? text2.toString() : null;
        return AbstractC4797iK2.b(obj2 != null ? obj2 : "", str, accessibilityNodeInfo2.isPassword());
    }

    public final String J() {
        CharSequence packageName;
        try {
            AccessibilityNodeInfo rootInActiveWindow = getRootInActiveWindow();
            if (rootInActiveWindow == null || (packageName = rootInActiveWindow.getPackageName()) == null) {
                return null;
            }
            return packageName.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public final C1937Sq K() {
        Point p = FU2.p(this);
        return new C1937Sq(0, 0, p.x, p.y);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, SG1] */
    public final String L() {
        StringBuilder sb = new StringBuilder();
        M(new Object(), this, sb, getRootInActiveWindow());
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x0169, code lost:
    
        if (r10 >= r0) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x032c, code lost:
    
        if (r5 == null) goto L186;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x03fc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Type inference failed for: r15v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v8, types: [RK1] */
    /* JADX WARN: Type inference failed for: r15v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object O(boolean z, boolean z2, Float f, CS cs) {
        C7330sT0 c7330sT0;
        Object obj;
        int i;
        C1937Sq K;
        int i2;
        Object next;
        YP1 yp1;
        C5581lT0 c5581lT0;
        String str;
        String L;
        int i3;
        int i4;
        MayaAccessibilityService mayaAccessibilityService;
        Float f2;
        Object rk1;
        String str2;
        AccessibilityNodeInfo accessibilityNodeInfo;
        String obj2;
        Object obj3;
        C1937Sq e;
        ?? rk12;
        Object rk13;
        C1937Sq c1937Sq;
        int i5;
        int i6;
        Iterator it;
        boolean z3;
        float d;
        float e2;
        float g;
        float f3;
        long j;
        String str3;
        YP1 yp12;
        C1937Sq c1937Sq2;
        int i7;
        boolean z4 = z;
        boolean z5 = z2;
        int i8 = 1;
        if (cs instanceof C7330sT0) {
            c7330sT0 = (C7330sT0) cs;
            int i9 = c7330sT0.a0;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c7330sT0.a0 = i9 - Integer.MIN_VALUE;
                obj = c7330sT0.Y;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7330sT0.a0;
                if (i != 0) {
                    LX2.c(obj);
                    K = K();
                    C1937Sq K2 = K();
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = i(ZR0.W).iterator();
                    while (it2.hasNext()) {
                        AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) it2.next();
                        if (y(accessibilityNodeInfo2) && (e = e(accessibilityNodeInfo2)) != null) {
                            C1937Sq a = e.a(K2);
                            try {
                                List<AccessibilityNodeInfo.AccessibilityAction> actionList = accessibilityNodeInfo2.getActionList();
                                rk12 = new ArrayList(UK.t(actionList, 10));
                                Iterator it3 = actionList.iterator();
                                while (it3.hasNext()) {
                                    rk12.add(Integer.valueOf(((AccessibilityNodeInfo.AccessibilityAction) it3.next()).getId()));
                                }
                            } catch (Throwable th) {
                                rk12 = new RK1(th);
                            }
                            H30 h30 = H30.N;
                            boolean z6 = rk12 instanceof RK1;
                            H30 h302 = rk12;
                            if (z6) {
                                h302 = h30;
                            }
                            H30 h303 = h302;
                            try {
                                rk13 = accessibilityNodeInfo2.getCollectionInfo();
                            } catch (Throwable th2) {
                                rk13 = new RK1(th2);
                            }
                            if (rk13 instanceof RK1) {
                                rk13 = null;
                            }
                            AccessibilityNodeInfo.CollectionInfo collectionInfo = (AccessibilityNodeInfo.CollectionInfo) rk13;
                            int i10 = (h303.contains(Integer.valueOf(R.id.accessibilityActionScrollUp)) || h303.contains(Integer.valueOf(R.id.accessibilityActionScrollDown))) ? i8 : 0;
                            int i11 = (h303.contains(Integer.valueOf(R.id.accessibilityActionScrollLeft)) || h303.contains(Integer.valueOf(R.id.accessibilityActionScrollRight))) ? i8 : 0;
                            if (collectionInfo != null) {
                                c1937Sq = K2;
                                i5 = collectionInfo.getRowCount();
                            } else {
                                c1937Sq = K2;
                                i5 = 0;
                            }
                            int columnCount = collectionInfo != null ? collectionInfo.getColumnCount() : 0;
                            CharSequence className = accessibilityNodeInfo2.getClassName();
                            String obj4 = className != null ? className.toString() : null;
                            if (obj4 == null) {
                                obj4 = "";
                            }
                            String str4 = obj4;
                            if (i10 == 0 || i11 != 0) {
                                if (i11 == 0 || i10 != 0) {
                                    if (i5 <= i8 || columnCount > i8) {
                                        if (columnCount <= i8 || i5 > i8) {
                                            if (i5 <= i8 || columnCount <= i8) {
                                                if (!AbstractC2396Xa2.m(str4, "HorizontalScrollView", false) && !AbstractC2396Xa2.m(str4, "ViewPager", false)) {
                                                    if (!AbstractC2396Xa2.m(str4, "ScrollView", false) && !AbstractC2396Xa2.m(str4, "ListView", false)) {
                                                        i6 = 3;
                                                    }
                                                }
                                            }
                                            int size = arrayList.size();
                                            if (!h303.contains(4096) || h303.contains(Integer.valueOf(R.id.accessibilityActionScrollDown)) || h303.contains(Integer.valueOf(R.id.accessibilityActionScrollRight))) {
                                                it = it2;
                                                z3 = true;
                                            } else {
                                                it = it2;
                                                z3 = false;
                                            }
                                            arrayList.add(new C5581lT0(accessibilityNodeInfo2, new YP1(size, a, i6, z3, !h303.contains(8192) || h303.contains(Integer.valueOf(R.id.accessibilityActionScrollUp)) || h303.contains(Integer.valueOf(R.id.accessibilityActionScrollLeft)))));
                                            K2 = c1937Sq;
                                            it2 = it;
                                            i8 = 1;
                                        }
                                    }
                                }
                                i6 = 2;
                                int size2 = arrayList.size();
                                if (h303.contains(4096)) {
                                }
                                it = it2;
                                z3 = true;
                                arrayList.add(new C5581lT0(accessibilityNodeInfo2, new YP1(size2, a, i6, z3, !h303.contains(8192) || h303.contains(Integer.valueOf(R.id.accessibilityActionScrollUp)) || h303.contains(Integer.valueOf(R.id.accessibilityActionScrollLeft)))));
                                K2 = c1937Sq;
                                it2 = it;
                                i8 = 1;
                            }
                            i6 = i8;
                            int size22 = arrayList.size();
                            if (h303.contains(4096)) {
                            }
                            it = it2;
                            z3 = true;
                            arrayList.add(new C5581lT0(accessibilityNodeInfo2, new YP1(size22, a, i6, z3, !h303.contains(8192) || h303.contains(Integer.valueOf(R.id.accessibilityActionScrollUp)) || h303.contains(Integer.valueOf(R.id.accessibilityActionScrollLeft)))));
                            K2 = c1937Sq;
                            it2 = it;
                            i8 = 1;
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        arrayList2.add(((C5581lT0) it4.next()).b);
                    }
                    int i12 = z5 ? 2 : 1;
                    int i13 = z5 ? 1 : 2;
                    long c = (long) (K.c() * 0.08d);
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it5 = arrayList2.iterator();
                    while (it5.hasNext()) {
                        Object next2 = it5.next();
                        YP1 yp13 = (YP1) next2;
                        Iterator it6 = it5;
                        if (yp13.c != i13) {
                            C1937Sq c1937Sq3 = yp13.b;
                            if (!c1937Sq3.i() && c1937Sq3.c() >= c) {
                                arrayList3.add(next2);
                            }
                        }
                        it5 = it6;
                    }
                    if (arrayList3.isEmpty()) {
                        yp1 = null;
                        i2 = 0;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it7 = arrayList3.iterator();
                        while (it7.hasNext()) {
                            Object next3 = it7.next();
                            if (((YP1) next3).c == i12) {
                                arrayList4.add(next3);
                            }
                        }
                        if (!arrayList4.isEmpty()) {
                            arrayList3 = arrayList4;
                        }
                        if (z5) {
                            i2 = 0;
                            yp1 = (YP1) SK.Y(arrayList3, AbstractC6467p03.a(C8307wN1.p0, C8307wN1.q0));
                        } else {
                            i2 = 0;
                            KL a2 = AbstractC6467p03.a(C8307wN1.r0, C8307wN1.s0);
                            Iterator it8 = arrayList3.iterator();
                            if (it8.hasNext()) {
                                next = it8.next();
                                while (it8.hasNext()) {
                                    Object next4 = it8.next();
                                    if (a2.compare(next, next4) > 0) {
                                        next = next4;
                                    }
                                }
                            } else {
                                next = null;
                            }
                            yp1 = (YP1) next;
                        }
                    }
                    if (yp1 != null) {
                        Iterator it9 = arrayList.iterator();
                        while (true) {
                            if (!it9.hasNext()) {
                                obj3 = null;
                                break;
                            }
                            obj3 = it9.next();
                            if (((C5581lT0) obj3).b == yp1) {
                                break;
                            }
                        }
                        c5581lT0 = (C5581lT0) obj3;
                    } else {
                        c5581lT0 = null;
                    }
                    if (c5581lT0 != null && (accessibilityNodeInfo = c5581lT0.a) != null) {
                        str = u(accessibilityNodeInfo);
                        if (str == null) {
                            CharSequence className2 = accessibilityNodeInfo.getClassName();
                            str = (className2 == null || (obj2 = className2.toString()) == null) ? null : AbstractC1564Pa2.j0(obj2, '.', obj2);
                        }
                    }
                    str = "screen";
                    if (c5581lT0 != null) {
                        YP1 yp14 = c5581lT0.b;
                        boolean z7 = yp14.e;
                        boolean z8 = yp14.d;
                        if (!z4 ? !(z7 || !z8) : !(z8 || !z7)) {
                            return new C5331kT0("none", 2, str);
                        }
                    }
                    L = L();
                    if (c5581lT0 != null) {
                        if (c5581lT0.b.c == (z5 ? 2 : 1)) {
                            i3 = 1;
                            if (c5581lT0 != null && i3 != 0 && f == null) {
                                try {
                                    rk1 = Boolean.valueOf(c5581lT0.a.performAction(!z4 ? 4096 : 8192));
                                } catch (Throwable th3) {
                                    rk1 = new RK1(th3);
                                }
                                Object obj5 = Boolean.FALSE;
                                if (rk1 instanceof RK1) {
                                    rk1 = obj5;
                                }
                                if (((Boolean) rk1).booleanValue()) {
                                    c7330sT0.Q = this;
                                    c7330sT0.R = f;
                                    c7330sT0.S = K;
                                    c7330sT0.T = c5581lT0;
                                    c7330sT0.U = str;
                                    c7330sT0.V = L;
                                    c7330sT0.W = z4;
                                    c7330sT0.X = z5;
                                    i4 = 1;
                                    c7330sT0.a0 = 1;
                                    obj = c(L, c7330sT0);
                                    if (obj == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    mayaAccessibilityService = this;
                                    f2 = f;
                                    str2 = L;
                                }
                            }
                            i4 = 1;
                            mayaAccessibilityService = this;
                            f2 = f;
                            if (c5581lT0 != null && (yp12 = c5581lT0.b) != null && (c1937Sq2 = yp12.b) != null) {
                                K = c1937Sq2;
                            }
                            d = K.d();
                            e2 = K.e();
                            float floatValue = f2 != null ? f2.floatValue() / 2.0f : 0.22f;
                            g = K.g() * floatValue;
                            f3 = K.f() * floatValue;
                            j = f2 != null ? 600L : 300L;
                            if ((z5 && z4) ? mayaAccessibilityService.S(d, e2 + f3, d, e2 - f3, j) : !z5 ? mayaAccessibilityService.S(d, e2 - f3, d, e2 + f3, j) : z4 ? mayaAccessibilityService.S(d + g, e2, d - g, e2, j) : mayaAccessibilityService.S(d - g, e2, d + g, e2, j)) {
                                c7330sT0.Q = str;
                                c7330sT0.R = null;
                                c7330sT0.S = null;
                                c7330sT0.T = null;
                                c7330sT0.U = null;
                                c7330sT0.V = null;
                                c7330sT0.a0 = 2;
                                obj = mayaAccessibilityService.c(L, c7330sT0);
                                if (obj == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                str3 = str;
                                if (!((Boolean) obj).booleanValue()) {
                                }
                            }
                            str3 = str;
                            i7 = i2;
                            return new C5331kT0("swipe", i7 != 0 ? i4 : 3, str3);
                        }
                    }
                    i3 = i2;
                    if (c5581lT0 != null) {
                        rk1 = Boolean.valueOf(c5581lT0.a.performAction(!z4 ? 4096 : 8192));
                        Object obj52 = Boolean.FALSE;
                        if (rk1 instanceof RK1) {
                        }
                        if (((Boolean) rk1).booleanValue()) {
                        }
                    }
                    i4 = 1;
                    mayaAccessibilityService = this;
                    f2 = f;
                    if (c5581lT0 != null) {
                        K = c1937Sq2;
                    }
                    d = K.d();
                    e2 = K.e();
                    if (f2 != null) {
                    }
                    g = K.g() * floatValue;
                    f3 = K.f() * floatValue;
                    j = f2 != null ? 600L : 300L;
                    if ((z5 && z4) ? mayaAccessibilityService.S(d, e2 + f3, d, e2 - f3, j) : !z5 ? mayaAccessibilityService.S(d, e2 - f3, d, e2 + f3, j) : z4 ? mayaAccessibilityService.S(d + g, e2, d - g, e2, j) : mayaAccessibilityService.S(d - g, e2, d + g, e2, j)) {
                    }
                    str3 = str;
                    i7 = i2;
                    return new C5331kT0("swipe", i7 != 0 ? i4 : 3, str3);
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str3 = (String) c7330sT0.Q;
                    LX2.c(obj);
                    i4 = 1;
                    i2 = 0;
                    if (!((Boolean) obj).booleanValue()) {
                        i7 = i4;
                        return new C5331kT0("swipe", i7 != 0 ? i4 : 3, str3);
                    }
                    str = str3;
                    str3 = str;
                    i7 = i2;
                    return new C5331kT0("swipe", i7 != 0 ? i4 : 3, str3);
                }
                boolean z9 = c7330sT0.X;
                boolean z10 = c7330sT0.W;
                str2 = c7330sT0.V;
                String str5 = c7330sT0.U;
                c5581lT0 = c7330sT0.T;
                K = c7330sT0.S;
                f2 = c7330sT0.R;
                mayaAccessibilityService = (MayaAccessibilityService) c7330sT0.Q;
                LX2.c(obj);
                i4 = 1;
                str = str5;
                i2 = 0;
                z5 = z9;
                z4 = z10;
                if (!((Boolean) obj).booleanValue()) {
                    return new C5331kT0("action", i4, str);
                }
                L = str2;
                if (c5581lT0 != null) {
                }
                d = K.d();
                e2 = K.e();
                if (f2 != null) {
                }
                g = K.g() * floatValue;
                f3 = K.f() * floatValue;
                j = f2 != null ? 600L : 300L;
                if ((z5 && z4) ? mayaAccessibilityService.S(d, e2 + f3, d, e2 - f3, j) : !z5 ? mayaAccessibilityService.S(d, e2 - f3, d, e2 + f3, j) : z4 ? mayaAccessibilityService.S(d + g, e2, d - g, e2, j) : mayaAccessibilityService.S(d - g, e2, d + g, e2, j)) {
                }
                str3 = str;
                i7 = i2;
                return new C5331kT0("swipe", i7 != 0 ? i4 : 3, str3);
            }
        }
        c7330sT0 = new C7330sT0(this, cs);
        obj = c7330sT0.Y;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7330sT0.a0;
        if (i != 0) {
        }
        if (!((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object P(boolean z, CS cs) {
        C7580tT0 c7580tT0;
        int i;
        if (cs instanceof C7580tT0) {
            c7580tT0 = (C7580tT0) cs;
            int i2 = c7580tT0.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7580tT0.S = i2 - Integer.MIN_VALUE;
                Object obj = c7580tT0.Q;
                Object obj2 = EnumC7579tT.N;
                i = c7580tT0.S;
                if (i != 0) {
                    LX2.c(obj);
                    c7580tT0.S = 1;
                    obj = O(z, false, null, c7580tT0);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return Boolean.valueOf(((C5331kT0) obj).a == 1);
            }
        }
        c7580tT0 = new C7580tT0(this, cs);
        Object obj3 = c7580tT0.Q;
        Object obj22 = EnumC7579tT.N;
        i = c7580tT0.S;
        if (i != 0) {
        }
        return Boolean.valueOf(((C5331kT0) obj3).a == 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x005c -> B:17:0x007d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0073 -> B:16:0x0078). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object R(AccessibilityNodeInfo accessibilityNodeInfo, String str, CS cs) {
        C7830uT0 c7830uT0;
        int i;
        int i2;
        MayaAccessibilityService mayaAccessibilityService;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        int i3;
        C7830uT0 c7830uT02;
        String str2;
        if (cs instanceof C7830uT0) {
            c7830uT0 = (C7830uT0) cs;
            int i4 = c7830uT0.X;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c7830uT0.X = i4 - Integer.MIN_VALUE;
                Object obj = c7830uT0.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7830uT0.X;
                if (i != 0) {
                    LX2.c(obj);
                    if (accessibilityNodeInfo != null && Q(accessibilityNodeInfo, str)) {
                        i2 = 4;
                        mayaAccessibilityService = this;
                        accessibilityNodeInfo2 = accessibilityNodeInfo;
                        i3 = 0;
                        c7830uT02 = c7830uT0;
                        str2 = str;
                        if (i3 >= i2) {
                        }
                    }
                    return Boolean.FALSE;
                }
                if (i != 1) {
                    if (i == 2) {
                        LX2.c(obj);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = c7830uT0.U;
                int i5 = c7830uT0.T;
                String str3 = c7830uT0.S;
                AccessibilityNodeInfo accessibilityNodeInfo3 = c7830uT0.R;
                mayaAccessibilityService = c7830uT0.Q;
                LX2.c(obj);
                i2 = i5;
                accessibilityNodeInfo2 = accessibilityNodeInfo3;
                String str4 = str3;
                c7830uT02 = c7830uT0;
                str2 = str4;
                accessibilityNodeInfo2.refresh();
                CharSequence text = accessibilityNodeInfo2.getText();
                String obj2 = text == null ? text.toString() : null;
                if (obj2 == null) {
                    obj2 = "";
                }
                boolean isPassword = accessibilityNodeInfo2.isPassword();
                mayaAccessibilityService.getClass();
                if (!AbstractC4797iK2.b(obj2, str2, isPassword)) {
                    c7830uT02.Q = null;
                    c7830uT02.R = null;
                    c7830uT02.S = null;
                    c7830uT02.X = 2;
                    obj = mayaAccessibilityService.t(accessibilityNodeInfo2, str2, c7830uT02);
                    return obj == enumC7579tT ? enumC7579tT : obj;
                }
                i3++;
                if (i3 >= i2) {
                    return Boolean.FALSE;
                }
                if (i3 > 0) {
                    c7830uT02.Q = mayaAccessibilityService;
                    c7830uT02.R = accessibilityNodeInfo2;
                    c7830uT02.S = str2;
                    c7830uT02.T = i2;
                    c7830uT02.U = i3;
                    c7830uT02.X = 1;
                    if (AbstractC4040fJ2.d(150L, c7830uT02) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    accessibilityNodeInfo3 = accessibilityNodeInfo2;
                    i5 = i2;
                    C7830uT0 c7830uT03 = c7830uT02;
                    str3 = str2;
                    c7830uT0 = c7830uT03;
                    i2 = i5;
                    accessibilityNodeInfo2 = accessibilityNodeInfo3;
                    String str42 = str3;
                    c7830uT02 = c7830uT0;
                    str2 = str42;
                }
                accessibilityNodeInfo2.refresh();
                CharSequence text2 = accessibilityNodeInfo2.getText();
                if (text2 == null) {
                }
                if (obj2 == null) {
                }
                boolean isPassword2 = accessibilityNodeInfo2.isPassword();
                mayaAccessibilityService.getClass();
                if (!AbstractC4797iK2.b(obj2, str2, isPassword2)) {
                }
            }
        }
        c7830uT0 = new C7830uT0(this, cs);
        Object obj3 = c7830uT0.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7830uT0.X;
        if (i != 0) {
        }
    }

    public final boolean S(float f, float f2, float f3, float f4, long j) {
        Path path = new Path();
        path.moveTo(f, f2);
        path.lineTo(f3, f4);
        return dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, j)).build(), null, null);
    }

    public final boolean T(float f, float f2) {
        Path path = new Path();
        path.moveTo(f, f2);
        boolean dispatchGesture = dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, 60L)).build(), null, null);
        if (dispatchGesture) {
            C4634hg2 c4634hg2 = (C4634hg2) this.O.getValue();
            if (XO.l) {
                c4634hg2.b.post(new RunnableC3881eg2(c4634hg2, f, f2));
            } else {
                c4634hg2.getClass();
            }
        }
        return dispatchGesture;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object U(AccessibilityNodeInfo accessibilityNodeInfo, long j, CS cs) {
        C8080vT0 c8080vT0;
        Object obj;
        int i;
        String L;
        long j2;
        MayaAccessibilityService mayaAccessibilityService;
        boolean z;
        String str;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        if (cs instanceof C8080vT0) {
            c8080vT0 = (C8080vT0) cs;
            int i2 = c8080vT0.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8080vT0.Y = i2 - Integer.MIN_VALUE;
                C8080vT0 c8080vT02 = c8080vT0;
                obj = c8080vT02.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8080vT02.Y;
                if (i != 0) {
                    LX2.c(obj);
                    if (accessibilityNodeInfo == null) {
                        return Boolean.FALSE;
                    }
                    L = L();
                    String C = C(accessibilityNodeInfo);
                    boolean g = g(accessibilityNodeInfo);
                    if (!g && !W(accessibilityNodeInfo)) {
                        return Boolean.FALSE;
                    }
                    c8080vT02.Q = this;
                    c8080vT02.R = accessibilityNodeInfo;
                    c8080vT02.S = L;
                    c8080vT02.T = C;
                    c8080vT02.U = j;
                    c8080vT02.V = g;
                    c8080vT02.Y = 1;
                    obj = V(j, this, L, accessibilityNodeInfo, C, c8080vT02);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    j2 = j;
                    mayaAccessibilityService = this;
                    z = g;
                    str = C;
                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = c8080vT02.V;
                    j2 = c8080vT02.U;
                    String str2 = c8080vT02.T;
                    String str3 = c8080vT02.S;
                    AccessibilityNodeInfo accessibilityNodeInfo3 = c8080vT02.R;
                    MayaAccessibilityService mayaAccessibilityService2 = c8080vT02.Q;
                    LX2.c(obj);
                    str = str2;
                    L = str3;
                    accessibilityNodeInfo2 = accessibilityNodeInfo3;
                    mayaAccessibilityService = mayaAccessibilityService2;
                }
                if (!((Boolean) obj).booleanValue()) {
                    return Boolean.TRUE;
                }
                if (z) {
                    mayaAccessibilityService.getClass();
                    if ((accessibilityNodeInfo2 == null || !accessibilityNodeInfo2.isCheckable()) && mayaAccessibilityService.W(accessibilityNodeInfo2)) {
                        c8080vT02.Q = null;
                        c8080vT02.R = null;
                        c8080vT02.S = null;
                        c8080vT02.T = null;
                        c8080vT02.Y = 2;
                        obj = V(j2, mayaAccessibilityService, L, accessibilityNodeInfo2, str, c8080vT02);
                        return obj == enumC7579tT ? enumC7579tT : obj;
                    }
                }
                return Boolean.FALSE;
            }
        }
        c8080vT0 = new C8080vT0(this, cs);
        C8080vT0 c8080vT022 = c8080vT0;
        obj = c8080vT022.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8080vT022.Y;
        if (i != 0) {
        }
        if (!((Boolean) obj).booleanValue()) {
        }
    }

    public final boolean W(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        C1937Sq e;
        if (accessibilityNodeInfo == null) {
            return false;
        }
        try {
            z = accessibilityNodeInfo.refresh();
        } catch (Exception unused) {
            z = false;
        }
        if (!z || (e = e(accessibilityNodeInfo)) == null) {
            return false;
        }
        if (e.a(K()).i()) {
            return false;
        }
        return T(r3.d(), r3.e());
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0139 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [android.view.accessibility.AccessibilityNodeInfo, com.getmaya.android.automation.MayaAccessibilityService, eq2, java.lang.StringBuilder, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0165 -> B:19:0x016b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0168 -> B:18:0x0169). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x013a -> B:40:0x013d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object Z(AccessibilityNodeInfo accessibilityNodeInfo, String str, EnumC3921eq2 enumC3921eq2, CS cs) {
        C8580xT0 c8580xT0;
        MayaAccessibilityService mayaAccessibilityService;
        int i;
        int length;
        StringBuilder sb;
        C8580xT0 c8580xT02;
        MayaAccessibilityService mayaAccessibilityService2;
        int i2;
        String str2;
        EnumC3921eq2 enumC3921eq22;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        MayaAccessibilityService mayaAccessibilityService3;
        int i3;
        int i4;
        C8580xT0 c8580xT03;
        StringBuilder sb2;
        long j;
        double d;
        double d2;
        AccessibilityNodeInfo accessibilityNodeInfo3 = accessibilityNodeInfo;
        if (cs instanceof C8580xT0) {
            c8580xT0 = (C8580xT0) cs;
            int i5 = c8580xT0.Z;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c8580xT0.Z = i5 - Integer.MIN_VALUE;
                mayaAccessibilityService = this;
                Object obj = c8580xT0.X;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8580xT0.Z;
                ?? r13 = 0;
                if (i != 0) {
                    LX2.c(obj);
                    if (accessibilityNodeInfo3 == null) {
                        return Boolean.FALSE;
                    }
                    accessibilityNodeInfo3.performAction(1);
                    StringBuilder sb3 = new StringBuilder();
                    length = str.length();
                    sb = sb3;
                    c8580xT02 = c8580xT0;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    i2 = 0;
                    str2 = str;
                    enumC3921eq22 = enumC3921eq2;
                    if (i2 < length) {
                    }
                } else {
                    if (i == 1) {
                        LX2.c(obj);
                    }
                    if (i == 2) {
                        int i6 = c8580xT0.W;
                        int i7 = c8580xT0.V;
                        sb = c8580xT0.U;
                        EnumC3921eq2 enumC3921eq23 = c8580xT0.T;
                        String str3 = c8580xT0.S;
                        AccessibilityNodeInfo accessibilityNodeInfo4 = c8580xT0.R;
                        MayaAccessibilityService mayaAccessibilityService4 = c8580xT0.Q;
                        LX2.c(obj);
                        int i8 = i6;
                        str2 = str3;
                        accessibilityNodeInfo3 = accessibilityNodeInfo4;
                        char c = 2;
                        c8580xT02 = c8580xT0;
                        mayaAccessibilityService2 = mayaAccessibilityService4;
                        enumC3921eq22 = enumC3921eq23;
                        i2 = i7 + 1;
                        length = i8;
                        r13 = 0;
                        if (i2 < length) {
                            char charAt = str2.charAt(i2);
                            sb.append(charAt);
                            Bundle bundle = new Bundle();
                            bundle.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", sb.toString());
                            if (!accessibilityNodeInfo3.performAction(2097152, bundle)) {
                                c8580xT02.Q = r13;
                                c8580xT02.R = r13;
                                c8580xT02.S = r13;
                                c8580xT02.T = r13;
                                c8580xT02.U = r13;
                                c8580xT02.Z = 1;
                                obj = mayaAccessibilityService2.R(accessibilityNodeInfo3, str2, c8580xT02);
                                return obj == enumC7579tT ? enumC7579tT : obj;
                            }
                            mayaAccessibilityService2.getClass();
                            if (charAt == ' ') {
                                DE1.N.getClass();
                                sb2 = sb;
                                c8580xT03 = c8580xT02;
                                j = DE1.O.j(80L, 160L);
                            } else {
                                c8580xT03 = c8580xT02;
                                sb2 = sb;
                                if (charAt == '\n') {
                                    DE1.N.getClass();
                                    j = DE1.O.j(150L, 300L);
                                } else {
                                    DE1.N.getClass();
                                    j = DE1.O.j(40L, 110L);
                                }
                            }
                            int ordinal = enumC3921eq22.ordinal();
                            if (ordinal == 0) {
                                d = j;
                                d2 = 1.8d;
                            } else {
                                if (ordinal != 1) {
                                    if (ordinal != 2) {
                                        throw new RuntimeException();
                                    }
                                    d = j;
                                    d2 = 0.5d;
                                }
                                c8580xT02 = c8580xT03;
                                c8580xT02.Q = mayaAccessibilityService2;
                                c8580xT02.R = accessibilityNodeInfo3;
                                c8580xT02.S = str2;
                                c8580xT02.T = enumC3921eq22;
                                c8580xT02.U = sb2;
                                c8580xT02.V = i2;
                                c8580xT02.W = length;
                                c = 2;
                                c8580xT02.Z = 2;
                                if (AbstractC4040fJ2.d(j, c8580xT02) != enumC7579tT) {
                                    return enumC7579tT;
                                }
                                i8 = length;
                                i7 = i2;
                                sb = sb2;
                                i2 = i7 + 1;
                                length = i8;
                                r13 = 0;
                                if (i2 < length) {
                                    accessibilityNodeInfo2 = accessibilityNodeInfo3;
                                    c8580xT0 = c8580xT02;
                                    mayaAccessibilityService3 = mayaAccessibilityService2;
                                    i3 = 4;
                                    i4 = 0;
                                    if (i4 >= i3) {
                                    }
                                }
                            }
                            j = (long) (d * d2);
                            c8580xT02 = c8580xT03;
                            c8580xT02.Q = mayaAccessibilityService2;
                            c8580xT02.R = accessibilityNodeInfo3;
                            c8580xT02.S = str2;
                            c8580xT02.T = enumC3921eq22;
                            c8580xT02.U = sb2;
                            c8580xT02.V = i2;
                            c8580xT02.W = length;
                            c = 2;
                            c8580xT02.Z = 2;
                            if (AbstractC4040fJ2.d(j, c8580xT02) != enumC7579tT) {
                            }
                        }
                    } else {
                        if (i != 3) {
                            if (i == 4) {
                                LX2.c(obj);
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i9 = c8580xT0.W;
                        i3 = c8580xT0.V;
                        String str4 = c8580xT0.S;
                        accessibilityNodeInfo2 = c8580xT0.R;
                        mayaAccessibilityService3 = c8580xT0.Q;
                        LX2.c(obj);
                        str2 = str4;
                        i4 = i9;
                        accessibilityNodeInfo2.refresh();
                        CharSequence text = accessibilityNodeInfo2.getText();
                        String obj2 = text != null ? text.toString() : null;
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        boolean isPassword = accessibilityNodeInfo2.isPassword();
                        mayaAccessibilityService3.getClass();
                        if (AbstractC4797iK2.b(obj2, str2, isPassword)) {
                            c8580xT0.Q = null;
                            c8580xT0.R = null;
                            c8580xT0.S = null;
                            c8580xT0.T = null;
                            c8580xT0.U = null;
                            c8580xT0.Z = 4;
                            obj = mayaAccessibilityService3.t(accessibilityNodeInfo2, str2, c8580xT0);
                            return obj == enumC7579tT ? enumC7579tT : obj;
                        }
                        i4++;
                        if (i4 >= i3) {
                            return Boolean.FALSE;
                        }
                        if (i4 > 0) {
                            c8580xT0.Q = mayaAccessibilityService3;
                            c8580xT0.R = accessibilityNodeInfo2;
                            c8580xT0.S = str2;
                            c8580xT0.T = null;
                            c8580xT0.U = null;
                            c8580xT0.V = i3;
                            c8580xT0.W = i4;
                            c8580xT0.Z = 3;
                            if (AbstractC4040fJ2.d(150L, c8580xT0) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            accessibilityNodeInfo2.refresh();
                            CharSequence text2 = accessibilityNodeInfo2.getText();
                            if (text2 != null) {
                            }
                            if (obj2 == null) {
                            }
                            boolean isPassword2 = accessibilityNodeInfo2.isPassword();
                            mayaAccessibilityService3.getClass();
                            if (AbstractC4797iK2.b(obj2, str2, isPassword2)) {
                            }
                        } else {
                            accessibilityNodeInfo2.refresh();
                            CharSequence text22 = accessibilityNodeInfo2.getText();
                            if (text22 != null) {
                            }
                            if (obj2 == null) {
                            }
                            boolean isPassword22 = accessibilityNodeInfo2.isPassword();
                            mayaAccessibilityService3.getClass();
                            if (AbstractC4797iK2.b(obj2, str2, isPassword22)) {
                            }
                        }
                    }
                }
            }
        }
        mayaAccessibilityService = this;
        c8580xT0 = new C8580xT0(mayaAccessibilityService, cs);
        Object obj3 = c8580xT0.X;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8580xT0.Z;
        ?? r132 = 0;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a0(long j, long j2, InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        C8830yT0 c8830yT0;
        int i;
        long currentTimeMillis;
        if (cs instanceof C8830yT0) {
            c8830yT0 = (C8830yT0) cs;
            int i2 = c8830yT0.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8830yT0.V = i2 - Integer.MIN_VALUE;
                Object obj = c8830yT0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8830yT0.V;
                if (i != 0) {
                    LX2.c(obj);
                    currentTimeMillis = System.currentTimeMillis() + j;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    currentTimeMillis = c8830yT0.R;
                    j2 = c8830yT0.Q;
                    interfaceC0439Ef0 = c8830yT0.S;
                    LX2.c(obj);
                }
                while (System.currentTimeMillis() < currentTimeMillis) {
                    Object a = interfaceC0439Ef0.a();
                    if (a != null) {
                        return a;
                    }
                    c8830yT0.S = interfaceC0439Ef0;
                    c8830yT0.Q = j2;
                    c8830yT0.R = currentTimeMillis;
                    c8830yT0.V = 1;
                    if (AbstractC4040fJ2.d(j2, c8830yT0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                return null;
            }
        }
        c8830yT0 = new C8830yT0(this, cs);
        Object obj2 = c8830yT0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8830yT0.V;
        if (i != 0) {
        }
        while (System.currentTimeMillis() < currentTimeMillis) {
        }
        return null;
    }

    public final ArrayList b() {
        C2177Uy f;
        ArrayList i = i(ZR0.U);
        ArrayList arrayList = new ArrayList();
        Iterator it = i.iterator();
        while (it.hasNext()) {
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) it.next();
            C4831iT0 c4831iT0 = null;
            if (y(accessibilityNodeInfo) && (f = f(accessibilityNodeInfo, 0)) != null) {
                c4831iT0 = new C4831iT0(accessibilityNodeInfo, f);
            }
            if (c4831iT0 != null) {
                arrayList.add(c4831iT0);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0056 -> B:10:0x0059). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, CS cs) {
        C5831mT0 c5831mT0;
        int i;
        long currentTimeMillis;
        MayaAccessibilityService mayaAccessibilityService;
        if (cs instanceof C5831mT0) {
            c5831mT0 = (C5831mT0) cs;
            int i2 = c5831mT0.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5831mT0.V = i2 - Integer.MIN_VALUE;
                Object obj = c5831mT0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5831mT0.V;
                if (i != 0) {
                    LX2.c(obj);
                    currentTimeMillis = System.currentTimeMillis() + 900;
                    mayaAccessibilityService = this;
                    if (System.currentTimeMillis() < currentTimeMillis) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    currentTimeMillis = c5831mT0.S;
                    str = c5831mT0.R;
                    mayaAccessibilityService = c5831mT0.Q;
                    LX2.c(obj);
                    if (!mayaAccessibilityService.L().equals(str)) {
                        return Boolean.TRUE;
                    }
                    if (System.currentTimeMillis() < currentTimeMillis) {
                        c5831mT0.Q = mayaAccessibilityService;
                        c5831mT0.R = str;
                        c5831mT0.S = currentTimeMillis;
                        c5831mT0.V = 1;
                        if (AbstractC4040fJ2.d(120L, c5831mT0) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        if (!mayaAccessibilityService.L().equals(str)) {
                        }
                        if (System.currentTimeMillis() < currentTimeMillis) {
                            return Boolean.FALSE;
                        }
                    }
                }
            }
        }
        c5831mT0 = new C5831mT0(this, cs);
        Object obj2 = c5831mT0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5831mT0.V;
        if (i != 0) {
        }
    }

    public final C2177Uy f(AccessibilityNodeInfo accessibilityNodeInfo, int i) {
        C1937Sq e = e(accessibilityNodeInfo);
        if (e == null) {
            return null;
        }
        CharSequence text = accessibilityNodeInfo.getText();
        String obj = text != null ? text.toString() : null;
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        return new C2177Uy(i, obj, contentDescription != null ? contentDescription.toString() : null, u(accessibilityNodeInfo), e.a(K()), accessibilityNodeInfo.isClickable(), accessibilityNodeInfo.isEditable(), accessibilityNodeInfo.isEnabled(), accessibilityNodeInfo.isCheckable(), accessibilityNodeInfo.isChecked());
    }

    public final boolean g(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null) {
            return false;
        }
        if (accessibilityNodeInfo.isClickable() && accessibilityNodeInfo.isEnabled()) {
            boolean performAction = accessibilityNodeInfo.performAction(16);
            if (performAction) {
                B(accessibilityNodeInfo);
            }
            return performAction;
        }
        C1937Sq e = e(accessibilityNodeInfo);
        C1937Sq K = K();
        int i = 0;
        for (AccessibilityNodeInfo parent = accessibilityNodeInfo.getParent(); parent != null && i < 5; parent = parent.getParent()) {
            i++;
            if (parent.isClickable() && parent.isEnabled()) {
                C1937Sq e2 = e(parent);
                if (e != null && e2 != null && (e2.i() || !e2.b(e.d(), e.e()) || (K.c() > 0 && (e2.c() > K.c() * 0.5d || (K.f() > 0 && e2.f() > K.f() * 0.6d))))) {
                    return false;
                }
                boolean performAction2 = parent.performAction(16);
                if (performAction2) {
                    B(parent);
                }
                return performAction2;
            }
        }
        return false;
    }

    public final boolean h(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (g(accessibilityNodeInfo)) {
            return true;
        }
        return W(accessibilityNodeInfo);
    }

    public final ArrayList i(InterfaceC0543Ff0 interfaceC0543Ff0) {
        ArrayList arrayList = new ArrayList();
        j(interfaceC0543Ff0, arrayList, getRootInActiveWindow());
        return arrayList;
    }

    public final String k() {
        String str;
        Object obj;
        CharSequence packageName;
        Object obj2;
        try {
            List<AccessibilityWindowInfo> windows = getWindows();
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : windows) {
                if (((AccessibilityWindowInfo) obj3).getType() == 1) {
                    arrayList.add(obj3);
                }
            }
            Iterator it = arrayList.iterator();
            while (true) {
                str = null;
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((AccessibilityWindowInfo) obj).isFocused()) {
                    break;
                }
            }
            AccessibilityWindowInfo accessibilityWindowInfo = (AccessibilityWindowInfo) obj;
            if (accessibilityWindowInfo == null) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    Object next = it2.next();
                    if (((AccessibilityWindowInfo) next).isActive()) {
                        obj2 = next;
                        break;
                    }
                }
                accessibilityWindowInfo = (AccessibilityWindowInfo) obj2;
            }
            if (accessibilityWindowInfo != null) {
                try {
                    AccessibilityNodeInfo root = accessibilityWindowInfo.getRoot();
                    if (root != null && (packageName = root.getPackageName()) != null) {
                        str = packageName.toString();
                    }
                } catch (Exception unused) {
                }
            }
            if (str != null && !AbstractC2396Xa2.p(str) && !AbstractC1564Pa2.x(str, "inputmethod", true) && !AbstractC2396Xa2.m(str, ".ime", false) && !AbstractC1564Pa2.x(str, ".ime.", false) && !x().contains(str)) {
                return str;
            }
            return V;
        } catch (Exception unused2) {
            return V;
        }
    }

    public final boolean l(List list, long j, InterfaceC0543Ff0 interfaceC0543Ff0) {
        Object rk1;
        if (list.size() < 2) {
            return false;
        }
        Path path = new Path();
        path.moveTo(((Number) ((C1727Qp1) SK.K(list)).N).floatValue(), ((Number) ((C1727Qp1) SK.K(list)).O).floatValue());
        for (C1727Qp1 c1727Qp1 : SK.F(list, 1)) {
            path.lineTo(((Number) c1727Qp1.N).floatValue(), ((Number) c1727Qp1.O).floatValue());
        }
        try {
            rk1 = Boolean.valueOf(dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, j)).build(), new C6331oT0(interfaceC0543Ff0), null));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return ((Boolean) rk1).booleanValue();
    }

    public final List m(String str) {
        AccessibilityNodeInfo rootInActiveWindow = getRootInActiveWindow();
        return D(rootInActiveWindow != null ? rootInActiveWindow.findAccessibilityNodeInfosByText(str) : null);
    }

    public final List n(String str) {
        AccessibilityNodeInfo rootInActiveWindow = getRootInActiveWindow();
        return D(rootInActiveWindow != null ? rootInActiveWindow.findAccessibilityNodeInfosByViewId(str) : null);
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, UG1] */
    public final AccessibilityNodeInfo o(String str) {
        ?? obj = new Object();
        ?? obj2 = new Object();
        ?? obj3 = new Object();
        ?? obj4 = new Object();
        p(obj, str, this, obj3, obj2, obj4, getRootInActiveWindow());
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj.N;
        if (accessibilityNodeInfo != null) {
            return accessibilityNodeInfo;
        }
        AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj2.N;
        if (accessibilityNodeInfo2 != null) {
            return accessibilityNodeInfo2;
        }
        AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) obj3.N;
        return accessibilityNodeInfo3 == null ? (AccessibilityNodeInfo) obj4.N : accessibilityNodeInfo3;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:12|(2:(1:25)(9:91|92|(2:93|(2:95|(2:97|98)(1:111))(2:112|113))|99|(1:110)(1:103)|104|105|(1:107)|108)|(10:27|(2:29|(2:31|(6:34|35|36|38|39|32)))|41|42|(1:89)(1:46)|47|48|(3:50|(1:59)(1:54)|(2:56|(1:58)))|60|(3:62|(1:86)(1:66)|(1:85)(4:68|133|76|77))(1:87)))|117|(0)|41|42|(1:44)|89|47|48|(0)|60|(0)(0)) */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v1, types: [vd2, Jf0] */
    @Override // android.accessibilityservice.AccessibilityService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        CharSequence packageName;
        String obj;
        boolean z;
        Object rk1;
        boolean booleanValue;
        Object obj2;
        if (accessibilityEvent == null || accessibilityEvent.getEventType() != 32 || (packageName = accessibilityEvent.getPackageName()) == null || (obj = packageName.toString()) == null) {
            return;
        }
        if (!(!AbstractC2396Xa2.p(obj))) {
            obj = null;
        }
        if (obj == null) {
            return;
        }
        int windowId = accessibilityEvent.getWindowId();
        String packageName2 = getPackageName();
        Set x = x();
        if (!obj.equals(packageName2) && !obj.equals("com.android.systemui") && !x.contains(obj) && !AbstractC1564Pa2.x(obj, "inputmethod", true) && !AbstractC2396Xa2.m(obj, ".ime", false) && !AbstractC1564Pa2.x(obj, ".ime.", false)) {
            if (windowId < 0) {
                booleanValue = false;
            } else {
                try {
                    Iterator<T> it = getWindows().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj2 = null;
                            break;
                        } else {
                            obj2 = it.next();
                            if (((AccessibilityWindowInfo) obj2).getId() == windowId) {
                                break;
                            }
                        }
                    }
                    AccessibilityWindowInfo accessibilityWindowInfo = (AccessibilityWindowInfo) obj2;
                    rk1 = Boolean.valueOf(accessibilityWindowInfo != null && accessibilityWindowInfo.getType() == 2);
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                Object obj3 = Boolean.FALSE;
                if (rk1 instanceof RK1) {
                    rk1 = obj3;
                }
                booleanValue = ((Boolean) rk1).booleanValue();
            }
            if (!booleanValue) {
                z = false;
                if (!z) {
                    boolean z2 = !TX2.b(V, obj);
                    V = obj;
                    if (z2) {
                        Iterator it2 = W.iterator();
                        while (it2.hasNext()) {
                            try {
                                ((InterfaceC0543Ff0) it2.next()).l(obj);
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
                String str = AbstractC7381sg.a;
                AbstractC7381sg.a(this, obj, (z || obj.equals(getPackageName())) ? false : true);
                if (obj.equals("com.instagram.android")) {
                    PG1 pg1 = PG1.a;
                    F82 f82 = PG1.c;
                    if (!(f82 != null && f82.c())) {
                        Context applicationContext = getApplicationContext();
                        pg1.j(applicationContext);
                        if (PG1.f()) {
                            KX2.d(PG1.b, null, 0, new KG1(applicationContext, null), 3);
                        }
                    }
                }
                C7780uG2 c7780uG2 = C7780uG2.a;
                if (C7780uG2.b.contains(obj)) {
                    return;
                }
                F82 f822 = C7780uG2.d;
                if (f822 != null && f822.c()) {
                    return;
                }
                getApplicationContext();
                synchronized (c7780uG2) {
                    F82 f823 = C7780uG2.e;
                    if (f823 == null || !f823.c()) {
                        C7780uG2.e = KX2.d(C7780uG2.c, null, 0, new AbstractC8122vd2(2, null), 3);
                    }
                }
                c7780uG2.b();
                return;
            }
        }
        z = true;
        if (!z) {
        }
        String str2 = AbstractC7381sg.a;
        AbstractC7381sg.a(this, obj, (z || obj.equals(getPackageName())) ? false : true);
        if (obj.equals("com.instagram.android")) {
        }
        C7780uG2 c7780uG22 = C7780uG2.a;
        if (C7780uG2.b.contains(obj)) {
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        try {
            C4634hg2 c4634hg2 = (C4634hg2) this.O.getValue();
            c4634hg2.b.post(new RunnableC3631dg2(c4634hg2, 0));
        } catch (Throwable unused) {
        }
        if (U == this) {
            U = null;
        }
        try {
            ((ExecutorService) this.N.getValue()).shutdown();
        } catch (Throwable unused2) {
        }
        super.onDestroy();
    }

    @Override // android.accessibilityservice.AccessibilityService
    public final void onInterrupt() {
    }

    @Override // android.accessibilityservice.AccessibilityService
    public final void onServiceConnected() {
        super.onServiceConnected();
        U = this;
        try {
            File file = W5.a;
            W5.b(getApplicationContext());
            W5.c("A11Y connected");
        } catch (Throwable unused) {
        }
        try {
            getApplicationContext().getSharedPreferences("maya_a11y", 0).edit().putLong("connected_at", System.currentTimeMillis()).apply();
        } catch (Throwable unused2) {
        }
        if (!this.Q) {
            try {
                IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
                if (Build.VERSION.SDK_INT >= 33) {
                    registerReceiver(this.P, intentFilter, 4);
                } else {
                    registerReceiver(this.P, intentFilter);
                }
                this.Q = true;
            } catch (Throwable unused3) {
            }
        }
        PG1.a.j(this);
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        try {
            File file = W5.a;
            W5.b(getApplicationContext());
            W5.c("A11Y unbound");
        } catch (Throwable unused) {
        }
        if (this.Q) {
            try {
                unregisterReceiver(this.P);
            } catch (Throwable unused2) {
            }
        }
        this.Q = false;
        try {
            C4634hg2 c4634hg2 = (C4634hg2) this.O.getValue();
            c4634hg2.b.post(new RunnableC3631dg2(c4634hg2, 0));
        } catch (Throwable unused3) {
        }
        if (U == this) {
            U = null;
        }
        return super.onUnbind(intent);
    }

    public final AccessibilityNodeInfo q(String str) {
        List<AccessibilityNodeInfo> findAccessibilityNodeInfosByViewId;
        AccessibilityNodeInfo rootInActiveWindow = getRootInActiveWindow();
        Object obj = null;
        if (rootInActiveWindow == null || (findAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId(str)) == null) {
            return null;
        }
        Iterator<T> it = findAccessibilityNodeInfosByViewId.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (y((AccessibilityNodeInfo) next)) {
                obj = next;
                break;
            }
        }
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
        return accessibilityNodeInfo == null ? (AccessibilityNodeInfo) SK.M(findAccessibilityNodeInfosByViewId) : accessibilityNodeInfo;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0019, code lost:
    
        if (y(r0) != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AccessibilityNodeInfo r() {
        Object obj;
        AccessibilityNodeInfo rootInActiveWindow = getRootInActiveWindow();
        Object obj2 = null;
        if (rootInActiveWindow == null) {
            return null;
        }
        try {
            AccessibilityNodeInfo findFocus = rootInActiveWindow.findFocus(1);
            if (findFocus != null) {
                if (findFocus.isEditable()) {
                }
                findFocus = null;
                if (findFocus != null) {
                    return findFocus;
                }
            }
        } catch (Exception unused) {
        }
        ArrayList i = i(ZR0.V);
        ArrayList arrayList = new ArrayList();
        Iterator it = i.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (y((AccessibilityNodeInfo) next)) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (((AccessibilityNodeInfo) obj).isFocused()) {
                break;
            }
        }
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
        if (accessibilityNodeInfo != null) {
            return accessibilityNodeInfo;
        }
        Iterator it3 = arrayList.iterator();
        if (it3.hasNext()) {
            obj2 = it3.next();
            if (it3.hasNext()) {
                C1937Sq e = e((AccessibilityNodeInfo) obj2);
                int e2 = e != null ? e.e() : 0;
                do {
                    Object next2 = it3.next();
                    C1937Sq e3 = e((AccessibilityNodeInfo) next2);
                    int e4 = e3 != null ? e3.e() : 0;
                    if (e2 < e4) {
                        obj2 = next2;
                        e2 = e4;
                    }
                } while (it3.hasNext());
            }
        }
        AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj2;
        return accessibilityNodeInfo2 != null ? accessibilityNodeInfo2 : (AccessibilityNodeInfo) SK.M(i);
    }

    public final C4696hw0 s() {
        return (C4696hw0) this.T.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x009f -> B:11:0x00b6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00b3 -> B:11:0x00b6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(AccessibilityNodeInfo accessibilityNodeInfo, String str, CS cs) {
        C6581pT0 c6581pT0;
        int i;
        MayaAccessibilityService mayaAccessibilityService;
        String obj;
        MayaAccessibilityService mayaAccessibilityService2;
        String str2;
        int i2;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        int i3;
        if (cs instanceof C6581pT0) {
            c6581pT0 = (C6581pT0) cs;
            int i4 = c6581pT0.X;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c6581pT0.X = i4 - Integer.MIN_VALUE;
                Object obj2 = c6581pT0.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6581pT0.X;
                if (i != 0) {
                    LX2.c(obj2);
                    c6581pT0.Q = this;
                    c6581pT0.R = accessibilityNodeInfo;
                    c6581pT0.S = str;
                    c6581pT0.X = 1;
                    if (AbstractC4040fJ2.d(700L, c6581pT0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    mayaAccessibilityService = this;
                } else if (i == 1) {
                    str = c6581pT0.S;
                    accessibilityNodeInfo = c6581pT0.R;
                    mayaAccessibilityService = c6581pT0.Q;
                    LX2.c(obj2);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i3 = c6581pT0.U;
                    i2 = c6581pT0.T;
                    str2 = c6581pT0.S;
                    accessibilityNodeInfo2 = c6581pT0.R;
                    mayaAccessibilityService2 = c6581pT0.Q;
                    LX2.c(obj2);
                    accessibilityNodeInfo2.refresh();
                    CharSequence text = accessibilityNodeInfo2.getText();
                    String obj3 = text == null ? text.toString() : null;
                    if (obj3 == null) {
                        obj3 = "";
                    }
                    boolean isPassword = accessibilityNodeInfo2.isPassword();
                    mayaAccessibilityService2.getClass();
                    if (!AbstractC4797iK2.b(obj3, str2, isPassword)) {
                        return Boolean.TRUE;
                    }
                    i3++;
                    if (i3 >= i2) {
                        return Boolean.FALSE;
                    }
                    if (i3 > 0) {
                        c6581pT0.Q = mayaAccessibilityService2;
                        c6581pT0.R = accessibilityNodeInfo2;
                        c6581pT0.S = str2;
                        c6581pT0.T = i2;
                        c6581pT0.U = i3;
                        c6581pT0.X = 2;
                        if (AbstractC4040fJ2.d(150L, c6581pT0) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                    accessibilityNodeInfo2.refresh();
                    CharSequence text2 = accessibilityNodeInfo2.getText();
                    if (text2 == null) {
                    }
                    if (obj3 == null) {
                    }
                    boolean isPassword2 = accessibilityNodeInfo2.isPassword();
                    mayaAccessibilityService2.getClass();
                    if (!AbstractC4797iK2.b(obj3, str2, isPassword2)) {
                    }
                }
                accessibilityNodeInfo.refresh();
                CharSequence text3 = accessibilityNodeInfo.getText();
                obj = text3 == null ? text3.toString() : null;
                if (obj == null) {
                    obj = "";
                }
                mayaAccessibilityService.getClass();
                if (!AbstractC4797iK2.b(obj, str, false)) {
                    return Boolean.TRUE;
                }
                Bundle bundle = new Bundle();
                bundle.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", str);
                accessibilityNodeInfo.performAction(1);
                if (!accessibilityNodeInfo.performAction(2097152, bundle)) {
                    return Boolean.FALSE;
                }
                mayaAccessibilityService2 = mayaAccessibilityService;
                str2 = str;
                i2 = 4;
                accessibilityNodeInfo2 = accessibilityNodeInfo;
                i3 = 0;
                if (i3 >= i2) {
                }
            }
        }
        c6581pT0 = new C6581pT0(this, cs);
        Object obj22 = c6581pT0.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6581pT0.X;
        if (i != 0) {
        }
        accessibilityNodeInfo.refresh();
        CharSequence text32 = accessibilityNodeInfo.getText();
        if (text32 == null) {
        }
        if (obj == null) {
        }
        mayaAccessibilityService.getClass();
        if (!AbstractC4797iK2.b(obj, str, false)) {
        }
    }

    public final Set x() {
        String obj;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.S < 60000 && this.S != 0) {
            return this.R;
        }
        HashSet hashSet = new HashSet();
        try {
            String string = Settings.Secure.getString(getContentResolver(), "default_input_method");
            String str = null;
            if (string != null && (obj = AbstractC1564Pa2.s0(string).toString()) != null) {
                String l0 = AbstractC1564Pa2.l0(obj, '/', obj);
                if (l0.length() > 0) {
                    str = l0;
                }
            }
            if (str != null) {
                hashSet.add(str);
            }
        } catch (Throwable unused) {
        }
        try {
            Iterator<T> it = ((InputMethodManager) getSystemService("input_method")).getEnabledInputMethodList().iterator();
            while (it.hasNext()) {
                hashSet.add(((InputMethodInfo) it.next()).getPackageName());
            }
        } catch (Throwable unused2) {
        }
        hashSet.remove(getPackageName());
        this.R = hashSet;
        this.S = elapsedRealtime;
        return hashSet;
    }

    public final boolean y(AccessibilityNodeInfo accessibilityNodeInfo) {
        C1937Sq e;
        if (accessibilityNodeInfo == null || !accessibilityNodeInfo.isVisibleToUser() || (e = e(accessibilityNodeInfo)) == null) {
            return false;
        }
        return e.h(K());
    }

    public final ArrayList z(String str) {
        ArrayList E = E(str, true);
        return true ^ E.isEmpty() ? E : E(str, false);
    }
}
