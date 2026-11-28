package defpackage;

import android.accessibilityservice.GestureDescription;
import android.content.Context;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class LC2 {
    public final Context a;
    public final C9014zC2 b;

    public LC2(Context context, C9014zC2 c9014zC2) {
        this.a = context;
        this.b = c9014zC2;
    }

    public static int a(MayaAccessibilityService mayaAccessibilityService, String str, String str2) {
        String obj;
        List<AccessibilityNodeInfo> n = mayaAccessibilityService.n(str + ":id/message_text");
        if (n.isEmpty()) {
            n = f(mayaAccessibilityService, str);
        }
        int i = 0;
        if (!n.isEmpty()) {
            for (AccessibilityNodeInfo accessibilityNodeInfo : n) {
                if (mayaAccessibilityService.y(accessibilityNodeInfo)) {
                    CharSequence text = accessibilityNodeInfo.getText();
                    if (TX2.b((text == null || (obj = text.toString()) == null) ? null : AbstractC1564Pa2.s0(obj).toString(), str2) && (i = i + 1) < 0) {
                        TK.r();
                        throw null;
                    }
                }
            }
        }
        return i;
    }

    public static AccessibilityNodeInfo b(MayaAccessibilityService mayaAccessibilityService, String str) {
        Object obj;
        AccessibilityNodeInfo q = mayaAccessibilityService.q(str + ":id/menuitem_delete");
        if (q != null) {
            return q;
        }
        Iterator it = mayaAccessibilityService.i(C4514hC2.Q).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (mayaAccessibilityService.y((AccessibilityNodeInfo) obj)) {
                break;
            }
        }
        return (AccessibilityNodeInfo) obj;
    }

    public static Object c(MayaAccessibilityService mayaAccessibilityService, List list, JC2 jc2) {
        Object obj;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            Set set = LW.a;
            if (LW.a((String) ((C1727Qp1) obj).N)) {
                break;
            }
        }
        C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
        if (c1727Qp1 != null) {
            mayaAccessibilityService.h((AccessibilityNodeInfo) c1727Qp1.O);
        } else {
            mayaAccessibilityService.performGlobalAction(1);
        }
        Object d = AbstractC4040fJ2.d(260L, jc2);
        return d == EnumC7579tT.N ? d : C0589Fq2.a;
    }

    public static Object e(MayaAccessibilityService mayaAccessibilityService, JC2 jc2) {
        mayaAccessibilityService.performGlobalAction(1);
        Object d = AbstractC4040fJ2.d(260L, jc2);
        return d == EnumC7579tT.N ? d : C0589Fq2.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList f(MayaAccessibilityService mayaAccessibilityService, String str) {
        int i;
        Iterator it;
        int f = mayaAccessibilityService.K().f();
        AccessibilityNodeInfo q = mayaAccessibilityService.q(str + ":id/entry");
        if (q != null) {
            Rect d = MayaAccessibilityService.d(q);
            Integer valueOf = d != null ? Integer.valueOf(d.top) : null;
            if (valueOf != null) {
                i = valueOf.intValue();
                int i2 = (int) (f * 0.1f);
                ArrayList i3 = mayaAccessibilityService.i(C4514hC2.S);
                ArrayList arrayList = new ArrayList();
                it = i3.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    Rect d2 = MayaAccessibilityService.d((AccessibilityNodeInfo) next);
                    if (d2 != null && d2.top > i2 && d2.bottom < i) {
                        arrayList.add(next);
                    }
                }
                return arrayList;
            }
        }
        i = (int) (f * 0.88f);
        int i22 = (int) (f * 0.1f);
        ArrayList i32 = mayaAccessibilityService.i(C4514hC2.S);
        ArrayList arrayList2 = new ArrayList();
        it = i32.iterator();
        while (it.hasNext()) {
        }
        return arrayList2;
    }

    public static final void g(int i, AccessibilityNodeInfo accessibilityNodeInfo, StringBuilder sb) {
        CharSequence contentDescription;
        String obj;
        if (accessibilityNodeInfo != null && i <= 4) {
            CharSequence text = accessibilityNodeInfo.getText();
            if ((text == null || AbstractC2396Xa2.p(text)) && (contentDescription = accessibilityNodeInfo.getContentDescription()) != null && (obj = contentDescription.toString()) != null) {
                if (!(!AbstractC2396Xa2.p(obj))) {
                    obj = null;
                }
                if (obj != null) {
                    sb.append(obj);
                    sb.append(' ');
                }
            }
            int childCount = accessibilityNodeInfo.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                g(i + 1, accessibilityNodeInfo.getChild(i2), sb);
            }
        }
    }

    public static AccessibilityNodeInfo i(MayaAccessibilityService mayaAccessibilityService, String str, IW iw) {
        Object obj;
        String obj2;
        List n = mayaAccessibilityService.n(str + ":id/message_text");
        if (n.isEmpty()) {
            n = f(mayaAccessibilityService, str);
        }
        Iterator it = n.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) next;
            if (mayaAccessibilityService.y(accessibilityNodeInfo)) {
                CharSequence text = accessibilityNodeInfo.getText();
                if (text != null && (obj2 = text.toString()) != null) {
                    obj = AbstractC1564Pa2.s0(obj2).toString();
                }
                if (obj == null) {
                    obj = "";
                }
                Rect d = MayaAccessibilityService.d(accessibilityNodeInfo);
                if (d != null) {
                    Set set = LW.a;
                    int i = d.left;
                    int i2 = d.top;
                    if (obj.equals(iw.a) && Math.abs(i2 - iw.d) <= 12 && Math.abs(i - iw.b) <= 12) {
                        obj = next;
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        return (AccessibilityNodeInfo) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, boolean z, int i, String str2, boolean z2, List list, CS cs) {
        HC2 hc2;
        int i2;
        List list2;
        boolean z3;
        LC2 lc2;
        CC2 cc2;
        if (cs instanceof HC2) {
            hc2 = (HC2) cs;
            int i3 = hc2.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                hc2.V = i3 - Integer.MIN_VALUE;
                HC2 hc22 = hc2;
                Object obj = hc22.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = hc22.V;
                if (i2 != 0) {
                    LX2.c(obj);
                    hc22.Q = this;
                    list2 = list;
                    hc22.R = list2;
                    z3 = z2;
                    hc22.S = z3;
                    hc22.V = 1;
                    obj = h(str, z, i, str2, z2, hc22);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    lc2 = this;
                } else {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z4 = hc22.S;
                    List list3 = hc22.R;
                    lc2 = hc22.Q;
                    LX2.c(obj);
                    z3 = z4;
                    list2 = list3;
                }
                cc2 = (CC2) obj;
                if (!(cc2 instanceof AC2)) {
                    return ((AC2) cc2).a;
                }
                if (!(cc2 instanceof BC2)) {
                    throw new RuntimeException();
                }
                BC2 bc2 = (BC2) cc2;
                List list4 = bc2.b;
                ArrayList arrayList = new ArrayList(UK.t(list4, 10));
                Iterator it = list4.iterator();
                while (it.hasNext()) {
                    arrayList.add(((IW) it.next()).a);
                }
                if (!arrayList.equals(list2)) {
                    return new EC2(arrayList, z3);
                }
                hc22.Q = null;
                hc22.R = null;
                hc22.V = 2;
                obj = lc2.j(bc2.a, bc2.b, z3, hc22);
                return obj == enumC7579tT ? enumC7579tT : obj;
            }
        }
        hc2 = new HC2(this, cs);
        HC2 hc222 = hc2;
        Object obj2 = hc222.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = hc222.V;
        if (i2 != 0) {
        }
        cc2 = (CC2) obj2;
        if (!(cc2 instanceof AC2)) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:178:0x034f, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x023d, code lost:
    
        r34 = r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x026d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x03f2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x040f -> B:14:0x0418). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(String str, boolean z, int i, String str2, boolean z2, CS cs) {
        IC2 ic2;
        int i2;
        String str3;
        boolean z3;
        boolean z4;
        Object a;
        LC2 lc2;
        String str4;
        MayaAccessibilityService mayaAccessibilityService;
        LC2 lc22;
        int i3;
        boolean z5;
        String str5;
        MayaAccessibilityService mayaAccessibilityService2;
        PB2 pb2;
        int g;
        int i4;
        Object obj;
        boolean z6;
        LC2 lc23;
        MayaAccessibilityService mayaAccessibilityService3;
        int i5;
        char c;
        int i6;
        int i7;
        List n;
        Iterator it;
        AbstractC6293oJ2 jw;
        AbstractC6293oJ2 kw;
        int i8;
        Rect d;
        Iterator it2;
        AccessibilityNodeInfo accessibilityNodeInfo;
        IW iw;
        String obj2;
        int i9 = i;
        if (cs instanceof IC2) {
            ic2 = (IC2) cs;
            int i10 = ic2.a0;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                ic2.a0 = i10 - Integer.MIN_VALUE;
                Object obj3 = ic2.Y;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = ic2.a0;
                if (i2 != 0) {
                    LX2.c(obj3);
                    if (i9 > 20) {
                        return new AC2(new FC2(9, String.valueOf(i)));
                    }
                    if (!this.b.p()) {
                        return new AC2(new FC2(2));
                    }
                    if (!WZ2.a(this.a)) {
                        return new AC2(new FC2(3));
                    }
                    C3707e c3707e = C3707e.a;
                    ic2.Q = this;
                    ic2.R = str;
                    str3 = str2;
                    ic2.S = str3;
                    z3 = z;
                    ic2.T = z3;
                    ic2.V = i9;
                    z4 = z2;
                    ic2.U = z4;
                    ic2.a0 = 1;
                    a = C3707e.a.a(2500L, ic2);
                    if (a == enumC7579tT) {
                        return enumC7579tT;
                    }
                    lc2 = this;
                    str4 = str;
                    obj3 = a;
                } else if (i2 == 1) {
                    boolean z7 = ic2.U;
                    int i11 = ic2.V;
                    z3 = ic2.T;
                    String str6 = (String) ic2.S;
                    str4 = ic2.R;
                    lc2 = ic2.Q;
                    LX2.c(obj3);
                    z4 = z7;
                    i9 = i11;
                    str3 = str6;
                } else if (i2 == 2) {
                    z5 = ic2.T;
                    i3 = ic2.V;
                    mayaAccessibilityService2 = (MayaAccessibilityService) ic2.S;
                    str5 = ic2.R;
                    lc22 = ic2.Q;
                    LX2.c(obj3);
                    pb2 = (PB2) obj3;
                    if (!(pb2 instanceof NB2)) {
                        return new AC2(new FC2(4, ((NB2) pb2).a));
                    }
                    boolean z8 = pb2 instanceof OB2;
                    ic2.Q = lc22;
                    ic2.R = str5;
                    ic2.S = mayaAccessibilityService2;
                    ic2.V = i3;
                    ic2.T = z5;
                    ic2.a0 = 3;
                    if (AbstractC4040fJ2.d(700L, ic2) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    g = mayaAccessibilityService2.K().g();
                    i4 = 0;
                    String k = lc22.b.k();
                    n = mayaAccessibilityService2.n(k.concat(":id/message_text"));
                    if (n.isEmpty()) {
                    }
                    ArrayList arrayList = new ArrayList();
                    it = n.iterator();
                    while (it.hasNext()) {
                    }
                    Set set = LW.a;
                    if (i3 <= 20) {
                    }
                    if (kw instanceof KW) {
                    }
                } else if (i2 == 3) {
                    z5 = ic2.T;
                    i3 = ic2.V;
                    mayaAccessibilityService2 = (MayaAccessibilityService) ic2.S;
                    str5 = ic2.R;
                    lc22 = ic2.Q;
                    LX2.c(obj3);
                    g = mayaAccessibilityService2.K().g();
                    i4 = 0;
                    String k2 = lc22.b.k();
                    n = mayaAccessibilityService2.n(k2.concat(":id/message_text"));
                    if (n.isEmpty()) {
                    }
                    ArrayList arrayList2 = new ArrayList();
                    it = n.iterator();
                    while (it.hasNext()) {
                    }
                    Set set2 = LW.a;
                    if (i3 <= 20) {
                    }
                    if (kw instanceof KW) {
                    }
                } else if (i2 == 4) {
                    i7 = ic2.X;
                    int i12 = ic2.W;
                    boolean z9 = ic2.T;
                    int i13 = ic2.V;
                    mayaAccessibilityService3 = (MayaAccessibilityService) ic2.S;
                    String str7 = ic2.R;
                    LC2 lc24 = ic2.Q;
                    LX2.c(obj3);
                    z6 = z9;
                    i5 = i12;
                    i3 = i13;
                    str5 = str7;
                    obj = obj3;
                    i6 = 1;
                    c = 2;
                    lc23 = lc24;
                    if (((Boolean) obj).booleanValue()) {
                    }
                } else {
                    if (i2 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i14 = ic2.X;
                    int i15 = ic2.W;
                    boolean z10 = ic2.T;
                    i3 = ic2.V;
                    MayaAccessibilityService mayaAccessibilityService4 = (MayaAccessibilityService) ic2.S;
                    str5 = ic2.R;
                    LC2 lc25 = ic2.Q;
                    LX2.c(obj3);
                    i4 = i14;
                    i6 = 1;
                    c = 2;
                    z5 = z10;
                    g = i15;
                    mayaAccessibilityService2 = mayaAccessibilityService4;
                    lc22 = lc25;
                    String k22 = lc22.b.k();
                    n = mayaAccessibilityService2.n(k22.concat(":id/message_text"));
                    if (n.isEmpty()) {
                        n = f(mayaAccessibilityService2, k22);
                    }
                    ArrayList arrayList22 = new ArrayList();
                    it = n.iterator();
                    while (it.hasNext()) {
                        AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) it.next();
                        AccessibilityNodeInfo accessibilityNodeInfo3 = null;
                        if (mayaAccessibilityService2.y(accessibilityNodeInfo2)) {
                            CharSequence text = accessibilityNodeInfo2.getText();
                            String obj4 = (text == null || (obj2 = text.toString()) == null) ? null : AbstractC1564Pa2.s0(obj2).toString();
                            String str8 = obj4 == null ? "" : obj4;
                            if (str8.length() != 0 && (d = MayaAccessibilityService.d(accessibilityNodeInfo2)) != null) {
                                int i16 = d.left;
                                int i17 = d.right;
                                int i18 = d.top;
                                AccessibilityNodeInfo parent = accessibilityNodeInfo2.getParent();
                                int i19 = 0;
                                while (true) {
                                    it2 = it;
                                    if (parent == null || i19 >= 6) {
                                        break;
                                    }
                                    int i20 = i19 + 1;
                                    String viewIdResourceName = parent.getViewIdResourceName();
                                    if (viewIdResourceName == null) {
                                        viewIdResourceName = "";
                                    }
                                    accessibilityNodeInfo = accessibilityNodeInfo2;
                                    if (AbstractC1564Pa2.x(viewIdResourceName, "conversation_row", false) || AbstractC1564Pa2.x(viewIdResourceName, "message_row", false) || parent.isLongClickable()) {
                                        break;
                                    }
                                    parent = parent.getParent();
                                    it = it2;
                                    i19 = i20;
                                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                                    AccessibilityNodeInfo accessibilityNodeInfo4 = accessibilityNodeInfo3 != null ? accessibilityNodeInfo : accessibilityNodeInfo3;
                                    StringBuilder sb = new StringBuilder();
                                    g(0, accessibilityNodeInfo4, sb);
                                    iw = new IW(i16, i17, i18, str8, AbstractC1564Pa2.s0(sb.toString()).toString());
                                    if (iw != null) {
                                        arrayList22.add(iw);
                                    }
                                    it = it2;
                                }
                                accessibilityNodeInfo3 = parent;
                                if (accessibilityNodeInfo3 != null) {
                                }
                                StringBuilder sb2 = new StringBuilder();
                                g(0, accessibilityNodeInfo4, sb2);
                                iw = new IW(i16, i17, i18, str8, AbstractC1564Pa2.s0(sb2.toString()).toString());
                                if (iw != null) {
                                }
                                it = it2;
                            }
                        }
                        it2 = it;
                        iw = null;
                        if (iw != null) {
                        }
                        it = it2;
                    }
                    Set set22 = LW.a;
                    if (i3 <= 20) {
                        kw = new JW(5);
                    } else {
                        int i21 = 5;
                        if (arrayList22.isEmpty()) {
                            kw = new JW(1);
                        } else {
                            List k0 = SK.k0(arrayList22, new IT(i21));
                            String obj5 = AbstractC1564Pa2.s0(str5).toString();
                            if (obj5.length() != 0) {
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj6 : k0) {
                                    if (AbstractC1564Pa2.x(((IW) obj6).a, obj5, true)) {
                                        arrayList3.add(obj6);
                                    }
                                }
                                k0 = arrayList3;
                            }
                            if (k0.isEmpty()) {
                                kw = new JW(2);
                            } else {
                                if (z5) {
                                    ArrayList arrayList4 = new ArrayList();
                                    Iterator it3 = k0.iterator();
                                    while (true) {
                                        boolean hasNext = it3.hasNext();
                                        Set set3 = LW.a;
                                        if (!hasNext) {
                                            break;
                                        }
                                        Object next = it3.next();
                                        if (TX2.b(LW.d((IW) next, g), Boolean.TRUE)) {
                                            arrayList4.add(next);
                                        }
                                    }
                                    if (!arrayList4.isEmpty()) {
                                        kw = new KW(SK.l0(arrayList4, i3 < 1 ? 1 : i3));
                                    } else {
                                        if (!k0.isEmpty()) {
                                            Iterator it4 = k0.iterator();
                                            while (it4.hasNext()) {
                                                if (LW.d((IW) it4.next(), g) == null) {
                                                    break;
                                                }
                                            }
                                        }
                                        boolean z11 = false;
                                        jw = new JW(z11 ? 4 : 3);
                                    }
                                } else {
                                    jw = new KW(SK.l0(k0, i3 < 1 ? 1 : i3));
                                }
                                kw = jw;
                            }
                        }
                    }
                    if (kw instanceof KW) {
                        if (!(kw instanceof JW)) {
                            c = 2;
                            i6 = 1;
                        } else {
                            if (!(!AbstractC2396Xa2.p(str5)) || ((JW) kw).b != 2 || i4 >= 4) {
                                int C = AbstractC8195vw.C(((JW) kw).b);
                                if (C == 0) {
                                    i8 = 5;
                                } else if (C == 1) {
                                    i8 = 6;
                                } else if (C == 2) {
                                    i8 = 7;
                                } else if (C == 3) {
                                    i8 = 8;
                                } else {
                                    if (C != 4) {
                                        throw new RuntimeException();
                                    }
                                    i8 = 9;
                                }
                                return new AC2(new FC2(i8));
                            }
                            i6 = 1;
                            c = 2;
                        }
                        int i22 = i4 + i6;
                        ic2.Q = lc22;
                        ic2.R = str5;
                        ic2.S = mayaAccessibilityService2;
                        ic2.V = i3;
                        ic2.T = z5;
                        ic2.W = g;
                        ic2.X = i22;
                        ic2.a0 = 4;
                        obj = mayaAccessibilityService2.P(false, ic2);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        z6 = z5;
                        i7 = i22;
                        LC2 lc26 = lc22;
                        mayaAccessibilityService3 = mayaAccessibilityService2;
                        i5 = g;
                        lc23 = lc26;
                        if (((Boolean) obj).booleanValue()) {
                            return new AC2(new FC2(6));
                        }
                        ic2.Q = lc23;
                        ic2.R = str5;
                        ic2.S = mayaAccessibilityService3;
                        ic2.V = i3;
                        ic2.T = z6;
                        ic2.W = i5;
                        ic2.X = i7;
                        ic2.a0 = 5;
                        int i23 = i7;
                        if (AbstractC4040fJ2.d(600L, ic2) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        z5 = z6;
                        i4 = i23;
                        LC2 lc27 = lc23;
                        g = i5;
                        mayaAccessibilityService2 = mayaAccessibilityService3;
                        lc22 = lc27;
                        String k222 = lc22.b.k();
                        n = mayaAccessibilityService2.n(k222.concat(":id/message_text"));
                        if (n.isEmpty()) {
                        }
                        ArrayList arrayList222 = new ArrayList();
                        it = n.iterator();
                        while (it.hasNext()) {
                        }
                        Set set222 = LW.a;
                        if (i3 <= 20) {
                        }
                        if (kw instanceof KW) {
                            return new BC2(mayaAccessibilityService2, ((KW) kw).b);
                        }
                    }
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj3;
                if (mayaAccessibilityService != null) {
                    return new AC2(new FC2(1, C3707e.f()));
                }
                C9014zC2 c9014zC2 = lc2.b;
                ic2.Q = lc2;
                ic2.R = str3;
                ic2.S = mayaAccessibilityService;
                ic2.V = i9;
                ic2.T = z4;
                ic2.a0 = 2;
                Object w = c9014zC2.w(ic2, str4, z3);
                if (w == enumC7579tT) {
                    return enumC7579tT;
                }
                lc22 = lc2;
                String str9 = str3;
                i3 = i9;
                z5 = z4;
                str5 = str9;
                mayaAccessibilityService2 = mayaAccessibilityService;
                obj3 = w;
                pb2 = (PB2) obj3;
                if (!(pb2 instanceof NB2)) {
                }
            }
        }
        ic2 = new IC2(this, cs);
        Object obj32 = ic2.Y;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = ic2.a0;
        if (i2 != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj32;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:160|(3:163|(2:212|213)(11:167|(10:170|(2:202|(2:204|(5:206|(1:208)|210|174|(5:(1:198)|181|182|(3:185|(2:187|(2:189|(2:191|(1:193)(1:194))))(1:195)|(2:154|155)(2:156|(1:158)(3:159|123|(2:125|126)(8:127|88|(3:91|(2:101|(1:103)(3:104|105|106))(2:95|(2:97|98)(1:99))|89)|108|109|(1:111)|112|(4:114|(1:116)|85|86)(2:117|(1:119)(3:120|43|(4:45|(1:47)|40|41)(2:(3:49|(2:50|(2:52|(1:54)(1:71))(2:72|73))|55)(3:74|(2:75|(2:77|(1:79)(1:81))(2:82|83))|80)|(2:57|(1:59)(7:60|36|(1:38)|29|(1:31)(1:34)|32|33))(2:61|(2:63|(1:65)(5:66|25|(1:27)|22|23))(2:67|(1:69)(4:70|13|(1:15)|(2:17|18)(2:19|20)))))))))))|184)(2:178|179))))(1:172)|173|174|(1:176)|(0)|181|182|(0)|184)|211|210|174|(0)|(0)|181|182|(0)|184)|199)|215|181|182|(0)|184) */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x021b, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x01e7, code lost:
    
        if (r15.f() > (r5.f() * 0.6d)) goto L73;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x002e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x049c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0458 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.graphics.Rect, java.util.Iterator, com.getmaya.android.automation.MayaAccessibilityService, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(MayaAccessibilityService mayaAccessibilityService, List list, boolean z, CS cs) {
        JC2 jc2;
        JC2 jc22;
        ArrayList arrayList;
        boolean z2;
        Object obj;
        boolean z3;
        C1937Sq c1937Sq;
        int i;
        boolean z4;
        boolean z5;
        Object obj2;
        List list2;
        List list3;
        String str;
        Map map;
        LC2 lc2;
        AccessibilityNodeInfo accessibilityNodeInfo;
        MayaAccessibilityService mayaAccessibilityService2;
        LC2 lc22;
        List list4;
        Rect rect;
        boolean z6;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        Map map2;
        Iterator it;
        IW iw;
        ?? r0;
        AccessibilityNodeInfo b;
        String str2;
        LC2 lc23;
        JC2 jc23;
        List list5;
        Map map3;
        MayaAccessibilityService mayaAccessibilityService3;
        List list6;
        Object obj3;
        C1727Qp1 c1727Qp1;
        List list7;
        LC2 lc24;
        MayaAccessibilityService mayaAccessibilityService4;
        LC2 lc25;
        MayaAccessibilityService mayaAccessibilityService5;
        Object obj4;
        MayaAccessibilityService mayaAccessibilityService6;
        MayaAccessibilityService mayaAccessibilityService7;
        MayaAccessibilityService mayaAccessibilityService8 = mayaAccessibilityService;
        int i2 = 1;
        if (cs instanceof JC2) {
            jc2 = (JC2) cs;
            int i3 = jc2.b0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                jc2.b0 = i3 - Integer.MIN_VALUE;
                jc22 = jc2;
                Object obj5 = jc22.Z;
                Object obj6 = EnumC7579tT.N;
                switch (jc22.b0) {
                    case 0:
                        LX2.c(obj5);
                        String k = this.b.k();
                        ArrayList arrayList2 = new ArrayList(UK.t(list, 10));
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((IW) it2.next()).a);
                        }
                        int e = CP0.e(UK.t(arrayList2, 10));
                        if (e < 16) {
                            e = 16;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(e);
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            Object next = it3.next();
                            linkedHashMap.put(next, new Integer(a(mayaAccessibilityService8, k, (String) next)));
                        }
                        AccessibilityNodeInfo i4 = i(mayaAccessibilityService8, k, (IW) SK.K(list));
                        if (i4 == null) {
                            return new FC2(10, "message gone");
                        }
                        if (i4.isLongClickable() && i4.isEnabled() && i4.performAction(32)) {
                            arrayList = arrayList2;
                            z3 = true;
                        } else {
                            C1937Sq e2 = MayaAccessibilityService.e(i4);
                            C1937Sq K = mayaAccessibilityService.K();
                            int i5 = 0;
                            AccessibilityNodeInfo parent = i4.getParent();
                            for (int i6 = 5; parent != null && i5 < i6; i6 = 5) {
                                int i7 = i5 + i2;
                                if (parent.isLongClickable() && parent.isEnabled()) {
                                    C1937Sq e3 = MayaAccessibilityService.e(parent);
                                    if (e2 != null && e3 != null) {
                                        if (e3.i() || !e3.b(e2.d(), e2.e())) {
                                            c1937Sq = e2;
                                            arrayList = arrayList2;
                                            i = i7;
                                        } else if (K.c() > 0) {
                                            c1937Sq = e2;
                                            arrayList = arrayList2;
                                            i = i7;
                                            if (e3.c() <= K.c() * 0.5d) {
                                                if (K.f() > 0) {
                                                    break;
                                                }
                                                z4 = true;
                                                if (z4 || !parent.performAction(32)) {
                                                    if (z4) {
                                                    }
                                                    z2 = i4.refresh();
                                                    if (z2) {
                                                        C1937Sq e4 = MayaAccessibilityService.e(i4);
                                                        if (e4 != null) {
                                                            C1937Sq a = e4.a(mayaAccessibilityService.K());
                                                            if (!a.i()) {
                                                                float d = a.d();
                                                                float e5 = a.e();
                                                                Path path = new Path();
                                                                path.moveTo(d, e5);
                                                                obj = null;
                                                                z3 = mayaAccessibilityService8.dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, 650L)).build(), null, null);
                                                                if (z3) {
                                                                    C4634hg2 c4634hg2 = (C4634hg2) mayaAccessibilityService8.O.getValue();
                                                                    if (XO.l) {
                                                                        c4634hg2.b.post(new RunnableC3881eg2(c4634hg2, d, e5));
                                                                    } else {
                                                                        c4634hg2.getClass();
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            obj = null;
                                                            z3 = false;
                                                        }
                                                        if (z3) {
                                                            return new FC2(10, "long press");
                                                        }
                                                        InterfaceC0439Ef0 c5241k62 = new C5241k62(this, mayaAccessibilityService8, k, 18);
                                                        jc22.Q = this;
                                                        jc22.R = mayaAccessibilityService8;
                                                        jc22.S = list;
                                                        jc22.T = k;
                                                        ArrayList arrayList3 = arrayList;
                                                        jc22.U = arrayList3;
                                                        jc22.V = linkedHashMap;
                                                        z5 = z;
                                                        jc22.Y = z5;
                                                        jc22.b0 = 1;
                                                        obj2 = obj;
                                                        obj5 = mayaAccessibilityService.a0(3000L, 250L, c5241k62, jc22);
                                                        if (obj5 == obj6) {
                                                            return obj6;
                                                        }
                                                        list2 = list;
                                                        list3 = arrayList3;
                                                        str = k;
                                                        map = linkedHashMap;
                                                        lc2 = this;
                                                        accessibilityNodeInfo = (AccessibilityNodeInfo) obj5;
                                                        if (accessibilityNodeInfo != null) {
                                                            return new FC2(10, "selection mode");
                                                        }
                                                        mayaAccessibilityService8.getClass();
                                                        Rect d2 = MayaAccessibilityService.d(accessibilityNodeInfo);
                                                        Iterator it4 = SK.F(list2, 1).iterator();
                                                        mayaAccessibilityService2 = mayaAccessibilityService8;
                                                        lc22 = lc2;
                                                        list4 = list3;
                                                        rect = d2;
                                                        z6 = z5;
                                                        accessibilityNodeInfo2 = accessibilityNodeInfo;
                                                        map2 = map;
                                                        it = it4;
                                                        r0 = obj2;
                                                        while (it.hasNext()) {
                                                            IW iw2 = (IW) it.next();
                                                            lc22.getClass();
                                                            AccessibilityNodeInfo i8 = i(mayaAccessibilityService2, str, iw2);
                                                            if (i8 == null || !mayaAccessibilityService2.h(i8)) {
                                                                jc22.Q = iw2;
                                                                jc22.R = r0;
                                                                jc22.S = r0;
                                                                jc22.T = r0;
                                                                jc22.U = r0;
                                                                jc22.V = r0;
                                                                jc22.W = r0;
                                                                jc22.X = r0;
                                                                jc22.b0 = 2;
                                                                if (e(mayaAccessibilityService2, jc22) == obj6) {
                                                                    return obj6;
                                                                }
                                                                iw = iw2;
                                                                return new FC2(10, AbstractC1564Pa2.p0(40, iw.a));
                                                            }
                                                            jc22.Q = lc22;
                                                            jc22.R = mayaAccessibilityService2;
                                                            jc22.S = str;
                                                            jc22.T = list4;
                                                            jc22.U = map2;
                                                            jc22.V = accessibilityNodeInfo2;
                                                            jc22.W = rect;
                                                            jc22.X = it;
                                                            jc22.Y = z6;
                                                            jc22.b0 = 3;
                                                            if (AbstractC4040fJ2.d(260L, jc22) == obj6) {
                                                                return obj6;
                                                            }
                                                        }
                                                        lc22.getClass();
                                                        b = b(mayaAccessibilityService2, str);
                                                        if (b != null) {
                                                            accessibilityNodeInfo2 = b;
                                                        }
                                                        if (mayaAccessibilityService2.h(accessibilityNodeInfo2)) {
                                                            jc22.Q = r0;
                                                            jc22.R = r0;
                                                            jc22.S = r0;
                                                            jc22.T = r0;
                                                            jc22.U = r0;
                                                            jc22.V = r0;
                                                            jc22.W = r0;
                                                            jc22.X = r0;
                                                            jc22.b0 = 4;
                                                            if (e(mayaAccessibilityService2, jc22) == obj6) {
                                                                return obj6;
                                                            }
                                                            return new FC2(11, "delete control");
                                                        }
                                                        InterfaceC0439Ef0 c5241k622 = new C5241k62(lc22, mayaAccessibilityService2, rect, 17);
                                                        jc22.Q = lc22;
                                                        jc22.R = mayaAccessibilityService2;
                                                        jc22.S = str;
                                                        jc22.T = list4;
                                                        jc22.U = map2;
                                                        jc22.V = r0;
                                                        jc22.W = r0;
                                                        jc22.X = r0;
                                                        jc22.Y = z6;
                                                        jc22.b0 = 5;
                                                        Object a0 = mayaAccessibilityService2.a0(4000L, 250L, c5241k622, jc22);
                                                        if (a0 == obj6) {
                                                            return obj6;
                                                        }
                                                        str2 = str;
                                                        lc23 = lc22;
                                                        jc23 = jc22;
                                                        list5 = list4;
                                                        map3 = map2;
                                                        obj5 = a0;
                                                        mayaAccessibilityService3 = r0;
                                                        list6 = (List) obj5;
                                                        if (list6 != null) {
                                                            jc23.Q = mayaAccessibilityService3;
                                                            jc23.R = mayaAccessibilityService3;
                                                            jc23.S = mayaAccessibilityService3;
                                                            jc23.T = mayaAccessibilityService3;
                                                            jc23.U = mayaAccessibilityService3;
                                                            jc23.b0 = 6;
                                                            lc23.getClass();
                                                            if (e(mayaAccessibilityService2, jc23) == obj6) {
                                                                return obj6;
                                                            }
                                                            return new FC2(11);
                                                        }
                                                        if (z6) {
                                                            Iterator it5 = list6.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    obj4 = it5.next();
                                                                    Set set = LW.a;
                                                                    if (LW.b((String) ((C1727Qp1) obj4).N)) {
                                                                    }
                                                                } else {
                                                                    obj4 = mayaAccessibilityService3;
                                                                }
                                                            }
                                                            c1727Qp1 = (C1727Qp1) obj4;
                                                        } else {
                                                            Iterator it6 = list6.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    obj3 = it6.next();
                                                                    Set set2 = LW.a;
                                                                    if (LW.c((String) ((C1727Qp1) obj3).N)) {
                                                                    }
                                                                } else {
                                                                    obj3 = mayaAccessibilityService3;
                                                                }
                                                            }
                                                            c1727Qp1 = (C1727Qp1) obj3;
                                                        }
                                                        if (c1727Qp1 == null) {
                                                            jc23.Q = lc23;
                                                            jc23.R = mayaAccessibilityService2;
                                                            jc23.S = mayaAccessibilityService3;
                                                            jc23.T = mayaAccessibilityService3;
                                                            jc23.U = mayaAccessibilityService3;
                                                            jc23.Y = z6;
                                                            jc23.b0 = 7;
                                                            lc23.getClass();
                                                            if (c(mayaAccessibilityService2, list6, jc23) == obj6) {
                                                                return obj6;
                                                            }
                                                            lc25 = lc23;
                                                            mayaAccessibilityService5 = mayaAccessibilityService2;
                                                            jc22 = jc23;
                                                            mayaAccessibilityService6 = mayaAccessibilityService3;
                                                            jc22.Q = mayaAccessibilityService6;
                                                            jc22.R = mayaAccessibilityService6;
                                                            jc22.Y = z6;
                                                            jc22.b0 = 8;
                                                            lc25.getClass();
                                                            if (e(mayaAccessibilityService5, jc22) == obj6) {
                                                                return obj6;
                                                            }
                                                            return new FC2(z6 ? 12 : 11);
                                                        }
                                                        if (mayaAccessibilityService2.h((AccessibilityNodeInfo) c1727Qp1.O)) {
                                                            InterfaceC0439Ef0 c1461Ob = new C1461Ob(list5, lc23, mayaAccessibilityService2, str2, map3, 24);
                                                            jc23.Q = list5;
                                                            jc23.R = mayaAccessibilityService3;
                                                            jc23.S = mayaAccessibilityService3;
                                                            jc23.T = mayaAccessibilityService3;
                                                            jc23.U = mayaAccessibilityService3;
                                                            jc23.Y = z6;
                                                            jc23.b0 = 11;
                                                            obj5 = mayaAccessibilityService2.a0(5000L, 250L, c1461Ob, jc23);
                                                            if (obj5 == obj6) {
                                                                return obj6;
                                                            }
                                                            list7 = list5;
                                                            Boolean bool = (Boolean) obj5;
                                                            return !(bool != null ? bool.booleanValue() : false) ? new DC2(list7, z6) : new FC2(13);
                                                        }
                                                        jc23.Q = lc23;
                                                        jc23.R = mayaAccessibilityService2;
                                                        jc23.S = mayaAccessibilityService3;
                                                        jc23.T = mayaAccessibilityService3;
                                                        jc23.U = mayaAccessibilityService3;
                                                        jc23.b0 = 9;
                                                        lc23.getClass();
                                                        if (c(mayaAccessibilityService2, list6, jc23) == obj6) {
                                                            return obj6;
                                                        }
                                                        lc24 = lc23;
                                                        mayaAccessibilityService4 = mayaAccessibilityService2;
                                                        jc22 = jc23;
                                                        mayaAccessibilityService7 = mayaAccessibilityService3;
                                                        jc22.Q = mayaAccessibilityService7;
                                                        jc22.R = mayaAccessibilityService7;
                                                        jc22.b0 = 10;
                                                        lc24.getClass();
                                                        if (e(mayaAccessibilityService4, jc22) == obj6) {
                                                            return obj6;
                                                        }
                                                        return new FC2(11, "choice tap");
                                                    }
                                                    z3 = false;
                                                } else {
                                                    z3 = true;
                                                }
                                            }
                                        }
                                        z4 = false;
                                        if (z4) {
                                        }
                                        if (z4) {
                                        }
                                        z2 = i4.refresh();
                                        if (z2) {
                                        }
                                        z3 = false;
                                    }
                                    c1937Sq = e2;
                                    arrayList = arrayList2;
                                    i = i7;
                                    z4 = true;
                                    if (z4) {
                                    }
                                    if (z4) {
                                    }
                                    z2 = i4.refresh();
                                    if (z2) {
                                    }
                                    z3 = false;
                                } else {
                                    c1937Sq = e2;
                                    arrayList = arrayList2;
                                    i = i7;
                                }
                                parent = parent.getParent();
                                e2 = c1937Sq;
                                arrayList2 = arrayList;
                                i5 = i;
                                i2 = 1;
                            }
                            arrayList = arrayList2;
                            z2 = i4.refresh();
                            if (z2) {
                            }
                            z3 = false;
                        }
                        obj = null;
                        if (z3) {
                        }
                        break;
                    case 1:
                        boolean z7 = jc22.Y;
                        map = (Map) jc22.V;
                        list3 = (List) jc22.U;
                        str = (String) jc22.T;
                        list2 = (List) jc22.S;
                        mayaAccessibilityService8 = jc22.R;
                        lc2 = (LC2) jc22.Q;
                        LX2.c(obj5);
                        z5 = z7;
                        obj2 = null;
                        accessibilityNodeInfo = (AccessibilityNodeInfo) obj5;
                        if (accessibilityNodeInfo != null) {
                        }
                        break;
                    case 2:
                        iw = (IW) jc22.Q;
                        LX2.c(obj5);
                        return new FC2(10, AbstractC1564Pa2.p0(40, iw.a));
                    case 3:
                        z6 = jc22.Y;
                        it = jc22.X;
                        rect = jc22.W;
                        AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) jc22.V;
                        Map map4 = (Map) jc22.U;
                        list4 = (List) jc22.T;
                        String str3 = (String) jc22.S;
                        mayaAccessibilityService2 = jc22.R;
                        lc22 = (LC2) jc22.Q;
                        LX2.c(obj5);
                        map2 = map4;
                        r0 = 0;
                        accessibilityNodeInfo2 = accessibilityNodeInfo3;
                        str = str3;
                        while (it.hasNext()) {
                        }
                        lc22.getClass();
                        b = b(mayaAccessibilityService2, str);
                        if (b != null) {
                        }
                        if (mayaAccessibilityService2.h(accessibilityNodeInfo2)) {
                        }
                        break;
                    case 4:
                        LX2.c(obj5);
                        return new FC2(11, "delete control");
                    case 5:
                        z6 = jc22.Y;
                        Map map5 = (Map) jc22.U;
                        List list8 = (List) jc22.T;
                        String str4 = (String) jc22.S;
                        MayaAccessibilityService mayaAccessibilityService9 = jc22.R;
                        LC2 lc26 = (LC2) jc22.Q;
                        LX2.c(obj5);
                        str2 = str4;
                        mayaAccessibilityService2 = mayaAccessibilityService9;
                        lc23 = lc26;
                        jc23 = jc22;
                        mayaAccessibilityService3 = null;
                        map3 = map5;
                        list5 = list8;
                        list6 = (List) obj5;
                        if (list6 != null) {
                        }
                        break;
                    case 6:
                        LX2.c(obj5);
                        return new FC2(11);
                    case 7:
                        z6 = jc22.Y;
                        mayaAccessibilityService5 = jc22.R;
                        lc25 = (LC2) jc22.Q;
                        LX2.c(obj5);
                        mayaAccessibilityService6 = null;
                        jc22.Q = mayaAccessibilityService6;
                        jc22.R = mayaAccessibilityService6;
                        jc22.Y = z6;
                        jc22.b0 = 8;
                        lc25.getClass();
                        if (e(mayaAccessibilityService5, jc22) == obj6) {
                        }
                        return new FC2(z6 ? 12 : 11);
                    case 8:
                        z6 = jc22.Y;
                        LX2.c(obj5);
                        return new FC2(z6 ? 12 : 11);
                    case 9:
                        mayaAccessibilityService4 = jc22.R;
                        lc24 = (LC2) jc22.Q;
                        LX2.c(obj5);
                        mayaAccessibilityService7 = null;
                        jc22.Q = mayaAccessibilityService7;
                        jc22.R = mayaAccessibilityService7;
                        jc22.b0 = 10;
                        lc24.getClass();
                        if (e(mayaAccessibilityService4, jc22) == obj6) {
                        }
                        return new FC2(11, "choice tap");
                    case 10:
                        LX2.c(obj5);
                        return new FC2(11, "choice tap");
                    case 11:
                        z6 = jc22.Y;
                        list7 = (List) jc22.Q;
                        LX2.c(obj5);
                        Boolean bool2 = (Boolean) obj5;
                        if (!(bool2 != null ? bool2.booleanValue() : false)) {
                        }
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        jc2 = new JC2(this, cs);
        jc22 = jc2;
        Object obj52 = jc22.Z;
        Object obj62 = EnumC7579tT.N;
        switch (jc22.b0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(String str, boolean z, int i, String str2, boolean z2, CS cs) {
        KC2 kc2;
        int i2;
        CC2 cc2;
        if (cs instanceof KC2) {
            kc2 = (KC2) cs;
            int i3 = kc2.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                kc2.T = i3 - Integer.MIN_VALUE;
                KC2 kc22 = kc2;
                Object obj = kc22.R;
                Object obj2 = EnumC7579tT.N;
                i2 = kc22.T;
                if (i2 != 0) {
                    LX2.c(obj);
                    kc22.Q = z2;
                    kc22.T = 1;
                    obj = h(str, z, i, str2, z2, kc22);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z2 = kc22.Q;
                    LX2.c(obj);
                }
                cc2 = (CC2) obj;
                if (!(cc2 instanceof AC2)) {
                    return ((AC2) cc2).a;
                }
                if (!(cc2 instanceof BC2)) {
                    throw new RuntimeException();
                }
                List list = ((BC2) cc2).b;
                ArrayList arrayList = new ArrayList(UK.t(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((IW) it.next()).a);
                }
                return new EC2(arrayList, z2);
            }
        }
        kc2 = new KC2(this, cs);
        KC2 kc222 = kc2;
        Object obj3 = kc222.R;
        Object obj22 = EnumC7579tT.N;
        i2 = kc222.T;
        if (i2 != 0) {
        }
        cc2 = (CC2) obj3;
        if (!(cc2 instanceof AC2)) {
        }
    }
}
