package defpackage;

import android.content.Context;
import android.util.Base64;
import com.getmaya.android.MayaApplication;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class S5 {
    public static final Set l = AbstractC7835uU1.h("tap_id", "tap_text", "tap_coords", "type", "swipe", "scroll", "open_app", "go_back", "go_home");
    public final InterfaceC7329sT a;
    public final C0157Bm2 b;
    public final C9114zb2 c;
    public final InterfaceC0439Ef0 d;
    public final String e;
    public final InterfaceC0543Ff0 f;
    public final InterfaceC0959Jf0 g;
    public F82 h;
    public volatile T5 i;
    public volatile ML j;
    public volatile String k;

    public S5(AS as, C0157Bm2 c0157Bm2, C9114zb2 c9114zb2, LW0 lw0, String str, C6343oW0 c6343oW0, KW0 kw0) {
        this.a = as;
        this.b = c0157Bm2;
        this.c = c9114zb2;
        this.d = lw0;
        this.e = str;
        this.f = c6343oW0;
        this.g = kw0;
    }

    public static final /* synthetic */ InterfaceC0543Ff0 a(S5 s5) {
        s5.getClass();
        return ZR0.q0;
    }

    public static final /* synthetic */ T5 b(S5 s5) {
        return s5.i;
    }

    public static final /* synthetic */ void c(S5 s5, T5 t5) {
        s5.i = t5;
    }

    public static String j(String str) {
        String obj;
        int length;
        String obj2 = AbstractC1564Pa2.s0(AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(str).toString(), '.', '!', 8230)).toString();
        C3577dT0 a = YV2.a(Pattern.compile("^open (?:the )?(.+?)(?: app)?(?: from .+)?$", C0779Hm0.b(2)).matcher(obj2), 0, obj2);
        String str2 = a != null ? (String) ((C3076bT0) a.a()).get(1) : null;
        C3577dT0 a2 = YV2.a(Pattern.compile("^(.+?)(?: app| application)?(?: ko)? ?(?:kholo|khol do|open karo)$", C0779Hm0.b(2)).matcher(obj2), 0, obj2);
        String str3 = a2 != null ? (String) ((C3076bT0) a2.a()).get(1) : null;
        if (str2 == null) {
            str2 = str3;
        }
        if (str2 == null || (obj = AbstractC1564Pa2.s0(str2).toString()) == null || 2 > (length = obj.length()) || length >= 31) {
            return null;
        }
        String g = AbstractC1815Rl1.g(" ", obj.toLowerCase(Locale.ROOT), " ");
        List m = TK.m(" and ", " aur ", " then ", " phir ");
        if (!m.isEmpty()) {
            Iterator it = m.iterator();
            while (it.hasNext()) {
                if (AbstractC1564Pa2.x(g, (String) it.next(), false)) {
                    return null;
                }
            }
        }
        List m2 = TK.m("input", "box", "button", "menu", "keyboard", "drawer", "notification", "panel", "dialog", "option", "tab", "link", "field", "prompt", "chat screen", "message", "website", "browser tab", "new chat");
        if (!m2.isEmpty()) {
            Iterator it2 = m2.iterator();
            while (it2.hasNext()) {
                if (AbstractC1564Pa2.x(obj, (String) it2.next(), true)) {
                    return null;
                }
            }
        }
        return obj;
    }

    public static ArrayList n(List list, int i, int i2) {
        ArrayList arrayList = new ArrayList(UK.t(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C8233w5 c8233w5 = (C8233w5) it.next();
            if (c8233w5.a == i) {
                c8233w5 = C8233w5.a(c8233w5, 0, i2, 3);
            }
            arrayList.add(c8233w5);
        }
        return arrayList;
    }

    public static boolean o(String str) {
        C0893Io2 R = AbstractC1564Pa2.R(str);
        Iterator it = R.a.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            String str2 = (String) R.b.l(it.next());
            if (AbstractC2396Xa2.u(str2, "#", false)) {
                i++;
                if (AbstractC1564Pa2.x(str2, "(no label)", false)) {
                    i2++;
                }
            }
        }
        return i >= 4 && i2 * 2 > i;
    }

    public static JSONObject r(String str) {
        String c;
        if (str == null || (c = OZ2.c(str)) == null) {
            return null;
        }
        int K = AbstractC1564Pa2.K(c, '{', 0, false, 6);
        int P = AbstractC1564Pa2.P(c, '}', 0, 6);
        if (K < 0) {
            return null;
        }
        if (P > K) {
            try {
            } catch (Exception unused) {
                return null;
            }
        }
        return new JSONObject(c.substring(K, P + 1));
    }

    public static boolean w() {
        Context context = MayaApplication.N;
        if (MayaApplication.N == null) {
            return false;
        }
        return !WZ2.a(r0);
    }

    public static boolean y(String str, String str2) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj.toLowerCase(locale);
        String lowerCase2 = AbstractC1564Pa2.s0(str2).toString().toLowerCase(locale);
        if (lowerCase.equals(lowerCase2)) {
            return true;
        }
        Set z = z(lowerCase);
        Set z2 = z(lowerCase2);
        if (z.isEmpty() || z2.isEmpty()) {
            return false;
        }
        Set set = z;
        Set set2 = z2;
        Set s0 = SK.s0(set);
        s0.retainAll(set2 instanceof Collection ? set2 : SK.q0(set2));
        double size = s0.size();
        Set s02 = SK.s0(set);
        YK.w(set2, s02);
        double size2 = s02.size();
        return size2 > 0.0d && size / size2 >= 0.8d;
    }

    public static final Set z(String str) {
        List p = AbstractC8195vw.p("[^\\p{L}\\p{N}]+", 0, str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : p) {
            if (((String) obj).length() > 1) {
                arrayList.add(obj);
            }
        }
        return SK.t0(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0101 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A(String str, CS cs) {
        Q5 q5;
        int i;
        byte[] bArr;
        String str2;
        S5 s5;
        MayaAccessibilityService mayaAccessibilityService;
        String encodeToString;
        T5 t5;
        C9114zb2 c9114zb2;
        String c;
        String c2;
        String str3;
        String str4;
        if (cs instanceof Q5) {
            q5 = (Q5) cs;
            int i2 = q5.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                q5.U = i2 - Integer.MIN_VALUE;
                Object obj = q5.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = q5.U;
                if (i != 0) {
                    LX2.c(obj);
                    if (!this.c.m()) {
                        return Boolean.FALSE;
                    }
                    bArr = (byte[]) this.d.a();
                    if (bArr == null) {
                        C3707e c3707e = C3707e.a;
                        q5.Q = this;
                        str2 = str;
                        q5.R = str2;
                        q5.U = 1;
                        obj = C3707e.a.a(2500L, q5);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        s5 = this;
                    } else {
                        str2 = str;
                        s5 = this;
                        encodeToString = Base64.encodeToString(bArr, 2);
                        t5 = s5.i;
                        if (t5 == null) {
                        }
                        T5 a = T5.a(t5, null, 0, "Screen dekh ke check kar rahi hoon…", null, null, 55);
                        s5.i = a;
                        MayaForegroundService.p6.i(a);
                        c9114zb2 = s5.c;
                        C6909qm2 c6909qm2 = C6909qm2.a;
                        c = C6909qm2.c("agentVisionCheckSystem", new C1727Qp1[0]);
                        if (c == null) {
                            return Boolean.FALSE;
                        }
                        List singletonList = Collections.singletonList(encodeToString);
                        q5.Q = str2;
                        q5.R = null;
                        q5.U = 3;
                        obj = c9114zb2.s(c, c2, singletonList, q5);
                        if (obj != enumC7579tT) {
                        }
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            str3 = (String) q5.Q;
                            LX2.c(obj);
                            str4 = (String) obj;
                            if (str4 != null) {
                                return Boolean.FALSE;
                            }
                            boolean u = AbstractC2396Xa2.u(AbstractC1564Pa2.s0(str4).toString().toUpperCase(Locale.ROOT), "YES", false);
                            File file = W5.a;
                            W5.c("  WAIT VISION-CHECK '" + str3 + "' -> " + AbstractC8195vw.h(str4, 80));
                            return Boolean.valueOf(u);
                        }
                        str2 = q5.R;
                        s5 = (S5) q5.Q;
                        LX2.c(obj);
                        bArr = (byte[]) obj;
                        if (bArr == null) {
                            return Boolean.FALSE;
                        }
                        encodeToString = Base64.encodeToString(bArr, 2);
                        t5 = s5.i;
                        if (t5 == null) {
                            t5 = new T5(1, 56, "", null, H30.N);
                        }
                        T5 a2 = T5.a(t5, null, 0, "Screen dekh ke check kar rahi hoon…", null, null, 55);
                        s5.i = a2;
                        MayaForegroundService.p6.i(a2);
                        c9114zb2 = s5.c;
                        C6909qm2 c6909qm22 = C6909qm2.a;
                        c = C6909qm2.c("agentVisionCheckSystem", new C1727Qp1[0]);
                        if (c == null && (c2 = C6909qm2.c("agentVisionCheckUser", new C1727Qp1("condition", str2))) != null) {
                            List singletonList2 = Collections.singletonList(encodeToString);
                            q5.Q = str2;
                            q5.R = null;
                            q5.U = 3;
                            obj = c9114zb2.s(c, c2, singletonList2, q5);
                            if (obj != enumC7579tT) {
                                return enumC7579tT;
                            }
                            str3 = str2;
                            str4 = (String) obj;
                            if (str4 != null) {
                            }
                        }
                        return Boolean.FALSE;
                    }
                    str2 = q5.R;
                    s5 = (S5) q5.Q;
                    LX2.c(obj);
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService == null) {
                    q5.Q = s5;
                    q5.R = str2;
                    q5.U = 2;
                    obj = MayaAccessibilityService.N(mayaAccessibilityService, q5);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    bArr = (byte[]) obj;
                    if (bArr == null) {
                    }
                    encodeToString = Base64.encodeToString(bArr, 2);
                    t5 = s5.i;
                    if (t5 == null) {
                    }
                    T5 a22 = T5.a(t5, null, 0, "Screen dekh ke check kar rahi hoon…", null, null, 55);
                    s5.i = a22;
                    MayaForegroundService.p6.i(a22);
                    c9114zb2 = s5.c;
                    C6909qm2 c6909qm222 = C6909qm2.a;
                    c = C6909qm2.c("agentVisionCheckSystem", new C1727Qp1[0]);
                    if (c == null) {
                    }
                } else {
                    bArr = null;
                    if (bArr == null) {
                    }
                    encodeToString = Base64.encodeToString(bArr, 2);
                    t5 = s5.i;
                    if (t5 == null) {
                    }
                    T5 a222 = T5.a(t5, null, 0, "Screen dekh ke check kar rahi hoon…", null, null, 55);
                    s5.i = a222;
                    MayaForegroundService.p6.i(a222);
                    c9114zb2 = s5.c;
                    C6909qm2 c6909qm2222 = C6909qm2.a;
                    c = C6909qm2.c("agentVisionCheckSystem", new C1727Qp1[0]);
                    if (c == null) {
                    }
                }
            }
        }
        q5 = new Q5(this, cs);
        Object obj2 = q5.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = q5.U;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj2;
        if (mayaAccessibilityService == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0145 A[PHI: r0
      0x0145: PHI (r0v28 java.lang.Object) = (r0v25 java.lang.Object), (r0v1 java.lang.Object) binds: [B:49:0x0142, B:13:0x0037] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0133 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0144 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0131 -> B:19:0x004f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object B(String str, long j, CS cs) {
        R5 r5;
        S5 s5;
        int i;
        long currentTimeMillis;
        int i2;
        S5 s52;
        String str2;
        S5 s53;
        String str3;
        T5 t5;
        if (cs instanceof R5) {
            r5 = (R5) cs;
            int i3 = r5.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r5.W = i3 - Integer.MIN_VALUE;
                s5 = this;
                Object obj = r5.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = r5.W;
                int i4 = 3;
                if (i != 0) {
                    LX2.c(obj);
                    if (AbstractC2396Xa2.p(str)) {
                        r5.W = 1;
                        if (AbstractC4040fJ2.d(2000L, r5) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        currentTimeMillis = System.currentTimeMillis() + BU2.m(j, 2000L, 120000L);
                        i2 = 0;
                        s52 = s5;
                        str2 = str;
                        if (System.currentTimeMillis() < currentTimeMillis) {
                        }
                        r5.Q = null;
                        r5.R = null;
                        r5.W = 5;
                        obj = s52.A(str2, r5);
                        if (obj != enumC7579tT) {
                        }
                    }
                } else if (i == 1) {
                    LX2.c(obj);
                } else if (i == 2) {
                    i2 = r5.T;
                    currentTimeMillis = r5.S;
                    str3 = r5.R;
                    s53 = r5.Q;
                    LX2.c(obj);
                    if (!AbstractC1564Pa2.x(((C8483x5) obj).a, str3, true)) {
                    }
                } else if (i == 3) {
                    i2 = r5.T;
                    currentTimeMillis = r5.S;
                    str3 = r5.R;
                    s53 = r5.Q;
                    LX2.c(obj);
                    if (((Boolean) obj).booleanValue()) {
                    }
                    t5 = s53.i;
                    if (t5 == null) {
                    }
                    T5 a = T5.a(t5, null, 0, AbstractC1815Rl1.g("Wait: ", str3, "…"), null, null, 55);
                    s53.i = a;
                    MayaForegroundService.p6.i(a);
                    r5.Q = s53;
                    r5.R = str3;
                    r5.S = currentTimeMillis;
                    r5.T = i2;
                    r5.W = 4;
                    if (AbstractC4040fJ2.d(2000L, r5) == enumC7579tT) {
                    }
                    str2 = str3;
                    s52 = s53;
                    i4 = 3;
                    if (System.currentTimeMillis() < currentTimeMillis) {
                    }
                    r5.Q = null;
                    r5.R = null;
                    r5.W = 5;
                    obj = s52.A(str2, r5);
                    if (obj != enumC7579tT) {
                    }
                } else {
                    if (i != 4) {
                        if (i == 5) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = r5.T;
                    currentTimeMillis = r5.S;
                    str3 = r5.R;
                    s53 = r5.Q;
                    LX2.c(obj);
                    str2 = str3;
                    s52 = s53;
                    i4 = 3;
                    if (System.currentTimeMillis() < currentTimeMillis || !AbstractC5815mP0.d(s52.a)) {
                        r5.Q = null;
                        r5.R = null;
                        r5.W = 5;
                        obj = s52.A(str2, r5);
                        return obj != enumC7579tT ? enumC7579tT : obj;
                    }
                    r5.Q = s52;
                    r5.R = str2;
                    r5.S = currentTimeMillis;
                    r5.T = i2;
                    r5.W = 2;
                    Object p = s52.p(r5);
                    if (p == enumC7579tT) {
                        return enumC7579tT;
                    }
                    S5 s54 = s52;
                    str3 = str2;
                    obj = p;
                    s53 = s54;
                    if (!AbstractC1564Pa2.x(((C8483x5) obj).a, str3, true)) {
                        return Boolean.TRUE;
                    }
                    i2++;
                    if (i2 % 3 == 0) {
                        r5.Q = s53;
                        r5.R = str3;
                        r5.S = currentTimeMillis;
                        r5.T = i2;
                        r5.W = i4;
                        obj = s53.A(str3, r5);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        if (((Boolean) obj).booleanValue()) {
                            return Boolean.TRUE;
                        }
                    }
                    t5 = s53.i;
                    if (t5 == null) {
                        t5 = new T5(1, 56, "", null, H30.N);
                    }
                    T5 a2 = T5.a(t5, null, 0, AbstractC1815Rl1.g("Wait: ", str3, "…"), null, null, 55);
                    s53.i = a2;
                    MayaForegroundService.p6.i(a2);
                    r5.Q = s53;
                    r5.R = str3;
                    r5.S = currentTimeMillis;
                    r5.T = i2;
                    r5.W = 4;
                    if (AbstractC4040fJ2.d(2000L, r5) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str2 = str3;
                    s52 = s53;
                    i4 = 3;
                    if (System.currentTimeMillis() < currentTimeMillis) {
                    }
                    r5.Q = null;
                    r5.R = null;
                    r5.W = 5;
                    obj = s52.A(str2, r5);
                    if (obj != enumC7579tT) {
                    }
                }
                return Boolean.TRUE;
            }
        }
        s5 = this;
        r5 = new R5(s5, cs);
        Object obj2 = r5.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = r5.W;
        int i42 = 3;
        if (i != 0) {
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, CS cs) {
        E5 e5;
        int i;
        S5 s5;
        if (cs instanceof E5) {
            e5 = (E5) cs;
            int i2 = e5.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e5.T = i2 - Integer.MIN_VALUE;
                Object obj = e5.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = e5.T;
                if (i != 0) {
                    LX2.c(obj);
                    NL a = AbstractC6717q03.a();
                    this.j = a;
                    T5 t5 = this.i;
                    if (t5 == null) {
                        t5 = new T5(1, 56, "", null, H30.N);
                    }
                    T5 a2 = T5.a(t5, null, 3, "Caption confirm karo", null, str, 19);
                    this.i = a2;
                    MayaForegroundService.p6.i(a2);
                    this.f.l("Caption ready hai — screen pe dekh lo. Confirm karoge to post kar doon?");
                    try {
                        e5.Q = this;
                        e5.T = 1;
                        obj = a.x(e5);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        s5 = this;
                    } catch (Throwable th) {
                        th = th;
                        s5 = this;
                        s5.j = null;
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s5 = e5.Q;
                    try {
                        LX2.c(obj);
                    } catch (Throwable th2) {
                        th = th2;
                        s5.j = null;
                        throw th;
                    }
                }
                Boolean bool = (Boolean) obj;
                bool.getClass();
                s5.j = null;
                return bool;
            }
        }
        e5 = new E5(this, cs);
        Object obj2 = e5.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = e5.T;
        if (i != 0) {
        }
        Boolean bool2 = (Boolean) obj2;
        bool2.getClass();
        s5.j = null;
        return bool2;
    }

    public final void e() {
        ML ml = this.j;
        if (ml != null) {
            ((NL) ml).h0(Boolean.FALSE);
        }
        F82 f82 = this.h;
        if (f82 != null) {
            f82.g(null);
        }
        this.h = null;
        if (this.i != null) {
            T5 t5 = this.i;
            if (t5 == null) {
                t5 = new T5(1, 56, "", null, H30.N);
            }
            T5 a = T5.a(t5, null, 6, "Cancelled", null, null, 51);
            this.i = a;
            MayaForegroundService.p6.i(a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x00ab, code lost:
    
        if (r1 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00db, code lost:
    
        if (r9 == null) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02d6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0244 -> B:11:0x0054). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(String str, List list, C8233w5 c8233w5, C8483x5 c8483x5, String str2, int i, String str3, List list2, CS cs) {
        F5 f5;
        int i2;
        String str4;
        String str5;
        String c;
        String str6;
        String str7;
        String str8;
        String h;
        int i3;
        S5 s5;
        String str9;
        int i4;
        int i5;
        String str10;
        String str11;
        int i6;
        int i7;
        String str12;
        String str13;
        String str14;
        S5 s52;
        int i8;
        int i9;
        String str15;
        if (cs instanceof F5) {
            f5 = (F5) cs;
            int i10 = f5.Z;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                f5.Z = i10 - Integer.MIN_VALUE;
                Object obj = f5.X;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = f5.Z;
                if (i2 != 0) {
                    LX2.c(obj);
                    String R = SK.R(list, "\n", null, null, G1.W, 30);
                    if (str3 != null) {
                        C6909qm2 c6909qm2 = C6909qm2.a;
                        str4 = C6909qm2.c("agentCaptionLine", new C1727Qp1("caption", str3));
                    }
                    str4 = "";
                    String R2 = SK.R(list2, "\n", null, null, null, 62);
                    if (AbstractC2396Xa2.p(R2)) {
                        R2 = "(none yet)";
                    }
                    if (TX2.b(c8483x5.b, "com.getmaya.android")) {
                        C6909qm2 c6909qm22 = C6909qm2.a;
                        str5 = C6909qm2.c("agentOwnAppNote", new C1727Qp1[0]);
                    }
                    str5 = "";
                    C6909qm2 c6909qm23 = C6909qm2.a;
                    c = C6909qm2.c("agentReasonerSystem", new C1727Qp1[0]);
                    C1727Qp1 c1727Qp1 = new C1727Qp1("task", str);
                    C1727Qp1 c1727Qp12 = new C1727Qp1("checklist", R);
                    F5 f52 = f5;
                    C1727Qp1 c1727Qp13 = new C1727Qp1("step", c8233w5.b);
                    String str16 = c8483x5.b;
                    if (str16 == null) {
                        str16 = "unknown";
                    }
                    C1727Qp1 c1727Qp14 = new C1727Qp1("app", str16);
                    C1727Qp1 c1727Qp15 = new C1727Qp1("ownAppNote", str5);
                    C1727Qp1 c1727Qp16 = new C1727Qp1("elements", c8483x5.a);
                    C1727Qp1 c1727Qp17 = new C1727Qp1("captionLine", str4);
                    C1727Qp1 c1727Qp18 = new C1727Qp1("history", R2);
                    C1727Qp1 c1727Qp19 = new C1727Qp1("lastResult", AbstractC2396Xa2.p(str2) ? "(none yet)" : str2);
                    str6 = "brain_down";
                    C1727Qp1 c1727Qp110 = new C1727Qp1("attempt", String.valueOf(i));
                    str7 = "text";
                    C1727Qp1 c1727Qp111 = new C1727Qp1("maxAttempts", "8");
                    str8 = "verb";
                    String c2 = C6909qm2.c("agentActionProtocol", new C1727Qp1[0]);
                    if (c2 == null) {
                        c2 = "";
                    }
                    String c3 = C6909qm2.c("agentDecideUser", c1727Qp1, c1727Qp12, c1727Qp13, c1727Qp14, c1727Qp15, c1727Qp16, c1727Qp17, c1727Qp18, c1727Qp19, c1727Qp110, c1727Qp111, new C1727Qp1("protocol", c2));
                    h = c3 != null ? AbstractC1668Qa2.h(c3) : null;
                    if (c == null || h == null) {
                        return AbstractC8195vw.A(str8, str6, str7, "Autonomous task abhi nahi chal sakta - iske instructions is phone pe nahi aaye. Thodi der baad dobara bolo.");
                    }
                    i3 = 0;
                    s5 = this;
                    str9 = "";
                    f5 = f52;
                    i4 = 4;
                    i5 = 0;
                    str10 = null;
                    if (i5 >= i4) {
                    }
                } else if (i2 == 1) {
                    i9 = f5.W;
                    i8 = f5.V;
                    String str17 = f5.T;
                    String str18 = f5.S;
                    String str19 = f5.R;
                    S5 s53 = f5.Q;
                    LX2.c(obj);
                    str12 = str17;
                    str6 = "brain_down";
                    str7 = "text";
                    str8 = "verb";
                    s52 = s53;
                    str11 = null;
                    str13 = str19;
                    str14 = str18;
                    str15 = (String) obj;
                    if (str15 != null) {
                    }
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i9 = f5.W;
                    int i11 = f5.V;
                    str15 = f5.U;
                    String str20 = f5.T;
                    str14 = f5.S;
                    String str21 = f5.R;
                    S5 s54 = f5.Q;
                    LX2.c(obj);
                    i3 = i11;
                    s5 = s54;
                    EnumC7579tT enumC7579tT2 = enumC7579tT;
                    str6 = "brain_down";
                    str7 = "text";
                    str8 = "verb";
                    c = str21;
                    str9 = str20;
                    String str22 = str15;
                    i5 = i9;
                    h = str14;
                    str10 = str22;
                    enumC7579tT = enumC7579tT2;
                    i4 = 4;
                    if (i5 >= i4) {
                        int i12 = i5 + 1;
                        C9114zb2 c9114zb2 = s5.c;
                        String j = AbstractC5894mj.j(s5.l(), c);
                        String j2 = AbstractC5894mj.j(h, str9);
                        f5.Q = s5;
                        f5.R = c;
                        f5.S = h;
                        f5.T = str9;
                        str11 = null;
                        f5.U = null;
                        f5.V = i3;
                        f5.W = i12;
                        f5.Z = 1;
                        Object q = C9114zb2.q(c9114zb2, j, j2, f5);
                        if (q == enumC7579tT) {
                            return enumC7579tT;
                        }
                        str12 = str9;
                        str13 = c;
                        s52 = s5;
                        i8 = i3;
                        obj = q;
                        str14 = h;
                        i9 = i12;
                        str15 = (String) obj;
                        if (str15 != null) {
                            EnumC7579tT enumC7579tT3 = enumC7579tT;
                            i3 = i8;
                            s5 = s52;
                            h = str14;
                            c = str13;
                            str10 = str15;
                            s5.getClass();
                            JSONObject r = r(str10);
                            boolean z = r == null;
                            if (str10 == null) {
                                i6 = 2;
                                i7 = 2;
                            } else if (z) {
                                i6 = 2;
                                i7 = 1;
                            } else {
                                i6 = 2;
                                i7 = i3 < 2 ? 3 : 4;
                            }
                            int C = AbstractC8195vw.C(i7);
                            if (C == 0) {
                                return r;
                            }
                            if (C == 1) {
                                return AbstractC8195vw.A(str8, str6, str7, "Sub-agents jawab nahi de rahe (rate-limit ya key). Aur ek key add karo ya thodi der baad try karo.");
                            }
                            if (C != i6) {
                                if (C == 3) {
                                    return AbstractC8195vw.A(str8, "ask_user", str7, "Reasoner baar-baar galat format me jawab de raha hai, is step pe aage nahi badh paayi.");
                                }
                                throw new RuntimeException();
                            }
                            String str23 = str8;
                            String str24 = str7;
                            i3++;
                            File file = W5.a;
                            W5.c("  REASONER: unparseable reply (" + i3 + "x): " + (str10 != null ? AbstractC1564Pa2.p0(160, str10) : str11));
                            str7 = str24;
                            enumC7579tT = enumC7579tT3;
                            str8 = str23;
                            str9 = "\n\nYour last reply was NOT a valid JSON object. Reply with ONLY the single JSON object per the ACTION PROTOCOL - no prose, no markdown fences.";
                            i4 = 4;
                            i5 = 0;
                            str10 = null;
                            if (i5 >= i4) {
                                enumC7579tT3 = enumC7579tT;
                                str11 = null;
                                s5.getClass();
                                JSONObject r2 = r(str10);
                                if (r2 == null) {
                                }
                                if (str10 == null) {
                                }
                                int C2 = AbstractC8195vw.C(i7);
                                if (C2 == 0) {
                                }
                            }
                        } else {
                            T5 t5 = s52.i;
                            if (t5 == null) {
                                t5 = new T5(1, 56, "", null, H30.N);
                            }
                            T5 a = T5.a(t5, null, 0, "Rate-limit — thoda ruk rahi hoon…", null, null, 55);
                            s52.i = a;
                            MayaForegroundService.p6.i(a);
                            f5.Q = s52;
                            f5.R = str13;
                            f5.S = str14;
                            f5.T = str12;
                            f5.U = str15;
                            f5.V = i8;
                            f5.W = i9;
                            f5.Z = 2;
                            enumC7579tT2 = enumC7579tT;
                            if (AbstractC4040fJ2.d(i9 * 1500, f5) == enumC7579tT2) {
                                return enumC7579tT2;
                            }
                            i3 = i8;
                            s5 = s52;
                            c = str13;
                            str9 = str12;
                            String str222 = str15;
                            i5 = i9;
                            h = str14;
                            str10 = str222;
                            enumC7579tT = enumC7579tT2;
                            i4 = 4;
                            if (i5 >= i4) {
                            }
                        }
                    }
                }
            }
        }
        f5 = new F5(this, cs);
        Object obj2 = f5.X;
        EnumC7579tT enumC7579tT4 = EnumC7579tT.N;
        i2 = f5.Z;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a8 A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(String str, C8233w5 c8233w5, C8483x5 c8483x5, CS cs) {
        G5 g5;
        int i;
        byte[] bArr;
        C8483x5 c8483x52;
        C8233w5 c8233w52;
        String str2;
        S5 s5;
        S5 s52;
        MayaAccessibilityService mayaAccessibilityService;
        String encodeToString;
        String c;
        if (cs instanceof G5) {
            g5 = (G5) cs;
            int i2 = g5.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                g5.W = i2 - Integer.MIN_VALUE;
                Object obj = g5.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = g5.W;
                if (i != 0) {
                    LX2.c(obj);
                    byte[] bArr2 = (byte[]) this.d.a();
                    if (bArr2 == null) {
                        C3707e c3707e = C3707e.a;
                        g5.Q = this;
                        g5.R = str;
                        g5.S = c8233w5;
                        g5.T = c8483x5;
                        g5.W = 1;
                        obj = C3707e.a.a(2500L, g5);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        s52 = this;
                    } else {
                        bArr = bArr2;
                        c8483x52 = c8483x5;
                        c8233w52 = c8233w5;
                        str2 = str;
                        s5 = this;
                        if (bArr == null) {
                        }
                        if (encodeToString != null) {
                            return null;
                        }
                        C6909qm2 c6909qm2 = C6909qm2.a;
                        c = C6909qm2.c("agentVisionSystem", new C1727Qp1[0]);
                        if (c != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            s5 = g5.Q;
                            LX2.c(obj);
                            s5.getClass();
                            return r((String) obj);
                        }
                        C8483x5 c8483x53 = g5.T;
                        c8233w5 = g5.S;
                        String str3 = g5.R;
                        s52 = g5.Q;
                        LX2.c(obj);
                        c8483x5 = c8483x53;
                        str = str3;
                        C8233w5 c8233w53 = c8233w5;
                        str2 = str;
                        s5 = s52;
                        bArr = (byte[]) obj;
                        c8483x52 = c8483x5;
                        c8233w52 = c8233w53;
                        encodeToString = bArr == null ? Base64.encodeToString(bArr, 2) : null;
                        if (encodeToString != null || !s5.c.m()) {
                            return null;
                        }
                        C6909qm2 c6909qm22 = C6909qm2.a;
                        c = C6909qm2.c("agentVisionSystem", new C1727Qp1[0]);
                        if (c != null) {
                            return null;
                        }
                        C1727Qp1 c1727Qp1 = new C1727Qp1("task", str2);
                        C1727Qp1 c1727Qp12 = new C1727Qp1("step", c8233w52.b);
                        C1727Qp1 c1727Qp13 = new C1727Qp1("elements", c8483x52.a);
                        String c2 = C6909qm2.c("agentActionProtocol", new C1727Qp1[0]);
                        if (c2 == null) {
                            c2 = "";
                        }
                        String c3 = C6909qm2.c("agentVisionUser", c1727Qp1, c1727Qp12, c1727Qp13, new C1727Qp1("protocol", c2));
                        if (c3 == null) {
                            return null;
                        }
                        String h = AbstractC1668Qa2.h(c3);
                        List singletonList = Collections.singletonList(encodeToString);
                        g5.Q = s5;
                        g5.R = null;
                        g5.S = null;
                        g5.T = null;
                        g5.W = 3;
                        obj = s5.c.s(c, h, singletonList, g5);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        s5.getClass();
                        return r((String) obj);
                    }
                    c8483x5 = g5.T;
                    c8233w5 = g5.S;
                    str = g5.R;
                    s52 = g5.Q;
                    LX2.c(obj);
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService == null) {
                    g5.Q = s52;
                    g5.R = str;
                    g5.S = c8233w5;
                    g5.T = c8483x5;
                    g5.W = 2;
                    obj = MayaAccessibilityService.N(mayaAccessibilityService, g5);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    C8233w5 c8233w532 = c8233w5;
                    str2 = str;
                    s5 = s52;
                    bArr = (byte[]) obj;
                    c8483x52 = c8483x5;
                    c8233w52 = c8233w532;
                    if (bArr == null) {
                    }
                    if (encodeToString != null) {
                    }
                } else {
                    c8483x52 = c8483x5;
                    c8233w52 = c8233w5;
                    str2 = str;
                    s5 = s52;
                    bArr = null;
                    if (bArr == null) {
                    }
                    if (encodeToString != null) {
                    }
                }
            }
        }
        g5 = new G5(this, cs);
        Object obj2 = g5.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = g5.W;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj2;
        if (mayaAccessibilityService == null) {
        }
    }

    public final Object h(String str, JSONObject jSONObject, DS ds) {
        return KX2.h(AbstractC7349sY.a, new H5(this, str, jSONObject, null), ds);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:45:0x00b1. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x002a. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(JSONObject jSONObject, CS cs) {
        I5 i5;
        JSONObject put;
        int intValue;
        if (cs instanceof I5) {
            i5 = (I5) cs;
            int i = i5.S;
            if ((i & Integer.MIN_VALUE) != 0) {
                i5.S = i - Integer.MIN_VALUE;
                Object obj = i5.Q;
                Object obj2 = EnumC7579tT.N;
                switch (i5.S) {
                    case 0:
                        LX2.c(obj);
                        String optString = jSONObject.optString("verb");
                        String optString2 = jSONObject.optString("say");
                        String str = AbstractC2396Xa2.p(optString2) ^ true ? optString2 : null;
                        if (str != null) {
                            T5 t5 = this.i;
                            if (t5 == null) {
                                t5 = new T5(1, 56, "", null, H30.N);
                            }
                            T5 a = T5.a(t5, null, 0, str, null, null, 55);
                            this.i = a;
                            MayaForegroundService.p6.i(a);
                        }
                        if (optString != null) {
                            switch (optString.hashCode()) {
                                case -1570171846:
                                    if (optString.equals("tap_coords")) {
                                        JSONObject put2 = new JSONObject().put("x", jSONObject.optDouble("x")).put("y", jSONObject.optDouble("y")).put("space", jSONObject.optString("space", "device"));
                                        i5.S = 3;
                                        obj = h("tap_coordinates", put2, i5);
                                        if (obj == obj2) {
                                            return obj2;
                                        }
                                        put = (JSONObject) obj;
                                        return put.optString("message", put.optBoolean("success") ? "ok" : "failed");
                                    }
                                    break;
                                case -907680051:
                                    if (optString.equals("scroll")) {
                                        JSONObject put3 = new JSONObject().put("direction", jSONObject.optString("direction", "down"));
                                        i5.S = 6;
                                        obj = h("scroll_screen", put3, i5);
                                        if (obj == obj2) {
                                            return obj2;
                                        }
                                        put = (JSONObject) obj;
                                        return put.optString("message", put.optBoolean("success") ? "ok" : "failed");
                                    }
                                    break;
                                case -880973001:
                                    if (optString.equals("tap_id")) {
                                        JSONObject jSONObject2 = new JSONObject();
                                        int optInt = jSONObject.optInt("id", 0);
                                        Integer valueOf = optInt > 0 ? Integer.valueOf(optInt) : null;
                                        if (valueOf != null) {
                                            intValue = valueOf.intValue();
                                        } else {
                                            Integer k = AbstractC2292Wa2.k(10, AbstractC1564Pa2.x0(AbstractC8195vw.k("text", jSONObject), '#'));
                                            intValue = k != null ? k.intValue() : 0;
                                        }
                                        JSONObject put4 = jSONObject2.put("id", intValue);
                                        i5.S = 1;
                                        obj = h("tap_element", put4, i5);
                                        if (obj == obj2) {
                                            return obj2;
                                        }
                                        put = (JSONObject) obj;
                                        return put.optString("message", put.optBoolean("success") ? "ok" : "failed");
                                    }
                                    break;
                                case -506164151:
                                    if (optString.equals("tap_text")) {
                                        JSONObject put5 = new JSONObject().put("text", jSONObject.optString("text"));
                                        i5.S = 2;
                                        obj = h("tap_text", put5, i5);
                                        if (obj == obj2) {
                                            return obj2;
                                        }
                                        put = (JSONObject) obj;
                                        return put.optString("message", put.optBoolean("success") ? "ok" : "failed");
                                    }
                                    break;
                                case -504325460:
                                    if (optString.equals("open_app")) {
                                        String optString3 = jSONObject.optString("text");
                                        i5.S = 7;
                                        obj = q(optString3, i5);
                                        if (obj == obj2) {
                                            return obj2;
                                        }
                                        put = (JSONObject) obj;
                                        return put.optString("message", put.optBoolean("success") ? "ok" : "failed");
                                    }
                                    break;
                                case 3575610:
                                    if (optString.equals("type")) {
                                        JSONObject put6 = new JSONObject().put("text", jSONObject.optString("text")).put("realistic", jSONObject.optBoolean("realistic", false));
                                        i5.S = 4;
                                        obj = h("type_text", put6, i5);
                                        if (obj == obj2) {
                                            return obj2;
                                        }
                                        put = (JSONObject) obj;
                                        return put.optString("message", put.optBoolean("success") ? "ok" : "failed");
                                    }
                                    break;
                                case 109854522:
                                    if (optString.equals("swipe")) {
                                        JSONObject put7 = new JSONObject().put("direction", jSONObject.optString("direction", "up"));
                                        i5.S = 5;
                                        obj = h("swipe_screen", put7, i5);
                                        if (obj == obj2) {
                                            return obj2;
                                        }
                                        put = (JSONObject) obj;
                                        return put.optString("message", put.optBoolean("success") ? "ok" : "failed");
                                    }
                                    break;
                                case 192184798:
                                    if (optString.equals("go_back")) {
                                        JSONObject jSONObject3 = new JSONObject();
                                        i5.S = 8;
                                        obj = h("go_back", jSONObject3, i5);
                                        if (obj == obj2) {
                                            return obj2;
                                        }
                                        put = (JSONObject) obj;
                                        return put.optString("message", put.optBoolean("success") ? "ok" : "failed");
                                    }
                                    break;
                                case 192377302:
                                    if (optString.equals("go_home")) {
                                        JSONObject jSONObject4 = new JSONObject();
                                        i5.S = 9;
                                        obj = h("go_home", jSONObject4, i5);
                                        if (obj == obj2) {
                                            return obj2;
                                        }
                                        put = (JSONObject) obj;
                                        return put.optString("message", put.optBoolean("success") ? "ok" : "failed");
                                    }
                                    break;
                            }
                        }
                        put = new JSONObject().put("success", false).put("message", "Unknown verb: " + optString);
                        return put.optString("message", put.optBoolean("success") ? "ok" : "failed");
                    case 1:
                        LX2.c(obj);
                        put = (JSONObject) obj;
                        return put.optString("message", put.optBoolean("success") ? "ok" : "failed");
                    case 2:
                        LX2.c(obj);
                        put = (JSONObject) obj;
                        return put.optString("message", put.optBoolean("success") ? "ok" : "failed");
                    case 3:
                        LX2.c(obj);
                        put = (JSONObject) obj;
                        return put.optString("message", put.optBoolean("success") ? "ok" : "failed");
                    case 4:
                        LX2.c(obj);
                        put = (JSONObject) obj;
                        return put.optString("message", put.optBoolean("success") ? "ok" : "failed");
                    case 5:
                        LX2.c(obj);
                        put = (JSONObject) obj;
                        return put.optString("message", put.optBoolean("success") ? "ok" : "failed");
                    case 6:
                        LX2.c(obj);
                        put = (JSONObject) obj;
                        return put.optString("message", put.optBoolean("success") ? "ok" : "failed");
                    case 7:
                        LX2.c(obj);
                        put = (JSONObject) obj;
                        return put.optString("message", put.optBoolean("success") ? "ok" : "failed");
                    case 8:
                        LX2.c(obj);
                        put = (JSONObject) obj;
                        return put.optString("message", put.optBoolean("success") ? "ok" : "failed");
                    case 9:
                        LX2.c(obj);
                        put = (JSONObject) obj;
                        return put.optString("message", put.optBoolean("success") ? "ok" : "failed");
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        i5 = new I5(this, cs);
        Object obj3 = i5.Q;
        Object obj22 = EnumC7579tT.N;
        switch (i5.S) {
        }
    }

    public final void k(String str, List list, boolean z) {
        File file = W5.a;
        W5.c("FINISH success=" + z + ": " + str);
        T5 t5 = this.i;
        if (t5 == null) {
            t5 = new T5(1, 56, "", null, H30.N);
        }
        T5 a = T5.a(t5, list, z ? 4 : 5, str, null, null, 1);
        this.i = a;
        MayaForegroundService.p6.i(a);
        this.g.j(Boolean.valueOf(z), str);
    }

    public final String l() {
        String str = this.e;
        if (AbstractC2396Xa2.p(str)) {
            return "";
        }
        C6909qm2 c6909qm2 = C6909qm2.a;
        String c = C6909qm2.c("agentSkillsPreamble", new C1727Qp1("skills", str));
        return c == null ? "" : c;
    }

    public final boolean m() {
        F82 f82 = this.h;
        return f82 != null && f82.c();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0029. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0169 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0187 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00be A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ac A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0185 -> B:12:0x0188). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0139 -> B:34:0x005f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(CS cs) {
        J5 j5;
        S5 s5;
        String optString;
        MayaAccessibilityService mayaAccessibilityService;
        String str;
        int i;
        int i2;
        String str2;
        MayaAccessibilityService mayaAccessibilityService2;
        String str3;
        S5 s52;
        int i3;
        int i4;
        String str4;
        MayaAccessibilityService mayaAccessibilityService3;
        String str5;
        S5 s53;
        String k;
        String optString2;
        if (cs instanceof J5) {
            j5 = (J5) cs;
            int i5 = j5.X;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                j5.X = i5 - Integer.MIN_VALUE;
                Object obj = j5.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                switch (j5.X) {
                    case 0:
                        LX2.c(obj);
                        JSONObject jSONObject = new JSONObject();
                        j5.Q = this;
                        j5.X = 1;
                        obj = h("read_screen_elements", jSONObject, j5);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        s5 = this;
                        optString = ((JSONObject) obj).optString("message", "(couldn't read screen)");
                        C3707e c3707e = C3707e.a;
                        j5.Q = s5;
                        j5.R = optString;
                        j5.X = 2;
                        obj = C3707e.a.a(2500L, j5);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        mayaAccessibilityService = (MayaAccessibilityService) obj;
                        if (mayaAccessibilityService != null || (str = mayaAccessibilityService.k()) == null) {
                            MayaAccessibilityService mayaAccessibilityService4 = MayaAccessibilityService.U;
                            str = MayaAccessibilityService.V;
                        }
                        i = 0;
                        if (mayaAccessibilityService != null && i < 4 && AbstractC5815mP0.d(s5.a)) {
                            String J = mayaAccessibilityService.J();
                            String k2 = mayaAccessibilityService.k();
                            if (k2 != null) {
                                str = k2;
                            }
                            if (J != null && str != null && !J.equals(str) && !AbstractC1564Pa2.x(J, "inputmethod", true)) {
                                File file = W5.a;
                                W5.c("  OBSERVE: stale tree (" + J + ") vs fg (" + str + ") — re-reading");
                                j5.Q = s5;
                                j5.R = optString;
                                j5.S = mayaAccessibilityService;
                                j5.T = str;
                                j5.U = i;
                                j5.X = 3;
                                if (AbstractC4040fJ2.d(700L, j5) != enumC7579tT) {
                                    return enumC7579tT;
                                }
                                s52 = s5;
                                str2 = str;
                                mayaAccessibilityService2 = mayaAccessibilityService;
                                int i6 = i;
                                str3 = optString;
                                i2 = i6;
                                JSONObject jSONObject2 = new JSONObject();
                                j5.Q = s52;
                                j5.R = str3;
                                j5.S = mayaAccessibilityService2;
                                j5.T = str2;
                                j5.U = i2;
                                j5.X = 4;
                                obj = s52.h("read_screen_elements", jSONObject2, j5);
                                if (obj == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                String str6 = str2;
                                s5 = s52;
                                String optString3 = ((JSONObject) obj).optString("message", str3);
                                i = i2 + 1;
                                optString = optString3;
                                mayaAccessibilityService = mayaAccessibilityService2;
                                str = str6;
                                if (mayaAccessibilityService != null) {
                                    String J2 = mayaAccessibilityService.J();
                                    String k22 = mayaAccessibilityService.k();
                                    if (k22 != null) {
                                    }
                                    if (J2 != null) {
                                        File file2 = W5.a;
                                        W5.c("  OBSERVE: stale tree (" + J2 + ") vs fg (" + str + ") — re-reading");
                                        j5.Q = s5;
                                        j5.R = optString;
                                        j5.S = mayaAccessibilityService;
                                        j5.T = str;
                                        j5.U = i;
                                        j5.X = 3;
                                        if (AbstractC4040fJ2.d(700L, j5) != enumC7579tT) {
                                        }
                                    }
                                }
                            }
                        }
                        i3 = 0;
                        if (i3 < 3 && AbstractC5815mP0.d(s5.a)) {
                            j5.Q = s5;
                            j5.R = optString;
                            j5.S = mayaAccessibilityService;
                            j5.T = str;
                            j5.U = i3;
                            j5.X = 5;
                            if (AbstractC4040fJ2.d(450L, j5) != enumC7579tT) {
                                return enumC7579tT;
                            }
                            str4 = str;
                            s53 = s5;
                            str5 = optString;
                            i4 = i3;
                            mayaAccessibilityService3 = mayaAccessibilityService;
                            JSONObject jSONObject3 = new JSONObject();
                            j5.Q = s53;
                            j5.R = str5;
                            j5.S = mayaAccessibilityService3;
                            j5.T = str4;
                            j5.U = i4;
                            j5.X = 6;
                            obj = s53.h("read_screen_elements", jSONObject3, j5);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            optString2 = ((JSONObject) obj).optString("message", str5);
                            if (TX2.b(optString2, str5)) {
                                str = str4;
                                mayaAccessibilityService = mayaAccessibilityService3;
                                optString = str5;
                            } else {
                                W5.c("  OBSERVE: screen still changing — waiting to settle");
                                int i7 = i4 + 1;
                                s5 = s53;
                                str = str4;
                                optString = optString2;
                                mayaAccessibilityService = mayaAccessibilityService3;
                                i3 = i7;
                                if (i3 < 3) {
                                    j5.Q = s5;
                                    j5.R = optString;
                                    j5.S = mayaAccessibilityService;
                                    j5.T = str;
                                    j5.U = i3;
                                    j5.X = 5;
                                    if (AbstractC4040fJ2.d(450L, j5) != enumC7579tT) {
                                    }
                                }
                            }
                        }
                        if (mayaAccessibilityService != null && (k = mayaAccessibilityService.k()) != null) {
                            str = k;
                        }
                        return new C8483x5(optString, str);
                    case 1:
                        S5 s54 = j5.Q;
                        LX2.c(obj);
                        s5 = s54;
                        optString = ((JSONObject) obj).optString("message", "(couldn't read screen)");
                        C3707e c3707e2 = C3707e.a;
                        j5.Q = s5;
                        j5.R = optString;
                        j5.X = 2;
                        obj = C3707e.a.a(2500L, j5);
                        if (obj == enumC7579tT) {
                        }
                        mayaAccessibilityService = (MayaAccessibilityService) obj;
                        if (mayaAccessibilityService != null) {
                            break;
                        }
                        MayaAccessibilityService mayaAccessibilityService42 = MayaAccessibilityService.U;
                        str = MayaAccessibilityService.V;
                        i = 0;
                        if (mayaAccessibilityService != null) {
                        }
                        i3 = 0;
                        if (i3 < 3) {
                        }
                        if (mayaAccessibilityService != null) {
                            str = k;
                            break;
                        }
                        return new C8483x5(optString, str);
                    case 2:
                        optString = j5.R;
                        s5 = j5.Q;
                        LX2.c(obj);
                        mayaAccessibilityService = (MayaAccessibilityService) obj;
                        if (mayaAccessibilityService != null) {
                        }
                        MayaAccessibilityService mayaAccessibilityService422 = MayaAccessibilityService.U;
                        str = MayaAccessibilityService.V;
                        i = 0;
                        if (mayaAccessibilityService != null) {
                        }
                        i3 = 0;
                        if (i3 < 3) {
                        }
                        if (mayaAccessibilityService != null) {
                        }
                        return new C8483x5(optString, str);
                    case 3:
                        i2 = j5.U;
                        str2 = j5.T;
                        mayaAccessibilityService2 = j5.S;
                        str3 = j5.R;
                        s52 = j5.Q;
                        LX2.c(obj);
                        JSONObject jSONObject22 = new JSONObject();
                        j5.Q = s52;
                        j5.R = str3;
                        j5.S = mayaAccessibilityService2;
                        j5.T = str2;
                        j5.U = i2;
                        j5.X = 4;
                        obj = s52.h("read_screen_elements", jSONObject22, j5);
                        if (obj == enumC7579tT) {
                        }
                        String str62 = str2;
                        s5 = s52;
                        String optString32 = ((JSONObject) obj).optString("message", str3);
                        i = i2 + 1;
                        optString = optString32;
                        mayaAccessibilityService = mayaAccessibilityService2;
                        str = str62;
                        if (mayaAccessibilityService != null) {
                        }
                        i3 = 0;
                        if (i3 < 3) {
                        }
                        if (mayaAccessibilityService != null) {
                        }
                        return new C8483x5(optString, str);
                    case 4:
                        i2 = j5.U;
                        str2 = j5.T;
                        mayaAccessibilityService2 = j5.S;
                        str3 = j5.R;
                        s52 = j5.Q;
                        LX2.c(obj);
                        String str622 = str2;
                        s5 = s52;
                        String optString322 = ((JSONObject) obj).optString("message", str3);
                        i = i2 + 1;
                        optString = optString322;
                        mayaAccessibilityService = mayaAccessibilityService2;
                        str = str622;
                        if (mayaAccessibilityService != null) {
                        }
                        i3 = 0;
                        if (i3 < 3) {
                        }
                        if (mayaAccessibilityService != null) {
                        }
                        return new C8483x5(optString, str);
                    case 5:
                        i4 = j5.U;
                        str4 = j5.T;
                        mayaAccessibilityService3 = j5.S;
                        str5 = j5.R;
                        s53 = j5.Q;
                        LX2.c(obj);
                        JSONObject jSONObject32 = new JSONObject();
                        j5.Q = s53;
                        j5.R = str5;
                        j5.S = mayaAccessibilityService3;
                        j5.T = str4;
                        j5.U = i4;
                        j5.X = 6;
                        obj = s53.h("read_screen_elements", jSONObject32, j5);
                        if (obj == enumC7579tT) {
                        }
                        optString2 = ((JSONObject) obj).optString("message", str5);
                        if (TX2.b(optString2, str5)) {
                        }
                        break;
                    case 6:
                        i4 = j5.U;
                        str4 = j5.T;
                        mayaAccessibilityService3 = j5.S;
                        str5 = j5.R;
                        s53 = j5.Q;
                        LX2.c(obj);
                        optString2 = ((JSONObject) obj).optString("message", str5);
                        if (TX2.b(optString2, str5)) {
                        }
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        j5 = new J5(this, cs);
        Object obj2 = j5.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        switch (j5.X) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0159 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ae A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0142 -> B:19:0x0143). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(String str, CS cs) {
        K5 k5;
        EnumC7579tT enumC7579tT;
        int i;
        String str2;
        Object a;
        S5 s5;
        Object h;
        String str3;
        MayaAccessibilityService mayaAccessibilityService;
        String str4;
        JSONObject jSONObject;
        S5 s52;
        String str5;
        int i2;
        JSONObject jSONObject2;
        K5 k52;
        MayaAccessibilityService mayaAccessibilityService2;
        String str6;
        long currentTimeMillis;
        String k;
        if (cs instanceof K5) {
            k5 = (K5) cs;
            int i3 = k5.Z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                k5.Z = i3 - Integer.MIN_VALUE;
                Object obj = k5.X;
                enumC7579tT = EnumC7579tT.N;
                i = k5.Z;
                int i4 = 3;
                if (i != 0) {
                    LX2.c(obj);
                    C3707e c3707e = C3707e.a;
                    k5.Q = this;
                    str2 = str;
                    k5.R = str2;
                    k5.Z = 1;
                    a = C3707e.a.a(2500L, k5);
                    if (a == enumC7579tT) {
                        return enumC7579tT;
                    }
                    s5 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            str4 = k5.T;
                            mayaAccessibilityService = k5.S;
                            str3 = k5.R;
                            s5 = (S5) k5.Q;
                            LX2.c(obj);
                            jSONObject = (JSONObject) obj;
                            if (!jSONObject.optBoolean("success") && mayaAccessibilityService != null) {
                                int i5 = (!AbstractC1564Pa2.y(str3, '.') || AbstractC1564Pa2.y(str3, ' ')) ? 0 : 1;
                                if (i5 != 0 && TX2.b(str4, AbstractC1564Pa2.s0(str3).toString())) {
                                    return jSONObject;
                                }
                                s52 = s5;
                                str5 = str4;
                                i2 = i5;
                                K5 k53 = k5;
                                jSONObject2 = jSONObject;
                                k52 = k53;
                                mayaAccessibilityService2 = mayaAccessibilityService;
                                str6 = str3;
                                currentTimeMillis = System.currentTimeMillis() + 3500;
                                if (System.currentTimeMillis() < currentTimeMillis) {
                                }
                                k52.Q = jSONObject2;
                                k52.R = null;
                                k52.S = null;
                                k52.T = null;
                                k52.U = null;
                                k52.Z = 4;
                                if (AbstractC4040fJ2.d(500L, k52) == enumC7579tT) {
                                }
                                return jSONObject2;
                            }
                        }
                        if (i != 3) {
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            jSONObject2 = (JSONObject) k5.Q;
                            LX2.c(obj);
                            return jSONObject2;
                        }
                        currentTimeMillis = k5.W;
                        i2 = k5.V;
                        JSONObject jSONObject3 = k5.U;
                        str5 = k5.T;
                        mayaAccessibilityService2 = k5.S;
                        str6 = k5.R;
                        s52 = (S5) k5.Q;
                        LX2.c(obj);
                        k52 = k5;
                        jSONObject2 = jSONObject3;
                        i4 = 3;
                        if (System.currentTimeMillis() < currentTimeMillis || !AbstractC5815mP0.d(s52.a) || (!((k = mayaAccessibilityService2.k()) == null || k.equals(str5)) || (i2 != 0 && TX2.b(k, AbstractC1564Pa2.s0(str6).toString())))) {
                            k52.Q = jSONObject2;
                            k52.R = null;
                            k52.S = null;
                            k52.T = null;
                            k52.U = null;
                            k52.Z = 4;
                            if (AbstractC4040fJ2.d(500L, k52) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            return jSONObject2;
                        }
                        k52.Q = s52;
                        k52.R = str6;
                        k52.S = mayaAccessibilityService2;
                        k52.T = str5;
                        k52.U = jSONObject2;
                        k52.V = i2;
                        k52.W = currentTimeMillis;
                        k52.Z = i4;
                        long j = currentTimeMillis;
                        if (AbstractC4040fJ2.d(300L, k52) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        currentTimeMillis = j;
                        i4 = 3;
                        if (System.currentTimeMillis() < currentTimeMillis) {
                        }
                        k52.Q = jSONObject2;
                        k52.R = null;
                        k52.S = null;
                        k52.T = null;
                        k52.U = null;
                        k52.Z = 4;
                        if (AbstractC4040fJ2.d(500L, k52) == enumC7579tT) {
                        }
                        return jSONObject2;
                    }
                    String str7 = k5.R;
                    S5 s53 = (S5) k5.Q;
                    LX2.c(obj);
                    s5 = s53;
                    a = obj;
                    str2 = str7;
                }
                MayaAccessibilityService mayaAccessibilityService3 = (MayaAccessibilityService) a;
                String k2 = mayaAccessibilityService3 == null ? mayaAccessibilityService3.k() : null;
                JSONObject q = AbstractC8195vw.q("name", str2);
                k5.Q = s5;
                k5.R = str2;
                k5.S = mayaAccessibilityService3;
                k5.T = k2;
                k5.Z = 2;
                h = s5.h("open_app_by_name", q, k5);
                if (h != enumC7579tT) {
                    return enumC7579tT;
                }
                String str8 = k2;
                str3 = str2;
                obj = h;
                mayaAccessibilityService = mayaAccessibilityService3;
                str4 = str8;
                jSONObject = (JSONObject) obj;
                return !jSONObject.optBoolean("success") ? jSONObject : jSONObject;
            }
        }
        k5 = new K5(this, cs);
        Object obj2 = k5.X;
        enumC7579tT = EnumC7579tT.N;
        i = k5.Z;
        int i42 = 3;
        if (i != 0) {
        }
        MayaAccessibilityService mayaAccessibilityService32 = (MayaAccessibilityService) a;
        if (mayaAccessibilityService32 == null) {
        }
        JSONObject q2 = AbstractC8195vw.q("name", str2);
        k5.Q = s5;
        k5.R = str2;
        k5.S = mayaAccessibilityService32;
        k5.T = k2;
        k5.Z = 2;
        h = s5.h("open_app_by_name", q2, k5);
        if (h != enumC7579tT) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable s(String str, CS cs) {
        L5 l5;
        int i;
        S5 s5;
        String str2;
        if (cs instanceof L5) {
            l5 = (L5) cs;
            int i2 = l5.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                l5.T = i2 - Integer.MIN_VALUE;
                Object obj = l5.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = l5.T;
                H30 h30 = H30.N;
                if (i != 0) {
                    LX2.c(obj);
                    C6909qm2 c6909qm2 = C6909qm2.a;
                    String c = C6909qm2.c("agentPlanSystem", new C1727Qp1[0]);
                    if (c == null) {
                        return h30;
                    }
                    String concat = l().concat(c);
                    l5.Q = this;
                    l5.T = 1;
                    obj = C9114zb2.q(this.c, concat, str, l5);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    s5 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s5 = l5.Q;
                    LX2.c(obj);
                }
                str2 = (String) obj;
                if (str2 != null) {
                    return h30;
                }
                s5.getClass();
                List b = OZ2.b(str2);
                ArrayList arrayList = new ArrayList(UK.t(b, 10));
                Iterator it = b.iterator();
                while (it.hasNext()) {
                    AbstractC8195vw.w((String) it.next(), arrayList);
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (((String) next).length() > 0) {
                        arrayList2.add(next);
                    }
                }
                return arrayList2;
            }
        }
        l5 = new L5(this, cs);
        Object obj2 = l5.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = l5.T;
        H30 h302 = H30.N;
        if (i != 0) {
        }
        str2 = (String) obj2;
        if (str2 != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x0223, code lost:
    
        if (r1 != null) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01cb, code lost:
    
        r1 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x01c9, code lost:
    
        if (r1 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0231, code lost:
    
        if (r1 == null) goto L45;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x003a. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x030b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0449 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x035a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0326 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02eb  */
    /* JADX WARN: Type inference failed for: r1v27, types: [Qp1[], java.lang.Object, java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r2v49, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v61, types: [java.util.Set] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(String str, C8233w5 c8233w5, int i, List list, String str2, HashSet hashSet, int i2, CS cs) {
        M5 m5;
        int i3;
        String str3;
        S5 s5;
        int i4;
        List list2;
        String str4;
        S5 s52;
        S5 s53;
        S5 s54;
        String str5;
        JSONObject jSONObject;
        String optString;
        String c;
        C6909qm2 c6909qm2;
        String str6;
        C1727Qp1[] c1727Qp1Arr;
        C1727Qp1[] c1727Qp1Arr2;
        int i5;
        String c2;
        Iterator it;
        JSONObject jSONObject2;
        S5 s55;
        String str7;
        String str8;
        String str9;
        MayaAccessibilityService mayaAccessibilityService;
        String c3;
        String str10;
        String str11;
        String c4;
        String c5;
        List list3;
        String str12 = str;
        C8233w5 c8233w52 = c8233w5;
        int i6 = i;
        List list4 = list;
        String str13 = str2;
        HashSet hashSet2 = hashSet;
        if (cs instanceof M5) {
            m5 = (M5) cs;
            int i7 = m5.Z;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                m5.Z = i7 - Integer.MIN_VALUE;
                Object obj = m5.X;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                String str14 = "result";
                switch (m5.Z) {
                    case 0:
                        LX2.c(obj);
                        boolean m = this.c.m();
                        H30 h30 = H30.N;
                        if (m && hashSet2.add(EnumC8733y5.N)) {
                            File file = W5.a;
                            W5.c("  RECOVER(1/3 vision) step " + c8233w52.a + ": " + AbstractC1564Pa2.p0(100, str13));
                            T5 t5 = this.i;
                            if (t5 == null) {
                                t5 = new T5(1, 56, "", null, h30);
                            }
                            T5 a = T5.a(t5, null, 0, "Ruko, screen dhyan se dekh rahi hoon…", null, null, 55);
                            this.i = a;
                            MayaForegroundService.p6.i(a);
                            m5.Q = this;
                            m5.R = str12;
                            m5.S = c8233w52;
                            m5.T = str13;
                            m5.Z = 1;
                            obj = p(m5);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            s53 = this;
                            m5.Q = s53;
                            m5.R = str13;
                            m5.S = null;
                            m5.T = null;
                            m5.Z = 2;
                            obj = s53.g(str12, c8233w52, (C8483x5) obj, m5);
                            if (obj != enumC7579tT) {
                                return enumC7579tT;
                            }
                            s54 = s53;
                            str5 = str13;
                            jSONObject = (JSONObject) obj;
                            optString = jSONObject == null ? jSONObject.optString("verb") : null;
                            if (optString == null) {
                                optString = "";
                            }
                            if (jSONObject != null) {
                                C6909qm2 c6909qm22 = C6909qm2.a;
                                c = C6909qm2.c("agentRecoveryNoFrame", new C1727Qp1[0]);
                                break;
                            } else if (optString.equals("step_done") || optString.equals("task_done")) {
                                C6909qm2 c6909qm23 = C6909qm2.a;
                                c = C6909qm2.c("agentRecoveryAlreadyDone", new C1727Qp1[0]);
                                break;
                            } else {
                                File file2 = W5.a;
                                W5.c("  RECOVER vision action: " + jSONObject);
                                c6909qm2 = C6909qm2.a;
                                ?? r1 = new C1727Qp1[1];
                                m5.Q = str5;
                                m5.R = r1;
                                m5.S = c6909qm2;
                                str6 = "agentRecoveryLooked";
                                m5.T = "agentRecoveryLooked";
                                m5.U = r1;
                                m5.V = "result";
                                m5.W = 0;
                                m5.Z = 3;
                                obj = s54.i(jSONObject, m5);
                                if (obj == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c1727Qp1Arr = r1;
                                c1727Qp1Arr2 = c1727Qp1Arr;
                                i5 = 0;
                                c1727Qp1Arr[i5] = new C1727Qp1(str14, obj);
                                c6909qm2.getClass();
                                c = C6909qm2.c(str6, c1727Qp1Arr2);
                                break;
                            }
                            C6909qm2 c6909qm24 = C6909qm2.a;
                            c2 = C6909qm2.c("agentRecoveryRetry", new C1727Qp1("note", c), new C1727Qp1("failed", AbstractC1564Pa2.p0(100, str5)));
                            if (c2 == null) {
                                c2 = "";
                            }
                            return new B5(c2);
                        }
                        if (hashSet2.add(EnumC8733y5.O)) {
                            File file3 = W5.a;
                            W5.c("  RECOVER(2/3 reset) step " + c8233w52.a);
                            T5 t52 = this.i;
                            if (t52 == null) {
                                t52 = new T5(1, 56, "", null, h30);
                            }
                            T5 a2 = T5.a(t52, null, 0, "Peeche jaake saaf screen se dobara shuru kar rahi hoon…", null, null, 55);
                            this.i = a2;
                            MayaForegroundService.p6.i(a2);
                            C3707e c3707e = C3707e.a;
                            m5.Q = this;
                            m5.R = list4;
                            m5.S = str13;
                            m5.W = i6;
                            m5.Z = 4;
                            obj = C3707e.a.a(2500L, m5);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            i4 = i6;
                            list2 = list4;
                            str4 = str13;
                            s52 = this;
                            MayaAccessibilityService mayaAccessibilityService2 = (MayaAccessibilityService) obj;
                            List l0 = SK.l0(list2, i4 + 1);
                            ArrayList arrayList = new ArrayList();
                            it = l0.iterator();
                            while (it.hasNext()) {
                                String str15 = ((C8233w5) it.next()).b;
                                s52.getClass();
                                String j = j(str15);
                                if (j != null) {
                                    arrayList.add(j);
                                }
                            }
                            String str16 = (String) SK.T(arrayList);
                            String k = mayaAccessibilityService2 == null ? mayaAccessibilityService2.k() : null;
                            jSONObject2 = new JSONObject();
                            m5.Q = s52;
                            m5.R = str4;
                            m5.S = mayaAccessibilityService2;
                            m5.T = str16;
                            m5.U = k;
                            m5.Z = 5;
                            if (s52.h("go_back", jSONObject2, m5) != enumC7579tT) {
                                return enumC7579tT;
                            }
                            s55 = s52;
                            str7 = str4;
                            str8 = str16;
                            str9 = k;
                            mayaAccessibilityService = mayaAccessibilityService2;
                            m5.Q = s55;
                            m5.R = str7;
                            m5.S = mayaAccessibilityService;
                            m5.T = str8;
                            m5.U = str9;
                            m5.Z = 6;
                            if (AbstractC4040fJ2.d(700L, m5) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            C6909qm2 c6909qm25 = C6909qm2.a;
                            c3 = C6909qm2.c("agentRecoveryBack", new C1727Qp1[0]);
                            if (c3 == null) {
                                c3 = "";
                            }
                            String k2 = mayaAccessibilityService != null ? mayaAccessibilityService.k() : null;
                            if (str8 != null && !TX2.b(k2, str9)) {
                                m5.Q = str7;
                                m5.R = str8;
                                m5.S = c3;
                                m5.T = null;
                                m5.U = null;
                                m5.Z = 7;
                                obj = s55.q(str8, m5);
                                if (obj != enumC7579tT) {
                                    return enumC7579tT;
                                }
                                str10 = str7;
                                str11 = c3;
                                C6909qm2 c6909qm26 = C6909qm2.a;
                                c5 = C6909qm2.c("agentRecoveryReopened", new C1727Qp1("app", str8), new C1727Qp1("result", AbstractC1564Pa2.p0(60, ((JSONObject) obj).optString("message"))));
                                if (c5 == null) {
                                    c5 = "";
                                }
                                c3 = AbstractC5894mj.j(str11, c5);
                                str7 = str10;
                            }
                            C6909qm2 c6909qm27 = C6909qm2.a;
                            c4 = C6909qm2.c("agentRecoveryReset", new C1727Qp1("note", c3), new C1727Qp1("failed", AbstractC1564Pa2.p0(100, str7)));
                            if (c4 == null) {
                                c4 = "";
                            }
                            return new B5(c4);
                        }
                        if (i2 <= 0 || !hashSet2.add(EnumC8733y5.P)) {
                            i3 = i6;
                            str3 = str13;
                            return new C8983z5(AbstractC5894mj.n(AbstractC8195vw.l("Step ", i3 + 1, " pe atak gayi: ", c8233w52.b, ". Ye sab try kiya — "), SK.R(hashSet2, ", ", null, null, G1.X, 30), " — phir bhi aage nahi badh paayi. ", AbstractC1564Pa2.p0(160, str3), " Us screen tak khud le jao ya dobara bolo, main wahin se pick up kar loongi."));
                        }
                        File file4 = W5.a;
                        W5.c("  RECOVER(3/3 replan) step " + c8233w52.a + ", " + i2 + " left");
                        T5 t53 = this.i;
                        if (t53 == null) {
                            t53 = new T5(1, 56, "", null, h30);
                        }
                        T5 a3 = T5.a(t53, null, 0, "Plan hi galat lag raha hai — naya plan bana rahi hoon…", null, null, 55);
                        this.i = a3;
                        MayaForegroundService.p6.i(a3);
                        m5.Q = this;
                        m5.R = str12;
                        m5.S = c8233w52;
                        m5.T = list4;
                        m5.U = str13;
                        m5.V = hashSet2;
                        m5.W = i6;
                        m5.Z = 8;
                        obj = p(m5);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        s5 = this;
                        m5.Q = c8233w52;
                        m5.R = list4;
                        m5.S = str13;
                        m5.T = hashSet2;
                        m5.U = null;
                        m5.V = null;
                        m5.W = i6;
                        m5.Z = 9;
                        obj = s5.u(str12, list4, i6, str13, (C8483x5) obj, m5);
                        if (obj != enumC7579tT) {
                            return enumC7579tT;
                        }
                        i3 = i6;
                        str3 = str13;
                        list3 = (List) obj;
                        if (!list3.isEmpty()) {
                            List l02 = SK.l0(list4, i3);
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj2 : l02) {
                                if (((C8233w5) obj2).c == 3) {
                                    arrayList2.add(obj2);
                                }
                            }
                            ArrayList arrayList3 = new ArrayList(UK.t(arrayList2, 10));
                            Iterator it2 = arrayList2.iterator();
                            int i8 = 0;
                            while (it2.hasNext()) {
                                Object next = it2.next();
                                int i9 = i8 + 1;
                                if (i8 < 0) {
                                    TK.s();
                                    throw null;
                                }
                                arrayList3.add(C8233w5.a((C8233w5) next, i9, 0, 6));
                                i8 = i9;
                            }
                            ArrayList arrayList4 = new ArrayList(UK.t(list3, 10));
                            int i10 = 0;
                            for (Object obj3 : list3) {
                                int i11 = i10 + 1;
                                if (i10 < 0) {
                                    TK.s();
                                    throw null;
                                }
                                arrayList4.add(new C8233w5(arrayList2.size() + i10 + 1, (String) obj3, 1));
                                i10 = i11;
                            }
                            ArrayList d0 = SK.d0(arrayList4, arrayList3);
                            File file5 = W5.a;
                            W5.c("  RECOVER replanned: " + list3);
                            C6909qm2 c6909qm28 = C6909qm2.a;
                            String c6 = C6909qm2.c("agentRecoveryReplanned", new C1727Qp1[0]);
                            if (c6 == null) {
                                c6 = "";
                            }
                            return new A5(c6, d0);
                        }
                        return new C8983z5(AbstractC5894mj.n(AbstractC8195vw.l("Step ", i3 + 1, " pe atak gayi: ", c8233w52.b, ". Ye sab try kiya — "), SK.R(hashSet2, ", ", null, null, G1.X, 30), " — phir bhi aage nahi badh paayi. ", AbstractC1564Pa2.p0(160, str3), " Us screen tak khud le jao ya dobara bolo, main wahin se pick up kar loongi."));
                    case 1:
                        String str17 = (String) m5.T;
                        c8233w52 = (C8233w5) m5.S;
                        String str18 = (String) m5.R;
                        s53 = (S5) m5.Q;
                        LX2.c(obj);
                        str13 = str17;
                        str12 = str18;
                        m5.Q = s53;
                        m5.R = str13;
                        m5.S = null;
                        m5.T = null;
                        m5.Z = 2;
                        obj = s53.g(str12, c8233w52, (C8483x5) obj, m5);
                        if (obj != enumC7579tT) {
                        }
                        break;
                    case 2:
                        String str19 = (String) m5.R;
                        s54 = (S5) m5.Q;
                        LX2.c(obj);
                        str5 = str19;
                        jSONObject = (JSONObject) obj;
                        if (jSONObject == null) {
                        }
                        if (optString == null) {
                        }
                        if (jSONObject != null) {
                        }
                        C6909qm2 c6909qm242 = C6909qm2.a;
                        c2 = C6909qm2.c("agentRecoveryRetry", new C1727Qp1("note", c), new C1727Qp1("failed", AbstractC1564Pa2.p0(100, str5)));
                        if (c2 == null) {
                        }
                        return new B5(c2);
                    case 3:
                        i5 = m5.W;
                        str14 = (String) m5.V;
                        c1727Qp1Arr = (C1727Qp1[]) m5.U;
                        str6 = (String) m5.T;
                        c6909qm2 = (C6909qm2) m5.S;
                        c1727Qp1Arr2 = (C1727Qp1[]) m5.R;
                        str5 = (String) m5.Q;
                        LX2.c(obj);
                        c1727Qp1Arr[i5] = new C1727Qp1(str14, obj);
                        c6909qm2.getClass();
                        c = C6909qm2.c(str6, c1727Qp1Arr2);
                        break;
                    case 4:
                        i4 = m5.W;
                        str4 = (String) m5.S;
                        list2 = (List) m5.R;
                        s52 = (S5) m5.Q;
                        LX2.c(obj);
                        MayaAccessibilityService mayaAccessibilityService22 = (MayaAccessibilityService) obj;
                        List l03 = SK.l0(list2, i4 + 1);
                        ArrayList arrayList5 = new ArrayList();
                        it = l03.iterator();
                        while (it.hasNext()) {
                        }
                        String str162 = (String) SK.T(arrayList5);
                        if (mayaAccessibilityService22 == null) {
                        }
                        jSONObject2 = new JSONObject();
                        m5.Q = s52;
                        m5.R = str4;
                        m5.S = mayaAccessibilityService22;
                        m5.T = str162;
                        m5.U = k;
                        m5.Z = 5;
                        if (s52.h("go_back", jSONObject2, m5) != enumC7579tT) {
                        }
                        break;
                    case 5:
                        str9 = (String) m5.U;
                        str8 = (String) m5.T;
                        mayaAccessibilityService = (MayaAccessibilityService) m5.S;
                        str7 = (String) m5.R;
                        s55 = (S5) m5.Q;
                        LX2.c(obj);
                        m5.Q = s55;
                        m5.R = str7;
                        m5.S = mayaAccessibilityService;
                        m5.T = str8;
                        m5.U = str9;
                        m5.Z = 6;
                        if (AbstractC4040fJ2.d(700L, m5) == enumC7579tT) {
                        }
                        C6909qm2 c6909qm252 = C6909qm2.a;
                        c3 = C6909qm2.c("agentRecoveryBack", new C1727Qp1[0]);
                        if (c3 == null) {
                        }
                        if (mayaAccessibilityService != null) {
                        }
                        if (str8 != null) {
                            m5.Q = str7;
                            m5.R = str8;
                            m5.S = c3;
                            m5.T = null;
                            m5.U = null;
                            m5.Z = 7;
                            obj = s55.q(str8, m5);
                            if (obj != enumC7579tT) {
                            }
                            break;
                        }
                        C6909qm2 c6909qm272 = C6909qm2.a;
                        c4 = C6909qm2.c("agentRecoveryReset", new C1727Qp1("note", c3), new C1727Qp1("failed", AbstractC1564Pa2.p0(100, str7)));
                        if (c4 == null) {
                        }
                        return new B5(c4);
                    case 6:
                        str9 = (String) m5.U;
                        str8 = (String) m5.T;
                        mayaAccessibilityService = (MayaAccessibilityService) m5.S;
                        str7 = (String) m5.R;
                        s55 = (S5) m5.Q;
                        LX2.c(obj);
                        C6909qm2 c6909qm2522 = C6909qm2.a;
                        c3 = C6909qm2.c("agentRecoveryBack", new C1727Qp1[0]);
                        if (c3 == null) {
                        }
                        if (mayaAccessibilityService != null) {
                        }
                        if (str8 != null) {
                        }
                        C6909qm2 c6909qm2722 = C6909qm2.a;
                        c4 = C6909qm2.c("agentRecoveryReset", new C1727Qp1("note", c3), new C1727Qp1("failed", AbstractC1564Pa2.p0(100, str7)));
                        if (c4 == null) {
                        }
                        return new B5(c4);
                    case 7:
                        str11 = (String) m5.S;
                        str8 = (String) m5.R;
                        str10 = (String) m5.Q;
                        LX2.c(obj);
                        C6909qm2 c6909qm262 = C6909qm2.a;
                        c5 = C6909qm2.c("agentRecoveryReopened", new C1727Qp1("app", str8), new C1727Qp1("result", AbstractC1564Pa2.p0(60, ((JSONObject) obj).optString("message"))));
                        if (c5 == null) {
                        }
                        c3 = AbstractC5894mj.j(str11, c5);
                        str7 = str10;
                        C6909qm2 c6909qm27222 = C6909qm2.a;
                        c4 = C6909qm2.c("agentRecoveryReset", new C1727Qp1("note", c3), new C1727Qp1("failed", AbstractC1564Pa2.p0(100, str7)));
                        if (c4 == null) {
                        }
                        return new B5(c4);
                    case 8:
                        int i12 = m5.W;
                        ?? r2 = (Set) m5.V;
                        String str20 = (String) m5.U;
                        list4 = (List) m5.T;
                        C8233w5 c8233w53 = (C8233w5) m5.S;
                        String str21 = (String) m5.R;
                        s5 = (S5) m5.Q;
                        LX2.c(obj);
                        i6 = i12;
                        str12 = str21;
                        hashSet2 = r2;
                        c8233w52 = c8233w53;
                        str13 = str20;
                        m5.Q = c8233w52;
                        m5.R = list4;
                        m5.S = str13;
                        m5.T = hashSet2;
                        m5.U = null;
                        m5.V = null;
                        m5.W = i6;
                        m5.Z = 9;
                        obj = s5.u(str12, list4, i6, str13, (C8483x5) obj, m5);
                        if (obj != enumC7579tT) {
                        }
                        break;
                    case 9:
                        i3 = m5.W;
                        ?? r22 = (Set) m5.T;
                        str3 = (String) m5.S;
                        list4 = (List) m5.R;
                        C8233w5 c8233w54 = (C8233w5) m5.Q;
                        LX2.c(obj);
                        hashSet2 = r22;
                        c8233w52 = c8233w54;
                        list3 = (List) obj;
                        if (!list3.isEmpty()) {
                        }
                        return new C8983z5(AbstractC5894mj.n(AbstractC8195vw.l("Step ", i3 + 1, " pe atak gayi: ", c8233w52.b, ". Ye sab try kiya — "), SK.R(hashSet2, ", ", null, null, G1.X, 30), " — phir bhi aage nahi badh paayi. ", AbstractC1564Pa2.p0(160, str3), " Us screen tak khud le jao ya dobara bolo, main wahin se pick up kar loongi."));
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        m5 = new M5(this, cs);
        Object obj4 = m5.X;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        String str142 = "result";
        switch (m5.Z) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0109 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(String str, List list, int i, String str2, C8483x5 c8483x5, CS cs) {
        N5 n5;
        int i2;
        String str3;
        S5 s5;
        String str4;
        if (cs instanceof N5) {
            n5 = (N5) cs;
            int i3 = n5.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                n5.T = i3 - Integer.MIN_VALUE;
                Object obj = n5.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = n5.T;
                H30 h30 = H30.N;
                if (i2 != 0) {
                    LX2.c(obj);
                    List l0 = SK.l0(list, i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : l0) {
                        if (((C8233w5) obj2).c == 3) {
                            arrayList.add(obj2);
                        }
                    }
                    String R = SK.R(arrayList, "\n", null, null, G1.Y, 30);
                    if (AbstractC2396Xa2.p(R)) {
                        R = "(nothing yet)";
                    }
                    C6909qm2 c6909qm2 = C6909qm2.a;
                    String c = C6909qm2.c("agentReplanSystem", new C1727Qp1[0]);
                    if (c == null) {
                        return h30;
                    }
                    C1727Qp1 c1727Qp1 = new C1727Qp1("task", str);
                    C1727Qp1 c1727Qp12 = new C1727Qp1("done", R);
                    C8233w5 c8233w5 = (C8233w5) SK.N(i, list);
                    if (c8233w5 == null || (str3 = c8233w5.b) == null) {
                        str3 = "(unknown)";
                    }
                    C1727Qp1 c1727Qp13 = new C1727Qp1("step", str3);
                    C1727Qp1 c1727Qp14 = new C1727Qp1("reason", AbstractC1564Pa2.p0(300, str2));
                    String str5 = c8483x5.b;
                    if (str5 == null) {
                        str5 = "unknown";
                    }
                    String c2 = C6909qm2.c("agentReplanUser", c1727Qp1, c1727Qp12, c1727Qp13, c1727Qp14, new C1727Qp1("app", str5), new C1727Qp1("elements", AbstractC1564Pa2.p0(2000, c8483x5.a)));
                    if (c2 == null) {
                        return h30;
                    }
                    String h = AbstractC1668Qa2.h(c2);
                    String concat = l().concat(c);
                    n5.Q = this;
                    n5.T = 1;
                    obj = C9114zb2.q(this.c, concat, h, n5);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    s5 = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s5 = n5.Q;
                    LX2.c(obj);
                }
                str4 = (String) obj;
                if (str4 != null) {
                    return h30;
                }
                s5.getClass();
                List b = OZ2.b(str4);
                ArrayList arrayList2 = new ArrayList(UK.t(b, 10));
                Iterator it = b.iterator();
                while (it.hasNext()) {
                    AbstractC8195vw.w((String) it.next(), arrayList2);
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (((String) next).length() > 0) {
                        arrayList3.add(next);
                    }
                }
                return SK.l0(arrayList3, 4);
            }
        }
        n5 = new N5(this, cs);
        Object obj3 = n5.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = n5.T;
        H30 h302 = H30.N;
        if (i2 != 0) {
        }
        str4 = (String) obj3;
        if (str4 != null) {
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:160:0x144a -> B:90:0x0edb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:179:0x1c8c -> B:12:0x1ca3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:180:0x1e4c -> B:24:0x0a40). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0c24 -> B:24:0x0a40). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x0deb -> B:24:0x0a40). Please report as a decompilation issue!!! */
    public final java.lang.Object v(java.lang.String r127, java.lang.String r128, java.util.List r129, java.lang.String r130, defpackage.CS r131) {
        /*
            Method dump skipped, instructions count: 8056
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.S5.v(java.lang.String, java.lang.String, java.util.List, java.lang.String, CS):java.lang.Object");
    }

    public final boolean x(String str, String str2, String str3, List list) {
        if (m()) {
            return false;
        }
        boolean l2 = this.c.l();
        InterfaceC0959Jf0 interfaceC0959Jf0 = this.g;
        if (!l2) {
            interfaceC0959Jf0.j(Boolean.FALSE, "Autonomous tasks ke liye ek API key chahiye — Gemini key Settings > Advanced me daal do (ya Groq/OpenRouter).");
            return false;
        }
        C6909qm2 c6909qm2 = C6909qm2.a;
        if (C6909qm2.c("agentReasonerSystem", new C1727Qp1[0]) == null) {
            interfaceC0959Jf0.j(Boolean.FALSE, "Autonomous task abhi nahi chal sakta - iske instructions is phone pe nahi aaye. Thodi der baad dobara bolo.");
            return false;
        }
        String s = AS2.s("task-" + Long.toString(System.currentTimeMillis(), 36) + "-" + ((int) (Math.random() * 46656)));
        if (s == null) {
            s = "task";
        }
        this.h = KX2.d(this.a, new C4697hw1(s), 0, new P5(this, str, str2, list, str3, null), 2);
        return true;
    }
}
