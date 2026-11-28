package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: dy0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3700dy0 {
    public static final AtomicInteger b = new AtomicInteger(0);
    public static final C4625he1 c = SN2.a();
    public static final C3886ei d = new C3886ei();
    public final Context a;

    public C3700dy0(Context context) {
        this.a = context;
    }

    public static ArrayList B(MayaAccessibilityService mayaAccessibilityService, String str) {
        List list = AbstractC1031Jx0.a;
        List n = mayaAccessibilityService.n("com.instagram.android:id/".concat(str));
        ArrayList arrayList = new ArrayList();
        for (Object obj : n) {
            if (mayaAccessibilityService.y((AccessibilityNodeInfo) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0043, code lost:
    
        if (r2 == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AccessibilityNodeInfo a(C3700dy0 c3700dy0, MayaAccessibilityService mayaAccessibilityService) {
        C1937Sq e;
        Object next;
        String obj;
        c3700dy0.getClass();
        Iterator it = B(mayaAccessibilityService, "control_option_text").iterator();
        Object obj2 = null;
        boolean z = false;
        while (true) {
            if (it.hasNext()) {
                Object next2 = it.next();
                CharSequence text = ((AccessibilityNodeInfo) next2).getText();
                if (TX2.b((text == null || (obj = text.toString()) == null) ? null : AbstractC1564Pa2.s0(obj).toString(), "Auto scroll")) {
                    if (z) {
                        break;
                    }
                    z = true;
                    obj2 = next2;
                }
            }
        }
        obj2 = null;
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj2;
        if (accessibilityNodeInfo == null || (e = MayaAccessibilityService.e(accessibilityNodeInfo)) == null) {
            return null;
        }
        ArrayList B = B(mayaAccessibilityService, "row_menu_item_switch");
        ArrayList arrayList = new ArrayList(UK.t(B, 10));
        Iterator it2 = B.iterator();
        while (it2.hasNext()) {
            C1937Sq e2 = MayaAccessibilityService.e((AccessibilityNodeInfo) it2.next());
            if (e2 == null) {
                e2 = new C1937Sq(0, 0, 0, 0);
            }
            arrayList.add(e2);
        }
        List list = AbstractC1031Jx0.a;
        C9196zw0 v0 = SK.v0(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = v0.iterator();
        while (true) {
            A10 a10 = (A10) it3;
            if (!a10.O.hasNext()) {
                break;
            }
            Object next3 = a10.next();
            C1937Sq c1937Sq = (C1937Sq) ((C8946yw0) next3).b;
            int i = c1937Sq.b;
            int e3 = e.e();
            if (i <= e3 && e3 <= c1937Sq.d) {
                arrayList2.add(next3);
            }
        }
        Iterator it4 = arrayList2.iterator();
        if (it4.hasNext()) {
            next = it4.next();
            if (it4.hasNext()) {
                int abs = Math.abs(((C1937Sq) ((C8946yw0) next).b).e() - e.e());
                do {
                    Object next4 = it4.next();
                    int abs2 = Math.abs(((C1937Sq) ((C8946yw0) next4).b).e() - e.e());
                    if (abs > abs2) {
                        next = next4;
                        abs = abs2;
                    }
                } while (it4.hasNext());
            }
        } else {
            next = null;
        }
        C8946yw0 c8946yw0 = (C8946yw0) next;
        Integer valueOf = c8946yw0 != null ? Integer.valueOf(c8946yw0.a) : null;
        if (valueOf != null) {
            return (AccessibilityNodeInfo) B.get(valueOf.intValue());
        }
        return null;
    }

    public static String e(C3776eG1 c3776eG1) {
        String g;
        String b2 = AbstractC1031Jx0.b(c3776eG1);
        return (b2 == null || (g = AbstractC1815Rl1.g(" (", b2, " ki)")) == null) ? "" : g;
    }

    public static List l(MayaAccessibilityService mayaAccessibilityService) {
        C1937Sq e;
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) SK.M(B(mayaAccessibilityService, "sticky_header_list"));
        H30 h30 = H30.N;
        if (accessibilityNodeInfo == null || (e = MayaAccessibilityService.e(accessibilityNodeInfo)) == null) {
            return h30;
        }
        ArrayList i = mayaAccessibilityService.i(new C2382Wx0(mayaAccessibilityService, e, 0));
        ArrayList arrayList = new ArrayList(UK.t(i, 10));
        Iterator it = i.iterator();
        while (it.hasNext()) {
            CharSequence text = ((AccessibilityNodeInfo) it.next()).getText();
            arrayList.add(text != null ? text.toString() : null);
        }
        return arrayList;
    }

    public static JSONObject m(int i) {
        JSONObject s = AbstractC8195vw.s("success", "message", (AbstractC1135Kx0.a[AbstractC8195vw.C(i)] == 3 ? "Abhi screen pe Instagram reel nahi chal rahi." : "Instagram khula hai par koi reel nahi chal rahi.").concat(" Pehle instagram_reels(action='open') se Reels kholo."), false);
        if (!AbstractC2396Xa2.p("nothing_to_do")) {
            s.put("_reason", "nothing_to_do");
        }
        return s;
    }

    public static JSONObject p(C3776eG1 c3776eG1) {
        return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Instagram Reels khul gayi", q(c3776eG1), "."), true);
    }

    public static String q(C3776eG1 c3776eG1) {
        String g;
        String b2 = AbstractC1031Jx0.b(c3776eG1);
        return (b2 == null || (g = AbstractC1815Rl1.g(" — abhi ", b2, " ki reel chal rahi hai")) == null) ? "" : g;
    }

    public static final AccessibilityNodeInfo s(C3700dy0 c3700dy0, MayaAccessibilityService mayaAccessibilityService, C1937Sq c1937Sq, String str) {
        Object obj;
        c3700dy0.getClass();
        Iterator it = B(mayaAccessibilityService, str).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            C1937Sq e = MayaAccessibilityService.e((AccessibilityNodeInfo) obj);
            if (c1937Sq == null || e == null || c1937Sq.b(e.d(), e.e())) {
                break;
            }
        }
        return (AccessibilityNodeInfo) obj;
    }

    public static JSONObject u() {
        JSONObject s = AbstractC8195vw.s("success", "message", C3707e.f(), false);
        if (!AbstractC2396Xa2.p("needs_permission")) {
            s.put("_reason", "needs_permission");
        }
        return s;
    }

    public static JSONObject w() {
        JSONObject s = AbstractC8195vw.s("success", "message", "Reel ke upar comments khule hain aur band nahi hue, isliye kuch nahi kiya.", false);
        if (!AbstractC2396Xa2.p("error")) {
            s.put("_reason", "error");
        }
        return s;
    }

    public static EnumC4529hG1 y(EnumC4529hG1 enumC4529hG1) {
        List list = AbstractC1031Jx0.a;
        String c2 = C8266wD0.c(3, 0L);
        EnumC4529hG1 enumC4529hG12 = null;
        String obj = c2 != null ? AbstractC1564Pa2.s0(c2).toString() : null;
        if (obj == null) {
            obj = "";
        }
        if (obj.length() != 0) {
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            int length = obj.length();
            for (int i = 0; i < length; i++) {
                char charAt = obj.charAt(i);
                int type = Character.getType(charAt);
                if (Character.isLetterOrDigit(charAt) || type == 6 || type == 8) {
                    sb.append(Character.toLowerCase(charAt));
                } else if (sb.length() > 0) {
                    arrayList.add(sb.toString());
                    sb.setLength(0);
                }
            }
            if (sb.length() > 0) {
                arrayList.add(sb.toString());
            }
            String R = SK.R(arrayList, "", null, null, null, 62);
            boolean l = AbstractC1031Jx0.l(arrayList, R, AbstractC1031Jx0.b, AbstractC1031Jx0.c);
            boolean l2 = AbstractC1031Jx0.l(arrayList, R, AbstractC1031Jx0.d, AbstractC1031Jx0.e);
            if (l && !l2) {
                enumC4529hG12 = EnumC4529hG1.N;
            } else if (l2 && !l) {
                enumC4529hG12 = EnumC4529hG1.O;
            }
        }
        return enumC4529hG12 == null ? enumC4529hG1 : enumC4529hG12;
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x035a, code lost:
    
        if (r2 != false) goto L150;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, QG1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x0478 -> B:14:0x047b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x048d -> B:19:0x048b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A(EnumC4529hG1 enumC4529hG1, CS cs) {
        C3450cy0 c3450cy0;
        int i;
        EnumC4529hG1 enumC4529hG12;
        Object a;
        C3700dy0 c3700dy0;
        MayaAccessibilityService mayaAccessibilityService;
        C3776eG1 r;
        EnumC4529hG1 enumC4529hG13;
        int j;
        EnumC4529hG1 enumC4529hG14;
        C3776eG1 c3776eG1;
        String str;
        String str2;
        QG1 qg1;
        int i2;
        String str3;
        C3700dy0 c3700dy02;
        EnumC4529hG1 enumC4529hG15;
        int i3;
        C1727Qp1 c1727Qp1;
        boolean contains;
        boolean contains2;
        String str4;
        int i4;
        EnumC4529hG1 enumC4529hG16;
        C3700dy0 c3700dy03;
        C3776eG1 c3776eG12;
        MayaAccessibilityService mayaAccessibilityService2;
        int i5;
        QG1 qg12;
        int i6;
        C3776eG1 c3776eG13;
        int i7;
        boolean S;
        if (cs instanceof C3450cy0) {
            c3450cy0 = (C3450cy0) cs;
            int i8 = c3450cy0.c0;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c3450cy0.c0 = i8 - Integer.MIN_VALUE;
                Object obj = c3450cy0.a0;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3450cy0.c0;
                if (i != 0) {
                    LX2.c(obj);
                    C3707e c3707e = C3707e.a;
                    c3450cy0.Q = this;
                    enumC4529hG12 = enumC4529hG1;
                    c3450cy0.R = enumC4529hG12;
                    c3450cy0.c0 = 1;
                    a = C3707e.a.a(2500L, c3450cy0);
                    if (a == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c3700dy0 = this;
                } else if (i == 1) {
                    EnumC4529hG1 enumC4529hG17 = c3450cy0.R;
                    C3700dy0 c3700dy04 = c3450cy0.Q;
                    LX2.c(obj);
                    c3700dy0 = c3700dy04;
                    a = obj;
                    enumC4529hG12 = enumC4529hG17;
                } else if (i == 2) {
                    mayaAccessibilityService = c3450cy0.S;
                    enumC4529hG13 = c3450cy0.R;
                    c3700dy0 = c3450cy0.Q;
                    LX2.c(obj);
                    if (((Boolean) obj).booleanValue()) {
                        c3700dy0.getClass();
                        return w();
                    }
                    EnumC4529hG1 enumC4529hG18 = enumC4529hG13;
                    r = c3700dy0.r(mayaAccessibilityService);
                    enumC4529hG12 = enumC4529hG18;
                    j = AbstractC1031Jx0.j(r);
                    if (AbstractC1031Jx0.g(j)) {
                        return m(j);
                    }
                    c3450cy0.Q = c3700dy0;
                    c3450cy0.R = enumC4529hG12;
                    c3450cy0.S = mayaAccessibilityService;
                    c3450cy0.c0 = 3;
                    Object v = c3700dy0.v(mayaAccessibilityService, c3450cy0);
                    if (v == enumC7579tT) {
                        return enumC7579tT;
                    }
                    enumC4529hG14 = enumC4529hG12;
                    obj = v;
                    c3776eG1 = (C3776eG1) obj;
                    if (c3776eG1 != null) {
                    }
                } else if (i == 3) {
                    mayaAccessibilityService = c3450cy0.S;
                    enumC4529hG14 = c3450cy0.R;
                    c3700dy0 = c3450cy0.Q;
                    LX2.c(obj);
                    c3776eG1 = (C3776eG1) obj;
                    if (c3776eG1 != null) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Screen pe reel padh nahi paayi, isliye swipe nahi kiya.", false);
                        if (!AbstractC2396Xa2.p("error")) {
                            s.put("_reason", "error");
                        }
                        return s;
                    }
                    String e = AbstractC1031Jx0.e(c3776eG1);
                    ?? obj2 = new Object();
                    if (enumC4529hG14 == EnumC4529hG1.O) {
                        c3700dy0.getClass();
                        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) SK.M(B(mayaAccessibilityService, "clips_viewer_view_pager"));
                        if (accessibilityNodeInfo == null) {
                            c1727Qp1 = new C1727Qp1(null, null);
                        } else {
                            C5040jJ0 c5040jJ0 = new C5040jJ0();
                            int childCount = accessibilityNodeInfo.getChildCount();
                            for (int i9 = 0; i9 < childCount; i9++) {
                                AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i9);
                                if (child != null) {
                                    if (!child.isScrollable()) {
                                        child = null;
                                    }
                                    if (child != null) {
                                        c5040jJ0.add(child);
                                    }
                                }
                            }
                            c5040jJ0.add(accessibilityNodeInfo);
                            ListIterator listIterator = AbstractC4716i03.e(c5040jJ0).listIterator(0);
                            do {
                                C7910un0 c7910un0 = (C7910un0) listIterator;
                                if (!c7910un0.hasNext()) {
                                    str = null;
                                    c1727Qp1 = new C1727Qp1(null, null);
                                    break;
                                }
                                List<AccessibilityNodeInfo.AccessibilityAction> actionList = ((AccessibilityNodeInfo) c7910un0.next()).getActionList();
                                ArrayList arrayList = new ArrayList(UK.t(actionList, 10));
                                Iterator<T> it = actionList.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(Integer.valueOf(((AccessibilityNodeInfo.AccessibilityAction) it.next()).getId()));
                                }
                                contains = arrayList.contains(Integer.valueOf(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD.getId()));
                                contains2 = arrayList.contains(Integer.valueOf(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD.getId()));
                                if (contains) {
                                    break;
                                }
                            } while (!contains2);
                            c1727Qp1 = new C1727Qp1(Boolean.valueOf(contains), Boolean.valueOf(contains2));
                        }
                        str = null;
                        Boolean bool = (Boolean) c1727Qp1.N;
                        Boolean bool2 = (Boolean) c1727Qp1.O;
                        List list = AbstractC1031Jx0.a;
                        Boolean bool3 = Boolean.TRUE;
                        if (TX2.b(bool, bool3) && TX2.b(bool2, Boolean.FALSE)) {
                            JSONObject s2 = AbstractC8195vw.s("success", "message", "Ye feed ki sabse pehli reel hai — isse pehle koi reel nahi. Neeche kheenchne se feed refresh ho jaati aur ye reel chali jaati, isliye kuch nahi kiya.", false);
                            if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                s2.put("_reason", "nothing_to_do");
                            }
                            return s2;
                        }
                        obj2.N = TX2.b(bool2, bool3);
                    } else {
                        str = null;
                    }
                    if (enumC4529hG14 != EnumC4529hG1.O || e == null) {
                        str2 = str;
                    } else {
                        c3700dy0.getClass();
                        C3886ei c3886ei = d;
                        synchronized (c3886ei) {
                            C1727Qp1 c1727Qp12 = (C1727Qp1) c3886ei.m();
                            if (c1727Qp12 != null) {
                                C1727Qp1 c1727Qp13 = TX2.b(c1727Qp12.O, e) ? c1727Qp12 : str;
                                if (c1727Qp13 != 0) {
                                    str2 = (String) c1727Qp13.N;
                                }
                            }
                            str2 = str;
                        }
                    }
                    qg1 = obj2;
                    i2 = 0;
                    str3 = e;
                    c3700dy02 = c3700dy0;
                    enumC4529hG15 = enumC4529hG14;
                    i3 = 2;
                    if (i2 >= i3) {
                    }
                } else if (i == 4) {
                    i5 = c3450cy0.Z;
                    int i10 = c3450cy0.Y;
                    int i11 = c3450cy0.X;
                    String str5 = c3450cy0.W;
                    QG1 qg13 = c3450cy0.V;
                    String str6 = c3450cy0.U;
                    C3776eG1 c3776eG14 = c3450cy0.T;
                    MayaAccessibilityService mayaAccessibilityService3 = c3450cy0.S;
                    EnumC4529hG1 enumC4529hG19 = c3450cy0.R;
                    C3700dy0 c3700dy05 = c3450cy0.Q;
                    LX2.c(obj);
                    qg12 = qg13;
                    enumC4529hG16 = enumC4529hG19;
                    i6 = 4;
                    str4 = str6;
                    i4 = i11;
                    c3776eG12 = c3776eG14;
                    str2 = str5;
                    c3700dy03 = c3700dy05;
                    i2 = i10;
                    mayaAccessibilityService2 = mayaAccessibilityService3;
                    c3776eG13 = (C3776eG1) obj;
                    if (c3776eG13 == null) {
                    }
                } else {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i12 = c3450cy0.Y;
                    i4 = c3450cy0.X;
                    str2 = c3450cy0.W;
                    QG1 qg14 = c3450cy0.V;
                    str4 = c3450cy0.U;
                    c3776eG12 = c3450cy0.T;
                    mayaAccessibilityService2 = c3450cy0.S;
                    enumC4529hG16 = c3450cy0.R;
                    c3700dy03 = c3450cy0.Q;
                    LX2.c(obj);
                    qg12 = qg14;
                    i2 = i12;
                    char c2 = 3;
                    Object f = obj;
                    if (!((Boolean) f).booleanValue()) {
                        c3700dy03.getClass();
                        return w();
                    }
                    i2++;
                    c3776eG1 = c3776eG12;
                    c3700dy02 = c3700dy03;
                    i3 = i4;
                    str3 = str4;
                    EnumC4529hG1 enumC4529hG110 = enumC4529hG16;
                    qg1 = qg12;
                    mayaAccessibilityService = mayaAccessibilityService2;
                    enumC4529hG15 = enumC4529hG110;
                    if (i2 >= i3) {
                        AbstractC3562dP1.b();
                        c3700dy02.getClass();
                        C1937Sq K = mayaAccessibilityService.K();
                        float d2 = K.d();
                        float e2 = K.e();
                        float f2 = K.f() * 0.35f;
                        int ordinal = enumC4529hG15.ordinal();
                        if (ordinal == 0) {
                            S = mayaAccessibilityService.S(d2, e2 + f2, d2, e2 - f2, 300L);
                        } else {
                            if (ordinal != 1) {
                                throw new RuntimeException();
                            }
                            S = mayaAccessibilityService.S(d2, e2 - f2, d2, e2 + f2, 300L);
                        }
                        if (!S) {
                            JSONObject s3 = AbstractC8195vw.s("success", "message", "Swipe gesture chal hi nahi paya.", false);
                            if (!AbstractC2396Xa2.p("blocked_by_os")) {
                                s3.put("_reason", "blocked_by_os");
                            }
                            return s3;
                        }
                        c3450cy0.Q = c3700dy02;
                        c3450cy0.R = enumC4529hG15;
                        c3450cy0.S = mayaAccessibilityService;
                        c3450cy0.T = c3776eG1;
                        c3450cy0.U = str3;
                        c3450cy0.V = qg1;
                        c3450cy0.W = str2;
                        c3450cy0.X = i3;
                        c3450cy0.Y = i2;
                        c3450cy0.Z = i2;
                        i6 = 4;
                        c3450cy0.c0 = 4;
                        Object d3 = c3700dy02.d(mayaAccessibilityService, c3776eG1, c3450cy0);
                        if (d3 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        i4 = i3;
                        str4 = str3;
                        c3700dy03 = c3700dy02;
                        c3776eG12 = c3776eG1;
                        obj = d3;
                        qg12 = qg1;
                        enumC4529hG16 = enumC4529hG15;
                        mayaAccessibilityService2 = mayaAccessibilityService;
                        i5 = i2;
                        c3776eG13 = (C3776eG1) obj;
                        if (c3776eG13 == null) {
                            String e3 = AbstractC1031Jx0.e(c3776eG13);
                            File file = W5.a;
                            W5.c("REELS " + enumC4529hG16 + " moved on attempt " + (i5 + 1) + ": '" + str4 + "' -> '" + e3 + "'");
                            int ordinal2 = enumC4529hG16.ordinal();
                            if (ordinal2 == 0) {
                                c3700dy03.getClass();
                                if (str4 != null && e3 != null) {
                                    C3886ei c3886ei2 = d;
                                    synchronized (c3886ei2) {
                                        c3886ei2.h(new C1727Qp1(str4, e3));
                                        while (true) {
                                            C3886ei c3886ei3 = d;
                                            if (c3886ei3.P <= 30) {
                                                break;
                                            }
                                            c3886ei3.o();
                                        }
                                    }
                                }
                                return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Agli reel lag gayi", e(c3776eG13), "."), true);
                            }
                            if (ordinal2 != 1) {
                                throw new RuntimeException();
                            }
                            boolean z = qg12.N;
                            if (e3 == null) {
                                i7 = 1;
                            } else if (str2 != null) {
                                if (!e3.equals(str2)) {
                                    if (!z) {
                                        i7 = 3;
                                    }
                                    i7 = i6;
                                }
                                i7 = 2;
                            }
                            c3700dy03.getClass();
                            String e4 = e(c3776eG13);
                            int C = AbstractC8195vw.C(i7);
                            if (C == 0) {
                                JSONObject s4 = AbstractC8195vw.s("success", "message", "Reel nahi badli.", false);
                                if (AbstractC2396Xa2.p("error")) {
                                    return s4;
                                }
                                s4.put("_reason", "error");
                                return s4;
                            }
                            if (C == 1) {
                                C3886ei c3886ei4 = d;
                                synchronized (c3886ei4) {
                                }
                                return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Pichhli reel pe aa gayi", e4, "."), true);
                            }
                            if (C != 2) {
                                if (C == 3) {
                                    return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Peeche swipe kar diya, ab reel", e4, " chal rahi hai. Ye pichhli wali hi hai ya feed refresh hui, pakka nahi keh sakti."), true);
                                }
                                throw new RuntimeException();
                            }
                            JSONObject s5 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Pichhli reel nahi aayi — feed refresh ho gayi lagti hai, ab nayi reel", e4, " chal rahi hai."), false);
                            if (AbstractC2396Xa2.p("not_found")) {
                                return s5;
                            }
                            s5.put("_reason", "not_found");
                            return s5;
                        }
                        File file2 = W5.a;
                        W5.c("REELS " + enumC4529hG16 + " attempt " + (i5 + 1) + ": reel did not change");
                        List list2 = AbstractC1031Jx0.a;
                        c2 = 3;
                        if (AbstractC1031Jx0.j(c3700dy03.r(mayaAccessibilityService2)) == 3) {
                            c3450cy0.Q = c3700dy03;
                            c3450cy0.R = enumC4529hG16;
                            c3450cy0.S = mayaAccessibilityService2;
                            c3450cy0.T = c3776eG12;
                            c3450cy0.U = str4;
                            c3450cy0.V = qg12;
                            c3450cy0.W = str2;
                            c3450cy0.X = i4;
                            c3450cy0.Y = i2;
                            c3450cy0.c0 = 5;
                            f = c3700dy03.f(mayaAccessibilityService2, c3450cy0);
                            if (f == enumC7579tT) {
                                return enumC7579tT;
                            }
                            if (!((Boolean) f).booleanValue()) {
                            }
                            i2++;
                            c3776eG1 = c3776eG12;
                            c3700dy02 = c3700dy03;
                            i3 = i4;
                            str3 = str4;
                            EnumC4529hG1 enumC4529hG1102 = enumC4529hG16;
                            qg1 = qg12;
                            mayaAccessibilityService = mayaAccessibilityService2;
                            enumC4529hG15 = enumC4529hG1102;
                            if (i2 >= i3) {
                                JSONObject s6 = AbstractC8195vw.s("success", "message", "Do baar swipe kiya par reel nahi badli. Screen pe kuch aur khula ho sakta hai — read_screen_elements se dekho.", false);
                                if (!AbstractC2396Xa2.p("error")) {
                                    s6.put("_reason", "error");
                                }
                                return s6;
                            }
                        } else {
                            i2++;
                            c3776eG1 = c3776eG12;
                            c3700dy02 = c3700dy03;
                            i3 = i4;
                            str3 = str4;
                            EnumC4529hG1 enumC4529hG11022 = enumC4529hG16;
                            qg1 = qg12;
                            mayaAccessibilityService = mayaAccessibilityService2;
                            enumC4529hG15 = enumC4529hG11022;
                            if (i2 >= i3) {
                            }
                        }
                    }
                }
                mayaAccessibilityService = (MayaAccessibilityService) a;
                if (mayaAccessibilityService != null) {
                    c3700dy0.getClass();
                    return u();
                }
                r = c3700dy0.r(mayaAccessibilityService);
                if (AbstractC1031Jx0.j(r) == 3) {
                    c3450cy0.Q = c3700dy0;
                    c3450cy0.R = enumC4529hG12;
                    c3450cy0.S = mayaAccessibilityService;
                    c3450cy0.c0 = 2;
                    Object f3 = c3700dy0.f(mayaAccessibilityService, c3450cy0);
                    if (f3 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    enumC4529hG13 = enumC4529hG12;
                    obj = f3;
                    if (((Boolean) obj).booleanValue()) {
                    }
                }
                j = AbstractC1031Jx0.j(r);
                if (AbstractC1031Jx0.g(j)) {
                }
            }
        }
        c3450cy0 = new C3450cy0(this, cs);
        Object obj3 = c3450cy0.a0;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3450cy0.c0;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) a;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0082 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:13:0x0033, B:14:0x007a, B:16:0x0082, B:18:0x00ac, B:20:0x00b2, B:22:0x00bc), top: B:12:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00bc A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #1 {all -> 0x0037, blocks: (B:13:0x0033, B:14:0x007a, B:16:0x0082, B:18:0x00ac, B:20:0x00b2, B:22:0x00bc), top: B:12:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0076 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* JADX WARN: Type inference failed for: r4v7, types: [ee1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(boolean z, CS cs) {
        C1238Lx0 c1238Lx0;
        EnumC7579tT enumC7579tT;
        int i;
        AtomicInteger atomicInteger;
        C4625he1 c4625he1;
        C3700dy0 c3700dy0;
        InterfaceC3872ee1 interfaceC3872ee1;
        Object c2;
        C3700dy0 c3700dy02;
        JSONObject jSONObject;
        try {
            try {
                if (cs instanceof C1238Lx0) {
                    c1238Lx0 = (C1238Lx0) cs;
                    int i2 = c1238Lx0.V;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c1238Lx0.V = i2 - Integer.MIN_VALUE;
                        Object obj = c1238Lx0.T;
                        enumC7579tT = EnumC7579tT.N;
                        i = c1238Lx0.V;
                        atomicInteger = b;
                        if (i != 0) {
                            LX2.c(obj);
                            atomicInteger.incrementAndGet();
                            c4625he1 = c;
                            c1238Lx0.Q = this;
                            c1238Lx0.R = c4625he1;
                            c1238Lx0.S = z;
                            c1238Lx0.V = 1;
                            if (c4625he1.d(c1238Lx0, null) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c3700dy0 = this;
                        } else {
                            if (i != 1) {
                                if (i != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                z = c1238Lx0.S;
                                interfaceC3872ee1 = c1238Lx0.R;
                                c3700dy02 = c1238Lx0.Q;
                                try {
                                    LX2.c(obj);
                                    jSONObject = (JSONObject) obj;
                                    if (jSONObject.optBoolean("success")) {
                                        c3700dy02.a.getSharedPreferences("maya_reels", 0).edit().putBoolean("auto_scroll", z).putLong("auto_scroll_checked_day", PG1.e(PG1.a)).putBoolean("auto_scroll_default_off_v1", true).apply();
                                    }
                                    if (z && jSONObject.optBoolean("success")) {
                                        PG1 pg1 = PG1.a;
                                        if (PG1.d(c3700dy02.a)) {
                                            pg1.h(c3700dy02.a);
                                            jSONObject.put("message", jSONObject.optString("message") + " Ad wali reels main turant skip karti rahungi.");
                                        }
                                    }
                                    ((C4625he1) interfaceC3872ee1).f(null);
                                    return jSONObject;
                                } catch (Throwable th) {
                                    th = th;
                                    ((C4625he1) interfaceC3872ee1).f(null);
                                    throw th;
                                }
                            }
                            z = c1238Lx0.S;
                            ?? r4 = c1238Lx0.R;
                            c3700dy0 = c1238Lx0.Q;
                            LX2.c(obj);
                            c4625he1 = r4;
                        }
                        c1238Lx0.Q = c3700dy0;
                        c1238Lx0.R = c4625he1;
                        c1238Lx0.S = z;
                        c1238Lx0.V = 2;
                        c2 = c3700dy0.c(z, c1238Lx0);
                        if (c2 != enumC7579tT) {
                            return enumC7579tT;
                        }
                        interfaceC3872ee1 = c4625he1;
                        obj = c2;
                        c3700dy02 = c3700dy0;
                        jSONObject = (JSONObject) obj;
                        if (jSONObject.optBoolean("success")) {
                        }
                        if (z) {
                            PG1 pg12 = PG1.a;
                            if (PG1.d(c3700dy02.a)) {
                            }
                        }
                        ((C4625he1) interfaceC3872ee1).f(null);
                        return jSONObject;
                    }
                }
                c1238Lx0.Q = c3700dy0;
                c1238Lx0.R = c4625he1;
                c1238Lx0.S = z;
                c1238Lx0.V = 2;
                c2 = c3700dy0.c(z, c1238Lx0);
                if (c2 != enumC7579tT) {
                }
            } catch (Throwable th2) {
                th = th2;
                interfaceC3872ee1 = c4625he1;
                ((C4625he1) interfaceC3872ee1).f(null);
                throw th;
            }
            if (i != 0) {
            }
        } finally {
            atomicInteger.decrementAndGet();
        }
        c1238Lx0 = new C1238Lx0(this, cs);
        Object obj2 = c1238Lx0.T;
        enumC7579tT = EnumC7579tT.N;
        i = c1238Lx0.V;
        atomicInteger = b;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0030. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0175 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0354 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00b1  */
    /* JADX WARN: Type inference failed for: r1v65 */
    /* JADX WARN: Type inference failed for: r1v66, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r1v67 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v9, types: [com.getmaya.android.automation.MayaAccessibilityService, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(boolean z, CS cs) {
        C1342Mx0 c1342Mx0;
        boolean z2;
        Object a;
        C3700dy0 c3700dy0;
        MayaAccessibilityService mayaAccessibilityService;
        boolean z3;
        boolean z4;
        MayaAccessibilityService mayaAccessibilityService2;
        String str;
        String str2;
        String str3;
        CharSequence charSequence;
        MayaAccessibilityService mayaAccessibilityService3;
        C3700dy0 c3700dy02;
        boolean z5;
        JSONObject jSONObject;
        AccessibilityNodeInfo accessibilityNodeInfo;
        String str4;
        String str5;
        String str6;
        String str7;
        MayaAccessibilityService mayaAccessibilityService4;
        C3700dy0 c3700dy03;
        MayaAccessibilityService mayaAccessibilityService5;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        CharSequence charSequence2;
        String str13;
        String str14;
        CharSequence charSequence3;
        String str15;
        String str16;
        MayaAccessibilityService mayaAccessibilityService6;
        boolean z6;
        C3700dy0 c3700dy04;
        ?? r3;
        int i;
        String str17;
        int i2 = 0;
        if (cs instanceof C1342Mx0) {
            c1342Mx0 = (C1342Mx0) cs;
            int i3 = c1342Mx0.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c1342Mx0.X = i3 - Integer.MIN_VALUE;
                Object obj = c1342Mx0.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                switch (c1342Mx0.X) {
                    case 0:
                        LX2.c(obj);
                        C3707e c3707e = C3707e.a;
                        c1342Mx0.Q = this;
                        z2 = z;
                        c1342Mx0.T = z2;
                        c1342Mx0.X = 1;
                        a = C3707e.a.a(2500L, c1342Mx0);
                        if (a == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c3700dy0 = this;
                        mayaAccessibilityService = (MayaAccessibilityService) a;
                        if (mayaAccessibilityService != null) {
                            c3700dy0.getClass();
                            return u();
                        }
                        C3776eG1 r = c3700dy0.r(mayaAccessibilityService);
                        if (AbstractC1031Jx0.j(r) == 3) {
                            c1342Mx0.Q = c3700dy0;
                            c1342Mx0.R = mayaAccessibilityService;
                            c1342Mx0.T = z2;
                            c1342Mx0.X = 2;
                            Object f = c3700dy0.f(mayaAccessibilityService, c1342Mx0);
                            if (f == enumC7579tT) {
                                return enumC7579tT;
                            }
                            z3 = z2;
                            obj = f;
                            if (((Boolean) obj).booleanValue()) {
                                c3700dy0.getClass();
                                return w();
                            }
                            boolean z7 = z3;
                            r = c3700dy0.r(mayaAccessibilityService);
                            z2 = z7;
                        }
                        if (!AbstractC1031Jx0.g(AbstractC1031Jx0.j(r))) {
                            c1342Mx0.Q = c3700dy0;
                            c1342Mx0.R = mayaAccessibilityService;
                            c1342Mx0.T = z2;
                            c1342Mx0.X = 3;
                            Object o = c3700dy0.o(c1342Mx0);
                            if (o == enumC7579tT) {
                                return enumC7579tT;
                            }
                            z4 = z2;
                            obj = o;
                            jSONObject = (JSONObject) obj;
                            if (jSONObject.optBoolean("success")) {
                                return jSONObject;
                            }
                            z2 = z4;
                        }
                        MayaAccessibilityService mayaAccessibilityService7 = mayaAccessibilityService;
                        C3700dy0 c3700dy05 = c3700dy0;
                        c3700dy05.getClass();
                        AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) SK.i0(B(mayaAccessibilityService7, "clips_ufi_more_button_component"));
                        if (accessibilityNodeInfo3 == null) {
                            JSONObject s = AbstractC8195vw.s("success", "message", "Reel ka ⋯ (More) button nahi mila, isliye Auto scroll nahi chhed payi.", false);
                            if (!AbstractC2396Xa2.p("not_found")) {
                                s.put("_reason", "not_found");
                            }
                            return s;
                        }
                        AbstractC3562dP1.b();
                        if (!mayaAccessibilityService7.h(accessibilityNodeInfo3)) {
                            JSONObject s2 = AbstractC8195vw.s("success", "message", "Reel ka ⋯ menu khul nahi paya.", false);
                            if (!AbstractC2396Xa2.p("error")) {
                                s2.put("_reason", "error");
                            }
                            return s2;
                        }
                        C1477Of c1477Of = new C1477Of(mayaAccessibilityService7, 1);
                        c1342Mx0.Q = c3700dy05;
                        c1342Mx0.R = mayaAccessibilityService7;
                        c1342Mx0.T = z2;
                        c1342Mx0.X = 4;
                        mayaAccessibilityService2 = null;
                        str = "message";
                        str2 = "success";
                        str3 = "_reason";
                        charSequence = "error";
                        Object a0 = mayaAccessibilityService7.a0(4000L, 250L, c1477Of, c1342Mx0);
                        if (a0 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        mayaAccessibilityService3 = mayaAccessibilityService7;
                        c3700dy02 = c3700dy05;
                        z5 = z2;
                        obj = a0;
                        accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                        if (accessibilityNodeInfo != null) {
                            c1342Mx0.Q = mayaAccessibilityService2;
                            c1342Mx0.R = mayaAccessibilityService2;
                            c1342Mx0.X = 5;
                            if (c3700dy02.f(mayaAccessibilityService3, c1342Mx0) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            JSONObject s3 = AbstractC8195vw.s(str2, str, "Is reel ke ⋯ menu me Playback option nahi mila — ad reel pe aisa hota hai. Agli reel pe dobara bolo.", false);
                            if (!AbstractC2396Xa2.p("not_found")) {
                                s3.put(str3, "not_found");
                            }
                            return s3;
                        }
                        str4 = str2;
                        str5 = str3;
                        if (!mayaAccessibilityService3.h(accessibilityNodeInfo)) {
                            c1342Mx0.Q = mayaAccessibilityService2;
                            c1342Mx0.R = mayaAccessibilityService2;
                            c1342Mx0.X = 6;
                            if (c3700dy02.f(mayaAccessibilityService3, c1342Mx0) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            JSONObject s4 = AbstractC8195vw.s(str4, str, "Playback option dab nahi paya.", false);
                            if (!AbstractC2396Xa2.p(charSequence)) {
                                s4.put(str5, charSequence);
                            }
                            return s4;
                        }
                        C1550Ox0 c1550Ox0 = new C1550Ox0(c3700dy02, mayaAccessibilityService3, i2);
                        c1342Mx0.Q = c3700dy02;
                        c1342Mx0.R = mayaAccessibilityService3;
                        c1342Mx0.T = z5;
                        c1342Mx0.X = 7;
                        str6 = str4;
                        str7 = str5;
                        C3700dy0 c3700dy06 = c3700dy02;
                        MayaAccessibilityService mayaAccessibilityService8 = mayaAccessibilityService3;
                        Object a02 = mayaAccessibilityService3.a0(4000L, 250L, c1550Ox0, c1342Mx0);
                        if (a02 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        mayaAccessibilityService4 = mayaAccessibilityService8;
                        obj = a02;
                        c3700dy03 = c3700dy06;
                        mayaAccessibilityService5 = mayaAccessibilityService2;
                        accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                        if (accessibilityNodeInfo2 != null) {
                            c1342Mx0.Q = mayaAccessibilityService5;
                            c1342Mx0.R = mayaAccessibilityService5;
                            c1342Mx0.X = 8;
                            if (c3700dy03.f(mayaAccessibilityService4, c1342Mx0) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            JSONObject s5 = AbstractC8195vw.s(str6, str, "Playback me Auto scroll option nahi mila — shayad is Instagram version me nahi hai. Kuch nahi badla.", false);
                            if (!AbstractC2396Xa2.p("not_found")) {
                                s5.put(str7, "not_found");
                            }
                            return s5;
                        }
                        str8 = str7;
                        str9 = str6;
                        str10 = z5 ? "ON" : "OFF";
                        List list = AbstractC1031Jx0.a;
                        int C = AbstractC8195vw.C(accessibilityNodeInfo2.isCheckable() ? Boolean.valueOf(accessibilityNodeInfo2.isChecked()).equals(Boolean.valueOf(z5)) ? 2 : 1 : 3);
                        if (C == 1) {
                            str11 = str9;
                            str12 = str8;
                            c1342Mx0.Q = mayaAccessibilityService5;
                            c1342Mx0.R = mayaAccessibilityService5;
                            c1342Mx0.T = z5;
                            c1342Mx0.X = 10;
                            if (c3700dy03.f(mayaAccessibilityService4, c1342Mx0) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            JSONObject s6 = AbstractC8195vw.s(str11, str, !z5 ? "Auto scroll pehle se ON hai — reel khatam hote hi Instagram khud agli laga dega." : "Auto scroll pehle se OFF hai.", true);
                            if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                s6.put(str12, "nothing_to_do");
                            }
                            return s6;
                        }
                        if (C == 2) {
                            charSequence2 = charSequence;
                            str13 = str9;
                            str14 = str8;
                            File file = W5.a;
                            AT0.l("REELS auto scroll switch unreadable: checkable=", accessibilityNodeInfo2.isCheckable());
                            c1342Mx0.Q = mayaAccessibilityService5;
                            c1342Mx0.R = mayaAccessibilityService5;
                            c1342Mx0.X = 9;
                            if (c3700dy03.f(mayaAccessibilityService4, c1342Mx0) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            JSONObject s7 = AbstractC8195vw.s(str13, str, "Auto scroll ka switch padh nahi paayi, isliye nahi dabaya.", false);
                            if (!AbstractC2396Xa2.p(charSequence2)) {
                                s7.put(str14, charSequence2);
                            }
                            return s7;
                        }
                        if (!mayaAccessibilityService4.h(accessibilityNodeInfo2)) {
                            c1342Mx0.Q = mayaAccessibilityService5;
                            c1342Mx0.R = mayaAccessibilityService5;
                            c1342Mx0.X = 11;
                            if (c3700dy03.f(mayaAccessibilityService4, c1342Mx0) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            JSONObject s8 = AbstractC8195vw.s(str9, str, "Auto scroll ka switch dab nahi paya.", false);
                            if (!AbstractC2396Xa2.p(charSequence)) {
                                s8.put(str8, charSequence);
                            }
                            return s8;
                        }
                        C2824aT c2824aT = new C2824aT(c3700dy03, mayaAccessibilityService4, z5, 3);
                        c1342Mx0.Q = c3700dy03;
                        c1342Mx0.R = mayaAccessibilityService4;
                        c1342Mx0.S = str10;
                        c1342Mx0.T = z5;
                        c1342Mx0.X = 12;
                        charSequence3 = charSequence;
                        str15 = str9;
                        str16 = str8;
                        C3700dy0 c3700dy07 = c3700dy03;
                        MayaAccessibilityService mayaAccessibilityService9 = mayaAccessibilityService4;
                        Object a03 = mayaAccessibilityService4.a0(2500L, 250L, c2824aT, c1342Mx0);
                        if (a03 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        mayaAccessibilityService6 = mayaAccessibilityService9;
                        obj = a03;
                        z6 = z5;
                        c3700dy04 = c3700dy07;
                        r3 = mayaAccessibilityService5;
                        ?? r1 = obj == null ? 1 : 0;
                        File file2 = W5.a;
                        W5.c("REELS auto scroll -> " + str10 + " confirmed=" + ((boolean) r1));
                        c1342Mx0.Q = str10;
                        c1342Mx0.R = r3;
                        c1342Mx0.S = r3;
                        c1342Mx0.T = z6;
                        c1342Mx0.U = r1;
                        c1342Mx0.X = 13;
                        if (c3700dy04.f(mayaAccessibilityService6, c1342Mx0) != enumC7579tT) {
                            return enumC7579tT;
                        }
                        i = r1;
                        str17 = str10;
                        if (i == 0) {
                            return AbstractC8195vw.s(str15, str, z6 ? "Auto scroll ON kar diya — ab har reel khatam hote hi Instagram khud agli reel laga dega. Band karna ho to bolo." : "Auto scroll OFF kar diya — ab reel apne aap nahi badlegi.", true);
                        }
                        JSONObject s9 = AbstractC8195vw.s(str15, str, AbstractC1815Rl1.g("Auto scroll ka switch dabaya par ", str17, " hua ya nahi, confirm nahi ho paya. Dobara mat dabana — ulta ho jayega. User se kaho reel ke ⋯ → Playback me dekh le."), false);
                        if (AbstractC2396Xa2.p(charSequence3)) {
                            return s9;
                        }
                        s9.put(str16, charSequence3);
                        return s9;
                    case 1:
                        boolean z8 = c1342Mx0.T;
                        C3700dy0 c3700dy08 = (C3700dy0) c1342Mx0.Q;
                        LX2.c(obj);
                        c3700dy0 = c3700dy08;
                        a = obj;
                        z2 = z8;
                        mayaAccessibilityService = (MayaAccessibilityService) a;
                        if (mayaAccessibilityService != null) {
                        }
                        break;
                    case 2:
                        z3 = c1342Mx0.T;
                        mayaAccessibilityService = c1342Mx0.R;
                        c3700dy0 = (C3700dy0) c1342Mx0.Q;
                        LX2.c(obj);
                        if (((Boolean) obj).booleanValue()) {
                        }
                        break;
                    case 3:
                        z4 = c1342Mx0.T;
                        mayaAccessibilityService = c1342Mx0.R;
                        c3700dy0 = (C3700dy0) c1342Mx0.Q;
                        LX2.c(obj);
                        jSONObject = (JSONObject) obj;
                        if (jSONObject.optBoolean("success")) {
                        }
                        break;
                    case 4:
                        boolean z9 = c1342Mx0.T;
                        MayaAccessibilityService mayaAccessibilityService10 = c1342Mx0.R;
                        C3700dy0 c3700dy09 = (C3700dy0) c1342Mx0.Q;
                        LX2.c(obj);
                        z5 = z9;
                        str = "message";
                        str2 = "success";
                        str3 = "_reason";
                        charSequence = "error";
                        mayaAccessibilityService2 = null;
                        mayaAccessibilityService3 = mayaAccessibilityService10;
                        c3700dy02 = c3700dy09;
                        accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                        if (accessibilityNodeInfo != null) {
                        }
                        break;
                    case 5:
                        LX2.c(obj);
                        str = "message";
                        str2 = "success";
                        str3 = "_reason";
                        JSONObject s32 = AbstractC8195vw.s(str2, str, "Is reel ke ⋯ menu me Playback option nahi mila — ad reel pe aisa hota hai. Agli reel pe dobara bolo.", false);
                        if (!AbstractC2396Xa2.p("not_found")) {
                        }
                        return s32;
                    case 6:
                        LX2.c(obj);
                        str = "message";
                        str4 = "success";
                        str5 = "_reason";
                        charSequence = "error";
                        JSONObject s42 = AbstractC8195vw.s(str4, str, "Playback option dab nahi paya.", false);
                        if (!AbstractC2396Xa2.p(charSequence)) {
                        }
                        return s42;
                    case 7:
                        boolean z10 = c1342Mx0.T;
                        MayaAccessibilityService mayaAccessibilityService11 = c1342Mx0.R;
                        C3700dy0 c3700dy010 = (C3700dy0) c1342Mx0.Q;
                        LX2.c(obj);
                        z5 = z10;
                        str = "message";
                        str6 = "success";
                        str7 = "_reason";
                        charSequence = "error";
                        mayaAccessibilityService5 = null;
                        c3700dy03 = c3700dy010;
                        mayaAccessibilityService4 = mayaAccessibilityService11;
                        accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                        if (accessibilityNodeInfo2 != null) {
                        }
                        break;
                    case 8:
                        LX2.c(obj);
                        str = "message";
                        str6 = "success";
                        str7 = "_reason";
                        JSONObject s52 = AbstractC8195vw.s(str6, str, "Playback me Auto scroll option nahi mila — shayad is Instagram version me nahi hai. Kuch nahi badla.", false);
                        if (!AbstractC2396Xa2.p("not_found")) {
                        }
                        return s52;
                    case 9:
                        LX2.c(obj);
                        str = "message";
                        str13 = "success";
                        str14 = "_reason";
                        charSequence2 = "error";
                        JSONObject s72 = AbstractC8195vw.s(str13, str, "Auto scroll ka switch padh nahi paayi, isliye nahi dabaya.", false);
                        if (!AbstractC2396Xa2.p(charSequence2)) {
                        }
                        return s72;
                    case 10:
                        boolean z11 = c1342Mx0.T;
                        LX2.c(obj);
                        z5 = z11;
                        str = "message";
                        str11 = "success";
                        str12 = "_reason";
                        JSONObject s62 = AbstractC8195vw.s(str11, str, !z5 ? "Auto scroll pehle se ON hai — reel khatam hote hi Instagram khud agli laga dega." : "Auto scroll pehle se OFF hai.", true);
                        if (!AbstractC2396Xa2.p("nothing_to_do")) {
                        }
                        return s62;
                    case 11:
                        LX2.c(obj);
                        str = "message";
                        str9 = "success";
                        str8 = "_reason";
                        charSequence = "error";
                        JSONObject s82 = AbstractC8195vw.s(str9, str, "Auto scroll ka switch dab nahi paya.", false);
                        if (!AbstractC2396Xa2.p(charSequence)) {
                        }
                        return s82;
                    case 12:
                        boolean z12 = c1342Mx0.T;
                        String str18 = c1342Mx0.S;
                        mayaAccessibilityService6 = c1342Mx0.R;
                        C3700dy0 c3700dy011 = (C3700dy0) c1342Mx0.Q;
                        LX2.c(obj);
                        str10 = str18;
                        str15 = "success";
                        str16 = "_reason";
                        charSequence3 = "error";
                        c3700dy04 = c3700dy011;
                        z6 = z12;
                        str = "message";
                        r3 = 0;
                        if (obj == null) {
                        }
                        File file22 = W5.a;
                        W5.c("REELS auto scroll -> " + str10 + " confirmed=" + ((boolean) r1));
                        c1342Mx0.Q = str10;
                        c1342Mx0.R = r3;
                        c1342Mx0.S = r3;
                        c1342Mx0.T = z6;
                        c1342Mx0.U = r1;
                        c1342Mx0.X = 13;
                        if (c3700dy04.f(mayaAccessibilityService6, c1342Mx0) != enumC7579tT) {
                        }
                        break;
                    case TYPE_UINT32_VALUE:
                        i = c1342Mx0.U;
                        z6 = c1342Mx0.T;
                        str17 = (String) c1342Mx0.Q;
                        LX2.c(obj);
                        str = "message";
                        str15 = "success";
                        str16 = "_reason";
                        charSequence3 = "error";
                        if (i == 0) {
                        }
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c1342Mx0 = new C1342Mx0(this, cs);
        Object obj2 = c1342Mx0.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        switch (c1342Mx0.X) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00be A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(MayaAccessibilityService mayaAccessibilityService, C3776eG1 c3776eG1, CS cs) {
        C1654Px0 c1654Px0;
        EnumC7579tT enumC7579tT;
        int i;
        long currentTimeMillis;
        C3700dy0 c3700dy0;
        C3776eG1 r;
        boolean z;
        if (cs instanceof C1654Px0) {
            c1654Px0 = (C1654Px0) cs;
            int i2 = c1654Px0.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1654Px0.W = i2 - Integer.MIN_VALUE;
                Object obj = c1654Px0.U;
                enumC7579tT = EnumC7579tT.N;
                i = c1654Px0.W;
                if (i != 0) {
                    LX2.c(obj);
                    currentTimeMillis = System.currentTimeMillis() + 3000;
                    c3700dy0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j = c1654Px0.T;
                    C3776eG1 c3776eG12 = c1654Px0.S;
                    MayaAccessibilityService mayaAccessibilityService2 = c1654Px0.R;
                    C3700dy0 c3700dy02 = c1654Px0.Q;
                    LX2.c(obj);
                    c3700dy0 = c3700dy02;
                    c3776eG1 = c3776eG12;
                    mayaAccessibilityService = mayaAccessibilityService2;
                    currentTimeMillis = j;
                }
                do {
                    r = c3700dy0.r(mayaAccessibilityService);
                    if (r.i <= 1) {
                        List list = AbstractC1031Jx0.a;
                        String str = c3776eG1.e;
                        String obj2 = str != null ? AbstractC1564Pa2.s0(str).toString() : null;
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        String str2 = r.e;
                        String obj3 = str2 != null ? AbstractC1564Pa2.s0(str2).toString() : null;
                        String str3 = obj3 != null ? obj3 : "";
                        if (obj2.length() != 0 && str3.length() != 0 && (!obj2.equals(str3) || AbstractC1031Jx0.c(c3776eG1.f, r.f) || AbstractC1031Jx0.c(c3776eG1.g, r.g) || AbstractC1031Jx0.c(c3776eG1.h, r.h))) {
                            z = true;
                            if (!z && AbstractC1031Jx0.d(r)) {
                                return r;
                            }
                            if (System.currentTimeMillis() >= currentTimeMillis) {
                                if (z) {
                                    return r;
                                }
                                return null;
                            }
                            c1654Px0.Q = c3700dy0;
                            c1654Px0.R = mayaAccessibilityService;
                            c1654Px0.S = c3776eG1;
                            c1654Px0.T = currentTimeMillis;
                            c1654Px0.W = 1;
                        }
                    }
                    z = false;
                    if (!z) {
                    }
                    if (System.currentTimeMillis() >= currentTimeMillis) {
                    }
                } while (AbstractC4040fJ2.d(250L, c1654Px0) != enumC7579tT);
                return enumC7579tT;
            }
        }
        c1654Px0 = new C1654Px0(this, cs);
        Object obj4 = c1654Px0.U;
        enumC7579tT = EnumC7579tT.N;
        i = c1654Px0.W;
        if (i != 0) {
        }
        do {
            r = c3700dy0.r(mayaAccessibilityService);
            if (r.i <= 1) {
            }
            z = false;
            if (!z) {
            }
            if (System.currentTimeMillis() >= currentTimeMillis) {
            }
        } while (AbstractC4040fJ2.d(250L, c1654Px0) != enumC7579tT);
        return enumC7579tT;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0067 -> B:10:0x006a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(MayaAccessibilityService mayaAccessibilityService, CS cs) {
        C1758Qx0 c1758Qx0;
        int i;
        C3700dy0 c3700dy0;
        MayaAccessibilityService mayaAccessibilityService2;
        int i2;
        int i3;
        if (cs instanceof C1758Qx0) {
            c1758Qx0 = (C1758Qx0) cs;
            int i4 = c1758Qx0.W;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c1758Qx0.W = i4 - Integer.MIN_VALUE;
                Object obj = c1758Qx0.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1758Qx0.W;
                if (i != 0) {
                    LX2.c(obj);
                    c3700dy0 = this;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    i2 = 0;
                    i3 = 3;
                    if (i2 < i3) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = c1758Qx0.T;
                    i3 = c1758Qx0.S;
                    MayaAccessibilityService mayaAccessibilityService3 = c1758Qx0.R;
                    C3700dy0 c3700dy02 = c1758Qx0.Q;
                    LX2.c(obj);
                    c3700dy0 = c3700dy02;
                    C3776eG1 c3776eG1 = (C3776eG1) obj;
                    if (c3776eG1 == null) {
                        return Boolean.valueOf(AbstractC1031Jx0.g(AbstractC1031Jx0.j(c3776eG1)));
                    }
                    i2++;
                    mayaAccessibilityService2 = mayaAccessibilityService3;
                    if (i2 < i3) {
                        return Boolean.FALSE;
                    }
                    AbstractC3562dP1.b();
                    mayaAccessibilityService2.performGlobalAction(1);
                    C1550Ox0 c1550Ox0 = new C1550Ox0(c3700dy0, mayaAccessibilityService2, 2);
                    c1758Qx0.Q = c3700dy0;
                    c1758Qx0.R = mayaAccessibilityService2;
                    c1758Qx0.S = i3;
                    c1758Qx0.T = i2;
                    c1758Qx0.W = 1;
                    Object a0 = mayaAccessibilityService2.a0(1500L, 250L, c1550Ox0, c1758Qx0);
                    if (a0 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    mayaAccessibilityService3 = mayaAccessibilityService2;
                    obj = a0;
                    C3776eG1 c3776eG12 = (C3776eG1) obj;
                    if (c3776eG12 == null) {
                    }
                }
            }
        }
        c1758Qx0 = new C1758Qx0(this, cs);
        Object obj2 = c1758Qx0.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1758Qx0.W;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0071 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(String str, CS cs) {
        C1862Rx0 c1862Rx0;
        EnumC7579tT enumC7579tT;
        int i;
        AtomicInteger atomicInteger;
        C4625he1 c4625he1;
        C3700dy0 c3700dy0;
        Throwable th;
        InterfaceC3872ee1 interfaceC3872ee1;
        Object h;
        try {
            try {
                if (cs instanceof C1862Rx0) {
                    c1862Rx0 = (C1862Rx0) cs;
                    int i2 = c1862Rx0.V;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c1862Rx0.V = i2 - Integer.MIN_VALUE;
                        Object obj = c1862Rx0.T;
                        enumC7579tT = EnumC7579tT.N;
                        i = c1862Rx0.V;
                        atomicInteger = b;
                        if (i != 0) {
                            LX2.c(obj);
                            atomicInteger.incrementAndGet();
                            c4625he1 = c;
                            c1862Rx0.Q = this;
                            c1862Rx0.R = str;
                            c1862Rx0.S = c4625he1;
                            c1862Rx0.V = 1;
                            if (c4625he1.d(c1862Rx0, null) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c3700dy0 = this;
                        } else {
                            if (i != 1) {
                                if (i != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                interfaceC3872ee1 = (InterfaceC3872ee1) c1862Rx0.Q;
                                try {
                                    LX2.c(obj);
                                    JSONObject jSONObject = (JSONObject) obj;
                                    ((C4625he1) interfaceC3872ee1).f(null);
                                    return jSONObject;
                                } catch (Throwable th2) {
                                    th = th2;
                                    ((C4625he1) interfaceC3872ee1).f(null);
                                    throw th;
                                }
                            }
                            C4625he1 c4625he12 = c1862Rx0.S;
                            String str2 = c1862Rx0.R;
                            c3700dy0 = (C3700dy0) c1862Rx0.Q;
                            LX2.c(obj);
                            c4625he1 = c4625he12;
                            str = str2;
                        }
                        c1862Rx0.Q = c4625he1;
                        c1862Rx0.R = null;
                        c1862Rx0.S = null;
                        c1862Rx0.V = 2;
                        h = c3700dy0.h(str, c1862Rx0);
                        if (h != enumC7579tT) {
                            return enumC7579tT;
                        }
                        C4625he1 c4625he13 = c4625he1;
                        obj = h;
                        interfaceC3872ee1 = c4625he13;
                        JSONObject jSONObject2 = (JSONObject) obj;
                        ((C4625he1) interfaceC3872ee1).f(null);
                        return jSONObject2;
                    }
                }
                c1862Rx0.Q = c4625he1;
                c1862Rx0.R = null;
                c1862Rx0.S = null;
                c1862Rx0.V = 2;
                h = c3700dy0.h(str, c1862Rx0);
                if (h != enumC7579tT) {
                }
            } catch (Throwable th3) {
                C4625he1 c4625he14 = c4625he1;
                th = th3;
                interfaceC3872ee1 = c4625he14;
                ((C4625he1) interfaceC3872ee1).f(null);
                throw th;
            }
            if (i != 0) {
            }
        } finally {
            atomicInteger.decrementAndGet();
        }
        c1862Rx0 = new C1862Rx0(this, cs);
        Object obj2 = c1862Rx0.T;
        enumC7579tT = EnumC7579tT.N;
        i = c1862Rx0.V;
        atomicInteger = b;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0030. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:102:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02f5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x04f1 A[PHI: r2
      0x04f1: PHI (r2v80 java.lang.Object) = (r2v66 java.lang.Object), (r2v1 java.lang.Object) binds: [B:48:0x04ee, B:11:0x003b] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x04f0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0300  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0405 -> B:14:0x0408). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(String str, CS cs) {
        C1966Sx0 c1966Sx0;
        String obj;
        C3700dy0 c3700dy0;
        String str2;
        MayaAccessibilityService mayaAccessibilityService;
        C3700dy0 c3700dy02;
        String str3;
        MayaAccessibilityService mayaAccessibilityService2;
        C3776eG1 c3776eG1;
        C3776eG1 c3776eG12;
        String e;
        String str4;
        String str5;
        CharSequence charSequence;
        CharSequence charSequence2;
        String str6;
        boolean z;
        Object a0;
        String str7;
        C3700dy0 c3700dy03;
        C3776eG1 c3776eG13;
        MayaAccessibilityService mayaAccessibilityService3;
        String str8;
        AccessibilityNodeInfo accessibilityNodeInfo;
        CharSequence charSequence3;
        String str9;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        Object R;
        C3700dy0 c3700dy04;
        String str10;
        CharSequence charSequence4;
        String str11;
        CharSequence charSequence5;
        Object a02;
        String str12;
        C3700dy0 c3700dy05;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        int k;
        CharSequence charSequence6;
        String str13;
        int i;
        String str14;
        C3776eG1 c3776eG14;
        long currentTimeMillis;
        String str15;
        int C;
        JSONObject s;
        String str16;
        int i2;
        CharSequence text;
        if (cs instanceof C1966Sx0) {
            c1966Sx0 = (C1966Sx0) cs;
            int i3 = c1966Sx0.a0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c1966Sx0.a0 = i3 - Integer.MIN_VALUE;
                Object obj2 = c1966Sx0.Y;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                String str17 = "success";
                switch (c1966Sx0.a0) {
                    case 0:
                        LX2.c(obj2);
                        List list = AbstractC1031Jx0.a;
                        obj = str != null ? AbstractC1564Pa2.s0(Pattern.compile("\\s+").matcher(str).replaceAll(" ")).toString() : null;
                        if (obj == null) {
                            obj = "";
                        }
                        if (obj.length() == 0) {
                            obj = null;
                        } else if (obj.length() > 300) {
                            obj = AbstractC1564Pa2.u0(AbstractC1564Pa2.p0(300, obj)).toString();
                        }
                        if (obj == null) {
                            JSONObject s2 = AbstractC8195vw.s("success", "message", "Comment me kya likhna hai? Text batao.", false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s2.put("_reason", "needs_input");
                            }
                            return s2;
                        }
                        C3707e c3707e = C3707e.a;
                        c1966Sx0.Q = this;
                        c1966Sx0.R = obj;
                        c1966Sx0.a0 = 1;
                        obj2 = C3707e.a.a(2500L, c1966Sx0);
                        if (obj2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c3700dy0 = this;
                        str2 = obj;
                        mayaAccessibilityService = (MayaAccessibilityService) obj2;
                        if (mayaAccessibilityService != null) {
                            c3700dy0.getClass();
                            return u();
                        }
                        C3776eG1 r = c3700dy0.r(mayaAccessibilityService);
                        if (AbstractC1031Jx0.j(r) == 3) {
                            c1966Sx0.Q = c3700dy0;
                            c1966Sx0.R = str2;
                            c1966Sx0.S = mayaAccessibilityService;
                            c1966Sx0.a0 = 2;
                            obj2 = c3700dy0.f(mayaAccessibilityService, c1966Sx0);
                            if (obj2 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            if (((Boolean) obj2).booleanValue()) {
                                c3700dy0.getClass();
                                return w();
                            }
                            r = c3700dy0.r(mayaAccessibilityService);
                        }
                        c3700dy02 = c3700dy0;
                        str3 = str2;
                        mayaAccessibilityService2 = mayaAccessibilityService;
                        c3776eG1 = r;
                        int j = AbstractC1031Jx0.j(c3776eG1);
                        if (!AbstractC1031Jx0.g(j)) {
                            return m(j);
                        }
                        c1966Sx0.Q = c3700dy02;
                        c1966Sx0.R = str3;
                        c1966Sx0.S = mayaAccessibilityService2;
                        c1966Sx0.T = c3776eG1;
                        c1966Sx0.a0 = 3;
                        obj2 = c3700dy02.v(mayaAccessibilityService2, c1966Sx0);
                        if (obj2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c3776eG12 = (C3776eG1) obj2;
                        if (c3776eG12 != null) {
                            c3776eG1 = c3776eG12;
                        }
                        e = AbstractC1031Jx0.e(c3776eG1);
                        if ((e == null ? "instagram-comment|".concat(e) : null) != null) {
                            JSONObject s3 = AbstractC8195vw.s("success", "message", "Kaun si reel hai, saaf nahi padh paayi, isliye comment nahi kiya. Reel ruk jaye to dobara bolo.", false);
                            if (!AbstractC2396Xa2.p("error")) {
                                s3.put("_reason", "error");
                            }
                            return s3;
                        }
                        c3700dy02.getClass();
                        String e2 = e(c3776eG1);
                        AccessibilityNodeInfo accessibilityNodeInfo4 = (AccessibilityNodeInfo) SK.M(B(mayaAccessibilityService2, "comment_button"));
                        if (accessibilityNodeInfo4 == null) {
                            JSONObject s4 = AbstractC8195vw.s("success", "message", "Is reel pe comment ka button nahi mila (comments band ho sakte hain). Kuch post nahi kiya.", false);
                            if (!AbstractC2396Xa2.p("not_found")) {
                                s4.put("_reason", "not_found");
                            }
                            return s4;
                        }
                        AbstractC3562dP1.b();
                        if (!mayaAccessibilityService2.h(accessibilityNodeInfo4)) {
                            JSONObject s5 = AbstractC8195vw.s("success", "message", "Comment button dab nahi paya. Kuch post nahi kiya.", false);
                            if (!AbstractC2396Xa2.p("error")) {
                                s5.put("_reason", "error");
                            }
                            return s5;
                        }
                        C1550Ox0 c1550Ox0 = new C1550Ox0(c3700dy02, mayaAccessibilityService2, 3);
                        c1966Sx0.Q = c3700dy02;
                        c1966Sx0.R = str3;
                        c1966Sx0.S = mayaAccessibilityService2;
                        c1966Sx0.T = c3776eG1;
                        c1966Sx0.U = e2;
                        c1966Sx0.a0 = 4;
                        C3776eG1 c3776eG15 = c3776eG1;
                        str4 = "_reason";
                        str5 = "message";
                        charSequence = "not_found";
                        charSequence2 = "error";
                        str6 = "layout_comment_thread_edittext_multiline";
                        z = false;
                        a0 = mayaAccessibilityService2.a0(4000L, 250L, c1550Ox0, c1966Sx0);
                        if (a0 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        str7 = str3;
                        c3700dy03 = c3700dy02;
                        c3776eG13 = c3776eG15;
                        mayaAccessibilityService3 = mayaAccessibilityService2;
                        str8 = e2;
                        accessibilityNodeInfo = (AccessibilityNodeInfo) a0;
                        if (accessibilityNodeInfo != null) {
                            JSONObject s6 = AbstractC8195vw.s("success", str5, "Comments khule par likhne ka box nahi mila. Kuch post nahi kiya.", z);
                            if (!AbstractC2396Xa2.p(charSequence)) {
                                s6.put(str4, charSequence);
                            }
                            c1966Sx0.Q = null;
                            c1966Sx0.R = null;
                            c1966Sx0.S = null;
                            c1966Sx0.T = null;
                            c1966Sx0.U = null;
                            c1966Sx0.a0 = 5;
                            obj2 = c3700dy03.i(mayaAccessibilityService3, s6, c1966Sx0);
                            return obj2 == enumC7579tT ? enumC7579tT : obj2;
                        }
                        charSequence3 = charSequence;
                        mayaAccessibilityService3.h(accessibilityNodeInfo);
                        c1966Sx0.Q = c3700dy03;
                        c1966Sx0.R = str7;
                        c1966Sx0.S = mayaAccessibilityService3;
                        c1966Sx0.T = c3776eG13;
                        c1966Sx0.U = str8;
                        c1966Sx0.V = accessibilityNodeInfo;
                        c1966Sx0.a0 = 6;
                        if (AbstractC4040fJ2.d(700L, c1966Sx0) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c3700dy03.getClass();
                        str9 = str6;
                        accessibilityNodeInfo2 = (AccessibilityNodeInfo) SK.M(B(mayaAccessibilityService3, str9));
                        if (accessibilityNodeInfo2 != null) {
                            accessibilityNodeInfo = accessibilityNodeInfo2;
                        }
                        c1966Sx0.Q = c3700dy03;
                        c1966Sx0.R = str7;
                        c1966Sx0.S = mayaAccessibilityService3;
                        c1966Sx0.T = c3776eG13;
                        c1966Sx0.U = str8;
                        c1966Sx0.V = null;
                        c1966Sx0.a0 = 7;
                        R = mayaAccessibilityService3.R(accessibilityNodeInfo, str7, c1966Sx0);
                        if (R != enumC7579tT) {
                            return enumC7579tT;
                        }
                        c3700dy04 = c3700dy03;
                        str10 = str7;
                        if (((Boolean) R).booleanValue()) {
                            JSONObject s7 = AbstractC8195vw.s("success", str5, "Comment box me likh nahi paayi. Kuch post nahi kiya.", z);
                            if (!AbstractC2396Xa2.p(charSequence2)) {
                                s7.put(str4, charSequence2);
                            }
                            c1966Sx0.Q = null;
                            c1966Sx0.R = null;
                            c1966Sx0.S = null;
                            c1966Sx0.T = null;
                            c1966Sx0.U = null;
                            c1966Sx0.a0 = 8;
                            obj2 = c3700dy04.i(mayaAccessibilityService3, s7, c1966Sx0);
                            return obj2 == enumC7579tT ? enumC7579tT : obj2;
                        }
                        C1550Ox0 c1550Ox02 = new C1550Ox0(c3700dy04, mayaAccessibilityService3, 4);
                        c1966Sx0.Q = c3700dy04;
                        c1966Sx0.R = str10;
                        c1966Sx0.S = mayaAccessibilityService3;
                        c1966Sx0.T = c3776eG13;
                        c1966Sx0.U = str8;
                        c1966Sx0.a0 = 9;
                        charSequence4 = charSequence2;
                        str11 = str9;
                        C3700dy0 c3700dy06 = c3700dy04;
                        charSequence5 = charSequence3;
                        String str18 = str10;
                        a02 = mayaAccessibilityService3.a0(3000L, 250L, c1550Ox02, c1966Sx0);
                        if (a02 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        str12 = str18;
                        c3700dy05 = c3700dy06;
                        accessibilityNodeInfo3 = (AccessibilityNodeInfo) a02;
                        if (accessibilityNodeInfo3 != null) {
                            JSONObject s8 = AbstractC8195vw.s("success", str5, "Comment likh diya par Post ka button nahi aaya, isliye post NAHI hua. Box me likha hua hai.", z);
                            if (!AbstractC2396Xa2.p(charSequence5)) {
                                s8.put(str4, charSequence5);
                            }
                            c1966Sx0.Q = null;
                            c1966Sx0.R = null;
                            c1966Sx0.S = null;
                            c1966Sx0.T = null;
                            c1966Sx0.U = null;
                            c1966Sx0.a0 = 10;
                            obj2 = c3700dy05.i(mayaAccessibilityService3, s8, c1966Sx0);
                            return obj2 == enumC7579tT ? enumC7579tT : obj2;
                        }
                        List list2 = AbstractC1031Jx0.a;
                        c3700dy05.getClass();
                        k = AbstractC1031Jx0.k(str12, l(mayaAccessibilityService3));
                        AbstractC3562dP1.b();
                        if (!mayaAccessibilityService3.h(accessibilityNodeInfo3)) {
                            JSONObject s9 = AbstractC8195vw.s("success", str5, "Post button dab nahi paya. Comment post NAHI hua.", z);
                            if (!AbstractC2396Xa2.p(charSequence4)) {
                                s9.put(str4, charSequence4);
                            }
                            c1966Sx0.Q = null;
                            c1966Sx0.R = null;
                            c1966Sx0.S = null;
                            c1966Sx0.T = null;
                            c1966Sx0.U = null;
                            c1966Sx0.a0 = 11;
                            obj2 = c3700dy05.i(mayaAccessibilityService3, s9, c1966Sx0);
                            return obj2 == enumC7579tT ? enumC7579tT : obj2;
                        }
                        charSequence6 = charSequence4;
                        str13 = str12;
                        i = 3;
                        str14 = str8;
                        c3776eG14 = c3776eG13;
                        currentTimeMillis = System.currentTimeMillis() + 6000;
                        if (System.currentTimeMillis() >= currentTimeMillis) {
                            c1966Sx0.Q = c3700dy05;
                            c1966Sx0.R = str13;
                            c1966Sx0.S = mayaAccessibilityService3;
                            c1966Sx0.T = c3776eG14;
                            c1966Sx0.U = str14;
                            c1966Sx0.W = k;
                            c1966Sx0.X = currentTimeMillis;
                            c1966Sx0.a0 = 12;
                            str15 = str17;
                            if (AbstractC4040fJ2.d(250L, c1966Sx0) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c3700dy05.getClass();
                            String str19 = str11;
                            AccessibilityNodeInfo accessibilityNodeInfo5 = (AccessibilityNodeInfo) SK.M(B(mayaAccessibilityService3, str19));
                            String obj3 = (accessibilityNodeInfo5 != null || (text = accessibilityNodeInfo5.getText()) == null) ? null : text.toString();
                            List list3 = AbstractC1031Jx0.a;
                            if (AbstractC1031Jx0.k(str13, l(mayaAccessibilityService3)) <= k) {
                                str16 = str19;
                                i2 = 1;
                                i = 1;
                            } else {
                                String i4 = AbstractC1031Jx0.i(obj3);
                                String i5 = AbstractC1031Jx0.i(str13);
                                str16 = str19;
                                if (i5.length() <= 0 || !AbstractC1564Pa2.x(i4, i5, false)) {
                                    i2 = 1;
                                    i = 2;
                                } else {
                                    i2 = 1;
                                    i = 3;
                                }
                            }
                            if (i != i2) {
                                str17 = str15;
                                str11 = str16;
                                if (System.currentTimeMillis() >= currentTimeMillis) {
                                    str15 = str17;
                                }
                            }
                            File file = W5.a;
                            StringBuilder q = AbstractC5894mj.q("REELS comment '", str13.length(), AbstractC1031Jx0.e(c3776eG14), "' chars=", " -> ");
                            q.append(i == 1 ? i != 2 ? i != 3 ? "null" : "NOT_SENT" : "SENT_UNSEEN" : "POSTED");
                            W5.c(q.toString());
                            C = AbstractC8195vw.C(i);
                            if (C != 0) {
                                s = AbstractC8195vw.s(str15, str5, AT0.i("Reel", str14, " pe comment post ho gaya: \"", str13, "\" — comments me dikh raha hai."), true);
                            } else if (C == 1) {
                                s = AbstractC8195vw.s(str15, str5, "Post dabaya aur box khaali ho gaya, par comments ki list me apna comment nahi dikha — post hua ya nahi, confirm nahi. Dobara post MAT karna (do baar chala jayega); user se kaho comments me dekh le.", false);
                                if (!AbstractC2396Xa2.p(charSequence6)) {
                                    s.put(str4, charSequence6);
                                }
                            } else {
                                if (C != 2) {
                                    throw new RuntimeException();
                                }
                                s = AbstractC8195vw.s(str15, str5, "Post dabaya par comment box me hi pada hai — post NAHI hua.", false);
                                if (!AbstractC2396Xa2.p(charSequence6)) {
                                    s.put(str4, charSequence6);
                                }
                            }
                            c1966Sx0.Q = null;
                            c1966Sx0.R = null;
                            c1966Sx0.S = null;
                            c1966Sx0.T = null;
                            c1966Sx0.U = null;
                            c1966Sx0.a0 = 13;
                            obj2 = c3700dy05.i(mayaAccessibilityService3, s, c1966Sx0);
                            return obj2 != enumC7579tT ? enumC7579tT : obj2;
                        }
                        break;
                    case 1:
                        obj = c1966Sx0.R;
                        C3700dy0 c3700dy07 = c1966Sx0.Q;
                        LX2.c(obj2);
                        c3700dy0 = c3700dy07;
                        str2 = obj;
                        mayaAccessibilityService = (MayaAccessibilityService) obj2;
                        if (mayaAccessibilityService != null) {
                        }
                        break;
                    case 2:
                        mayaAccessibilityService = c1966Sx0.S;
                        str2 = c1966Sx0.R;
                        c3700dy0 = c1966Sx0.Q;
                        LX2.c(obj2);
                        if (((Boolean) obj2).booleanValue()) {
                        }
                        break;
                    case 3:
                        c3776eG1 = c1966Sx0.T;
                        mayaAccessibilityService2 = c1966Sx0.S;
                        str3 = c1966Sx0.R;
                        c3700dy02 = c1966Sx0.Q;
                        LX2.c(obj2);
                        c3776eG12 = (C3776eG1) obj2;
                        if (c3776eG12 != null) {
                        }
                        e = AbstractC1031Jx0.e(c3776eG1);
                        if ((e == null ? "instagram-comment|".concat(e) : null) != null) {
                        }
                        break;
                    case 4:
                        String str20 = c1966Sx0.U;
                        C3776eG1 c3776eG16 = c1966Sx0.T;
                        MayaAccessibilityService mayaAccessibilityService4 = c1966Sx0.S;
                        String str21 = c1966Sx0.R;
                        C3700dy0 c3700dy08 = c1966Sx0.Q;
                        LX2.c(obj2);
                        c3700dy03 = c3700dy08;
                        str4 = "_reason";
                        charSequence = "not_found";
                        charSequence2 = "error";
                        str6 = "layout_comment_thread_edittext_multiline";
                        a0 = obj2;
                        str7 = str21;
                        z = false;
                        mayaAccessibilityService3 = mayaAccessibilityService4;
                        c3776eG13 = c3776eG16;
                        str8 = str20;
                        str5 = "message";
                        accessibilityNodeInfo = (AccessibilityNodeInfo) a0;
                        if (accessibilityNodeInfo != null) {
                        }
                        break;
                    case 5:
                        LX2.c(obj2);
                    case 6:
                        AccessibilityNodeInfo accessibilityNodeInfo6 = c1966Sx0.V;
                        str8 = c1966Sx0.U;
                        c3776eG13 = c1966Sx0.T;
                        mayaAccessibilityService3 = c1966Sx0.S;
                        String str22 = c1966Sx0.R;
                        c3700dy03 = c1966Sx0.Q;
                        LX2.c(obj2);
                        str4 = "_reason";
                        charSequence2 = "error";
                        str6 = "layout_comment_thread_edittext_multiline";
                        z = false;
                        str7 = str22;
                        charSequence3 = "not_found";
                        accessibilityNodeInfo = accessibilityNodeInfo6;
                        str5 = "message";
                        c3700dy03.getClass();
                        str9 = str6;
                        accessibilityNodeInfo2 = (AccessibilityNodeInfo) SK.M(B(mayaAccessibilityService3, str9));
                        if (accessibilityNodeInfo2 != null) {
                        }
                        c1966Sx0.Q = c3700dy03;
                        c1966Sx0.R = str7;
                        c1966Sx0.S = mayaAccessibilityService3;
                        c1966Sx0.T = c3776eG13;
                        c1966Sx0.U = str8;
                        c1966Sx0.V = null;
                        c1966Sx0.a0 = 7;
                        R = mayaAccessibilityService3.R(accessibilityNodeInfo, str7, c1966Sx0);
                        if (R != enumC7579tT) {
                        }
                        break;
                    case 7:
                        String str23 = c1966Sx0.U;
                        C3776eG1 c3776eG17 = c1966Sx0.T;
                        MayaAccessibilityService mayaAccessibilityService5 = c1966Sx0.S;
                        String str24 = c1966Sx0.R;
                        C3700dy0 c3700dy09 = c1966Sx0.Q;
                        LX2.c(obj2);
                        str10 = str24;
                        str4 = "_reason";
                        charSequence2 = "error";
                        mayaAccessibilityService3 = mayaAccessibilityService5;
                        c3700dy04 = c3700dy09;
                        R = obj2;
                        c3776eG13 = c3776eG17;
                        z = false;
                        str8 = str23;
                        str5 = "message";
                        charSequence3 = "not_found";
                        str9 = "layout_comment_thread_edittext_multiline";
                        if (((Boolean) R).booleanValue()) {
                        }
                        break;
                    case 8:
                        LX2.c(obj2);
                    case 9:
                        String str25 = c1966Sx0.U;
                        C3776eG1 c3776eG18 = c1966Sx0.T;
                        MayaAccessibilityService mayaAccessibilityService6 = c1966Sx0.S;
                        String str26 = c1966Sx0.R;
                        C3700dy0 c3700dy010 = c1966Sx0.Q;
                        LX2.c(obj2);
                        str4 = "_reason";
                        charSequence5 = "not_found";
                        charSequence4 = "error";
                        str11 = "layout_comment_thread_edittext_multiline";
                        str12 = str26;
                        mayaAccessibilityService3 = mayaAccessibilityService6;
                        c3776eG13 = c3776eG18;
                        str8 = str25;
                        str5 = "message";
                        c3700dy05 = c3700dy010;
                        a02 = obj2;
                        z = false;
                        accessibilityNodeInfo3 = (AccessibilityNodeInfo) a02;
                        if (accessibilityNodeInfo3 != null) {
                        }
                        break;
                    case 10:
                        LX2.c(obj2);
                    case 11:
                        LX2.c(obj2);
                    case 12:
                        currentTimeMillis = c1966Sx0.X;
                        int i6 = c1966Sx0.W;
                        String str27 = c1966Sx0.U;
                        C3776eG1 c3776eG19 = c1966Sx0.T;
                        mayaAccessibilityService3 = c1966Sx0.S;
                        str13 = c1966Sx0.R;
                        C3700dy0 c3700dy011 = c1966Sx0.Q;
                        LX2.c(obj2);
                        str4 = "_reason";
                        str11 = "layout_comment_thread_edittext_multiline";
                        c3776eG14 = c3776eG19;
                        k = i6;
                        str15 = "success";
                        c3700dy05 = c3700dy011;
                        str5 = "message";
                        str14 = str27;
                        charSequence6 = "error";
                        c3700dy05.getClass();
                        String str192 = str11;
                        AccessibilityNodeInfo accessibilityNodeInfo52 = (AccessibilityNodeInfo) SK.M(B(mayaAccessibilityService3, str192));
                        if (accessibilityNodeInfo52 != null) {
                            break;
                        }
                        List list32 = AbstractC1031Jx0.a;
                        if (AbstractC1031Jx0.k(str13, l(mayaAccessibilityService3)) <= k) {
                        }
                        if (i != i2) {
                        }
                        File file2 = W5.a;
                        StringBuilder q2 = AbstractC5894mj.q("REELS comment '", str13.length(), AbstractC1031Jx0.e(c3776eG14), "' chars=", " -> ");
                        q2.append(i == 1 ? i != 2 ? i != 3 ? "null" : "NOT_SENT" : "SENT_UNSEEN" : "POSTED");
                        W5.c(q2.toString());
                        C = AbstractC8195vw.C(i);
                        if (C != 0) {
                        }
                        c1966Sx0.Q = null;
                        c1966Sx0.R = null;
                        c1966Sx0.S = null;
                        c1966Sx0.T = null;
                        c1966Sx0.U = null;
                        c1966Sx0.a0 = 13;
                        obj2 = c3700dy05.i(mayaAccessibilityService3, s, c1966Sx0);
                        if (obj2 != enumC7579tT) {
                        }
                        break;
                    case TYPE_UINT32_VALUE:
                        LX2.c(obj2);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c1966Sx0 = new C1966Sx0(this, cs);
        Object obj22 = c1966Sx0.Y;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        String str172 = "success";
        switch (c1966Sx0.a0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(MayaAccessibilityService mayaAccessibilityService, JSONObject jSONObject, CS cs) {
        C2070Tx0 c2070Tx0;
        int i;
        if (cs instanceof C2070Tx0) {
            c2070Tx0 = (C2070Tx0) cs;
            int i2 = c2070Tx0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2070Tx0.T = i2 - Integer.MIN_VALUE;
                Object obj = c2070Tx0.R;
                Object obj2 = EnumC7579tT.N;
                i = c2070Tx0.T;
                if (i == 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    JSONObject jSONObject2 = c2070Tx0.Q;
                    LX2.c(obj);
                    return jSONObject2;
                }
                LX2.c(obj);
                List list = AbstractC1031Jx0.a;
                if (AbstractC1031Jx0.j(r(mayaAccessibilityService)) != 3) {
                    return jSONObject;
                }
                c2070Tx0.Q = jSONObject;
                c2070Tx0.T = 1;
                return f(mayaAccessibilityService, c2070Tx0) == obj2 ? obj2 : jSONObject;
            }
        }
        c2070Tx0 = new C2070Tx0(this, cs);
        Object obj3 = c2070Tx0.R;
        Object obj22 = EnumC7579tT.N;
        i = c2070Tx0.T;
        if (i == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(boolean z, CS cs) {
        C2174Ux0 c2174Ux0;
        EnumC7579tT enumC7579tT;
        int i;
        AtomicInteger atomicInteger;
        C4625he1 c4625he1;
        C3700dy0 c3700dy0;
        Throwable th;
        InterfaceC3872ee1 interfaceC3872ee1;
        Object k;
        try {
            try {
                if (cs instanceof C2174Ux0) {
                    c2174Ux0 = (C2174Ux0) cs;
                    int i2 = c2174Ux0.V;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c2174Ux0.V = i2 - Integer.MIN_VALUE;
                        Object obj = c2174Ux0.T;
                        enumC7579tT = EnumC7579tT.N;
                        i = c2174Ux0.V;
                        atomicInteger = b;
                        if (i != 0) {
                            LX2.c(obj);
                            atomicInteger.incrementAndGet();
                            c4625he1 = c;
                            c2174Ux0.Q = this;
                            c2174Ux0.R = c4625he1;
                            c2174Ux0.S = z;
                            c2174Ux0.V = 1;
                            if (c4625he1.d(c2174Ux0, null) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c3700dy0 = this;
                        } else {
                            if (i != 1) {
                                if (i != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                interfaceC3872ee1 = (InterfaceC3872ee1) c2174Ux0.Q;
                                try {
                                    LX2.c(obj);
                                    JSONObject jSONObject = (JSONObject) obj;
                                    ((C4625he1) interfaceC3872ee1).f(null);
                                    return jSONObject;
                                } catch (Throwable th2) {
                                    th = th2;
                                    ((C4625he1) interfaceC3872ee1).f(null);
                                    throw th;
                                }
                            }
                            z = c2174Ux0.S;
                            C4625he1 c4625he12 = c2174Ux0.R;
                            c3700dy0 = (C3700dy0) c2174Ux0.Q;
                            LX2.c(obj);
                            c4625he1 = c4625he12;
                        }
                        c2174Ux0.Q = c4625he1;
                        c2174Ux0.R = null;
                        c2174Ux0.V = 2;
                        k = c3700dy0.k(z, c2174Ux0);
                        if (k != enumC7579tT) {
                            return enumC7579tT;
                        }
                        C4625he1 c4625he13 = c4625he1;
                        obj = k;
                        interfaceC3872ee1 = c4625he13;
                        JSONObject jSONObject2 = (JSONObject) obj;
                        ((C4625he1) interfaceC3872ee1).f(null);
                        return jSONObject2;
                    }
                }
                c2174Ux0.Q = c4625he1;
                c2174Ux0.R = null;
                c2174Ux0.V = 2;
                k = c3700dy0.k(z, c2174Ux0);
                if (k != enumC7579tT) {
                }
            } catch (Throwable th3) {
                C4625he1 c4625he14 = c4625he1;
                th = th3;
                interfaceC3872ee1 = c4625he14;
                ((C4625he1) interfaceC3872ee1).f(null);
                throw th;
            }
            if (i != 0) {
            }
        } finally {
            atomicInteger.decrementAndGet();
        }
        c2174Ux0 = new C2174Ux0(this, cs);
        Object obj2 = c2174Ux0.T;
        enumC7579tT = EnumC7579tT.N;
        i = c2174Ux0.V;
        atomicInteger = b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x011d, code lost:
    
        if (r2 != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x011f, code lost:
    
        r10 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0121, code lost:
    
        r10 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0123, code lost:
    
        if (r2 != false) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x01a1 -> B:13:0x01a3). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(boolean z, CS cs) {
        C2278Vx0 c2278Vx0;
        int i;
        boolean z2;
        Object a;
        C3700dy0 c3700dy0;
        MayaAccessibilityService mayaAccessibilityService;
        C3700dy0 c3700dy02;
        MayaAccessibilityService mayaAccessibilityService2;
        C3776eG1 c3776eG1;
        boolean z3;
        int j;
        C3776eG1 c3776eG12;
        int C;
        int i2;
        int C2;
        long currentTimeMillis;
        String str;
        int i3;
        boolean z4;
        C3700dy0 c3700dy03;
        String str2;
        MayaAccessibilityService mayaAccessibilityService3;
        int C3;
        if (cs instanceof C2278Vx0) {
            c2278Vx0 = (C2278Vx0) cs;
            int i4 = c2278Vx0.Y;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c2278Vx0.Y = i4 - Integer.MIN_VALUE;
                Object obj = c2278Vx0.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2278Vx0.Y;
                if (i != 0) {
                    LX2.c(obj);
                    C3707e c3707e = C3707e.a;
                    c2278Vx0.Q = this;
                    z2 = z;
                    c2278Vx0.U = z2;
                    c2278Vx0.Y = 1;
                    a = C3707e.a.a(2500L, c2278Vx0);
                    if (a == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c3700dy0 = this;
                } else if (i == 1) {
                    boolean z5 = c2278Vx0.U;
                    C3700dy0 c3700dy04 = c2278Vx0.Q;
                    LX2.c(obj);
                    c3700dy0 = c3700dy04;
                    a = obj;
                    z2 = z5;
                } else if (i == 2) {
                    z3 = c2278Vx0.U;
                    mayaAccessibilityService = c2278Vx0.R;
                    c3700dy0 = c2278Vx0.Q;
                    LX2.c(obj);
                    if (((Boolean) obj).booleanValue()) {
                        c3700dy0.getClass();
                        return w();
                    }
                    C3776eG1 r = c3700dy0.r(mayaAccessibilityService);
                    c3700dy02 = c3700dy0;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    c3776eG1 = r;
                    j = AbstractC1031Jx0.j(c3776eG1);
                    if (AbstractC1031Jx0.g(j)) {
                        return m(j);
                    }
                    c2278Vx0.Q = c3700dy02;
                    c2278Vx0.R = mayaAccessibilityService2;
                    c2278Vx0.S = c3776eG1;
                    c2278Vx0.U = z3;
                    c2278Vx0.Y = 3;
                    obj = c3700dy02.v(mayaAccessibilityService2, c2278Vx0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c3776eG12 = (C3776eG1) obj;
                    if (c3776eG12 != null) {
                    }
                    c3700dy02.getClass();
                    String e = e(c3776eG1);
                    C = AbstractC8195vw.C(AbstractC1031Jx0.h(c3776eG1));
                    if (C == 0) {
                    }
                    C2 = AbstractC8195vw.C(i2);
                    if (C2 != 1) {
                    }
                } else if (i == 3) {
                    z3 = c2278Vx0.U;
                    c3776eG1 = (C3776eG1) c2278Vx0.S;
                    mayaAccessibilityService2 = c2278Vx0.R;
                    c3700dy02 = c2278Vx0.Q;
                    LX2.c(obj);
                    c3776eG12 = (C3776eG1) obj;
                    if (c3776eG12 != null) {
                        c3776eG1 = c3776eG12;
                    }
                    c3700dy02.getClass();
                    String e2 = e(c3776eG1);
                    C = AbstractC8195vw.C(AbstractC1031Jx0.h(c3776eG1));
                    if (C == 0) {
                        if (C != 1) {
                            if (C != 2) {
                                throw new RuntimeException();
                            }
                            i2 = 3;
                        }
                    }
                    C2 = AbstractC8195vw.C(i2);
                    if (C2 != 1) {
                        JSONObject s = AbstractC8195vw.s("success", "message", z3 ? AbstractC1815Rl1.g("Ye reel", e2, " pehle se liked hai — dobara nahi dabaya, warna like hat jata.") : AbstractC1815Rl1.g("Ye reel", e2, " liked hai hi nahi — kuch nahi dabaya."), true);
                        if (!AbstractC2396Xa2.p("nothing_to_do")) {
                            s.put("_reason", "nothing_to_do");
                        }
                        return s;
                    }
                    if (C2 == 2) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", "Like button saaf nahi padh paayi, isliye kuch nahi dabaya. Reel ruk jaye to dobara bolo.", false);
                        if (!AbstractC2396Xa2.p("error")) {
                            s2.put("_reason", "error");
                        }
                        return s2;
                    }
                    String e3 = AbstractC1031Jx0.e(c3776eG1);
                    AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) SK.i0(B(mayaAccessibilityService2, "like_button"));
                    if (accessibilityNodeInfo == null) {
                        JSONObject s3 = AbstractC8195vw.s("success", "message", "Like button hil gaya, kuch nahi dabaya. Dobara bolo.", false);
                        if (!AbstractC2396Xa2.p("error")) {
                            s3.put("_reason", "error");
                        }
                        return s3;
                    }
                    AbstractC3562dP1.b();
                    if (!mayaAccessibilityService2.h(accessibilityNodeInfo)) {
                        JSONObject s4 = AbstractC8195vw.s("success", "message", "Like button dab hi nahi paya.", false);
                        if (!AbstractC2396Xa2.p("error")) {
                            s4.put("_reason", "error");
                        }
                        return s4;
                    }
                    currentTimeMillis = System.currentTimeMillis() + 3000;
                    str = e2;
                    i3 = 3;
                    MayaAccessibilityService mayaAccessibilityService4 = mayaAccessibilityService2;
                    z4 = z3;
                    c3700dy03 = c3700dy02;
                    str2 = e3;
                    mayaAccessibilityService3 = mayaAccessibilityService4;
                    if (System.currentTimeMillis() < currentTimeMillis) {
                    }
                    File file = W5.a;
                    StringBuilder o = AbstractC8195vw.o("REELS ", z4 ? "like" : "unlike", " '", str2, "' -> ");
                    o.append(i3 != 1 ? i3 != 2 ? i3 != 3 ? "null" : "UNCONFIRMED" : "REEL_CHANGED" : "CONFIRMED");
                    W5.c(o.toString());
                    C3 = AbstractC8195vw.C(i3);
                    if (C3 == 0) {
                    }
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    currentTimeMillis = c2278Vx0.V;
                    z4 = c2278Vx0.U;
                    str2 = c2278Vx0.T;
                    str = (String) c2278Vx0.S;
                    mayaAccessibilityService3 = c2278Vx0.R;
                    c3700dy03 = c2278Vx0.Q;
                    LX2.c(obj);
                    List list = AbstractC1031Jx0.a;
                    C3776eG1 r2 = c3700dy03.r(mayaAccessibilityService3);
                    String e4 = AbstractC1031Jx0.e(r2);
                    if (str2 != null && e4 != null) {
                        if (e4.equals(str2)) {
                            if (AbstractC1031Jx0.h(r2) == (z4 ? 1 : 2)) {
                                i3 = 1;
                            }
                        } else {
                            i3 = 2;
                        }
                        if (i3 == 3) {
                            if (System.currentTimeMillis() < currentTimeMillis) {
                                c2278Vx0.Q = c3700dy03;
                                c2278Vx0.R = mayaAccessibilityService3;
                                c2278Vx0.S = str;
                                c2278Vx0.T = str2;
                                c2278Vx0.U = z4;
                                c2278Vx0.V = currentTimeMillis;
                                c2278Vx0.Y = 4;
                                C3700dy0 c3700dy05 = c3700dy03;
                                if (AbstractC4040fJ2.d(250L, c2278Vx0) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c3700dy03 = c3700dy05;
                                List list2 = AbstractC1031Jx0.a;
                                C3776eG1 r22 = c3700dy03.r(mayaAccessibilityService3);
                                String e42 = AbstractC1031Jx0.e(r22);
                                if (str2 != null) {
                                    if (e42.equals(str2)) {
                                    }
                                    if (i3 == 3) {
                                    }
                                }
                            }
                        }
                        File file2 = W5.a;
                        StringBuilder o2 = AbstractC8195vw.o("REELS ", z4 ? "like" : "unlike", " '", str2, "' -> ");
                        o2.append(i3 != 1 ? i3 != 2 ? i3 != 3 ? "null" : "UNCONFIRMED" : "REEL_CHANGED" : "CONFIRMED");
                        W5.c(o2.toString());
                        C3 = AbstractC8195vw.C(i3);
                        if (C3 == 0) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Reel", str, z4 ? " like kar di — dil laal ho gaya." : " se like hata diya."), true);
                        }
                        if (C3 == 1) {
                            JSONObject s5 = AbstractC8195vw.s("success", "message", "Like button dabaya, par tab tak reel badal gayi — kis reel pe laga, confirm nahi ho paya. Dobara mat dabana; user se kaho peeche jaake dil dekh le.", false);
                            if (AbstractC2396Xa2.p("error")) {
                                return s5;
                            }
                            s5.put("_reason", "error");
                            return s5;
                        }
                        if (C3 != 2) {
                            throw new RuntimeException();
                        }
                        JSONObject s6 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Like button dabaya par ", z4 ? "like hua" : "like hata", " ya nahi, confirm nahi ho paya. Dobara mat dabana — dobara dabane se ulta ho jata hai. User se kaho dil ka rang dekh le."), false);
                        if (AbstractC2396Xa2.p("error")) {
                            return s6;
                        }
                        s6.put("_reason", "error");
                        return s6;
                    }
                    i3 = 3;
                    if (i3 == 3) {
                    }
                    File file22 = W5.a;
                    StringBuilder o22 = AbstractC8195vw.o("REELS ", z4 ? "like" : "unlike", " '", str2, "' -> ");
                    o22.append(i3 != 1 ? i3 != 2 ? i3 != 3 ? "null" : "UNCONFIRMED" : "REEL_CHANGED" : "CONFIRMED");
                    W5.c(o22.toString());
                    C3 = AbstractC8195vw.C(i3);
                    if (C3 == 0) {
                    }
                }
                mayaAccessibilityService = (MayaAccessibilityService) a;
                if (mayaAccessibilityService != null) {
                    c3700dy0.getClass();
                    return u();
                }
                C3776eG1 r3 = c3700dy0.r(mayaAccessibilityService);
                if (AbstractC1031Jx0.j(r3) == 3) {
                    c2278Vx0.Q = c3700dy0;
                    c2278Vx0.R = mayaAccessibilityService;
                    c2278Vx0.U = z2;
                    c2278Vx0.Y = 2;
                    Object f = c3700dy0.f(mayaAccessibilityService, c2278Vx0);
                    if (f == enumC7579tT) {
                        return enumC7579tT;
                    }
                    z3 = z2;
                    obj = f;
                    if (((Boolean) obj).booleanValue()) {
                    }
                } else {
                    c3700dy02 = c3700dy0;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    c3776eG1 = r3;
                    z3 = z2;
                    j = AbstractC1031Jx0.j(c3776eG1);
                    if (AbstractC1031Jx0.g(j)) {
                    }
                }
            }
        }
        c2278Vx0 = new C2278Vx0(this, cs);
        Object obj2 = c2278Vx0.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2278Vx0.Y;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) a;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(CS cs) {
        C2486Xx0 c2486Xx0;
        EnumC7579tT enumC7579tT;
        int i;
        AtomicInteger atomicInteger;
        C4625he1 c4625he1;
        C3700dy0 c3700dy0;
        InterfaceC3872ee1 interfaceC3872ee1;
        Throwable th;
        Object o;
        try {
            try {
                if (cs instanceof C2486Xx0) {
                    c2486Xx0 = (C2486Xx0) cs;
                    int i2 = c2486Xx0.U;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c2486Xx0.U = i2 - Integer.MIN_VALUE;
                        Object obj = c2486Xx0.S;
                        enumC7579tT = EnumC7579tT.N;
                        i = c2486Xx0.U;
                        atomicInteger = b;
                        if (i != 0) {
                            LX2.c(obj);
                            atomicInteger.incrementAndGet();
                            c4625he1 = c;
                            c2486Xx0.Q = this;
                            c2486Xx0.R = c4625he1;
                            c2486Xx0.U = 1;
                            if (c4625he1.d(c2486Xx0, null) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c3700dy0 = this;
                        } else {
                            if (i != 1) {
                                if (i != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                interfaceC3872ee1 = (InterfaceC3872ee1) c2486Xx0.Q;
                                try {
                                    LX2.c(obj);
                                    JSONObject jSONObject = (JSONObject) obj;
                                    ((C4625he1) interfaceC3872ee1).f(null);
                                    return jSONObject;
                                } catch (Throwable th2) {
                                    th = th2;
                                    ((C4625he1) interfaceC3872ee1).f(null);
                                    throw th;
                                }
                            }
                            C4625he1 c4625he12 = c2486Xx0.R;
                            c3700dy0 = (C3700dy0) c2486Xx0.Q;
                            LX2.c(obj);
                            c4625he1 = c4625he12;
                        }
                        c2486Xx0.Q = c4625he1;
                        c2486Xx0.R = null;
                        c2486Xx0.U = 2;
                        o = c3700dy0.o(c2486Xx0);
                        if (o != enumC7579tT) {
                            return enumC7579tT;
                        }
                        interfaceC3872ee1 = c4625he1;
                        obj = o;
                        JSONObject jSONObject2 = (JSONObject) obj;
                        ((C4625he1) interfaceC3872ee1).f(null);
                        return jSONObject2;
                    }
                }
                c2486Xx0.Q = c4625he1;
                c2486Xx0.R = null;
                c2486Xx0.U = 2;
                o = c3700dy0.o(c2486Xx0);
                if (o != enumC7579tT) {
                }
            } catch (Throwable th3) {
                interfaceC3872ee1 = c4625he1;
                th = th3;
                ((C4625he1) interfaceC3872ee1).f(null);
                throw th;
            }
            if (i != 0) {
            }
        } finally {
            atomicInteger.decrementAndGet();
        }
        c2486Xx0 = new C2486Xx0(this, cs);
        Object obj2 = c2486Xx0.S;
        enumC7579tT = EnumC7579tT.N;
        i = c2486Xx0.U;
        atomicInteger = b;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01fd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(CS cs) {
        C2590Yx0 c2590Yx0;
        int i;
        C3700dy0 c3700dy0;
        MayaAccessibilityService mayaAccessibilityService;
        C3700dy0 c3700dy02;
        MayaAccessibilityService mayaAccessibilityService2;
        MayaAccessibilityService mayaAccessibilityService3;
        C3700dy0 c3700dy03;
        Context context;
        String str;
        String str2;
        String str3;
        C3700dy0 c3700dy04;
        MayaAccessibilityService mayaAccessibilityService4;
        String str4;
        MayaAccessibilityService mayaAccessibilityService5;
        C3700dy0 c3700dy05;
        C3776eG1 c3776eG1;
        MayaAccessibilityService mayaAccessibilityService6;
        C3700dy0 c3700dy06;
        AccessibilityNodeInfo accessibilityNodeInfo;
        Object a0;
        MayaAccessibilityService mayaAccessibilityService7;
        C3776eG1 c3776eG12;
        if (cs instanceof C2590Yx0) {
            c2590Yx0 = (C2590Yx0) cs;
            int i2 = c2590Yx0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2590Yx0.U = i2 - Integer.MIN_VALUE;
                Object obj = c2590Yx0.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2590Yx0.U;
                if (i != 0) {
                    LX2.c(obj);
                    C3707e c3707e = C3707e.a;
                    c2590Yx0.Q = this;
                    c2590Yx0.U = 1;
                    obj = C3707e.a.a(2500L, c2590Yx0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c3700dy0 = this;
                } else if (i == 1) {
                    c3700dy0 = c2590Yx0.Q;
                    LX2.c(obj);
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            mayaAccessibilityService5 = c2590Yx0.R;
                            c3700dy05 = c2590Yx0.Q;
                            LX2.c(obj);
                            str = "com.instagram.android";
                            str4 = "success";
                            str2 = "message";
                            c3776eG1 = (C3776eG1) obj;
                            if (c3776eG1 == null) {
                                c3700dy05.getClass();
                                return p(c3776eG1);
                            }
                            W5.c("REELS deep link did not reach the Reels tab in 15000ms");
                            mayaAccessibilityService6 = mayaAccessibilityService5;
                            c3700dy06 = c3700dy05;
                            str3 = str4;
                            if (TX2.b(mayaAccessibilityService6.k(), str)) {
                            }
                            if (accessibilityNodeInfo != null) {
                                c2590Yx0.Q = c3700dy06;
                                c2590Yx0.R = mayaAccessibilityService6;
                                c2590Yx0.U = 5;
                                c3700dy06.getClass();
                                a0 = mayaAccessibilityService6.a0(5000L, 250L, new C1550Ox0(c3700dy06, mayaAccessibilityService6, 1), c2590Yx0);
                                if (a0 != enumC7579tT) {
                                }
                            }
                            JSONObject s = AbstractC8195vw.s(str3, str2, TX2.b(mayaAccessibilityService6.k(), str) ? "Instagram khula hai par Reels tab nahi aaya — shayad koi aur screen upar khuli hai. User se kaho neeche Reels wala button daba de." : "Instagram Reels khul nahi payi. Internet ya phone slow ho sakta hai — thodi der me dobara try karo.", false);
                            if (!AbstractC2396Xa2.p("error")) {
                            }
                            return s;
                        }
                        if (i != 4) {
                            if (i != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            MayaAccessibilityService mayaAccessibilityService8 = c2590Yx0.R;
                            C3700dy0 c3700dy07 = c2590Yx0.Q;
                            LX2.c(obj);
                            mayaAccessibilityService7 = mayaAccessibilityService8;
                            c3700dy06 = c3700dy07;
                            str = "com.instagram.android";
                            str3 = "success";
                            str2 = "message";
                            c3776eG12 = (C3776eG1) obj;
                            if (c3776eG12 == null) {
                                c3700dy06.getClass();
                                return p(c3776eG12);
                            }
                            mayaAccessibilityService6 = mayaAccessibilityService7;
                            JSONObject s2 = AbstractC8195vw.s(str3, str2, TX2.b(mayaAccessibilityService6.k(), str) ? "Instagram khula hai par Reels tab nahi aaya — shayad koi aur screen upar khuli hai. User se kaho neeche Reels wala button daba de." : "Instagram Reels khul nahi payi. Internet ya phone slow ho sakta hai — thodi der me dobara try karo.", false);
                            if (!AbstractC2396Xa2.p("error")) {
                                s2.put("_reason", "error");
                            }
                            return s2;
                        }
                        mayaAccessibilityService4 = c2590Yx0.R;
                        c3700dy04 = c2590Yx0.Q;
                        LX2.c(obj);
                        str = "com.instagram.android";
                        str3 = "success";
                        str2 = "message";
                        mayaAccessibilityService6 = mayaAccessibilityService4;
                        c3700dy06 = c3700dy04;
                        if (TX2.b(mayaAccessibilityService6.k(), str)) {
                            accessibilityNodeInfo = null;
                        } else {
                            c3700dy06.getClass();
                            accessibilityNodeInfo = (AccessibilityNodeInfo) SK.M(B(mayaAccessibilityService6, "clips_tab"));
                        }
                        if (accessibilityNodeInfo != null && mayaAccessibilityService6.h(accessibilityNodeInfo)) {
                            c2590Yx0.Q = c3700dy06;
                            c2590Yx0.R = mayaAccessibilityService6;
                            c2590Yx0.U = 5;
                            c3700dy06.getClass();
                            a0 = mayaAccessibilityService6.a0(5000L, 250L, new C1550Ox0(c3700dy06, mayaAccessibilityService6, 1), c2590Yx0);
                            if (a0 != enumC7579tT) {
                                return enumC7579tT;
                            }
                            mayaAccessibilityService7 = mayaAccessibilityService6;
                            obj = a0;
                            c3776eG12 = (C3776eG1) obj;
                            if (c3776eG12 == null) {
                            }
                        }
                        JSONObject s22 = AbstractC8195vw.s(str3, str2, TX2.b(mayaAccessibilityService6.k(), str) ? "Instagram khula hai par Reels tab nahi aaya — shayad koi aur screen upar khuli hai. User se kaho neeche Reels wala button daba de." : "Instagram Reels khul nahi payi. Internet ya phone slow ho sakta hai — thodi der me dobara try karo.", false);
                        if (!AbstractC2396Xa2.p("error")) {
                        }
                        return s22;
                    }
                    mayaAccessibilityService2 = c2590Yx0.R;
                    c3700dy02 = c2590Yx0.Q;
                    LX2.c(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Comments band kar diye — Reels chal rahi hain", q(c3700dy02.r(mayaAccessibilityService2)), "."), true);
                    }
                    mayaAccessibilityService3 = mayaAccessibilityService2;
                    c3700dy03 = c3700dy02;
                    AbstractC3562dP1.b();
                    c3700dy03.getClass();
                    context = c3700dy03.a;
                    try {
                        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("instagram://reels_home")).setPackage("com.instagram.android").addFlags(268435456));
                        c2590Yx0.Q = c3700dy03;
                        c2590Yx0.R = mayaAccessibilityService3;
                        c2590Yx0.U = 3;
                        str = "com.instagram.android";
                        C3700dy0 c3700dy08 = c3700dy03;
                        str4 = "success";
                        str2 = "message";
                        obj = mayaAccessibilityService3.a0(15000L, 250L, new C1550Ox0(c3700dy03, mayaAccessibilityService3, 1), c2590Yx0);
                        if (obj != enumC7579tT) {
                            return enumC7579tT;
                        }
                        mayaAccessibilityService5 = mayaAccessibilityService3;
                        c3700dy05 = c3700dy08;
                        c3776eG1 = (C3776eG1) obj;
                        if (c3776eG1 == null) {
                        }
                    } catch (Exception e) {
                        str = "com.instagram.android";
                        C3700dy0 c3700dy09 = c3700dy03;
                        str2 = "message";
                        File file = W5.a;
                        W5.c("REELS deep link failed: " + e.getMessage());
                        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
                        if (launchIntentForPackage == null) {
                            JSONObject s3 = AbstractC8195vw.s("success", str2, "Instagram khul nahi paya.", false);
                            if (!AbstractC2396Xa2.p("error")) {
                                s3.put("_reason", "error");
                            }
                            return s3;
                        }
                        context.startActivity(launchIntentForPackage.addFlags(268435456));
                        C1550Ox0 c1550Ox0 = new C1550Ox0(c3700dy09, mayaAccessibilityService3, 5);
                        c2590Yx0.Q = c3700dy09;
                        c2590Yx0.R = mayaAccessibilityService3;
                        c2590Yx0.U = 4;
                        MayaAccessibilityService mayaAccessibilityService9 = mayaAccessibilityService3;
                        MayaAccessibilityService mayaAccessibilityService10 = mayaAccessibilityService3;
                        str3 = "success";
                        if (mayaAccessibilityService9.a0(15000L, 250L, c1550Ox0, c2590Yx0) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c3700dy04 = c3700dy09;
                        mayaAccessibilityService4 = mayaAccessibilityService10;
                    }
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService != null) {
                    c3700dy0.getClass();
                    return u();
                }
                c3700dy0.getClass();
                try {
                    c3700dy0.a.getPackageManager().getPackageInfo("com.instagram.android", 0);
                    C3776eG1 r = c3700dy0.r(mayaAccessibilityService);
                    int C = AbstractC8195vw.C(AbstractC1031Jx0.j(r));
                    if (C != 2) {
                        if (C == 3) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Reels pehle se khuli hain", q(r), ". Dobara nahi khola."), true);
                        }
                    } else if (r.c) {
                        c2590Yx0.Q = c3700dy0;
                        c2590Yx0.R = mayaAccessibilityService;
                        c2590Yx0.U = 2;
                        Object f = c3700dy0.f(mayaAccessibilityService, c2590Yx0);
                        if (f == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c3700dy02 = c3700dy0;
                        mayaAccessibilityService2 = mayaAccessibilityService;
                        obj = f;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                    }
                    mayaAccessibilityService3 = mayaAccessibilityService;
                    c3700dy03 = c3700dy0;
                    AbstractC3562dP1.b();
                    c3700dy03.getClass();
                    context = c3700dy03.a;
                    context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("instagram://reels_home")).setPackage("com.instagram.android").addFlags(268435456));
                    c2590Yx0.Q = c3700dy03;
                    c2590Yx0.R = mayaAccessibilityService3;
                    c2590Yx0.U = 3;
                    str = "com.instagram.android";
                    C3700dy0 c3700dy082 = c3700dy03;
                    str4 = "success";
                    str2 = "message";
                    obj = mayaAccessibilityService3.a0(15000L, 250L, new C1550Ox0(c3700dy03, mayaAccessibilityService3, 1), c2590Yx0);
                    if (obj != enumC7579tT) {
                    }
                } catch (Exception unused) {
                    JSONObject s4 = AbstractC8195vw.s("success", "message", "Is phone me Instagram install nahi hai.", false);
                    if (!AbstractC2396Xa2.p("not_found")) {
                        s4.put("_reason", "not_found");
                    }
                    return s4;
                }
            }
        }
        c2590Yx0 = new C2590Yx0(this, cs);
        Object obj2 = c2590Yx0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2590Yx0.U;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj2;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0142  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C3776eG1 r(MayaAccessibilityService mayaAccessibilityService) {
        Object next;
        boolean z;
        boolean z2;
        String str;
        AccessibilityNodeInfo s;
        String str2;
        AccessibilityNodeInfo s2;
        String str3;
        C1937Sq e;
        boolean z3;
        C1937Sq e2;
        String obj;
        boolean z4;
        CharSequence contentDescription;
        CharSequence contentDescription2;
        CharSequence contentDescription3;
        C1937Sq K = mayaAccessibilityService.K();
        Iterator it = B(mayaAccessibilityService, "clips_media_component").iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                C1937Sq e3 = MayaAccessibilityService.e((AccessibilityNodeInfo) next);
                long c2 = e3 != null ? e3.a(K).c() : 0L;
                do {
                    Object next2 = it.next();
                    C1937Sq e4 = MayaAccessibilityService.e((AccessibilityNodeInfo) next2);
                    long c3 = e4 != null ? e4.a(K).c() : 0L;
                    if (c2 < c3) {
                        next = next2;
                        c2 = c3;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) next;
        C1937Sq e5 = MayaAccessibilityService.e(accessibilityNodeInfo);
        ArrayList B = B(mayaAccessibilityService, "like_button");
        AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) SK.i0(B);
        String k = mayaAccessibilityService.k();
        boolean z5 = !B(mayaAccessibilityService, "clips_viewer_view_pager").isEmpty();
        ArrayList B2 = B(mayaAccessibilityService, "clips_tab");
        if (!B2.isEmpty()) {
            Iterator it2 = B2.iterator();
            while (it2.hasNext()) {
                if (((AccessibilityNodeInfo) it2.next()).isSelected()) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        List list = AbstractC1031Jx0.a;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                if (!B(mayaAccessibilityService, (String) it3.next()).isEmpty()) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        String obj2 = (accessibilityNodeInfo == null || (contentDescription3 = accessibilityNodeInfo.getContentDescription()) == null) ? null : contentDescription3.toString();
        AccessibilityNodeInfo s3 = s(this, mayaAccessibilityService, e5, "clips_author_username");
        if (s3 != null) {
            CharSequence text = s3.getText();
            if (text == null) {
                text = s3.getContentDescription();
            }
            if (text != null) {
                str = text.toString();
                s = s(this, mayaAccessibilityService, e5, "like_count");
                if (s != null) {
                    CharSequence text2 = s.getText();
                    if (text2 == null) {
                        text2 = s.getContentDescription();
                    }
                    if (text2 != null) {
                        str2 = text2.toString();
                        s2 = s(this, mayaAccessibilityService, e5, "comment_count");
                        if (s2 != null) {
                            CharSequence text3 = s2.getText();
                            if (text3 == null) {
                                text3 = s2.getContentDescription();
                            }
                            if (text3 != null) {
                                str3 = text3.toString();
                                int size = B.size();
                                Boolean valueOf = accessibilityNodeInfo2 == null ? Boolean.valueOf(accessibilityNodeInfo2.isSelected()) : null;
                                String obj3 = (accessibilityNodeInfo2 != null || (contentDescription2 = accessibilityNodeInfo2.getContentDescription()) == null) ? null : contentDescription2.toString();
                                AccessibilityNodeInfo s4 = s(this, mayaAccessibilityService, e5, "clips_video_container");
                                String obj4 = (s4 != null || (contentDescription = s4.getContentDescription()) == null) ? null : contentDescription.toString();
                                e = MayaAccessibilityService.e(s(this, mayaAccessibilityService, e5, "clips_ufi_component"));
                                if (e != null) {
                                    z4 = false;
                                } else {
                                    List<AccessibilityNodeInfo> m = mayaAccessibilityService.m("Ad");
                                    if (!m.isEmpty()) {
                                        for (AccessibilityNodeInfo accessibilityNodeInfo3 : m) {
                                            CharSequence text4 = accessibilityNodeInfo3.getText();
                                            if (text4 == null) {
                                                text4 = accessibilityNodeInfo3.getContentDescription();
                                            }
                                            z3 = true;
                                            if ((TX2.b((text4 == null || (obj = text4.toString()) == null) ? null : AbstractC1564Pa2.s0(obj).toString(), "Ad") && mayaAccessibilityService.y(accessibilityNodeInfo3) && (e2 = MayaAccessibilityService.e(accessibilityNodeInfo3)) != null) ? e.b(e2.d(), e2.e()) : false) {
                                                break;
                                            }
                                        }
                                    }
                                    z3 = false;
                                    z4 = z3;
                                }
                                return new C3776eG1(k, z5, z, z2, obj2, str, str2, str3, size, valueOf, obj3, obj4, z4);
                            }
                        }
                        str3 = null;
                        int size2 = B.size();
                        if (accessibilityNodeInfo2 == null) {
                        }
                        if (accessibilityNodeInfo2 != null) {
                        }
                        AccessibilityNodeInfo s42 = s(this, mayaAccessibilityService, e5, "clips_video_container");
                        if (s42 != null) {
                        }
                        e = MayaAccessibilityService.e(s(this, mayaAccessibilityService, e5, "clips_ufi_component"));
                        if (e != null) {
                        }
                        return new C3776eG1(k, z5, z, z2, obj2, str, str2, str3, size2, valueOf, obj3, obj4, z4);
                    }
                }
                str2 = null;
                s2 = s(this, mayaAccessibilityService, e5, "comment_count");
                if (s2 != null) {
                }
                str3 = null;
                int size22 = B.size();
                if (accessibilityNodeInfo2 == null) {
                }
                if (accessibilityNodeInfo2 != null) {
                }
                AccessibilityNodeInfo s422 = s(this, mayaAccessibilityService, e5, "clips_video_container");
                if (s422 != null) {
                }
                e = MayaAccessibilityService.e(s(this, mayaAccessibilityService, e5, "clips_ufi_component"));
                if (e != null) {
                }
                return new C3776eG1(k, z5, z, z2, obj2, str, str2, str3, size22, valueOf, obj3, obj4, z4);
            }
        }
        str = null;
        s = s(this, mayaAccessibilityService, e5, "like_count");
        if (s != null) {
        }
        str2 = null;
        s2 = s(this, mayaAccessibilityService, e5, "comment_count");
        if (s2 != null) {
        }
        str3 = null;
        int size222 = B.size();
        if (accessibilityNodeInfo2 == null) {
        }
        if (accessibilityNodeInfo2 != null) {
        }
        AccessibilityNodeInfo s4222 = s(this, mayaAccessibilityService, e5, "clips_video_container");
        if (s4222 != null) {
        }
        e = MayaAccessibilityService.e(s(this, mayaAccessibilityService, e5, "clips_ufi_component"));
        if (e != null) {
        }
        return new C3776eG1(k, z5, z, z2, obj2, str, str2, str3, size222, valueOf, obj3, obj4, z4);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(String str, String str2, C4595hX c4595hX) {
        EnumC4529hG1 enumC4529hG1;
        List list = AbstractC1031Jx0.a;
        if (str.equals("scroll_screen") || str.equals("swipe_screen")) {
            String lowerCase = AbstractC1564Pa2.s0(str2).toString().toLowerCase(Locale.ROOT);
            if (lowerCase.equals("up")) {
                enumC4529hG1 = EnumC4529hG1.N;
            } else if (lowerCase.equals("down")) {
                enumC4529hG1 = EnumC4529hG1.O;
            }
            if (enumC4529hG1 != null) {
                return null;
            }
            C3707e c3707e = C3707e.a;
            MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
            MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
            if (mayaAccessibilityService2 == null || !TX2.b(mayaAccessibilityService2.k(), "com.instagram.android") || !AbstractC1031Jx0.g(AbstractC1031Jx0.j(r(mayaAccessibilityService2)))) {
                return null;
            }
            EnumC4529hG1 y = y(enumC4529hG1);
            File file = W5.a;
            String str3 = y != enumC4529hG1 ? " (by the words said)" : "";
            StringBuilder o = AbstractC8195vw.o("REELS ", str, "(", str2, ") routed to ");
            o.append(y);
            o.append(str3);
            W5.c(o.toString());
            return z(y, c4595hX);
        }
        enumC4529hG1 = null;
        if (enumC4529hG1 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0063 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(MayaAccessibilityService mayaAccessibilityService, CS cs) {
        C2694Zx0 c2694Zx0;
        EnumC7579tT enumC7579tT;
        int i;
        long currentTimeMillis;
        C3776eG1 c3776eG1;
        C3700dy0 c3700dy0;
        C3776eG1 r;
        if (cs instanceof C2694Zx0) {
            c2694Zx0 = (C2694Zx0) cs;
            int i2 = c2694Zx0.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2694Zx0.W = i2 - Integer.MIN_VALUE;
                Object obj = c2694Zx0.U;
                enumC7579tT = EnumC7579tT.N;
                i = c2694Zx0.W;
                if (i != 0) {
                    LX2.c(obj);
                    currentTimeMillis = System.currentTimeMillis() + 1500;
                    c3776eG1 = null;
                    c3700dy0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    currentTimeMillis = c2694Zx0.T;
                    C3776eG1 c3776eG12 = c2694Zx0.S;
                    MayaAccessibilityService mayaAccessibilityService2 = c2694Zx0.R;
                    c3700dy0 = c2694Zx0.Q;
                    LX2.c(obj);
                    c3776eG1 = c3776eG12;
                    mayaAccessibilityService = mayaAccessibilityService2;
                }
                do {
                    r = c3700dy0.r(mayaAccessibilityService);
                    if (r.i <= 1 && AbstractC1031Jx0.e(r) != null) {
                        if (!AbstractC1031Jx0.d(r)) {
                            return r;
                        }
                        c3776eG1 = r;
                    }
                    if (System.currentTimeMillis() < currentTimeMillis) {
                        return c3776eG1;
                    }
                    c2694Zx0.Q = c3700dy0;
                    c2694Zx0.R = mayaAccessibilityService;
                    c2694Zx0.S = c3776eG1;
                    c2694Zx0.T = currentTimeMillis;
                    c2694Zx0.W = 1;
                } while (AbstractC4040fJ2.d(250L, c2694Zx0) != enumC7579tT);
                return enumC7579tT;
            }
        }
        c2694Zx0 = new C2694Zx0(this, cs);
        Object obj2 = c2694Zx0.U;
        enumC7579tT = EnumC7579tT.N;
        i = c2694Zx0.W;
        if (i != 0) {
        }
        do {
            r = c3700dy0.r(mayaAccessibilityService);
            if (r.i <= 1) {
                if (!AbstractC1031Jx0.d(r)) {
                }
            }
            if (System.currentTimeMillis() < currentTimeMillis) {
            }
        } while (AbstractC4040fJ2.d(250L, c2694Zx0) != enumC7579tT);
        return enumC7579tT;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x007d, code lost:
    
        r3.decrementAndGet();
        r11.f(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0083, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a3 A[Catch: all -> 0x002d, TryCatch #0 {all -> 0x002d, blocks: (B:11:0x0028, B:12:0x009b, B:14:0x00a3, B:15:0x00ab, B:27:0x0049, B:31:0x0058, B:33:0x0067, B:36:0x006e, B:39:0x0075, B:44:0x0084, B:46:0x008a, B:47:0x008d), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object x(LinkedHashSet linkedHashSet, CS cs) {
        C2949ay0 c2949ay0;
        int i;
        C3776eG1 c3776eG1;
        String a;
        try {
            if (cs instanceof C2949ay0) {
                c2949ay0 = (C2949ay0) cs;
                int i2 = c2949ay0.T;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c2949ay0.T = i2 - Integer.MIN_VALUE;
                    Object obj = c2949ay0.R;
                    Object obj2 = EnumC7579tT.N;
                    i = c2949ay0.T;
                    if (i != 0) {
                        LX2.c(obj);
                        C4625he1 c4625he1 = c;
                        if (!c4625he1.e(null)) {
                            return null;
                        }
                        AtomicInteger atomicInteger = b;
                        atomicInteger.incrementAndGet();
                        C3707e c3707e = C3707e.a;
                        MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
                        MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
                        if (mayaAccessibilityService2 == null) {
                            atomicInteger.decrementAndGet();
                            c4625he1.f(null);
                            return null;
                        }
                        C3776eG1 r = r(mayaAccessibilityService2);
                        boolean z = false;
                        if (AbstractC1031Jx0.g(AbstractC1031Jx0.j(r)) && AbstractC1031Jx0.f(r) && (a = AbstractC1031Jx0.a(r)) != null) {
                            z = !linkedHashSet.contains(a);
                        }
                        String a2 = AbstractC1031Jx0.a(r);
                        if (a2 != null) {
                            linkedHashSet.add(a2);
                        }
                        EnumC4529hG1 enumC4529hG1 = EnumC4529hG1.N;
                        c2949ay0.Q = r;
                        c2949ay0.T = 1;
                        obj = A(enumC4529hG1, c2949ay0);
                        if (obj == obj2) {
                            return obj2;
                        }
                        c3776eG1 = r;
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c3776eG1 = c2949ay0.Q;
                        LX2.c(obj);
                    }
                    JSONObject jSONObject = (JSONObject) obj;
                    File file = W5.a;
                    String str = c3776eG1.l;
                    String p0 = str == null ? AbstractC1564Pa2.p0(60, str) : null;
                    W5.c("REELS ad skipped '" + p0 + "' label=" + c3776eG1.m + " ok=" + jSONObject.optBoolean("success") + " " + AbstractC1564Pa2.p0(80, jSONObject.optString("message")));
                    return jSONObject;
                }
            }
            if (i != 0) {
            }
            JSONObject jSONObject2 = (JSONObject) obj;
            File file2 = W5.a;
            String str2 = c3776eG1.l;
            if (str2 == null) {
            }
            W5.c("REELS ad skipped '" + p0 + "' label=" + c3776eG1.m + " ok=" + jSONObject2.optBoolean("success") + " " + AbstractC1564Pa2.p0(80, jSONObject2.optString("message")));
            return jSONObject2;
        } finally {
            b.decrementAndGet();
            c.f(null);
        }
        c2949ay0 = new C2949ay0(this, cs);
        Object obj3 = c2949ay0.R;
        Object obj22 = EnumC7579tT.N;
        i = c2949ay0.T;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0071 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z(EnumC4529hG1 enumC4529hG1, CS cs) {
        C3199by0 c3199by0;
        EnumC7579tT enumC7579tT;
        int i;
        AtomicInteger atomicInteger;
        C4625he1 c4625he1;
        C3700dy0 c3700dy0;
        Throwable th;
        InterfaceC3872ee1 interfaceC3872ee1;
        Object A;
        try {
            try {
                if (cs instanceof C3199by0) {
                    c3199by0 = (C3199by0) cs;
                    int i2 = c3199by0.V;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c3199by0.V = i2 - Integer.MIN_VALUE;
                        Object obj = c3199by0.T;
                        enumC7579tT = EnumC7579tT.N;
                        i = c3199by0.V;
                        atomicInteger = b;
                        if (i != 0) {
                            LX2.c(obj);
                            atomicInteger.incrementAndGet();
                            c4625he1 = c;
                            c3199by0.Q = this;
                            c3199by0.R = enumC4529hG1;
                            c3199by0.S = c4625he1;
                            c3199by0.V = 1;
                            if (c4625he1.d(c3199by0, null) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c3700dy0 = this;
                        } else {
                            if (i != 1) {
                                if (i != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                interfaceC3872ee1 = (InterfaceC3872ee1) c3199by0.Q;
                                try {
                                    LX2.c(obj);
                                    JSONObject jSONObject = (JSONObject) obj;
                                    ((C4625he1) interfaceC3872ee1).f(null);
                                    return jSONObject;
                                } catch (Throwable th2) {
                                    th = th2;
                                    ((C4625he1) interfaceC3872ee1).f(null);
                                    throw th;
                                }
                            }
                            C4625he1 c4625he12 = c3199by0.S;
                            EnumC4529hG1 enumC4529hG12 = c3199by0.R;
                            c3700dy0 = (C3700dy0) c3199by0.Q;
                            LX2.c(obj);
                            c4625he1 = c4625he12;
                            enumC4529hG1 = enumC4529hG12;
                        }
                        c3199by0.Q = c4625he1;
                        c3199by0.R = null;
                        c3199by0.S = null;
                        c3199by0.V = 2;
                        A = c3700dy0.A(enumC4529hG1, c3199by0);
                        if (A != enumC7579tT) {
                            return enumC7579tT;
                        }
                        C4625he1 c4625he13 = c4625he1;
                        obj = A;
                        interfaceC3872ee1 = c4625he13;
                        JSONObject jSONObject2 = (JSONObject) obj;
                        ((C4625he1) interfaceC3872ee1).f(null);
                        return jSONObject2;
                    }
                }
                c3199by0.Q = c4625he1;
                c3199by0.R = null;
                c3199by0.S = null;
                c3199by0.V = 2;
                A = c3700dy0.A(enumC4529hG1, c3199by0);
                if (A != enumC7579tT) {
                }
            } catch (Throwable th3) {
                C4625he1 c4625he14 = c4625he1;
                th = th3;
                interfaceC3872ee1 = c4625he14;
                ((C4625he1) interfaceC3872ee1).f(null);
                throw th;
            }
            if (i != 0) {
            }
        } finally {
            atomicInteger.decrementAndGet();
        }
        c3199by0 = new C3199by0(this, cs);
        Object obj2 = c3199by0.T;
        enumC7579tT = EnumC7579tT.N;
        i = c3199by0.V;
        atomicInteger = b;
    }
}
