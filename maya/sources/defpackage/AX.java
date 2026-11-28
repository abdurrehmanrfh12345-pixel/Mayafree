package defpackage;

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.MayaApplication;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AX implements InterfaceC6659pm2 {
    public final Context a;
    public final WW0 b;
    public final C3700dy0 c;
    public final List d = TK.m("tap_text", "tap_element", "tap_coordinates", "swipe_screen", "scroll_screen", "scroll_to", "go_home", "go_back", "open_recents", "open_app_by_name", "read_screen_elements", "wait_for_screen_text");

    public AX(Context context, WW0 ww0) {
        this.a = context;
        this.b = ww0;
        this.c = new C3700dy0(context);
    }

    public static JSONObject g(MayaAccessibilityService mayaAccessibilityService, String str, boolean z) {
        String J = mayaAccessibilityService.J();
        if (J == null) {
            return null;
        }
        List list = C7124re0.a;
        if (!C7124re0.n.contains(J)) {
            return null;
        }
        if (!(!C7124re0.a(str) ? false : !BT2.e(BT2.d(str), C7124re0.l) ? true : !BT2.a(BT2.d(mayaAccessibilityService.F().a), C7124re0.m))) {
            return null;
        }
        String concat = "browser-final|".concat(J);
        if (z) {
            JT1 jt1 = JT1.a;
            if (JT1.b(concat, AbstractC1564Pa2.s0(str).toString())) {
                return null;
            }
        }
        JT1.e(JT1.a, concat, AbstractC1564Pa2.s0(str).toString());
        File file = W5.a;
        StringBuilder o = AbstractC8195vw.o("TAP final held label=", AbstractC8195vw.h(str, 30), " pkg=", J, " confirmed=");
        o.append(z);
        W5.c(o.toString());
        return AbstractC8195vw.s("success", "message", AbstractC3830eU.k("CONFIRM_REQUIRED — '", AbstractC1564Pa2.s0(str).toString(), "' aakhri button hai (form jayega / paisa lag sakta hai), abhi NAHI dabaya. User ko ek line me batao kya bhara hai aur poochho \"dabaa dun?\". Haan ke baad wahi tap dobara confirmed=true ke saath.", z ? " (confirmed=true user ke haan se pehle aaya — pehle unka jawab suno.)" : ""), true);
    }

    public static JSONObject p() {
        C3707e c3707e = C3707e.a;
        String f = C3707e.f();
        Context context = MayaApplication.N;
        String k = C3707e.k(C3707e.l(MayaApplication.N));
        JSONObject s = AbstractC8195vw.s("success", "message", f, false);
        if (!AbstractC2396Xa2.p(k)) {
            s.put("_reason", k);
        }
        return s;
    }

    public static final void x(C1937Sq c1937Sq, MayaAccessibilityService mayaAccessibilityService, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        File file = W5.a;
        Integer valueOf = c1937Sq != null ? Integer.valueOf(c1937Sq.d()) : null;
        Integer valueOf2 = c1937Sq != null ? Integer.valueOf(c1937Sq.e()) : null;
        mayaAccessibilityService.getClass();
        String u = MayaAccessibilityService.u(accessibilityNodeInfo);
        if (u == null) {
            u = "";
        }
        int g = mayaAccessibilityService.K().g();
        int f = mayaAccessibilityService.K().f();
        StringBuilder sb = new StringBuilder("TAP element at=");
        sb.append(valueOf);
        sb.append(",");
        sb.append(valueOf2);
        sb.append(" id=");
        AbstractC6454oy.h(g, u, " screen=", "x", sb);
        sb.append(f);
        sb.append(" ");
        sb.append(str);
        W5.c(sb.toString());
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.d;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("tap_text"), C0573Fm2.a("tap_element"), C0573Fm2.a("tap_coordinates"), C0573Fm2.a("swipe_screen"), C0573Fm2.a("scroll_screen"), C0573Fm2.a("scroll_to"), C0573Fm2.a("go_home"), C0573Fm2.a("go_back"), C0573Fm2.a("open_recents"), C0573Fm2.a("open_app_by_name"), C0573Fm2.a("wait_for_screen_text"), C0573Fm2.a("read_screen_elements"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:51:0x0089. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0023. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        C4595hX c4595hX;
        C4595hX c4595hX2;
        AX ax;
        AX ax2;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        if (cs instanceof C4595hX) {
            c4595hX = (C4595hX) cs;
            int i = c4595hX.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4595hX.U = i - Integer.MIN_VALUE;
                c4595hX2 = c4595hX;
                Object obj = c4595hX2.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                switch (c4595hX2.U) {
                    case 0:
                        LX2.c(obj);
                        int hashCode = str.hashCode();
                        C3700dy0 c3700dy0 = this.c;
                        switch (hashCode) {
                            case -1384075583:
                                if (str.equals("read_screen_elements")) {
                                    c4595hX2.U = 13;
                                    obj = l(c4595hX2);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case -506164151:
                                if (str.equals("tap_text")) {
                                    String string = jSONObject.getString("text");
                                    boolean optBoolean = jSONObject.optBoolean("confirmed", false);
                                    c4595hX2.U = 1;
                                    obj = u(c4595hX2, string, optBoolean);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case -263718049:
                                if (str.equals("tap_coordinates")) {
                                    double d = jSONObject.getDouble("x");
                                    double d2 = jSONObject.getDouble("y");
                                    String optString = jSONObject.optString("space", "device");
                                    int optInt = jSONObject.optInt("image_width", 0);
                                    int optInt2 = jSONObject.optInt("image_height", 0);
                                    c4595hX2.U = 3;
                                    obj = s(d, d2, optString, optInt, optInt2, c4595hX2);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 192184798:
                                if (str.equals("go_back")) {
                                    BR br = BR.Z;
                                    c4595hX2.U = 10;
                                    obj = i(br, c4595hX2);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 192377302:
                                if (str.equals("go_home")) {
                                    BR br2 = BR.Y;
                                    c4595hX2.U = 9;
                                    obj = i(br2, c4595hX2);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 249049696:
                                if (str.equals("tap_element")) {
                                    int optInt3 = jSONObject.optInt("id", -1);
                                    boolean optBoolean2 = jSONObject.optBoolean("confirmed", false);
                                    c4595hX2.U = 2;
                                    obj = t(optInt3, c4595hX2, optBoolean2);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 417791277:
                                if (str.equals("scroll_to")) {
                                    String optString2 = jSONObject.optString("text");
                                    String optString3 = jSONObject.optString("direction", "down");
                                    int optInt4 = jSONObject.optInt("max_scrolls", 15);
                                    c4595hX2.U = 8;
                                    obj = o(optInt4, c4595hX2, optString2, optString3);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 576243985:
                                if (str.equals("swipe_screen")) {
                                    String string2 = jSONObject.getString("direction");
                                    c4595hX2.Q = this;
                                    c4595hX2.R = jSONObject;
                                    c4595hX2.U = 4;
                                    obj = c3700dy0.t(str, string2, c4595hX2);
                                    if (obj == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    ax = this;
                                    jSONObject2 = (JSONObject) obj;
                                    if (jSONObject2 == null) {
                                        return jSONObject2;
                                    }
                                    String string3 = jSONObject.getString("direction");
                                    c4595hX2.Q = null;
                                    c4595hX2.R = null;
                                    c4595hX2.U = 5;
                                    obj = ax.r(string3, c4595hX2);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 594675230:
                                if (str.equals("scroll_screen")) {
                                    String string4 = jSONObject.getString("direction");
                                    c4595hX2.Q = this;
                                    c4595hX2.R = jSONObject;
                                    c4595hX2.U = 6;
                                    obj = c3700dy0.t(str, string4, c4595hX2);
                                    if (obj == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    ax2 = this;
                                    jSONObject3 = (JSONObject) obj;
                                    if (jSONObject3 == null) {
                                        return jSONObject3;
                                    }
                                    String string5 = jSONObject.getString("direction");
                                    String optString4 = jSONObject.optString("amount", "page");
                                    c4595hX2.Q = null;
                                    c4595hX2.R = null;
                                    c4595hX2.U = 7;
                                    obj = ax2.n(string5, optString4, c4595hX2);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 1191445472:
                                if (str.equals("wait_for_screen_text")) {
                                    String optString5 = jSONObject.optString("text");
                                    String optString6 = jSONObject.optString("mode", "appear");
                                    int optInt5 = jSONObject.optInt("timeout_seconds", 120);
                                    c4595hX2.U = 14;
                                    obj = y(optInt5, c4595hX2, optString5, optString6);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 1531714272:
                                if (str.equals("open_app_by_name")) {
                                    String string6 = jSONObject.getString("name");
                                    c4595hX2.U = 12;
                                    obj = j(string6, c4595hX2);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 1569220739:
                                if (str.equals("open_recents")) {
                                    BR br3 = BR.a0;
                                    c4595hX2.U = 11;
                                    obj = i(br3, c4595hX2);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            default:
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                        }
                    case 1:
                        LX2.c(obj);
                    case 2:
                        LX2.c(obj);
                    case 3:
                        LX2.c(obj);
                    case 4:
                        jSONObject = c4595hX2.R;
                        ax = c4595hX2.Q;
                        LX2.c(obj);
                        jSONObject2 = (JSONObject) obj;
                        if (jSONObject2 == null) {
                        }
                        break;
                    case 5:
                        LX2.c(obj);
                    case 6:
                        jSONObject = c4595hX2.R;
                        ax2 = c4595hX2.Q;
                        LX2.c(obj);
                        jSONObject3 = (JSONObject) obj;
                        if (jSONObject3 == null) {
                        }
                        break;
                    case 7:
                        LX2.c(obj);
                    case 8:
                        LX2.c(obj);
                    case 9:
                        LX2.c(obj);
                    case 10:
                        LX2.c(obj);
                    case 11:
                        LX2.c(obj);
                    case 12:
                        LX2.c(obj);
                    case TYPE_UINT32_VALUE:
                        LX2.c(obj);
                    case TYPE_ENUM_VALUE:
                        LX2.c(obj);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c4595hX = new C4595hX(this, cs);
        c4595hX2 = c4595hX;
        Object obj2 = c4595hX2.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        switch (c4595hX2.U) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0068 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(MayaAccessibilityService mayaAccessibilityService, String str, CS cs) {
        C3842eX c3842eX;
        int i;
        AX ax;
        boolean z;
        C3341cX c3341cX;
        UT ut;
        if (cs instanceof C3842eX) {
            c3842eX = (C3842eX) cs;
            int i2 = c3842eX.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3842eX.W = i2 - Integer.MIN_VALUE;
                C3842eX c3842eX2 = c3842eX;
                Object obj = c3842eX2.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3842eX2.W;
                if (i != 0) {
                    LX2.c(obj);
                    c3842eX2.Q = this;
                    c3842eX2.R = mayaAccessibilityService;
                    c3842eX2.S = str;
                    c3842eX2.W = 1;
                    obj = e(mayaAccessibilityService, 1200L, c3842eX2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ax = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z = c3842eX2.T;
                        LX2.c(obj);
                        c3341cX = obj instanceof C3341cX ? (C3341cX) obj : null;
                        if (c3341cX != null || (ut = c3341cX.a) == null) {
                            return "";
                        }
                        return AbstractC3830eU.k("\nScreen badal gayi. Nayi screen ki list, naye #id ke saath", z ? "" : " (screen abhi bhi badal rahi thi — kuch missing ho to read_screen_elements)", ":\n", ut.a());
                    }
                    str = c3842eX2.S;
                    mayaAccessibilityService = c3842eX2.R;
                    ax = c3842eX2.Q;
                    LX2.c(obj);
                }
                boolean booleanValue = ((Boolean) obj).booleanValue();
                if (!mayaAccessibilityService.L().equals(str)) {
                    return "";
                }
                c3842eX2.Q = null;
                c3842eX2.R = null;
                c3842eX2.S = null;
                c3842eX2.T = booleanValue;
                c3842eX2.W = 2;
                Object f = ax.f(mayaAccessibilityService, 20, true, false, c3842eX2);
                if (f == enumC7579tT) {
                    return enumC7579tT;
                }
                obj = f;
                z = booleanValue;
                if (obj instanceof C3341cX) {
                }
                if (c3341cX != null) {
                }
                return "";
            }
        }
        c3842eX = new C3842eX(this, cs);
        C3842eX c3842eX22 = c3842eX;
        Object obj2 = c3842eX22.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3842eX22.W;
        if (i != 0) {
        }
        boolean booleanValue2 = ((Boolean) obj2).booleanValue();
        if (!mayaAccessibilityService.L().equals(str)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0096 -> B:11:0x0099). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(MayaAccessibilityService mayaAccessibilityService, long j, CS cs) {
        C4093fX c4093fX;
        int i;
        MayaAccessibilityService mayaAccessibilityService2;
        long currentTimeMillis;
        String L;
        MayaAccessibilityService mayaAccessibilityService3;
        if (cs instanceof C4093fX) {
            c4093fX = (C4093fX) cs;
            int i2 = c4093fX.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4093fX.V = i2 - Integer.MIN_VALUE;
                Object obj = c4093fX.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4093fX.V;
                boolean z = true;
                if (i != 0) {
                    LX2.c(obj);
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    currentTimeMillis = System.currentTimeMillis() + j;
                } else if (i == 1) {
                    currentTimeMillis = c4093fX.S;
                    mayaAccessibilityService2 = c4093fX.Q;
                    LX2.c(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    currentTimeMillis = c4093fX.S;
                    String str = c4093fX.R;
                    mayaAccessibilityService3 = c4093fX.Q;
                    LX2.c(obj);
                    L = mayaAccessibilityService3.L();
                    if (L.equals(str)) {
                        return Boolean.TRUE;
                    }
                    str = L;
                    if (System.currentTimeMillis() >= currentTimeMillis) {
                        c4093fX.Q = mayaAccessibilityService3;
                        c4093fX.R = str;
                        c4093fX.S = currentTimeMillis;
                        c4093fX.V = 2;
                        if (AbstractC4040fJ2.d(250L, c4093fX) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        L = mayaAccessibilityService3.L();
                        if (L.equals(str)) {
                        }
                        str = L;
                        if (System.currentTimeMillis() >= currentTimeMillis) {
                            String J = mayaAccessibilityService3.J();
                            if (J != null && !J.equals(mayaAccessibilityService3.k())) {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                        }
                    }
                }
                while (System.currentTimeMillis() < currentTimeMillis) {
                    String J2 = mayaAccessibilityService2.J();
                    String k = mayaAccessibilityService2.k();
                    if (J2 == null || k == null || J2.equals(k) || AbstractC1564Pa2.x(J2, "inputmethod", true)) {
                        break;
                    }
                    c4093fX.Q = mayaAccessibilityService2;
                    c4093fX.S = currentTimeMillis;
                    c4093fX.V = 1;
                    if (AbstractC4040fJ2.d(250L, c4093fX) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                L = mayaAccessibilityService2.L();
                mayaAccessibilityService3 = mayaAccessibilityService2;
                str = L;
                if (System.currentTimeMillis() >= currentTimeMillis) {
                }
            }
        }
        c4093fX = new C4093fX(this, cs);
        Object obj2 = c4093fX.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4093fX.V;
        boolean z2 = true;
        if (i != 0) {
        }
        while (System.currentTimeMillis() < currentTimeMillis) {
        }
        L = mayaAccessibilityService2.L();
        mayaAccessibilityService3 = mayaAccessibilityService2;
        str = L;
        if (System.currentTimeMillis() >= currentTimeMillis) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Type inference failed for: r3v24, types: [java.lang.Object, UT] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(MayaAccessibilityService mayaAccessibilityService, int i, boolean z, boolean z2, CS cs) {
        C4344gX c4344gX;
        int i2;
        int i3;
        boolean z3;
        AX ax;
        boolean z4;
        Object e;
        Iterator it;
        ArrayList arrayList;
        Iterator it2;
        int i4;
        Object next;
        C2177Uy c2177Uy;
        int i5;
        AccessibilityNodeInfo accessibilityNodeInfo;
        MayaAccessibilityService mayaAccessibilityService2 = mayaAccessibilityService;
        if (cs instanceof C4344gX) {
            c4344gX = (C4344gX) cs;
            int i6 = c4344gX.W;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c4344gX.W = i6 - Integer.MIN_VALUE;
                Object obj = c4344gX.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c4344gX.W;
                if (i2 != 0) {
                    LX2.c(obj);
                    if (!z2) {
                        i3 = i;
                        z3 = z;
                        ax = this;
                        z4 = true;
                        C1937Sq K = mayaAccessibilityService2.K();
                        ArrayList b = mayaAccessibilityService2.b();
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList2 = new ArrayList();
                        it = b.iterator();
                        while (it.hasNext()) {
                            Object next2 = it.next();
                            C2177Uy c2177Uy2 = ((C4831iT0) next2).b;
                            ax.getClass();
                            String str = c2177Uy2.g ? "input" : c2177Uy2.i ? "switch" : c2177Uy2.f ? "button" : "icon";
                            String c = c2177Uy2.c();
                            String str2 = c2177Uy2.d;
                            int d = c2177Uy2.e.d();
                            int e2 = c2177Uy2.e.e();
                            Iterator it3 = it;
                            StringBuilder h = AbstractC8232w42.h(str, "|", c, "|", str2);
                            h.append("|");
                            h.append(d);
                            h.append(",");
                            h.append(e2);
                            if (hashSet.add(h.toString())) {
                                arrayList2.add(next2);
                            }
                            it = it3;
                        }
                        arrayList = new ArrayList(UK.t(arrayList2, 10));
                        it2 = arrayList2.iterator();
                        int i7 = 0;
                        while (it2.hasNext()) {
                            Object next3 = it2.next();
                            int i8 = i7 + 1;
                            if (i7 < 0) {
                                TK.s();
                                throw null;
                            }
                            C4831iT0 c4831iT0 = (C4831iT0) next3;
                            arrayList.add(new C4831iT0(c4831iT0.a, C2177Uy.a(c4831iT0.b, i7)));
                            i7 = i8;
                        }
                        if (arrayList.isEmpty()) {
                            return C3091bX.a;
                        }
                        ArrayList arrayList3 = new ArrayList(UK.t(arrayList, 10));
                        Iterator it4 = arrayList.iterator();
                        while (it4.hasNext()) {
                            arrayList3.add(((C4831iT0) it4.next()).b);
                        }
                        List<C2177Uy> k0 = SK.k0(SK.l0(SK.k0(arrayList3, new C6324oR1(new C6324oR1(new F10(K, 10), 3), 4)), i3), AbstractC6467p03.a(C7002r92.e0, C7002r92.f0));
                        ArrayList arrayList4 = new ArrayList(k0.size());
                        ArrayList arrayList5 = new ArrayList(k0.size());
                        for (C2177Uy c2177Uy3 : k0) {
                            C4831iT0 c4831iT02 = (C4831iT0) SK.N(c2177Uy3.a, arrayList);
                            if (c4831iT02 != null && (accessibilityNodeInfo = c4831iT02.a) != null) {
                                C2177Uy a = C2177Uy.a(c2177Uy3, arrayList5.size() + 1);
                                arrayList5.add(a);
                                arrayList4.add(new C3311cP1(a.a, accessibilityNodeInfo, a.e, a.c(), AbstractC3562dP1.a(accessibilityNodeInfo)));
                            }
                        }
                        if (arrayList5.isEmpty()) {
                            return C3091bX.b;
                        }
                        if (z3) {
                            LinkedHashMap linkedHashMap = AbstractC3562dP1.a;
                            String J = mayaAccessibilityService2.J();
                            synchronized (AbstractC3562dP1.a) {
                                try {
                                    XO1 xo1 = AbstractC3562dP1.c;
                                    Integer valueOf = xo1 != null ? Integer.valueOf(xo1.a) : null;
                                    i5 = 100;
                                    if (valueOf != null && valueOf.intValue() == 100) {
                                        i5 = 200;
                                    }
                                    HashMap hashMap = AbstractC3562dP1.b;
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    for (Map.Entry entry : hashMap.entrySet()) {
                                        if (((XO1) entry.getValue()) != xo1) {
                                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                    Iterator it5 = linkedHashMap2.keySet().iterator();
                                    while (it5.hasNext()) {
                                        int intValue = ((Number) it5.next()).intValue();
                                        AbstractC3562dP1.a.remove(Integer.valueOf(intValue));
                                        AbstractC3562dP1.b.remove(Integer.valueOf(intValue));
                                    }
                                    XO1 xo12 = new XO1(System.currentTimeMillis(), i5, J);
                                    AbstractC3562dP1.c = xo12;
                                    Iterator it6 = arrayList4.iterator();
                                    while (it6.hasNext()) {
                                        C3311cP1 c3311cP1 = (C3311cP1) it6.next();
                                        int i9 = c3311cP1.a + i5;
                                        AbstractC3562dP1.a.put(Integer.valueOf(i9), new C3311cP1(i9, c3311cP1.b, c3311cP1.c, c3311cP1.d, c3311cP1.e));
                                        AbstractC3562dP1.b.put(Integer.valueOf(i9), xo12);
                                    }
                                    LinkedHashMap linkedHashMap3 = AbstractC3562dP1.a;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            i4 = i5;
                        } else {
                            LinkedHashMap linkedHashMap4 = AbstractC3562dP1.a;
                            String J2 = mayaAccessibilityService2.J();
                            LinkedHashMap linkedHashMap5 = AbstractC3562dP1.a;
                            synchronized (linkedHashMap5) {
                                try {
                                    linkedHashMap5.clear();
                                    AbstractC3562dP1.b.clear();
                                    XO1 xo13 = new XO1(System.currentTimeMillis(), 0, J2);
                                    AbstractC3562dP1.c = xo13;
                                    Iterator it7 = arrayList4.iterator();
                                    while (it7.hasNext()) {
                                        C3311cP1 c3311cP12 = (C3311cP1) it7.next();
                                        AbstractC3562dP1.a.put(Integer.valueOf(c3311cP12.a), c3311cP12);
                                        AbstractC3562dP1.b.put(Integer.valueOf(c3311cP12.a), xo13);
                                    }
                                    LinkedHashMap linkedHashMap6 = AbstractC3562dP1.a;
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            i4 = 0;
                        }
                        HashMap hashMap2 = new HashMap();
                        Iterator it8 = arrayList5.iterator();
                        while (it8.hasNext()) {
                            C2177Uy c2177Uy4 = (C2177Uy) it8.next();
                            if (!c2177Uy4.c().equals("(no label)")) {
                                String c2 = c2177Uy4.c();
                                Integer num = (Integer) hashMap2.get(c2177Uy4.c());
                                if (num == null) {
                                    num = 0;
                                }
                                hashMap2.put(c2, Integer.valueOf(num.intValue() + 1));
                            }
                        }
                        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                        for (Map.Entry entry2 : hashMap2.entrySet()) {
                            if (((Number) entry2.getValue()).intValue() > 1) {
                                linkedHashMap7.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        Set keySet = linkedHashMap7.keySet();
                        ArrayList arrayList6 = new ArrayList();
                        Iterator it9 = arrayList5.iterator();
                        while (it9.hasNext()) {
                            Object next4 = it9.next();
                            if (((C2177Uy) next4).g) {
                                arrayList6.add(next4);
                            }
                        }
                        Iterator it10 = arrayList6.iterator();
                        if (it10.hasNext()) {
                            next = it10.next();
                            if (it10.hasNext()) {
                                int e3 = ((C2177Uy) next).e.e();
                                do {
                                    Object next5 = it10.next();
                                    int e4 = ((C2177Uy) next5).e.e();
                                    if (e3 < e4) {
                                        next = next5;
                                        e3 = e4;
                                    }
                                } while (it10.hasNext());
                            }
                        } else {
                            next = null;
                        }
                        C2177Uy c2177Uy5 = (C2177Uy) next;
                        if (c2177Uy5 == null || c2177Uy5.c().equals("(no label)")) {
                            c2177Uy = null;
                        } else {
                            ArrayList arrayList7 = new ArrayList();
                            Iterator it11 = arrayList5.iterator();
                            while (it11.hasNext()) {
                                Object next6 = it11.next();
                                C2177Uy c2177Uy6 = (C2177Uy) next6;
                                if (c2177Uy6 != c2177Uy5 && !c2177Uy6.g && c2177Uy6.c().equals("(no label)") && c2177Uy6.d == null) {
                                    C1937Sq c1937Sq = c2177Uy6.e;
                                    int e5 = c1937Sq.e();
                                    C1937Sq c1937Sq2 = c2177Uy5.e;
                                    if (e5 >= c1937Sq2.b && c1937Sq.e() <= c1937Sq2.d + 300 && c1937Sq.d() > c1937Sq2.d()) {
                                        arrayList7.add(next6);
                                    }
                                }
                            }
                            c2177Uy = (C2177Uy) SK.Y(arrayList7, AbstractC6467p03.a(C7002r92.c0, C7002r92.d0));
                        }
                        ArrayList arrayList8 = new ArrayList(UK.t(arrayList5, 10));
                        Iterator it12 = arrayList5.iterator();
                        while (it12.hasNext()) {
                            C2177Uy c2177Uy7 = (C2177Uy) it12.next();
                            StringBuilder sb = new StringBuilder("#");
                            sb.append(c2177Uy7.a + i4);
                            sb.append(" [");
                            ax.getClass();
                            sb.append(c2177Uy7.g ? "input" : c2177Uy7.i ? "switch" : c2177Uy7.f ? "button" : "icon");
                            sb.append("] \"");
                            sb.append(c2177Uy7.c());
                            sb.append('\"');
                            if (c2177Uy7.d != null) {
                                sb.append(" #");
                                sb.append(c2177Uy7.d);
                            }
                            sb.append(" at (");
                            sb.append(c2177Uy7.e.d());
                            sb.append(", ");
                            sb.append(c2177Uy7.e.e());
                            sb.append(')');
                            if (c2177Uy7.i) {
                                sb.append(c2177Uy7.j ? "  [currently ON]" : "  [currently OFF]");
                            }
                            if (!c2177Uy7.h) {
                                sb.append("  (disabled)");
                            }
                            if (keySet.contains(c2177Uy7.c())) {
                                sb.append("  (label repeats — tap it by #N, not by name)");
                            }
                            if (c2177Uy7 == c2177Uy) {
                                sb.append("  ← probably the SEND button");
                            }
                            arrayList8.add(sb.toString());
                        }
                        int size = arrayList.size();
                        ?? obj2 = new Object();
                        obj2.c = arrayList8;
                        obj2.a = size;
                        obj2.b = z4;
                        return new C3341cX(obj2);
                    }
                    c4344gX.Q = this;
                    c4344gX.R = mayaAccessibilityService2;
                    i3 = i;
                    c4344gX.S = i3;
                    z3 = z;
                    c4344gX.T = z3;
                    c4344gX.W = 1;
                    e = e(mayaAccessibilityService2, 2500L, c4344gX);
                    if (e == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ax = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z5 = c4344gX.T;
                    int i10 = c4344gX.S;
                    MayaAccessibilityService mayaAccessibilityService3 = c4344gX.R;
                    AX ax2 = c4344gX.Q;
                    LX2.c(obj);
                    z3 = z5;
                    mayaAccessibilityService2 = mayaAccessibilityService3;
                    e = obj;
                    i3 = i10;
                    ax = ax2;
                }
                z4 = ((Boolean) e).booleanValue();
                C1937Sq K2 = mayaAccessibilityService2.K();
                ArrayList b2 = mayaAccessibilityService2.b();
                HashSet hashSet2 = new HashSet();
                ArrayList arrayList22 = new ArrayList();
                it = b2.iterator();
                while (it.hasNext()) {
                }
                arrayList = new ArrayList(UK.t(arrayList22, 10));
                it2 = arrayList22.iterator();
                int i72 = 0;
                while (it2.hasNext()) {
                }
                if (arrayList.isEmpty()) {
                }
            }
        }
        c4344gX = new C4344gX(this, cs);
        Object obj3 = c4344gX.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c4344gX.W;
        if (i2 != 0) {
        }
        z4 = ((Boolean) e).booleanValue();
        C1937Sq K22 = mayaAccessibilityService2.K();
        ArrayList b22 = mayaAccessibilityService2.b();
        HashSet hashSet22 = new HashSet();
        ArrayList arrayList222 = new ArrayList();
        it = b22.iterator();
        while (it.hasNext()) {
        }
        arrayList = new ArrayList(UK.t(arrayList222, 10));
        it2 = arrayList222.iterator();
        int i722 = 0;
        while (it2.hasNext()) {
        }
        if (arrayList.isEmpty()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(MayaAccessibilityService mayaAccessibilityService, int i, boolean z, CS cs) {
        C4846iX c4846iX;
        int i2;
        UT ut;
        if (cs instanceof C4846iX) {
            c4846iX = (C4846iX) cs;
            int i3 = c4846iX.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c4846iX.S = i3 - Integer.MIN_VALUE;
                C4846iX c4846iX2 = c4846iX;
                Object obj = c4846iX2.Q;
                Object obj2 = EnumC7579tT.N;
                i2 = c4846iX2.S;
                if (i2 != 0) {
                    LX2.c(obj);
                    c4846iX2.S = 1;
                    obj = f(mayaAccessibilityService, i, true, z, c4846iX2);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                C3341cX c3341cX = !(obj instanceof C3341cX) ? (C3341cX) obj : null;
                return (c3341cX == null || (ut = c3341cX.a) == null) ? " read_screen_elements phir se call karo aur naya #id use karo." : AbstractC5894mj.s("\nScreen ki NAYI list neeche hai (naye #id; purane wale ab nahi chalenge) — inhi me se tap_element(id=N) karo, dobara padhne ki zarurat nahi:\n", ut.a());
            }
        }
        c4846iX = new C4846iX(this, cs);
        C4846iX c4846iX22 = c4846iX;
        Object obj3 = c4846iX22.Q;
        Object obj22 = EnumC7579tT.N;
        i2 = c4846iX22.S;
        if (i2 != 0) {
        }
        if (!(obj3 instanceof C3341cX)) {
        }
        if (c3341cX == null) {
            return " read_screen_elements phir se call karo aur naya #id use karo.";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        C5095jX c5095jX;
        int i;
        AX ax;
        MayaAccessibilityService mayaAccessibilityService;
        if (cs instanceof C5095jX) {
            c5095jX = (C5095jX) cs;
            int i2 = c5095jX.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5095jX.U = i2 - Integer.MIN_VALUE;
                Object obj = c5095jX.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5095jX.U;
                if (i != 0) {
                    LX2.c(obj);
                    c5095jX.Q = this;
                    c5095jX.R = interfaceC0543Ff0;
                    c5095jX.U = 1;
                    obj = C3707e.a.a(2500L, c5095jX);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ax = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0543Ff0 = c5095jX.R;
                    ax = c5095jX.Q;
                    LX2.c(obj);
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService != null) {
                    ax.getClass();
                    return p();
                }
                AbstractC3562dP1.b();
                if (((Boolean) interfaceC0543Ff0.l(mayaAccessibilityService)).booleanValue()) {
                    return AbstractC8195vw.s("success", "message", "Done.", true);
                }
                JSONObject s = AbstractC8195vw.s("success", "message", "Phone ne ye navigation (home/back/recents) nahi li — kuch NAHI hua.", false);
                if (AbstractC2396Xa2.p("error")) {
                    return s;
                }
                s.put("_reason", "error");
                return s;
            }
        }
        c5095jX = new C5095jX(this, cs);
        Object obj2 = c5095jX.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5095jX.U;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj2;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(String str, CS cs) {
        C5346kX c5346kX;
        int i;
        AX ax;
        String str2;
        AX ax2;
        Object obj;
        JSONObject s;
        Object a;
        String str3;
        String str4;
        MayaAccessibilityService mayaAccessibilityService;
        String str5;
        String str6 = str;
        if (cs instanceof C5346kX) {
            c5346kX = (C5346kX) cs;
            int i2 = c5346kX.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5346kX.W = i2 - Integer.MIN_VALUE;
                Object obj2 = c5346kX.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5346kX.W;
                if (i != 0) {
                    LX2.c(obj2);
                    C8356wZ2 c8356wZ2 = GF.c;
                    c5346kX.Q = this;
                    c5346kX.R = str6;
                    c5346kX.W = 1;
                    obj2 = c8356wZ2.p(c5346kX, this.a, str6);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ax = this;
                } else if (i == 1) {
                    str6 = c5346kX.R;
                    ax = (AX) c5346kX.Q;
                    LX2.c(obj2);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            str4 = (String) c5346kX.Q;
                            LX2.c(obj2);
                            s = (JSONObject) obj2;
                            str5 = str4.equals("com.android.vending") ? " Agar user ko koi app INSTALL ya download karna hai to yahan khud search/type/tap MAT karo: run_tool(tool=\"install_app\", args_json='{\"name\": \"<app ka naam>\"}') ek hi call me sahi app dhoondh ke Install dabata hai aur phone pe check karta hai." : "";
                            if (str5.length() > 0 && s.optBoolean("success")) {
                                s.put("message", s.optString("message") + str5);
                            }
                            return s;
                        }
                        str4 = c5346kX.T;
                        obj = c5346kX.S;
                        str3 = c5346kX.R;
                        ax2 = (AX) c5346kX.Q;
                        LX2.c(obj2);
                        mayaAccessibilityService = (MayaAccessibilityService) obj2;
                        if (!TX2.b(mayaAccessibilityService == null ? mayaAccessibilityService.k() : null, str4)) {
                            return AbstractC8195vw.s("success", "message", AbstractC3830eU.j(((C0238Ch) obj).a.b, " pehle se hi khula hai — isi screen pe kaam karo, dobara khol nahi raha.", str4.equals("com.android.vending") ? " Agar user ko koi app INSTALL ya download karna hai to yahan khud search/type/tap MAT karo: run_tool(tool=\"install_app\", args_json='{\"name\": \"<app ka naam>\"}') ek hi call me sahi app dhoondh ke Install dabata hai aur phone pe check karta hai." : ""), true);
                        }
                        String str7 = ((C0238Ch) obj).a.b;
                        c5346kX.Q = str4;
                        c5346kX.R = null;
                        c5346kX.S = null;
                        c5346kX.T = null;
                        c5346kX.W = 4;
                        obj2 = ax2.k(str7, str4, str3, c5346kX);
                        if (obj2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        s = (JSONObject) obj2;
                        if (str4.equals("com.android.vending")) {
                        }
                        if (str5.length() > 0) {
                            s.put("message", s.optString("message") + str5);
                        }
                        return s;
                    }
                    str6 = c5346kX.R;
                    ax = (AX) c5346kX.Q;
                    LX2.c(obj2);
                    ax2 = ax;
                    obj = (AbstractC0550Fh) obj2;
                    if (obj instanceof C0238Ch) {
                        if (obj instanceof C0134Bh) {
                            s = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(AbstractC8195vw.o("'", str6, "' pe ek se zyada app fit ho rahe hain: ", SK.R(((C0134Bh) obj).a, ", ", null, null, C2085Ub.b0, 30), ". User se pucho ki kaunsa wala chahiye. Jawab milte hi remember_app_name(spoken_name=\""), str6, "\", app=\"<jo unhone chuna>\") chalao — phir se poochna nahi padega — aur uske baad app khol do."), false);
                            if (!AbstractC2396Xa2.p("ambiguous")) {
                                s.put("_reason", "ambiguous");
                            }
                        } else {
                            if (!(obj instanceof C0446Eh)) {
                                throw new RuntimeException();
                            }
                            s = AbstractC8195vw.s("success", "message", LT2.j(str6, ((C0446Eh) obj).a), false);
                            if (!AbstractC2396Xa2.p("not_found")) {
                                s.put("_reason", "not_found");
                            }
                        }
                        return s;
                    }
                    String str8 = ((C0238Ch) obj).a.a;
                    c5346kX.Q = ax2;
                    c5346kX.R = str6;
                    c5346kX.S = (C0238Ch) obj;
                    c5346kX.T = str8;
                    c5346kX.W = 3;
                    ax2.getClass();
                    a = C3707e.a.a(2500L, c5346kX);
                    if (a == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str3 = str6;
                    str4 = str8;
                    obj2 = a;
                    mayaAccessibilityService = (MayaAccessibilityService) obj2;
                    if (!TX2.b(mayaAccessibilityService == null ? mayaAccessibilityService.k() : null, str4)) {
                    }
                }
                str2 = (String) obj2;
                if (str2 == null) {
                    return AbstractC8195vw.s("success", "message", str2, true);
                }
                AbstractC3562dP1.b();
                C2876ag q = C2876ag.i.q(ax.a);
                c5346kX.Q = ax;
                c5346kX.R = str6;
                c5346kX.W = 2;
                obj2 = q.f(str6, c5346kX);
                if (obj2 == enumC7579tT) {
                    return enumC7579tT;
                }
                ax2 = ax;
                obj = (AbstractC0550Fh) obj2;
                if (obj instanceof C0238Ch) {
                }
            }
        }
        c5346kX = new C5346kX(this, cs);
        Object obj22 = c5346kX.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5346kX.W;
        if (i != 0) {
        }
        str2 = (String) obj22;
        if (str2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(String str, String str2, String str3, CS cs) {
        C5596lX c5596lX;
        int i;
        if (cs instanceof C5596lX) {
            c5596lX = (C5596lX) cs;
            int i2 = c5596lX.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5596lX.T = i2 - Integer.MIN_VALUE;
                Object obj = c5596lX.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5596lX.T;
                if (i != 0) {
                    LX2.c(obj);
                    C6382og c6382og = C6382og.a;
                    c5596lX.Q = str;
                    c5596lX.T = 1;
                    obj = c6382og.b(this.a, str2, str3, c5596lX);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c5596lX.Q;
                    LX2.c(obj);
                }
                return BT2.b((AbstractC5632lg) obj, str);
            }
        }
        c5596lX = new C5596lX(this, cs);
        Object obj2 = c5596lX.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5596lX.T;
        if (i != 0) {
        }
        return BT2.b((AbstractC5632lg) obj2, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* JADX WARN: Type inference failed for: r3v16, types: [RK1] */
    /* JADX WARN: Type inference failed for: r3v5, types: [RK1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(CS cs) {
        C5846mX c5846mX;
        int i;
        AX ax;
        MayaAccessibilityService mayaAccessibilityService;
        MayaAccessibilityService mayaAccessibilityService2;
        AX ax2;
        InterfaceC3592dX interfaceC3592dX;
        String rk1;
        String rk12;
        String str;
        if (cs instanceof C5846mX) {
            c5846mX = (C5846mX) cs;
            int i2 = c5846mX.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5846mX.U = i2 - Integer.MIN_VALUE;
                C5846mX c5846mX2 = c5846mX;
                Object obj = c5846mX2.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5846mX2.U;
                if (i != 0) {
                    LX2.c(obj);
                    c5846mX2.Q = this;
                    c5846mX2.U = 1;
                    obj = C3707e.a.a(2500L, c5846mX2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ax = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mayaAccessibilityService2 = c5846mX2.R;
                        ax2 = c5846mX2.Q;
                        LX2.c(obj);
                        interfaceC3592dX = (InterfaceC3592dX) obj;
                        if (!TX2.b(interfaceC3592dX, C3091bX.a)) {
                            AbstractC3562dP1.b();
                            int X = MayaAccessibilityService.X(mayaAccessibilityService2);
                            if (!(1 <= X && X < 4)) {
                                JSONObject s = AbstractC8195vw.s("success", "message", "Is screen pe tap ya type karne layak koi button/field nahi mila (game, video, camera ya aisa app jo apne buttons ke naam nahi batata). Kuch tap NAHI hua. Screen dekhni ho to start_screen_share se dekho; user ke liye ek line: \"Is screen pe mujhe koi button nahi dikh raha, screen share kar do to dekh ke bataungi.\"", false);
                                if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                    s.put("_reason", "nothing_to_do");
                                }
                                return s;
                            }
                            String J = mayaAccessibilityService2.J();
                            if (J != null) {
                                try {
                                    rk12 = ax2.a.getPackageManager().getApplicationLabel(ax2.a.getPackageManager().getApplicationInfo(J, 0)).toString();
                                } catch (Throwable th) {
                                    rk12 = new RK1(th);
                                }
                                r8 = rk12 instanceof RK1 ? null : rk12;
                            }
                            File file = W5.a;
                            W5.c("SCREEN elements opaque tree=" + X + " pkg=" + J);
                            boolean a = mayaAccessibilityService2.s().a();
                            if (r8 == null || (str = r8.concat(" ka ")) == null) {
                                str = "Is app ka ";
                            }
                            JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC3637di0.l(str, X, "ye page apne buttons/fields accessibility ko nahi dikhata (poori tree me sirf ", " node), isliye yahan koi #id nahi milega - read_screen_elements dobara karna bekaar hai. Kuch tap NAHI hua. ", AbstractC1815Rl1.g("Kaam phir bhi hota hai: (1) screen DEKHO - screen share chalu ho to uska taaza frame, warna start_screen_share; (2) jo button/field dikhe us pe tap_coordinates(x, y, space='image'); ", a ? "(3) likhna ho to field pe tap karke keyboard khulne do, phir type_text - wo keyboard wale field me seedha likh deti hai. " : "(3) is phone pe chhupe field me type nahi hota: likhna ho to write_clipboard se text copy karo aur user se field pe Paste karwao. ", "User ko 'kuch nahi dikh raha' ya 'button nahi mila' MAT bolo.")), false);
                            if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                s2.put("_reason", "nothing_to_do");
                            }
                            return s2;
                        }
                        if (TX2.b(interfaceC3592dX, C3091bX.b)) {
                            AbstractC3562dP1.b();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("success", false);
                            jSONObject.put("message", "Screen padh nahi paayi — padhte-padhte screen badal gayi. Ek second ruk ke read_screen_elements dobara karo.");
                            if (!AbstractC2396Xa2.p("error")) {
                                jSONObject.put("_reason", "error");
                            }
                            return jSONObject;
                        }
                        if (!(interfaceC3592dX instanceof C3341cX)) {
                            throw new RuntimeException();
                        }
                        UT ut = ((C3341cX) interfaceC3592dX).a;
                        C1937Sq K = mayaAccessibilityService2.K();
                        String str2 = ut.b ? "" : "WARNING: the screen was still changing when this was read, so it may describe the PREVIOUS screen. If what you expected isn't listed, call read_screen_elements again before tapping anything.\n";
                        String J2 = mayaAccessibilityService2.J();
                        if (J2 != null) {
                            try {
                                rk1 = ax2.a.getPackageManager().getApplicationLabel(ax2.a.getPackageManager().getApplicationInfo(J2, 0)).toString();
                            } catch (Throwable th2) {
                                rk1 = new RK1(th2);
                            }
                            String str3 = rk1 instanceof RK1 ? null : rk1;
                            if (str3 == null) {
                                str3 = J2;
                            }
                            r8 = AT0.i("App in front: ", str3, " (", J2, "). ");
                        }
                        if (r8 == null) {
                            r8 = "";
                        }
                        int g = K.g();
                        int f = K.f();
                        StringBuilder sb = new StringBuilder();
                        sb.append(str2);
                        sb.append(r8);
                        sb.append("Screen ");
                        sb.append(g);
                        sb.append("x");
                        String m = AbstractC5894mj.m(sb, f, "px. Tap any of these with tap_element(id=N) — that is exact. Actionable elements:");
                        List list = (List) ut.c;
                        int size = list.size();
                        int i3 = ut.a;
                        return AbstractC8195vw.s("success", "message", AbstractC2628Zg2.l(m, "\n", SK.R((List) ut.c, "\n", null, null, null, 62), size < i3 ? AbstractC5894mj.i("\n(", i3 - list.size(), " less useful elements not shown — scroll or ask again if what you need is missing.)") : ""), true);
                    }
                    AX ax3 = c5846mX2.Q;
                    LX2.c(obj);
                    ax = ax3;
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService != null) {
                    ax.getClass();
                    return p();
                }
                c5846mX2.Q = ax;
                c5846mX2.R = mayaAccessibilityService;
                c5846mX2.U = 2;
                Object f2 = ax.f(mayaAccessibilityService, 60, false, true, c5846mX2);
                if (f2 == enumC7579tT) {
                    return enumC7579tT;
                }
                mayaAccessibilityService2 = mayaAccessibilityService;
                obj = f2;
                ax2 = ax;
                interfaceC3592dX = (InterfaceC3592dX) obj;
                if (!TX2.b(interfaceC3592dX, C3091bX.a)) {
                }
            }
        }
        c5846mX = new C5846mX(this, cs);
        C5846mX c5846mX22 = c5846mX;
        Object obj2 = c5846mX22.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5846mX22.U;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj2;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(String str, CS cs) {
        C6346oX c6346oX;
        int i;
        String str2;
        Object a;
        AX ax;
        MayaAccessibilityService mayaAccessibilityService;
        int i2;
        String str3;
        int C;
        if (cs instanceof C6346oX) {
            c6346oX = (C6346oX) cs;
            int i3 = c6346oX.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c6346oX.V = i3 - Integer.MIN_VALUE;
                Object obj = c6346oX.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6346oX.V;
                if (i != 0) {
                    LX2.c(obj);
                    c6346oX.Q = this;
                    str2 = str;
                    c6346oX.R = str2;
                    c6346oX.V = 1;
                    a = C3707e.a.a(2500L, c6346oX);
                    if (a == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ax = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i2 = c6346oX.S;
                        str3 = (String) c6346oX.Q;
                        LX2.c(obj);
                        C5331kT0 c5331kT0 = (C5331kT0) obj;
                        File file = W5.a;
                        StringBuilder o = AbstractC8195vw.o("SCREEN scroll dir=", str3, " target=", c5331kT0.c, " how=");
                        o.append(c5331kT0.b);
                        o.append(" move=");
                        int i4 = c5331kT0.a;
                        o.append(IB0.q(i4));
                        W5.c(o.toString());
                        C = AbstractC8195vw.C(i4);
                        if (C != 0) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Scrolled ", str3, " — the screen now shows different content. Read it again before acting."), true);
                        }
                        if (C == 1) {
                            JSONObject s = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(AbstractC8195vw.o("Cannot scroll ", str3, " any further: this list is already at its ", i2 != 0 ? "end" : "start", ". What you are looking for is not further "), str3, " here."), false);
                            if (AbstractC2396Xa2.p("nothing_to_do")) {
                                return s;
                            }
                            s.put("_reason", "nothing_to_do");
                            return s;
                        }
                        if (C != 2) {
                            throw new RuntimeException();
                        }
                        JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Scrolled ", str3, " but nothing on screen moved — this is probably the end of the list, or this screen does not scroll that way. Do not keep scrolling; read the screen again."), false);
                        if (AbstractC2396Xa2.p("nothing_to_do")) {
                            return s2;
                        }
                        s2.put("_reason", "nothing_to_do");
                        return s2;
                    }
                    String str4 = c6346oX.R;
                    ax = (AX) c6346oX.Q;
                    LX2.c(obj);
                    a = obj;
                    str2 = str4;
                }
                mayaAccessibilityService = (MayaAccessibilityService) a;
                if (mayaAccessibilityService != 0) {
                    ax.getClass();
                    return p();
                }
                String lowerCase = str2.toLowerCase(Locale.ROOT);
                boolean z = lowerCase.equals("left") || lowerCase.equals("right");
                ?? r15 = (lowerCase.equals("down") || lowerCase.equals("right")) ? 1 : 0;
                if (!TK.m("up", "down", "left", "right").contains(lowerCase)) {
                    JSONObject s3 = AbstractC8195vw.s("success", "message", "Direction must be up, down, left or right.", false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s3.put("_reason", "needs_input");
                    }
                    return s3;
                }
                c6346oX.Q = lowerCase;
                c6346oX.R = null;
                c6346oX.S = r15;
                c6346oX.V = 2;
                MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
                Object O = mayaAccessibilityService.O(r15, z, null, c6346oX);
                if (O == enumC7579tT) {
                    return enumC7579tT;
                }
                i2 = r15;
                str3 = lowerCase;
                obj = O;
                C5331kT0 c5331kT02 = (C5331kT0) obj;
                File file2 = W5.a;
                StringBuilder o2 = AbstractC8195vw.o("SCREEN scroll dir=", str3, " target=", c5331kT02.c, " how=");
                o2.append(c5331kT02.b);
                o2.append(" move=");
                int i42 = c5331kT02.a;
                o2.append(IB0.q(i42));
                W5.c(o2.toString());
                C = AbstractC8195vw.C(i42);
                if (C != 0) {
                }
            }
        }
        c6346oX = new C6346oX(this, cs);
        Object obj2 = c6346oX.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6346oX.V;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) a;
        if (mayaAccessibilityService != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /* JADX WARN: Type inference failed for: r3v21, types: [int] */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.getmaya.android.automation.MayaAccessibilityService] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x01f6 -> B:15:0x01fd). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(String str, String str2, CS cs) {
        C6096nX c6096nX;
        int i;
        String lowerCase;
        Object a;
        AX ax;
        ?? r3;
        String str3;
        boolean z;
        int i2;
        int i3;
        int i4;
        String str4;
        int i5;
        String str5;
        int i6;
        int i7;
        String str6;
        int i8;
        MayaAccessibilityService mayaAccessibilityService;
        int i9;
        String str7;
        MayaAccessibilityService mayaAccessibilityService2;
        int i10;
        String str8 = str;
        if (cs instanceof C6096nX) {
            c6096nX = (C6096nX) cs;
            int i11 = c6096nX.Z;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6096nX.Z = i11 - Integer.MIN_VALUE;
                Object obj = c6096nX.X;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6096nX.Z;
                String str9 = "end";
                if (i != 0) {
                    LX2.c(obj);
                    lowerCase = AbstractC1564Pa2.s0(str2).toString().toLowerCase(Locale.ROOT);
                    if (lowerCase.equals("page") || lowerCase.length() == 0) {
                        c6096nX.Z = 1;
                        obj = m(str8, c6096nX);
                        return obj == enumC7579tT ? enumC7579tT : obj;
                    }
                    c6096nX.Q = this;
                    c6096nX.R = str8;
                    c6096nX.S = lowerCase;
                    c6096nX.Z = 2;
                    a = C3707e.a.a(2500L, c6096nX);
                    if (a == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ax = this;
                    r3 = (MayaAccessibilityService) a;
                    if (r3 != 0) {
                    }
                } else {
                    if (i == 1) {
                        LX2.c(obj);
                    }
                    if (i == 2) {
                        String str10 = c6096nX.S;
                        String str11 = (String) c6096nX.R;
                        ax = (AX) c6096nX.Q;
                        LX2.c(obj);
                        lowerCase = str10;
                        str8 = str11;
                        a = obj;
                        r3 = (MayaAccessibilityService) a;
                        if (r3 != 0) {
                            ax.getClass();
                            return p();
                        }
                        String lowerCase2 = str8.toLowerCase(Locale.ROOT);
                        str3 = "start";
                        if (!TK.m("up", "down", "left", "right").contains(lowerCase2)) {
                            JSONObject s = AbstractC8195vw.s("success", "message", "Direction must be up, down, left or right.", false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s.put("_reason", "needs_input");
                            }
                            return s;
                        }
                        z = lowerCase2.equals("left") || lowerCase2.equals("right");
                        ?? r9 = (lowerCase2.equals("down") || lowerCase2.equals("right")) ? 1 : 0;
                        if (TX2.b(lowerCase, "small")) {
                            Float f = new Float(0.28f);
                            c6096nX.Q = lowerCase2;
                            c6096nX.R = null;
                            c6096nX.S = null;
                            c6096nX.T = r9;
                            c6096nX.Z = 3;
                            obj = r3.O(r9, z, f, c6096nX);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            str5 = lowerCase2;
                            i6 = r9;
                            C5331kT0 c5331kT0 = (C5331kT0) obj;
                            File file = W5.a;
                            StringBuilder o = AbstractC8195vw.o("SCREEN scroll dir=", str5, " amount=small target=", c5331kT0.c, " move=");
                            i7 = c5331kT0.a;
                            o.append(IB0.q(i7));
                            W5.c(o.toString());
                            if (i7 != 1) {
                            }
                        } else {
                            int hashCode = lowerCase.hashCode();
                            i2 = (hashCode == -1383228885 ? lowerCase.equals("bottom") : hashCode == 100571 ? lowerCase.equals("end") : hashCode == 115029 && lowerCase.equals("top")) ? 25 : 3;
                            i3 = r9;
                            i4 = 1;
                            str4 = lowerCase2;
                            i5 = 0;
                            mayaAccessibilityService = r3;
                        }
                    } else {
                        if (i == 3) {
                            i6 = c6096nX.T;
                            str5 = (String) c6096nX.Q;
                            LX2.c(obj);
                            str3 = "start";
                            C5331kT0 c5331kT02 = (C5331kT0) obj;
                            File file2 = W5.a;
                            StringBuilder o2 = AbstractC8195vw.o("SCREEN scroll dir=", str5, " amount=small target=", c5331kT02.c, " move=");
                            i7 = c5331kT02.a;
                            o2.append(IB0.q(i7));
                            W5.c(o2.toString());
                            if (i7 != 1) {
                                return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Thoda sa scroll kiya (", str5, ")."), true);
                            }
                            JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Aur scroll nahi hua — shayad list ka ", i6 != 0 ? "end" : str3, " hai."), false);
                            if (AbstractC2396Xa2.p("nothing_to_do")) {
                                return s2;
                            }
                            s2.put("_reason", "nothing_to_do");
                            return s2;
                        }
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i12 = c6096nX.W;
                        int i13 = c6096nX.V;
                        i3 = c6096nX.U;
                        ?? r32 = c6096nX.T;
                        String str12 = c6096nX.S;
                        i9 = i12;
                        MayaAccessibilityService mayaAccessibilityService3 = (MayaAccessibilityService) c6096nX.R;
                        String str13 = (String) c6096nX.Q;
                        LX2.c(obj);
                        str7 = str13;
                        str3 = "start";
                        str6 = "end";
                        str4 = str12;
                        i2 = i13;
                        z = r32;
                        mayaAccessibilityService2 = mayaAccessibilityService3;
                        i10 = ((C5331kT0) obj).a;
                        if (i10 == 1) {
                            i5 = i9;
                            lowerCase = str7;
                            i8 = i10;
                            File file3 = W5.a;
                            String lowerCase3 = IB0.n(i8).toLowerCase(Locale.ROOT);
                            StringBuilder o3 = AbstractC8195vw.o("SCREEN scroll dir=", str4, " amount=", lowerCase, " pages=");
                            o3.append(i5);
                            o3.append(" end=");
                            o3.append(lowerCase3);
                            W5.c(o3.toString());
                            boolean z2 = i8 == 1;
                            if (i5 != 0) {
                                JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Scroll nahi hua — list pehle se ", i3 != 0 ? str6 : str3, " pe hai."), false);
                                if (AbstractC2396Xa2.p("nothing_to_do")) {
                                    return s3;
                                }
                                s3.put("_reason", "nothing_to_do");
                                return s3;
                            }
                            if (!z2) {
                                return AbstractC8195vw.s("success", "message", i5 + " page scroll kiya (" + str4 + "), list abhi aur hai. Screen dobara padho.", true);
                            }
                            return AbstractC8195vw.s("success", "message", i5 + " page scroll karke " + (i3 != 0 ? "neeche end" : "upar shuru") + " tak pahunch gayi. Screen dobara padho.", true);
                        }
                        i5 = i9 + 1;
                        str9 = str6;
                        i4 = i10;
                        lowerCase = str7;
                        mayaAccessibilityService = mayaAccessibilityService2;
                    }
                }
                if (i5 >= i2) {
                    str6 = str9;
                    boolean z3 = i3 != 0;
                    boolean z4 = z;
                    c6096nX.Q = lowerCase;
                    c6096nX.R = mayaAccessibilityService;
                    c6096nX.S = str4;
                    c6096nX.T = z ? 1 : 0;
                    c6096nX.U = i3;
                    c6096nX.V = i2;
                    c6096nX.W = i5;
                    int i14 = i5;
                    c6096nX.Z = 4;
                    MayaAccessibilityService mayaAccessibilityService4 = MayaAccessibilityService.U;
                    Object O = mayaAccessibilityService.O(z3, z4, null, c6096nX);
                    if (O == enumC7579tT) {
                        return enumC7579tT;
                    }
                    i9 = i14;
                    String str14 = lowerCase;
                    obj = O;
                    str7 = str14;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    i10 = ((C5331kT0) obj).a;
                    if (i10 == 1) {
                    }
                } else {
                    str6 = str9;
                    i8 = i4;
                    File file32 = W5.a;
                    String lowerCase32 = IB0.n(i8).toLowerCase(Locale.ROOT);
                    StringBuilder o32 = AbstractC8195vw.o("SCREEN scroll dir=", str4, " amount=", lowerCase, " pages=");
                    o32.append(i5);
                    o32.append(" end=");
                    o32.append(lowerCase32);
                    W5.c(o32.toString());
                    if (i8 == 1) {
                    }
                    if (i5 != 0) {
                    }
                }
            }
        }
        c6096nX = new C6096nX(this, cs);
        Object obj2 = c6096nX.X;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6096nX.Z;
        String str92 = "end";
        if (i != 0) {
        }
        if (i5 >= i2) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x018c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x01f0 -> B:31:0x01f7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(int i, CS cs, String str, String str2) {
        C6596pX c6596pX;
        int i2;
        String str3;
        Object a;
        AX ax;
        String str4;
        int i3;
        MayaAccessibilityService mayaAccessibilityService;
        String obj;
        String lowerCase;
        int l;
        String c;
        String str5;
        int i4;
        AX ax2;
        String str6;
        int i5;
        String str7;
        C6596pX c6596pX2;
        boolean x;
        C3341cX c3341cX;
        int i6;
        List list;
        String g;
        int i7;
        String str8;
        String str9;
        String str10;
        MayaAccessibilityService mayaAccessibilityService2;
        int i8;
        String str11;
        int i9;
        if (cs instanceof C6596pX) {
            c6596pX = (C6596pX) cs;
            int i10 = c6596pX.a0;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6596pX.a0 = i10 - Integer.MIN_VALUE;
                Object obj2 = c6596pX.Y;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c6596pX.a0;
                String str12 = "_reason";
                if (i2 != 0) {
                    LX2.c(obj2);
                    c6596pX.Q = this;
                    str3 = str;
                    c6596pX.R = str3;
                    c6596pX.S = str2;
                    c6596pX.W = i;
                    c6596pX.a0 = 1;
                    a = C3707e.a.a(2500L, c6596pX);
                    if (a == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ax = this;
                    str4 = str2;
                    i3 = i;
                } else if (i2 == 1) {
                    i3 = c6596pX.W;
                    str4 = c6596pX.S;
                    String str13 = (String) c6596pX.R;
                    ax = (AX) c6596pX.Q;
                    LX2.c(obj2);
                    a = obj2;
                    str3 = str13;
                } else if (i2 == 2) {
                    int i11 = c6596pX.X;
                    int i12 = c6596pX.W;
                    String str14 = c6596pX.V;
                    String str15 = c6596pX.U;
                    String str16 = c6596pX.T;
                    str8 = c6596pX.S;
                    MayaAccessibilityService mayaAccessibilityService3 = (MayaAccessibilityService) c6596pX.R;
                    AX ax3 = (AX) c6596pX.Q;
                    LX2.c(obj2);
                    str11 = str16;
                    str6 = "_reason";
                    str9 = str14;
                    str10 = str15;
                    ax = ax3;
                    i8 = i11;
                    i7 = i12;
                    mayaAccessibilityService2 = mayaAccessibilityService3;
                    i5 = i8 + 1;
                    i9 = ((C5331kT0) obj2).a;
                    if (i9 == 1) {
                    }
                } else {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i6 = c6596pX.W;
                        list = (List) c6596pX.R;
                        str7 = (String) c6596pX.Q;
                        LX2.c(obj2);
                        c3341cX = null;
                        C3341cX c3341cX2 = !(obj2 instanceof C3341cX) ? (C3341cX) obj2 : c3341cX;
                        UT ut = c3341cX2 == null ? c3341cX2.a : c3341cX;
                        String s = ((list.isEmpty() ^ true) || ut == 0) ? "" : AbstractC5894mj.s("\nYe ab screen pe hai; tap karna ho to is list ka #id use karo:\n", ut.a());
                        StringBuilder q = AbstractC5894mj.q("'", i6, str7, "' screen pe aa gaya (", " scroll).");
                        q.append(s);
                        return AbstractC8195vw.s("success", "message", q.toString(), true);
                    }
                    int i13 = c6596pX.X;
                    int i14 = c6596pX.W;
                    String str17 = c6596pX.V;
                    String str18 = c6596pX.U;
                    String str19 = c6596pX.T;
                    String str20 = c6596pX.S;
                    MayaAccessibilityService mayaAccessibilityService4 = (MayaAccessibilityService) c6596pX.R;
                    AX ax4 = (AX) c6596pX.Q;
                    LX2.c(obj2);
                    obj = str20;
                    str6 = "_reason";
                    ax = ax4;
                    l = i14;
                    str5 = str17;
                    c = str18;
                    mayaAccessibilityService = mayaAccessibilityService4;
                    lowerCase = str19;
                    i4 = i13;
                    str12 = str6;
                    str6 = str12;
                    if (!AbstractC1564Pa2.x(AbstractC5543lJ2.c(mayaAccessibilityService.F().a), c, false) || i4 >= l) {
                        c6596pX2 = c6596pX;
                        ax2 = ax;
                        i5 = i4;
                        str7 = obj;
                        x = AbstractC1564Pa2.x(AbstractC5543lJ2.c(mayaAccessibilityService.F().a), c, false);
                        File file = W5.a;
                        String str21 = !x ? "found" : str5;
                        StringBuilder q2 = AbstractC5894mj.q("SCREEN scroll_to dir=", i5, lowerCase, " scrolls=", " found=");
                        q2.append(x);
                        q2.append(" end=");
                        q2.append(str21);
                        W5.c(q2.toString());
                        if (x) {
                            if (TX2.b(str5, "limit")) {
                                g = i5 + " baar scroll kiya, '" + str7 + "' nahi dikha (list abhi aur hai). Aur dhoondhna ho to dobara bolo.";
                            } else {
                                g = AbstractC6454oy.g(AbstractC5894mj.q("List ke ", i5, TX2.b(lowerCase, "down") ? "end" : "start", " tak scroll kiya (", " baar) — '"), str7, "' is screen pe kahin nahi hai.");
                            }
                            JSONObject s2 = AbstractC8195vw.s("success", "message", g, false);
                            if (!AbstractC2396Xa2.p("not_found")) {
                                s2.put(str6, "not_found");
                            }
                            return s2;
                        }
                        ArrayList z = mayaAccessibilityService.z(str7);
                        c6596pX2.Q = str7;
                        c6596pX2.R = z;
                        c3341cX = null;
                        c6596pX2.S = null;
                        c6596pX2.T = null;
                        c6596pX2.U = null;
                        c6596pX2.V = null;
                        c6596pX2.W = i5;
                        c6596pX2.a0 = 4;
                        Object f = ax2.f(mayaAccessibilityService, 20, true, false, c6596pX2);
                        if (f == enumC7579tT) {
                            return enumC7579tT;
                        }
                        i6 = i5;
                        list = z;
                        obj2 = f;
                        if (!(obj2 instanceof C3341cX)) {
                        }
                        if (c3341cX2 == null) {
                        }
                        if (list.isEmpty() ^ true) {
                        }
                        StringBuilder q3 = AbstractC5894mj.q("'", i6, str7, "' screen pe aa gaya (", " scroll).");
                        q3.append(s);
                        return AbstractC8195vw.s("success", "message", q3.toString(), true);
                    }
                    boolean b = TX2.b(lowerCase, "down");
                    c6596pX.Q = ax;
                    c6596pX.R = mayaAccessibilityService;
                    c6596pX.S = obj;
                    c6596pX.T = lowerCase;
                    c6596pX.U = c;
                    c6596pX.V = str5;
                    c6596pX.W = l;
                    c6596pX.X = i4;
                    c6596pX.a0 = 2;
                    String str22 = obj;
                    Object O = mayaAccessibilityService.O(b, false, null, c6596pX);
                    if (O == enumC7579tT) {
                        return enumC7579tT;
                    }
                    obj2 = O;
                    str11 = lowerCase;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    str10 = c;
                    str9 = str5;
                    i7 = l;
                    i8 = i4;
                    str8 = str22;
                    i5 = i8 + 1;
                    i9 = ((C5331kT0) obj2).a;
                    if (i9 == 1) {
                        str5 = IB0.n(i9).toLowerCase(Locale.ROOT);
                        c = str10;
                        ax2 = ax;
                        mayaAccessibilityService = mayaAccessibilityService2;
                        lowerCase = str11;
                        c6596pX2 = c6596pX;
                        str7 = str8;
                        x = AbstractC1564Pa2.x(AbstractC5543lJ2.c(mayaAccessibilityService.F().a), c, false);
                        File file2 = W5.a;
                        if (!x) {
                        }
                        StringBuilder q22 = AbstractC5894mj.q("SCREEN scroll_to dir=", i5, lowerCase, " scrolls=", " found=");
                        q22.append(x);
                        q22.append(" end=");
                        q22.append(str21);
                        W5.c(q22.toString());
                        if (x) {
                        }
                    } else {
                        c6596pX.Q = ax;
                        c6596pX.R = mayaAccessibilityService2;
                        c6596pX.S = str8;
                        c6596pX.T = str11;
                        c6596pX.U = str10;
                        c6596pX.V = str9;
                        c6596pX.W = i7;
                        c6596pX.X = i5;
                        c6596pX.a0 = 3;
                        String str23 = str11;
                        if (ax.e(mayaAccessibilityService2, 700L, c6596pX) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        obj = str8;
                        i4 = i5;
                        l = i7;
                        str5 = str9;
                        c = str10;
                        mayaAccessibilityService = mayaAccessibilityService2;
                        lowerCase = str23;
                        str12 = str6;
                        str6 = str12;
                        if (AbstractC1564Pa2.x(AbstractC5543lJ2.c(mayaAccessibilityService.F().a), c, false)) {
                        }
                        c6596pX2 = c6596pX;
                        ax2 = ax;
                        i5 = i4;
                        str7 = obj;
                        x = AbstractC1564Pa2.x(AbstractC5543lJ2.c(mayaAccessibilityService.F().a), c, false);
                        File file22 = W5.a;
                        if (!x) {
                        }
                        StringBuilder q222 = AbstractC5894mj.q("SCREEN scroll_to dir=", i5, lowerCase, " scrolls=", " found=");
                        q222.append(x);
                        q222.append(" end=");
                        q222.append(str21);
                        W5.c(q222.toString());
                        if (x) {
                        }
                    }
                }
                mayaAccessibilityService = (MayaAccessibilityService) a;
                if (mayaAccessibilityService != null) {
                    ax.getClass();
                    return p();
                }
                obj = AbstractC1564Pa2.s0(str3).toString();
                if (obj.length() == 0) {
                    JSONObject s3 = AbstractC8195vw.s("success", "message", "scroll_to ko text chahiye: kya dhoondhna hai?", false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s3.put("_reason", "needs_input");
                    }
                    return s3;
                }
                lowerCase = AbstractC1564Pa2.s0(str4).toString().toLowerCase(Locale.ROOT);
                if (lowerCase.length() == 0) {
                    lowerCase = "down";
                }
                if (!lowerCase.equals("down") && !lowerCase.equals("up")) {
                    JSONObject s4 = AbstractC8195vw.s("success", "message", "direction down ya up ho.", false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s4.put("_reason", "needs_input");
                    }
                    return s4;
                }
                C3700dy0 c3700dy0 = ax.c;
                c3700dy0.getClass();
                C3707e c3707e = C3707e.a;
                MayaAccessibilityService mayaAccessibilityService5 = MayaAccessibilityService.U;
                MayaAccessibilityService mayaAccessibilityService6 = MayaAccessibilityService.U;
                C3776eG1 r = mayaAccessibilityService6 != null ? c3700dy0.r(mayaAccessibilityService6) : null;
                if (r != null && AbstractC1031Jx0.g(AbstractC1031Jx0.j(r))) {
                    JSONObject s5 = AbstractC8195vw.s("success", "message", "Ye reel hai — yahan scroll karne se agli video aati hai, list aage nahi badhti. scroll_to nahi chalaya.", false);
                    if (!AbstractC2396Xa2.p("nothing_to_do")) {
                        s5.put("_reason", "nothing_to_do");
                    }
                    return s5;
                }
                l = BU2.l(i3, 1, 30);
                c = AbstractC5543lJ2.c(obj);
                str5 = "limit";
                i4 = 0;
                str6 = str12;
                if (AbstractC1564Pa2.x(AbstractC5543lJ2.c(mayaAccessibilityService.F().a), c, false)) {
                }
                c6596pX2 = c6596pX;
                ax2 = ax;
                i5 = i4;
                str7 = obj;
                x = AbstractC1564Pa2.x(AbstractC5543lJ2.c(mayaAccessibilityService.F().a), c, false);
                File file222 = W5.a;
                if (!x) {
                }
                StringBuilder q2222 = AbstractC5894mj.q("SCREEN scroll_to dir=", i5, lowerCase, " scrolls=", " found=");
                q2222.append(x);
                q2222.append(" end=");
                q2222.append(str21);
                W5.c(q2222.toString());
                if (x) {
                }
            }
        }
        c6596pX = new C6596pX(this, cs);
        Object obj22 = c6596pX.Y;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c6596pX.a0;
        String str122 = "_reason";
        if (i2 != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) a;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0090 -> B:10:0x0092). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable q(long j, int i, int i2, int i3, int i4, CS cs) {
        C6846qX c6846qX;
        int i5;
        WW0 ww0;
        C6846qX c6846qX2;
        long j2;
        long j3;
        int i6;
        int i7;
        int i8;
        int i9;
        AX ax;
        byte[] bArr;
        int i10;
        int i11;
        byte[] bArr2;
        int i12;
        WW0 ww02;
        C0233Cf2 c0233Cf2;
        Serializable rk1;
        if (cs instanceof C6846qX) {
            c6846qX = (C6846qX) cs;
            int i13 = c6846qX.a0;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c6846qX.a0 = i13 - Integer.MIN_VALUE;
                Object obj = c6846qX.Y;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i5 = c6846qX.a0;
                int i14 = 1;
                if (i5 != 0) {
                    LX2.c(obj);
                    WW0 ww03 = this.b;
                    if (ww03 == null) {
                        return Boolean.FALSE;
                    }
                    ww0 = ww03;
                    c6846qX2 = c6846qX;
                    j2 = j + 250;
                    j3 = 0;
                    i6 = i;
                    i7 = i2;
                    i8 = i3;
                    i9 = i4;
                    ax = this;
                    if (XO.n <= j2) {
                    }
                    if (XO.n > j2) {
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j4 = c6846qX.X;
                    long j5 = c6846qX.W;
                    int i15 = c6846qX.V;
                    int i16 = c6846qX.U;
                    int i17 = c6846qX.T;
                    int i18 = c6846qX.S;
                    ww0 = c6846qX.R;
                    AX ax2 = c6846qX.Q;
                    LX2.c(obj);
                    c6846qX2 = c6846qX;
                    AX ax3 = ax2;
                    i7 = i17;
                    i6 = i18;
                    long j6 = 100;
                    i9 = i15;
                    i8 = i16;
                    j2 = j5;
                    j3 = j4 + j6;
                    ax = ax3;
                    i14 = 1;
                    if (XO.n <= j2 || j3 >= 2500) {
                        if (XO.n > j2 && (bArr = XO.m) != null) {
                            i10 = XO.j;
                            i11 = XO.k;
                            float f = i6;
                            float f2 = i7;
                            if (i10 > 0 || i11 <= 0 || i8 <= 0 || i9 <= 0) {
                                bArr2 = bArr;
                                i12 = i10;
                                ww02 = ww0;
                                c0233Cf2 = null;
                            } else {
                                double d = i10;
                                double d2 = i8;
                                bArr2 = bArr;
                                double d3 = i11;
                                ww02 = ww0;
                                double d4 = i9;
                                i12 = i10;
                                double min = Math.min(d / d2, d3 / d4);
                                double d5 = d - (d2 * min);
                                double d6 = 2;
                                c0233Cf2 = new C0233Cf2((int) ((f * min) + (d5 / d6)), (int) ((f2 * min) + ((d3 - (d4 * min)) / d6)));
                            }
                            if (c0233Cf2 != null || (r0 = AbstractC6454oy.e(c0233Cf2.a, c0233Cf2.b, " (picture point ", ",", ")")) == null) {
                                String str = "";
                            }
                            try {
                                rk1 = Boolean.valueOf(ww02.u(AbstractC6454oy.g(AbstractC5894mj.p(i12, i11, "Screen just after your tap (picture ", "x", "). The RED RING with a dot marks where the tap landed"), str, "."), bArr2));
                            } catch (Throwable th) {
                                rk1 = new RK1(th);
                            }
                            return !(rk1 instanceof RK1) ? Boolean.FALSE : rk1;
                        }
                        return Boolean.FALSE;
                    }
                    c6846qX2.Q = ax;
                    c6846qX2.R = ww0;
                    c6846qX2.S = i6;
                    c6846qX2.T = i7;
                    c6846qX2.U = i8;
                    c6846qX2.V = i9;
                    c6846qX2.W = j2;
                    c6846qX2.X = j3;
                    c6846qX2.a0 = i14;
                    j6 = 100;
                    if (AbstractC4040fJ2.d(100L, c6846qX2) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ax3 = ax;
                    j4 = j3;
                    j3 = j4 + j6;
                    ax = ax3;
                    i14 = 1;
                    if (XO.n <= j2) {
                    }
                    if (XO.n > j2) {
                        return Boolean.FALSE;
                    }
                    i10 = XO.j;
                    i11 = XO.k;
                    float f3 = i6;
                    float f22 = i7;
                    if (i10 > 0) {
                    }
                    bArr2 = bArr;
                    i12 = i10;
                    ww02 = ww0;
                    c0233Cf2 = null;
                    if (c0233Cf2 != null) {
                    }
                    String str2 = "";
                    rk1 = Boolean.valueOf(ww02.u(AbstractC6454oy.g(AbstractC5894mj.p(i12, i11, "Screen just after your tap (picture ", "x", "). The RED RING with a dot marks where the tap landed"), str2, "."), bArr2));
                    if (!(rk1 instanceof RK1)) {
                    }
                }
            }
        }
        c6846qX = new C6846qX(this, cs);
        Object obj2 = c6846qX.Y;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i5 = c6846qX.a0;
        int i142 = 1;
        if (i5 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(String str, CS cs) {
        C7095rX c7095rX;
        int i;
        String str2;
        Object a;
        AX ax;
        MayaAccessibilityService mayaAccessibilityService;
        String str3;
        boolean S;
        if (cs instanceof C7095rX) {
            c7095rX = (C7095rX) cs;
            int i2 = c7095rX.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7095rX.U = i2 - Integer.MIN_VALUE;
                Object obj = c7095rX.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7095rX.U;
                if (i != 0) {
                    LX2.c(obj);
                    c7095rX.Q = this;
                    str2 = str;
                    c7095rX.R = str2;
                    c7095rX.U = 1;
                    a = C3707e.a.a(2500L, c7095rX);
                    if (a == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ax = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String str4 = c7095rX.R;
                    AX ax2 = c7095rX.Q;
                    LX2.c(obj);
                    a = obj;
                    str2 = str4;
                    ax = ax2;
                }
                mayaAccessibilityService = (MayaAccessibilityService) a;
                if (mayaAccessibilityService != null) {
                    ax.getClass();
                    return p();
                }
                C1937Sq K = mayaAccessibilityService.K();
                float g = K.g() / 2.0f;
                float f = K.f() / 2.0f;
                float g2 = K.g() * 0.35f;
                float f2 = K.f() * 0.35f;
                String lowerCase = str2.toLowerCase(Locale.ROOT);
                int hashCode = lowerCase.hashCode();
                if (hashCode == 3739) {
                    str3 = "success";
                    if (lowerCase.equals("up")) {
                        S = mayaAccessibilityService.S(g, f + f2, g, f - f2, 300L);
                        if (!S) {
                        }
                    }
                    JSONObject s = AbstractC8195vw.s(str3, "message", "Direction must be up, down, left or right.", false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                    }
                    return s;
                }
                if (hashCode == 3089570) {
                    str3 = "success";
                    if (lowerCase.equals("down")) {
                        S = mayaAccessibilityService.S(g, f - f2, g, f + f2, 300L);
                        if (!S) {
                        }
                    }
                    JSONObject s2 = AbstractC8195vw.s(str3, "message", "Direction must be up, down, left or right.", false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                    }
                    return s2;
                }
                if (hashCode != 3317767) {
                    if (hashCode != 108511772 || !lowerCase.equals("right")) {
                        str3 = "success";
                        JSONObject s22 = AbstractC8195vw.s(str3, "message", "Direction must be up, down, left or right.", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s22.put("_reason", "needs_input");
                        }
                        return s22;
                    }
                    S = mayaAccessibilityService.S(g - g2, f, g + g2, f, 300L);
                    str3 = "success";
                    if (!S) {
                        return AbstractC8195vw.s(str3, "message", AbstractC1815Rl1.g("Swiped ", str2, "."), true);
                    }
                    JSONObject s3 = AbstractC8195vw.s(str3, "message", "Swipe gesture phone ne nahi li — swipe NAHI hua.", false);
                    if (AbstractC2396Xa2.p("error")) {
                        return s3;
                    }
                    s3.put("_reason", "error");
                    return s3;
                }
                if (!lowerCase.equals("left")) {
                    str3 = "success";
                    JSONObject s222 = AbstractC8195vw.s(str3, "message", "Direction must be up, down, left or right.", false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                    }
                    return s222;
                }
                boolean S2 = mayaAccessibilityService.S(g + g2, f, g - g2, f, 300L);
                str3 = "success";
                S = S2;
                if (!S) {
                }
            }
        }
        c7095rX = new C7095rX(this, cs);
        Object obj2 = c7095rX.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7095rX.U;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) a;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x0337, code lost:
    
        if (r10 == null) goto L111;
     */
    /* JADX WARN: Removed duplicated region for block: B:130:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x05fe  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(double d, double d2, String str, int i, int i2, CS cs) {
        C7345sX c7345sX;
        int i3;
        double d3;
        Object a;
        int i4;
        AX ax;
        int i5;
        String str2;
        double d4;
        MayaAccessibilityService mayaAccessibilityService;
        C7345sX c7345sX2;
        int i6;
        MayaAccessibilityService mayaAccessibilityService2;
        boolean z;
        int i7;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        double d5;
        double d6;
        C0337Df2 c0337Df2;
        String str8;
        String L;
        String str9;
        Object next;
        String obj;
        int i8;
        double d7;
        String str10;
        String str11;
        C1937Sq e;
        double d8;
        String sb;
        AX ax2;
        C7345sX c7345sX3;
        C1937Sq c1937Sq;
        String str12;
        EnumC7579tT enumC7579tT;
        MayaAccessibilityService mayaAccessibilityService3;
        String str13;
        long j;
        String str14;
        boolean z2;
        String str15;
        int i9;
        double d9;
        double d10;
        int i10;
        String str16;
        int i11;
        C0337Df2 c0337Df22;
        int i12;
        CharSequence charSequence;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        double d11;
        double d12;
        boolean z3;
        String str22;
        double d13;
        int i13;
        boolean z4;
        int i14;
        int i15;
        int i16;
        double d14;
        int i17;
        double d15;
        boolean z5;
        int i18;
        C1937Sq c1937Sq2;
        double d16;
        C0337Df2 c0337Df23;
        double d17;
        String str23;
        String str24;
        String str25;
        String str26;
        StringBuilder sb2;
        if (cs instanceof C7345sX) {
            c7345sX = (C7345sX) cs;
            int i19 = c7345sX.i0;
            if ((i19 & Integer.MIN_VALUE) != 0) {
                c7345sX.i0 = i19 - Integer.MIN_VALUE;
                Object obj2 = c7345sX.g0;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                i3 = c7345sX.i0;
                if (i3 != 0) {
                    LX2.c(obj2);
                    c7345sX.Q = this;
                    c7345sX.R = str;
                    c7345sX.W = d;
                    d3 = d2;
                    c7345sX.X = d3;
                    c7345sX.Y = i;
                    c7345sX.Z = i2;
                    c7345sX.i0 = 1;
                    a = C3707e.a.a(2500L, c7345sX);
                    if (a == enumC7579tT2) {
                        return enumC7579tT2;
                    }
                    i4 = i2;
                    ax = this;
                    i5 = i;
                    str2 = str;
                    obj2 = a;
                    d4 = d;
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            boolean z6 = c7345sX.e0;
                            int i20 = c7345sX.c0;
                            i17 = c7345sX.b0;
                            i14 = c7345sX.a0;
                            i18 = c7345sX.Z;
                            int i21 = c7345sX.Y;
                            z5 = c7345sX.d0;
                            d15 = c7345sX.X;
                            double d18 = c7345sX.W;
                            String str27 = (String) c7345sX.S;
                            C0337Df2 c0337Df24 = (C0337Df2) c7345sX.R;
                            c1937Sq2 = (C1937Sq) c7345sX.Q;
                            LX2.c(obj2);
                            i16 = i20;
                            str13 = ", ";
                            str14 = ",";
                            str16 = "message";
                            str12 = "success";
                            str9 = "x";
                            i15 = i21;
                            z3 = z6;
                            str15 = str27;
                            c0337Df22 = c0337Df24;
                            d14 = d18;
                            i10 = i18;
                            double d19 = d14;
                            i13 = i16;
                            z4 = ((Boolean) obj2).booleanValue();
                            c1937Sq = c1937Sq2;
                            i12 = i14;
                            z2 = z5;
                            d9 = d15;
                            i11 = i17;
                            str22 = str15;
                            i9 = i15;
                            d13 = d19;
                            if (z2) {
                                c0337Df23 = c0337Df22;
                                int i22 = (int) d13;
                                d16 = d13;
                                int i23 = (int) d9;
                                d17 = d9;
                                str23 = str14;
                                StringBuilder p = AbstractC5894mj.p(i22, i23, "image ", str23, " of ");
                                p.append(i9);
                                str24 = str9;
                                p.append(str24);
                                p.append(i10);
                                str25 = p.toString();
                            } else {
                                d16 = d13;
                                c0337Df23 = c0337Df22;
                                d17 = d9;
                                str23 = str14;
                                str24 = str9;
                                str25 = "device";
                            }
                            File file = W5.a;
                            int g = c1937Sq.g();
                            int f = c1937Sq.f();
                            if (str22 == null) {
                                str26 = str22;
                                str22 = "(none)";
                            } else {
                                str26 = str22;
                            }
                            int i24 = i13;
                            boolean z7 = i13 != 0;
                            boolean z8 = z3;
                            int i25 = i10;
                            String str28 = z3 ? "on" : "off";
                            int i26 = i9;
                            StringBuilder q = AbstractC5894mj.q("TAP coords space=", i12, str25, " at=", str23);
                            AbstractC8195vw.x(q, i11, " screen=", g, str24);
                            AbstractC8195vw.t(f, " under=", str22, " changed=", q);
                            q.append(z7);
                            q.append(" ring=");
                            q.append(str28);
                            q.append(" frame=");
                            q.append(z4);
                            W5.c(q.toString());
                            int g2 = c1937Sq.g();
                            int f2 = c1937Sq.f();
                            StringBuilder p2 = AbstractC5894mj.p(i12, i11, "Tapped screen pixel (", str13, ") of ");
                            p2.append(g2);
                            p2.append(str24);
                            p2.append(f2);
                            sb2 = new StringBuilder(p2.toString());
                            if (z2) {
                                StringBuilder p3 = AbstractC5894mj.p((int) d16, (int) d17, " (your picture point ", str23, " of ");
                                p3.append(i26);
                                p3.append(str24);
                                p3.append(i25);
                                p3.append(")");
                                sb2.append(p3.toString());
                            }
                            if (z2 && !c0337Df23.c) {
                                sb2.append(" — that point was in the picture's black border, so the nearest screen edge was tapped");
                            }
                            sb2.append(". Under that point: ");
                            sb2.append(str26 == null ? "nothing the accessibility tree lists (a drawn control, or empty space)" : str26);
                            sb2.append(i24 != 0 ? ". The screen changed." : ". The screen did NOT change — the tap may have missed.");
                            if (z4) {
                                sb2.append(" The screen right after the tap is attached: the RED RING with a dot is exactly where the tap landed. If it is not on the target, tap_coordinates again with space='image' and x,y corrected in that picture.");
                            } else if (!z8) {
                                sb2.append(" For a control the accessibility tree does not list, ask the user to share the screen: then every tap is ringed and you see where it landed.");
                            }
                            return AbstractC8195vw.s(str12, str16, sb2.toString(), true);
                        }
                        long j2 = c7345sX.f0;
                        int i27 = c7345sX.b0;
                        int i28 = c7345sX.a0;
                        int i29 = c7345sX.Z;
                        int i30 = c7345sX.Y;
                        boolean z9 = c7345sX.d0;
                        double d20 = c7345sX.X;
                        double d21 = c7345sX.W;
                        String str29 = c7345sX.V;
                        String str30 = c7345sX.U;
                        C0337Df2 c0337Df25 = c7345sX.T;
                        C1937Sq c1937Sq3 = (C1937Sq) c7345sX.S;
                        mayaAccessibilityService3 = (MayaAccessibilityService) c7345sX.R;
                        AX ax3 = (AX) c7345sX.Q;
                        LX2.c(obj2);
                        enumC7579tT = enumC7579tT2;
                        str13 = ", ";
                        i12 = i28;
                        str14 = ",";
                        str12 = "success";
                        str9 = "x";
                        i10 = i29;
                        c0337Df22 = c0337Df25;
                        c1937Sq = c1937Sq3;
                        str15 = str29;
                        c7345sX3 = c7345sX;
                        ax2 = ax3;
                        str16 = "message";
                        z2 = z9;
                        d9 = d20;
                        L = str30;
                        d10 = d21;
                        i11 = i27;
                        i9 = i30;
                        j = j2;
                        int i31 = !mayaAccessibilityService3.L().equals(L) ? 1 : 0;
                        z3 = XO.l;
                        if (z3) {
                            str22 = str15;
                            d13 = d10;
                            i13 = i31;
                            z4 = false;
                            if (z2) {
                            }
                            File file2 = W5.a;
                            int g3 = c1937Sq.g();
                            int f3 = c1937Sq.f();
                            if (str22 == null) {
                            }
                            int i242 = i13;
                            if (i13 != 0) {
                            }
                            boolean z82 = z3;
                            int i252 = i10;
                            String str282 = z3 ? "on" : "off";
                            int i262 = i9;
                            StringBuilder q2 = AbstractC5894mj.q("TAP coords space=", i12, str25, " at=", str23);
                            AbstractC8195vw.x(q2, i11, " screen=", g3, str24);
                            AbstractC8195vw.t(f3, " under=", str22, " changed=", q2);
                            q2.append(z7);
                            q2.append(" ring=");
                            q2.append(str282);
                            q2.append(" frame=");
                            q2.append(z4);
                            W5.c(q2.toString());
                            int g22 = c1937Sq.g();
                            int f22 = c1937Sq.f();
                            StringBuilder p22 = AbstractC5894mj.p(i12, i11, "Tapped screen pixel (", str13, ") of ");
                            p22.append(g22);
                            p22.append(str24);
                            p22.append(f22);
                            sb2 = new StringBuilder(p22.toString());
                            if (z2) {
                            }
                            if (z2) {
                            }
                            sb2.append(". Under that point: ");
                            sb2.append(str26 == null ? "nothing the accessibility tree lists (a drawn control, or empty space)" : str26);
                            sb2.append(i242 != 0 ? ". The screen changed." : ". The screen did NOT change — the tap may have missed.");
                            if (z4) {
                            }
                            return AbstractC8195vw.s(str12, str16, sb2.toString(), true);
                        }
                        int g4 = c1937Sq.g();
                        int f4 = c1937Sq.f();
                        c7345sX3.Q = c1937Sq;
                        c7345sX3.R = c0337Df22;
                        c7345sX3.S = str15;
                        C1937Sq c1937Sq4 = c1937Sq;
                        c7345sX3.T = null;
                        c7345sX3.U = null;
                        c7345sX3.V = null;
                        c7345sX3.W = d10;
                        c7345sX3.X = d9;
                        c7345sX3.d0 = z2;
                        c7345sX3.Y = i9;
                        c7345sX3.Z = i10;
                        c7345sX3.a0 = i12;
                        c7345sX3.b0 = i11;
                        c7345sX3.c0 = i31;
                        c7345sX3.e0 = z3;
                        c7345sX3.i0 = 3;
                        Serializable q3 = ax2.q(j, i12, i11, g4, f4, c7345sX3);
                        EnumC7579tT enumC7579tT3 = enumC7579tT;
                        if (q3 == enumC7579tT3) {
                            return enumC7579tT3;
                        }
                        i14 = i12;
                        i15 = i9;
                        obj2 = q3;
                        i16 = i31;
                        d14 = d10;
                        i17 = i11;
                        d15 = d9;
                        z5 = z2;
                        i18 = i10;
                        c1937Sq2 = c1937Sq4;
                        i10 = i18;
                        double d192 = d14;
                        i13 = i16;
                        z4 = ((Boolean) obj2).booleanValue();
                        c1937Sq = c1937Sq2;
                        i12 = i14;
                        z2 = z5;
                        d9 = d15;
                        i11 = i17;
                        str22 = str15;
                        i9 = i15;
                        d13 = d192;
                        if (z2) {
                        }
                        File file22 = W5.a;
                        int g32 = c1937Sq.g();
                        int f32 = c1937Sq.f();
                        if (str22 == null) {
                        }
                        int i2422 = i13;
                        if (i13 != 0) {
                        }
                        boolean z822 = z3;
                        int i2522 = i10;
                        String str2822 = z3 ? "on" : "off";
                        int i2622 = i9;
                        StringBuilder q22 = AbstractC5894mj.q("TAP coords space=", i12, str25, " at=", str23);
                        AbstractC8195vw.x(q22, i11, " screen=", g32, str24);
                        AbstractC8195vw.t(f32, " under=", str22, " changed=", q22);
                        q22.append(z7);
                        q22.append(" ring=");
                        q22.append(str2822);
                        q22.append(" frame=");
                        q22.append(z4);
                        W5.c(q22.toString());
                        int g222 = c1937Sq.g();
                        int f222 = c1937Sq.f();
                        StringBuilder p222 = AbstractC5894mj.p(i12, i11, "Tapped screen pixel (", str13, ") of ");
                        p222.append(g222);
                        p222.append(str24);
                        p222.append(f222);
                        sb2 = new StringBuilder(p222.toString());
                        if (z2) {
                        }
                        if (z2) {
                            sb2.append(" — that point was in the picture's black border, so the nearest screen edge was tapped");
                        }
                        sb2.append(". Under that point: ");
                        sb2.append(str26 == null ? "nothing the accessibility tree lists (a drawn control, or empty space)" : str26);
                        sb2.append(i2422 != 0 ? ". The screen changed." : ". The screen did NOT change — the tap may have missed.");
                        if (z4) {
                        }
                        return AbstractC8195vw.s(str12, str16, sb2.toString(), true);
                    }
                    int i32 = c7345sX.Z;
                    i5 = c7345sX.Y;
                    d3 = c7345sX.X;
                    d4 = c7345sX.W;
                    str2 = (String) c7345sX.R;
                    i4 = i32;
                    ax = (AX) c7345sX.Q;
                    LX2.c(obj2);
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj2;
                if (mayaAccessibilityService != null) {
                    ax.getClass();
                    return p();
                }
                C1937Sq K = mayaAccessibilityService.K();
                boolean o = AbstractC2396Xa2.o(str2, "image");
                int i33 = XO.j;
                int i34 = XO.k;
                if (o && i5 > 0 && i4 > 0) {
                    i33 = i5;
                }
                if (!o || i5 <= 0 || i4 <= 0) {
                    c7345sX2 = c7345sX;
                    i6 = i34;
                } else {
                    i6 = i4;
                    c7345sX2 = c7345sX;
                }
                AX ax4 = ax;
                if (o) {
                    z = o;
                    int g5 = K.g();
                    str3 = ",";
                    int f5 = K.f();
                    if (i33 <= 0 || i6 <= 0 || g5 <= 0 || f5 <= 0) {
                        mayaAccessibilityService2 = mayaAccessibilityService;
                        charSequence = "not_found";
                        str17 = "_reason";
                        str18 = ", ";
                        i7 = i33;
                        str19 = "message";
                        str20 = "success";
                        str21 = "x";
                        d11 = d3;
                        d12 = d4;
                        c0337Df2 = null;
                    } else {
                        mayaAccessibilityService2 = mayaAccessibilityService;
                        charSequence = "not_found";
                        double d22 = i33;
                        str18 = ", ";
                        i7 = i33;
                        double d23 = g5;
                        str17 = "_reason";
                        str19 = "message";
                        str20 = "success";
                        double d24 = i6;
                        str21 = "x";
                        d11 = d3;
                        double d25 = f5;
                        d12 = d4;
                        double min = Math.min(d22 / d23, d24 / d25);
                        double d26 = 2;
                        double d27 = (d12 - ((d22 - (d23 * min)) / d26)) / min;
                        double d28 = (d11 - ((d24 - (d25 * min)) / d26)) / min;
                        c0337Df2 = new C0337Df2((float) BU2.j(d27, 0.0d, d23 - 1.0d), (float) BU2.j(d28, 0.0d, d25 - 1.0d), d27 >= 0.0d && d28 >= 0.0d && d27 < d23 && d28 < d25);
                    }
                    if (c0337Df2 == null) {
                        JSONObject s = AbstractC8195vw.s(str20, str19, AbstractC6454oy.e(K.g(), K.f(), "space='image' ke liye tasveer ka size chahiye: screen share band hai aur image_width/image_height nahi diye. Screen share chalu karwao (start_screen_share), ya device pixels me do: screen ", str21, " px hai."), false);
                        if (!AbstractC2396Xa2.p(charSequence)) {
                            s.put(str17, charSequence);
                        }
                        return s;
                    }
                    str6 = str17;
                    str4 = str19;
                    str7 = str20;
                    str5 = str21;
                    str8 = str18;
                    d5 = d11;
                    d6 = d12;
                } else {
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    z = o;
                    i7 = i33;
                    str3 = ",";
                    str4 = "message";
                    str5 = "x";
                    double d29 = d3;
                    double d30 = d4;
                    str6 = "_reason";
                    str7 = "success";
                    int g6 = K.g();
                    int f6 = K.f();
                    if (d30 < 0.0d || d29 < 0.0d || d30 >= g6 || d29 >= f6) {
                        d5 = d29;
                        d6 = d30;
                        c0337Df2 = null;
                    } else {
                        d6 = d30;
                        d5 = d29;
                        c0337Df2 = new C0337Df2((float) d6, (float) d5, true);
                    }
                    if (c0337Df2 == null) {
                        int g7 = K.g();
                        int f7 = K.f();
                        StringBuilder p4 = AbstractC5894mj.p((int) d6, (int) d5, "(", ", ", ") screen ke bahar hai: screen ");
                        p4.append(g7);
                        p4.append(str5);
                        p4.append(f7);
                        p4.append(" px hai (device pixels). Tasveer se padha tha to space='image' do.");
                        JSONObject s2 = AbstractC8195vw.s(str7, str4, p4.toString(), false);
                        if (!AbstractC2396Xa2.p("not_found")) {
                            s2.put(str6, "not_found");
                        }
                        return s2;
                    }
                    str8 = ", ";
                }
                int i35 = (int) c0337Df2.a;
                int i36 = (int) c0337Df2.b;
                L = mayaAccessibilityService2.L();
                str9 = str5;
                MayaAccessibilityService mayaAccessibilityService4 = mayaAccessibilityService2;
                Iterator it = mayaAccessibilityService4.i(new C6081nT0(mayaAccessibilityService2, i35, i36, mayaAccessibilityService2.K().c())).iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        C1937Sq e2 = MayaAccessibilityService.e((AccessibilityNodeInfo) next);
                        long c = e2 != null ? e2.c() : Long.MAX_VALUE;
                        while (true) {
                            Object next2 = it.next();
                            C1937Sq e3 = MayaAccessibilityService.e((AccessibilityNodeInfo) next2);
                            long c2 = e3 != null ? e3.c() : Long.MAX_VALUE;
                            if (c > c2) {
                                next = next2;
                                c = c2;
                            }
                            if (!it.hasNext()) {
                                break;
                            }
                            K = K;
                            i35 = i35;
                        }
                    }
                } else {
                    next = null;
                }
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) next;
                if (accessibilityNodeInfo == null) {
                    i8 = i6;
                    d7 = d5;
                    d8 = d6;
                    sb = null;
                } else {
                    CharSequence text = accessibilityNodeInfo.getText();
                    if (text != null && (obj = text.toString()) != null) {
                        if (!(!AbstractC2396Xa2.p(obj))) {
                            obj = null;
                        }
                    }
                    CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
                    obj = contentDescription != null ? contentDescription.toString() : null;
                    i8 = i6;
                    if (obj != null) {
                        d7 = d5;
                        String obj3 = AbstractC1564Pa2.s0(obj.replace('\n', ' ')).toString();
                        if (obj3 != null) {
                            str10 = AbstractC1564Pa2.p0(40, obj3);
                            if (str10 == null) {
                                str10 = "";
                            }
                            String u = MayaAccessibilityService.u(accessibilityNodeInfo);
                            str11 = u != null ? u : "";
                            String str31 = !accessibilityNodeInfo.isEditable() ? "field" : accessibilityNodeInfo.isClickable() ? "button" : "element";
                            e = MayaAccessibilityService.e(accessibilityNodeInfo);
                            d8 = d6;
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(str31);
                            if (str10.length() > 0) {
                                sb3.append(" \"");
                                sb3.append(str10);
                                sb3.append('\"');
                            }
                            if (str11.length() > 0) {
                                sb3.append(" #");
                                sb3.append(str11);
                            }
                            if (e != null) {
                                sb3.append(" [");
                                sb3.append(e.a);
                                sb3.append(',');
                                sb3.append(e.b);
                                sb3.append('-');
                                sb3.append(e.c);
                                sb3.append(',');
                                sb3.append(e.d);
                                sb3.append(']');
                            }
                            sb = sb3.toString();
                        }
                    } else {
                        d7 = d5;
                    }
                    str10 = null;
                    if (str10 == null) {
                    }
                    String u2 = MayaAccessibilityService.u(accessibilityNodeInfo);
                    if (u2 != null) {
                    }
                    if (!accessibilityNodeInfo.isEditable()) {
                    }
                    e = MayaAccessibilityService.e(accessibilityNodeInfo);
                    d8 = d6;
                    StringBuilder sb32 = new StringBuilder();
                    sb32.append(str31);
                    if (str10.length() > 0) {
                    }
                    if (str11.length() > 0) {
                    }
                    if (e != null) {
                    }
                    sb = sb32.toString();
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (!mayaAccessibilityService4.T(c0337Df2.a, c0337Df2.b)) {
                    File file3 = W5.a;
                    W5.c("TAP coords at=" + i35 + str3 + i36 + " dispatched=false");
                    JSONObject s3 = AbstractC8195vw.s(str7, str4, AbstractC6454oy.e(i35, i36, "Tap gesture phone ne nahi li — (", str8, ") pe tap NAHI hua."), false);
                    if (!AbstractC2396Xa2.p("error")) {
                        s3.put(str6, "error");
                    }
                    return s3;
                }
                ax2 = ax4;
                c7345sX3 = c7345sX2;
                String str32 = str3;
                c7345sX3.Q = ax2;
                c7345sX3.R = mayaAccessibilityService4;
                c7345sX3.S = K;
                c7345sX3.T = c0337Df2;
                c7345sX3.U = L;
                c7345sX3.V = sb;
                C0337Df2 c0337Df26 = c0337Df2;
                String str33 = sb;
                c7345sX3.W = d8;
                c7345sX3.X = d7;
                boolean z10 = z;
                c7345sX3.d0 = z10;
                C1937Sq c1937Sq5 = K;
                c7345sX3.Y = i7;
                c7345sX3.Z = i8;
                c7345sX3.a0 = i35;
                c7345sX3.b0 = i36;
                c7345sX3.f0 = currentTimeMillis;
                c7345sX3.i0 = 2;
                int i37 = i35;
                if (ax2.e(mayaAccessibilityService4, 1200L, c7345sX3) == enumC7579tT2) {
                    return enumC7579tT2;
                }
                c1937Sq = c1937Sq5;
                str12 = str7;
                enumC7579tT = enumC7579tT2;
                mayaAccessibilityService3 = mayaAccessibilityService4;
                str13 = str8;
                j = currentTimeMillis;
                str14 = str32;
                z2 = z10;
                str15 = str33;
                i9 = i7;
                d9 = d7;
                d10 = d8;
                i10 = i8;
                str16 = str4;
                i11 = i36;
                c0337Df22 = c0337Df26;
                i12 = i37;
                int i312 = !mayaAccessibilityService3.L().equals(L) ? 1 : 0;
                z3 = XO.l;
                if (z3) {
                }
            }
        }
        c7345sX = new C7345sX(this, cs);
        Object obj22 = c7345sX.g0;
        EnumC7579tT enumC7579tT22 = EnumC7579tT.N;
        i3 = c7345sX.i0;
        if (i3 != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj22;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x03cf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(int i, CS cs, boolean z) {
        C7595tX c7595tX;
        int i2;
        boolean z2;
        Object a;
        AX ax;
        int i3;
        MayaAccessibilityService mayaAccessibilityService;
        Object obj;
        String str;
        C7595tX c7595tX2;
        long currentTimeMillis;
        boolean z3;
        InterfaceC3061bP1 yo1;
        InterfaceC3061bP1 c2810aP1;
        boolean z4;
        InterfaceC3061bP1 yo12;
        MayaAccessibilityService mayaAccessibilityService2;
        InterfaceC3061bP1 interfaceC3061bP1;
        int i4;
        AX ax2;
        C0573Fm2 c0573Fm2;
        String str2;
        int i5;
        C0573Fm2 c0573Fm22;
        String str3;
        int i6;
        List j0;
        String R;
        boolean z5;
        if (cs instanceof C7595tX) {
            c7595tX = (C7595tX) cs;
            int i7 = c7595tX.X;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c7595tX.X = i7 - Integer.MIN_VALUE;
                C7595tX c7595tX3 = c7595tX;
                Object obj2 = c7595tX3.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c7595tX3.X;
                if (i2 != 0) {
                    LX2.c(obj2);
                    c7595tX3.Q = this;
                    c7595tX3.T = i;
                    z2 = z;
                    c7595tX3.U = z2;
                    c7595tX3.X = 1;
                    a = C3707e.a.a(2500L, c7595tX3);
                    if (a == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ax = this;
                    i3 = i;
                    obj2 = a;
                } else {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            i6 = c7595tX3.T;
                            str3 = (String) c7595tX3.R;
                            c0573Fm22 = (C0573Fm2) c7595tX3.Q;
                            LX2.c(obj2);
                            z5 = i6 != 0;
                            String str4 = str3 + obj2;
                            c0573Fm22.getClass();
                            return C0573Fm2.b(str4, "not_found", z5);
                        }
                        if (i2 == 3) {
                            i5 = c7595tX3.T;
                            str2 = (String) c7595tX3.R;
                            c0573Fm2 = (C0573Fm2) c7595tX3.Q;
                            LX2.c(obj2);
                            z5 = i5 != 0;
                            String str5 = str2 + " Galat jagah tap karne se accha hai ki dobara dekh loon — kuch tap NAHI hua." + obj2;
                            c0573Fm2.getClass();
                            return C0573Fm2.b(str5, "not_found", z5);
                        }
                        if (i2 != 4) {
                            if (i2 == 5) {
                                LX2.c(obj2);
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i4 = c7595tX3.T;
                        interfaceC3061bP1 = c7595tX3.S;
                        MayaAccessibilityService mayaAccessibilityService3 = (MayaAccessibilityService) c7595tX3.R;
                        ax2 = (AX) c7595tX3.Q;
                        LX2.c(obj2);
                        mayaAccessibilityService2 = mayaAccessibilityService3;
                        YO1 yo13 = (YO1) interfaceC3061bP1;
                        AccessibilityNodeInfo accessibilityNodeInfo = yo13.a;
                        String i8 = AbstractC8195vw.i("#", i4, " (\"", yo13.b, "\")");
                        c7595tX3.Q = null;
                        c7595tX3.R = null;
                        c7595tX3.S = null;
                        c7595tX3.X = 5;
                        obj2 = ax2.w(mayaAccessibilityService2, accessibilityNodeInfo, i8, null, c7595tX3);
                        return obj2 != enumC7579tT ? enumC7579tT : obj2;
                    }
                    z2 = c7595tX3.U;
                    i3 = c7595tX3.T;
                    ax = (AX) c7595tX3.Q;
                    LX2.c(obj2);
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj2;
                if (mayaAccessibilityService != null) {
                    ax.getClass();
                    return p();
                }
                if (i3 <= 0) {
                    JSONObject s = AbstractC8195vw.s("success", "message", "tap_element ko ek #id number chahiye — kuch tap NAHI hua. read_screen_elements se lo.", false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s.put("_reason", "needs_input");
                    }
                    return s;
                }
                LinkedHashMap linkedHashMap = AbstractC3562dP1.a;
                synchronized (linkedHashMap) {
                    obj = linkedHashMap.get(Integer.valueOf(i3));
                    XO1 xo1 = (XO1) AbstractC3562dP1.b.get(Integer.valueOf(i3));
                    str = xo1 != null ? xo1.b : null;
                    if (xo1 == null) {
                        currentTimeMillis = Long.MAX_VALUE;
                        c7595tX2 = c7595tX3;
                    } else {
                        c7595tX2 = c7595tX3;
                        currentTimeMillis = System.currentTimeMillis() - xo1.c;
                    }
                }
                if (obj == null) {
                    synchronized (linkedHashMap) {
                        j0 = SK.j0(linkedHashMap.keySet());
                    }
                    if (j0.isEmpty()) {
                        c2810aP1 = new ZO1("No element list has been read yet — call read_screen_elements first.");
                        if (c2810aP1 instanceof ZO1) {
                            c0573Fm22 = C0573Fm2.a;
                            str3 = ((ZO1) c2810aP1).a;
                            C7595tX c7595tX4 = c7595tX2;
                            c7595tX4.Q = c0573Fm22;
                            c7595tX4.R = str3;
                            c7595tX4.T = 0;
                            c7595tX4.X = 2;
                            obj2 = ax.h(mayaAccessibilityService, 30, true, c7595tX4);
                            if (obj2 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            i6 = 0;
                            if (i6 != 0) {
                            }
                            String str42 = str3 + obj2;
                            c0573Fm22.getClass();
                            return C0573Fm2.b(str42, "not_found", z5);
                        }
                        c7595tX3 = c7595tX2;
                        if (c2810aP1 instanceof C2810aP1) {
                            c0573Fm2 = C0573Fm2.a;
                            str2 = ((C2810aP1) c2810aP1).a;
                            c7595tX3.Q = c0573Fm2;
                            c7595tX3.R = str2;
                            c7595tX3.T = 0;
                            c7595tX3.X = 3;
                            obj2 = ax.h(mayaAccessibilityService, 30, true, c7595tX3);
                            if (obj2 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            i5 = 0;
                            if (i5 != 0) {
                            }
                            String str52 = str2 + " Galat jagah tap karne se accha hai ki dobara dekh loon — kuch tap NAHI hua." + obj2;
                            c0573Fm2.getClass();
                            return C0573Fm2.b(str52, "not_found", z5);
                        }
                        if (!(c2810aP1 instanceof YO1)) {
                            throw new RuntimeException();
                        }
                        String str6 = ((YO1) c2810aP1).b;
                        ax.getClass();
                        JSONObject g = g(mayaAccessibilityService, str6, z2);
                        if (g != null) {
                            return g;
                        }
                        c7595tX3.Q = ax;
                        c7595tX3.R = mayaAccessibilityService;
                        c7595tX3.S = c2810aP1;
                        c7595tX3.T = i3;
                        c7595tX3.X = 4;
                        if (AbstractC4040fJ2.d(150L, c7595tX3) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        mayaAccessibilityService2 = mayaAccessibilityService;
                        interfaceC3061bP1 = c2810aP1;
                        i4 = i3;
                        ax2 = ax;
                        YO1 yo132 = (YO1) interfaceC3061bP1;
                        AccessibilityNodeInfo accessibilityNodeInfo2 = yo132.a;
                        String i82 = AbstractC8195vw.i("#", i4, " (\"", yo132.b, "\")");
                        c7595tX3.Q = null;
                        c7595tX3.R = null;
                        c7595tX3.S = null;
                        c7595tX3.X = 5;
                        obj2 = ax2.w(mayaAccessibilityService2, accessibilityNodeInfo2, i82, null, c7595tX3);
                        if (obj2 != enumC7579tT) {
                        }
                    } else {
                        if (j0.isEmpty()) {
                            R = "";
                        } else {
                            List j02 = SK.j0(j0);
                            ArrayList arrayList = new ArrayList();
                            int intValue = ((Number) j02.get(0)).intValue();
                            Iterator it = SK.e0(Integer.MIN_VALUE, SK.F(j02, 1)).iterator();
                            int i9 = intValue;
                            while (it.hasNext()) {
                                int intValue2 = ((Number) it.next()).intValue();
                                if (intValue2 == intValue + 1) {
                                    intValue = intValue2;
                                } else {
                                    arrayList.add(i9 == intValue ? AbstractC4244g8.j("#", i9) : AbstractC3637di0.k(i9, intValue, "#", "-#"));
                                    i9 = intValue2;
                                    intValue = i9;
                                }
                            }
                            R = SK.R(arrayList, ", ", null, null, null, 62);
                        }
                        yo12 = new ZO1(AbstractC8195vw.i("No element #", i3, " on this screen. Valid: ", R, "."));
                        c2810aP1 = yo12;
                        if (c2810aP1 instanceof ZO1) {
                        }
                    }
                } else {
                    if (currentTimeMillis > 90000) {
                        c2810aP1 = new C2810aP1(AbstractC1815Rl1.f(currentTimeMillis / 1000, "The element list is ", "s old — screens change; re-read it."));
                    } else {
                        String J = mayaAccessibilityService.J();
                        if (str == null || J == null || str.equals(J)) {
                            try {
                                z3 = ((C3311cP1) obj).b.refresh();
                            } catch (Exception unused) {
                                z3 = false;
                            }
                            if (z3) {
                                C3311cP1 c3311cP1 = (C3311cP1) obj;
                                String A = MayaAccessibilityService.A(c3311cP1.b);
                                if (A.equals(c3311cP1.d)) {
                                    C1937Sq e = MayaAccessibilityService.e(c3311cP1.b);
                                    if (e == null) {
                                        c2810aP1 = new C2810aP1(AbstractC5894mj.i("Element #", i3, " has no on-screen bounds any more."));
                                    } else {
                                        yo1 = new YO1(c3311cP1.b, c3311cP1.d, e);
                                    }
                                } else {
                                    yo1 = new C2810aP1(AbstractC6454oy.g(AbstractC8195vw.l("Element #", i3, " was \"", c3311cP1.d, "\" but now reads \""), A, "\" — the screen changed. Re-read the element list."));
                                }
                                c2810aP1 = yo1;
                            } else {
                                C3311cP1 c3311cP12 = (C3311cP1) obj;
                                List d0 = AbstractC1564Pa2.d0(c3311cP12.e, new char[]{'|'}, 0, 6);
                                if (d0.size() >= 4) {
                                    String str7 = (String) d0.get(0);
                                    String str8 = (String) d0.get(2);
                                    String str9 = (String) d0.get(3);
                                    if (!TX2.b(str7, "-") || !TX2.b(str8, "-") || !TX2.b(str9, "-")) {
                                        z4 = true;
                                        if (z4) {
                                            c2810aP1 = new C2810aP1(AbstractC8195vw.i("Element #", i3, " (\"", c3311cP12.d, "\") is no longer on screen."));
                                        } else {
                                            ArrayList i10 = mayaAccessibilityService.i(new J8(c3311cP12.e, 29));
                                            ArrayList arrayList2 = new ArrayList();
                                            Iterator it2 = i10.iterator();
                                            while (it2.hasNext()) {
                                                Object next = it2.next();
                                                if (mayaAccessibilityService.y((AccessibilityNodeInfo) next)) {
                                                    arrayList2.add(next);
                                                }
                                            }
                                            if (arrayList2.size() != 1) {
                                                c2810aP1 = new C2810aP1(AbstractC8195vw.i("Element #", i3, " (\"", c3311cP12.d, "\") is no longer on screen."));
                                            } else {
                                                AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) SK.K(arrayList2);
                                                C1937Sq e2 = MayaAccessibilityService.e(accessibilityNodeInfo3);
                                                if (e2 == null) {
                                                    c2810aP1 = new C2810aP1(AbstractC5894mj.i("Element #", i3, " has no on-screen bounds any more."));
                                                } else if (e2.h(c3311cP12.c)) {
                                                    yo12 = new YO1(accessibilityNodeInfo3, c3311cP12.d, e2);
                                                    c2810aP1 = yo12;
                                                } else {
                                                    c2810aP1 = new C2810aP1(AbstractC8195vw.i("Element #", i3, " (\"", c3311cP12.d, "\") moved — re-read the element list."));
                                                }
                                            }
                                        }
                                    }
                                }
                                z4 = false;
                                if (z4) {
                                }
                            }
                        } else {
                            c2810aP1 = new C2810aP1("The element list was read in " + ((Object) str) + " but the screen is now " + J + ".");
                        }
                    }
                    if (c2810aP1 instanceof ZO1) {
                    }
                }
            }
        }
        c7595tX = new C7595tX(this, cs);
        C7595tX c7595tX32 = c7595tX;
        Object obj22 = c7595tX32.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c7595tX32.X;
        if (i2 != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj22;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x01bf A[PHI: r1
      0x01bf: PHI (r1v20 java.lang.Object) = (r1v19 java.lang.Object), (r1v1 java.lang.Object) binds: [B:20:0x01bc, B:13:0x0036] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01be A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [AX, com.getmaya.android.automation.MayaAccessibilityService, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(CS cs, String str, boolean z) {
        C7845uX c7845uX;
        int i;
        String str2;
        boolean z2;
        Object a;
        AX ax;
        MayaAccessibilityService mayaAccessibilityService;
        ?? r11;
        int i2;
        String str3;
        AX ax2;
        MayaAccessibilityService mayaAccessibilityService2;
        List list;
        int i3;
        AccessibilityNodeInfo accessibilityNodeInfo;
        String str4;
        MayaAccessibilityService mayaAccessibilityService3;
        AX ax3;
        if (cs instanceof C7845uX) {
            c7845uX = (C7845uX) cs;
            int i4 = c7845uX.X;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c7845uX.X = i4 - Integer.MIN_VALUE;
                Object obj = c7845uX.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7845uX.X;
                if (i != 0) {
                    LX2.c(obj);
                    c7845uX.Q = this;
                    str2 = str;
                    c7845uX.R = str2;
                    z2 = z;
                    c7845uX.U = z2;
                    c7845uX.X = 1;
                    a = C3707e.a.a(2500L, c7845uX);
                    if (a == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ax = this;
                } else if (i == 1) {
                    z2 = c7845uX.U;
                    String str5 = c7845uX.R;
                    AX ax4 = c7845uX.Q;
                    LX2.c(obj);
                    ax = ax4;
                    a = obj;
                    str2 = str5;
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            LX2.c(obj);
                        }
                        if (i != 4) {
                            if (i == 5) {
                                LX2.c(obj);
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AccessibilityNodeInfo accessibilityNodeInfo2 = c7845uX.T;
                        mayaAccessibilityService3 = c7845uX.S;
                        String str6 = c7845uX.R;
                        AX ax5 = c7845uX.Q;
                        LX2.c(obj);
                        str4 = str6;
                        accessibilityNodeInfo = accessibilityNodeInfo2;
                        ax3 = ax5;
                        String g = AbstractC1815Rl1.g("'", str4, "'");
                        C1465Oc c1465Oc = new C1465Oc(mayaAccessibilityService3, str4, null, 1);
                        c7845uX.Q = null;
                        c7845uX.R = null;
                        c7845uX.S = null;
                        c7845uX.T = null;
                        c7845uX.X = 5;
                        obj = ax3.w(mayaAccessibilityService3, accessibilityNodeInfo, g, c1465Oc, c7845uX);
                        return obj != enumC7579tT ? enumC7579tT : obj;
                    }
                    mayaAccessibilityService2 = c7845uX.S;
                    str3 = c7845uX.R;
                    ax2 = c7845uX.Q;
                    LX2.c(obj);
                    r11 = 0;
                    i2 = 1;
                    list = (List) obj;
                    if (list != null) {
                        c7845uX.Q = r11;
                        c7845uX.R = r11;
                        c7845uX.S = r11;
                        c7845uX.X = 3;
                        obj = ax2.v(mayaAccessibilityService2, str3, c7845uX);
                        return obj == enumC7579tT ? enumC7579tT : obj;
                    }
                    ArrayList arrayList = new ArrayList(UK.t(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((C4831iT0) it.next()).b);
                    }
                    List d = AbstractC5543lJ2.d(str3, arrayList);
                    if (d.size() >= 2) {
                        RO1 ro1 = (RO1) d.get(0);
                        RO1 ro12 = (RO1) d.get(i2);
                        if (ro1.b == ro12.b) {
                            C2177Uy c2177Uy = ro1.a;
                            if (c2177Uy.b()) {
                                C2177Uy c2177Uy2 = ro12.a;
                                if (c2177Uy2.b()) {
                                    i3 = (c2177Uy.e.h(c2177Uy2.e) ? 1 : 0) ^ i2;
                                    if (i3 == 0) {
                                        JSONObject s = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(AbstractC5894mj.q("'", d.size(), str3, "' matches ", " different things on screen ("), SK.R(SK.l0(d, 3), "; ", null, null, BR.b0, 30), ") — I won't guess which. Call read_screen_elements and tap the right one with tap_element(id=N)."), false);
                                        if (!AbstractC2396Xa2.p("ambiguous")) {
                                            s.put("_reason", "ambiguous");
                                        }
                                        return s;
                                    }
                                    AccessibilityNodeInfo accessibilityNodeInfo3 = ((C4831iT0) SK.K(list)).a;
                                    c7845uX.Q = ax2;
                                    c7845uX.R = str3;
                                    c7845uX.S = mayaAccessibilityService2;
                                    c7845uX.T = accessibilityNodeInfo3;
                                    c7845uX.X = 4;
                                    if (AbstractC4040fJ2.d(150L, c7845uX) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    AX ax6 = ax2;
                                    accessibilityNodeInfo = accessibilityNodeInfo3;
                                    str4 = str3;
                                    mayaAccessibilityService3 = mayaAccessibilityService2;
                                    ax3 = ax6;
                                    String g2 = AbstractC1815Rl1.g("'", str4, "'");
                                    C1465Oc c1465Oc2 = new C1465Oc(mayaAccessibilityService3, str4, null, 1);
                                    c7845uX.Q = null;
                                    c7845uX.R = null;
                                    c7845uX.S = null;
                                    c7845uX.T = null;
                                    c7845uX.X = 5;
                                    obj = ax3.w(mayaAccessibilityService3, accessibilityNodeInfo, g2, c1465Oc2, c7845uX);
                                    if (obj != enumC7579tT) {
                                    }
                                }
                            }
                        }
                    }
                    i3 = 0;
                    if (i3 == 0) {
                    }
                }
                mayaAccessibilityService = (MayaAccessibilityService) a;
                if (mayaAccessibilityService != null) {
                    ax.getClass();
                    return p();
                }
                ax.getClass();
                JSONObject g3 = g(mayaAccessibilityService, str2, z2);
                if (g3 != null) {
                    return g3;
                }
                C8095vX c8095vX = new C8095vX(mayaAccessibilityService, str2, 0);
                c7845uX.Q = ax;
                c7845uX.R = str2;
                c7845uX.S = mayaAccessibilityService;
                c7845uX.X = 2;
                AX ax7 = ax;
                r11 = 0;
                i2 = 1;
                Object a0 = mayaAccessibilityService.a0(3000L, 250L, c8095vX, c7845uX);
                if (a0 == enumC7579tT) {
                    return enumC7579tT;
                }
                str3 = str2;
                obj = a0;
                ax2 = ax7;
                mayaAccessibilityService2 = mayaAccessibilityService;
                list = (List) obj;
                if (list != null) {
                }
            }
        }
        c7845uX = new C7845uX(this, cs);
        Object obj2 = c7845uX.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7845uX.X;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) a;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x028f A[PHI: r3
      0x028f: PHI (r3v13 java.lang.Object) = (r3v12 java.lang.Object), (r3v1 java.lang.Object) binds: [B:18:0x028c, B:11:0x0034] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x028e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(MayaAccessibilityService mayaAccessibilityService, String str, CS cs) {
        C8345wX c8345wX;
        int i;
        EnumC7579tT enumC7579tT;
        List list;
        EnumC7579tT enumC7579tT2;
        Iterator it;
        String str2;
        String str3;
        int i2;
        C2177Uy b;
        Iterator it2;
        HashSet hashSet;
        ArrayList arrayList;
        double d;
        ArrayList arrayList2;
        EnumC7579tT enumC7579tT3;
        AX ax;
        MayaAccessibilityService mayaAccessibilityService2;
        AccessibilityNodeInfo accessibilityNodeInfo;
        C2177Uy f;
        String str4 = str;
        int i3 = 0;
        if (cs instanceof C8345wX) {
            c8345wX = (C8345wX) cs;
            int i4 = c8345wX.X;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c8345wX.X = i4 - Integer.MIN_VALUE;
                C8345wX c8345wX2 = c8345wX;
                Object obj = c8345wX2.V;
                EnumC7579tT enumC7579tT4 = EnumC7579tT.N;
                i = c8345wX2.X;
                if (i != 0) {
                    LX2.c(obj);
                    mayaAccessibilityService.getClass();
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it3 = mayaAccessibilityService.i(new C1446Nx0(mayaAccessibilityService, 2)).iterator();
                    while (it3.hasNext()) {
                        AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) it3.next();
                        if (mayaAccessibilityService.y(accessibilityNodeInfo2) && (f = mayaAccessibilityService.f(accessibilityNodeInfo2, arrayList3.size())) != null) {
                            arrayList3.add(new C4831iT0(accessibilityNodeInfo2, f));
                        }
                    }
                    Set set = AbstractC4767iD0.a;
                    ArrayList arrayList4 = new ArrayList(UK.t(arrayList3, 10));
                    Iterator it4 = arrayList3.iterator();
                    while (it4.hasNext()) {
                        arrayList4.add(((C4831iT0) it4.next()).b);
                    }
                    String c = AbstractC4767iD0.c(str);
                    if (c.length() == 0) {
                        list = H30.N;
                        enumC7579tT = enumC7579tT4;
                    } else {
                        String str5 = " ";
                        String g = AbstractC1815Rl1.g(" ", c, " ");
                        List d0 = AbstractC1564Pa2.d0(c, new char[]{' '}, 0, 6);
                        boolean isEmpty = d0.isEmpty();
                        Set set2 = AbstractC4767iD0.a;
                        if (!isEmpty) {
                            Iterator it5 = d0.iterator();
                            int i5 = 0;
                            while (it5.hasNext()) {
                                if ((!set2.contains((String) it5.next())) && (i5 = i5 + 1) < 0) {
                                    TK.r();
                                    throw null;
                                }
                            }
                            i3 = i5;
                        }
                        if (i3 < 1) {
                            i3 = 1;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        Iterator it6 = arrayList4.iterator();
                        while (it6.hasNext()) {
                            Object next = it6.next();
                            C2177Uy c2177Uy = (C2177Uy) next;
                            if (!c2177Uy.i && !c2177Uy.e.i() && c2177Uy.h) {
                                List m = TK.m(c2177Uy.b, c2177Uy.c);
                                if (!m.isEmpty()) {
                                    Iterator it7 = m.iterator();
                                    while (it7.hasNext()) {
                                        String c2 = AbstractC4767iD0.c((String) it7.next());
                                        Iterator it8 = it7;
                                        it = it6;
                                        if (c2.length() < 2 || c2.equals(c)) {
                                            enumC7579tT2 = enumC7579tT4;
                                            str2 = c;
                                        } else {
                                            str2 = c;
                                            List d02 = AbstractC1564Pa2.d0(c2, new char[]{' '}, 0, 6);
                                            if (!d02.isEmpty()) {
                                                Iterator it9 = d02.iterator();
                                                while (true) {
                                                    if (!it9.hasNext()) {
                                                        break;
                                                    }
                                                    if (!set2.contains((String) it9.next())) {
                                                        if (AbstractC1564Pa2.x(g, str5 + c2 + str5, false)) {
                                                            if (d02.isEmpty()) {
                                                                str3 = str5;
                                                                i2 = 0;
                                                            } else {
                                                                Iterator it10 = d02.iterator();
                                                                i2 = 0;
                                                                while (it10.hasNext()) {
                                                                    if ((!set2.contains((String) it10.next())) && (i2 = i2 + 1) < 0) {
                                                                        TK.r();
                                                                        throw null;
                                                                    }
                                                                }
                                                                str3 = str5;
                                                            }
                                                            enumC7579tT2 = enumC7579tT4;
                                                            if (i2 / i3 >= 0.4d) {
                                                                arrayList5.add(next);
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            enumC7579tT2 = enumC7579tT4;
                                        }
                                        str3 = str5;
                                        it7 = it8;
                                        it6 = it;
                                        c = str2;
                                        str5 = str3;
                                        enumC7579tT4 = enumC7579tT2;
                                    }
                                }
                            }
                            enumC7579tT2 = enumC7579tT4;
                            it = it6;
                            str2 = c;
                            str3 = str5;
                            it6 = it;
                            c = str2;
                            str5 = str3;
                            enumC7579tT4 = enumC7579tT2;
                        }
                        enumC7579tT = enumC7579tT4;
                        list = arrayList5;
                    }
                    b = AbstractC4767iD0.b(list);
                    if (b != null) {
                        C4831iT0 c4831iT0 = (C4831iT0) SK.N(b.a, arrayList3);
                        AccessibilityNodeInfo accessibilityNodeInfo3 = c4831iT0 != null ? c4831iT0.a : null;
                        if (accessibilityNodeInfo3 != null) {
                            File file = W5.a;
                            W5.c("SCREEN tap_text contained n=" + list.size());
                            c8345wX2.Q = this;
                            c8345wX2.R = mayaAccessibilityService;
                            c8345wX2.S = str4;
                            c8345wX2.T = b;
                            c8345wX2.U = accessibilityNodeInfo3;
                            c8345wX2.X = 1;
                            enumC7579tT3 = enumC7579tT;
                            if (AbstractC4040fJ2.d(150L, c8345wX2) == enumC7579tT3) {
                                return enumC7579tT3;
                            }
                            ax = this;
                            mayaAccessibilityService2 = mayaAccessibilityService;
                            accessibilityNodeInfo = accessibilityNodeInfo3;
                        }
                    }
                    ArrayList arrayList6 = new ArrayList(UK.t(arrayList3, 10));
                    Iterator it11 = arrayList3.iterator();
                    while (it11.hasNext()) {
                        arrayList6.add(((C4831iT0) it11.next()).b.c());
                    }
                    String c3 = AbstractC4767iD0.c(str);
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList7 = new ArrayList();
                    Iterator it12 = arrayList6.iterator();
                    int i6 = 0;
                    while (it12.hasNext()) {
                        Object next2 = it12.next();
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            TK.s();
                            throw null;
                        }
                        String obj2 = AbstractC1564Pa2.s0((String) next2).toString();
                        if (obj2.length() != 0 && !obj2.equals("(no label)")) {
                            String c4 = AbstractC4767iD0.c(obj2);
                            if (c4.length() != 0 && hashSet2.add(c4)) {
                                if (c3.length() == 0 || c4.length() == 0) {
                                    it2 = it12;
                                    hashSet = hashSet2;
                                    arrayList = arrayList7;
                                    d = 0.0d;
                                } else if (c3.equals(c4)) {
                                    d = 1.0d;
                                    it2 = it12;
                                    hashSet = hashSet2;
                                    arrayList = arrayList7;
                                } else {
                                    double a = AbstractC4767iD0.a(c3, c4);
                                    it2 = it12;
                                    List d03 = AbstractC1564Pa2.d0(c3, new char[]{' '}, 0, 6);
                                    hashSet = hashSet2;
                                    List d04 = AbstractC1564Pa2.d0(c4, new char[]{' '}, 0, 6);
                                    Iterator it13 = d03.iterator();
                                    double d2 = 0.0d;
                                    while (it13.hasNext()) {
                                        String str6 = (String) it13.next();
                                        Iterator it14 = d04.iterator();
                                        if (!it14.hasNext()) {
                                            throw new NoSuchElementException();
                                        }
                                        Iterator it15 = it13;
                                        double a2 = AbstractC4767iD0.a(str6, (String) it14.next());
                                        while (it14.hasNext()) {
                                            a2 = Math.max(a2, AbstractC4767iD0.a(str6, (String) it14.next()));
                                            arrayList7 = arrayList7;
                                            d04 = d04;
                                        }
                                        d2 += a2;
                                        it13 = it15;
                                    }
                                    arrayList = arrayList7;
                                    d = Math.max(a, Math.max(0.95d * (d2 / d03.size()), (AbstractC1564Pa2.x(c4, c3, false) || AbstractC1564Pa2.x(c3, c4, false)) ? ((Math.min(c3.length(), c4.length()) * 0.4d) / Math.max(c3.length(), c4.length())) + 0.6d : 0.0d));
                                }
                                arrayList2 = arrayList;
                                arrayList2.add(new C7420sp2(obj2, Double.valueOf(d), Integer.valueOf(i6)));
                                it12 = it2;
                                arrayList7 = arrayList2;
                                i6 = i7;
                                hashSet2 = hashSet;
                            }
                        }
                        it2 = it12;
                        hashSet = hashSet2;
                        arrayList2 = arrayList7;
                        it12 = it2;
                        arrayList7 = arrayList2;
                        i6 = i7;
                        hashSet2 = hashSet;
                    }
                    List l0 = SK.l0(SK.k0(arrayList7, new C7107ra(new IT(29), 10)), 6);
                    ArrayList arrayList8 = new ArrayList(UK.t(l0, 10));
                    Iterator it16 = l0.iterator();
                    while (it16.hasNext()) {
                        String replace = ((String) ((C7420sp2) it16.next()).N).replace('\n', ' ');
                        if (replace.length() > 60) {
                            replace = AbstractC5894mj.j(AbstractC1564Pa2.u0(AbstractC1564Pa2.p0(57, replace)).toString(), "...");
                        }
                        arrayList8.add(replace);
                    }
                    File file2 = W5.a;
                    int size = arrayList3.size();
                    int size2 = list.size();
                    int size3 = arrayList8.size();
                    StringBuilder p = AbstractC5894mj.p(size, size2, "SCREEN tap_text miss labels=", " contained=", " suggested=");
                    p.append(size3);
                    W5.c(p.toString());
                    if (arrayList8.isEmpty()) {
                        JSONObject s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Screen pe '", str, "' naam ka kuch nahi mila, aur is screen pe koi label hi nahi dikh raha (screen badal rahi hai, ya ye app labels nahi deta). read_screen_elements se list lo aur tap_element(id=N) use karo."), false);
                        if (!AbstractC2396Xa2.p("not_found")) {
                            s.put("_reason", "not_found");
                        }
                        return s;
                    }
                    JSONObject s2 = AbstractC8195vw.s("success", "message", AT0.i("Screen pe '", str, "' naam ka kuch nahi mila. Abhi screen pe sabse milte-julte labels: ", SK.R(arrayList8, ", ", null, null, BR.c0, 30), ". Inme se sahi wala ho to tap_text me wahi label EXACT likho; nahi to read_screen_elements karke tap_element(id=N) use karo."), false);
                    if (!AbstractC2396Xa2.p("not_found")) {
                        s2.put("_reason", "not_found");
                    }
                    return s2;
                }
                if (i != 1) {
                    if (i == 2) {
                        LX2.c(obj);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AccessibilityNodeInfo accessibilityNodeInfo4 = c8345wX2.U;
                C2177Uy c2177Uy2 = c8345wX2.T;
                String str7 = c8345wX2.S;
                MayaAccessibilityService mayaAccessibilityService3 = c8345wX2.R;
                AX ax2 = c8345wX2.Q;
                LX2.c(obj);
                accessibilityNodeInfo = accessibilityNodeInfo4;
                mayaAccessibilityService2 = mayaAccessibilityService3;
                ax = ax2;
                enumC7579tT3 = enumC7579tT4;
                b = c2177Uy2;
                str4 = str7;
                String c5 = b.c();
                String g2 = AbstractC6454oy.g(AbstractC8195vw.o("'", c5, "' (asked: '", str4, "'; '"), c5, "' is the only thing on screen inside that)");
                c8345wX2.Q = null;
                c8345wX2.R = null;
                c8345wX2.S = null;
                c8345wX2.T = null;
                c8345wX2.U = null;
                c8345wX2.X = 2;
                obj = ax.w(mayaAccessibilityService2, accessibilityNodeInfo, g2, null, c8345wX2);
                return obj != enumC7579tT3 ? enumC7579tT3 : obj;
            }
        }
        c8345wX = new C8345wX(this, cs);
        C8345wX c8345wX22 = c8345wX;
        Object obj3 = c8345wX22.V;
        EnumC7579tT enumC7579tT42 = EnumC7579tT.N;
        i = c8345wX22.X;
        if (i != 0) {
        }
        String c52 = b.c();
        String g22 = AbstractC6454oy.g(AbstractC8195vw.o("'", c52, "' (asked: '", str4, "'; '"), c52, "' is the only thing on screen inside that)");
        c8345wX22.Q = null;
        c8345wX22.R = null;
        c8345wX22.S = null;
        c8345wX22.T = null;
        c8345wX22.U = null;
        c8345wX22.X = 2;
        obj3 = ax.w(mayaAccessibilityService2, accessibilityNodeInfo, g22, null, c8345wX22);
        if (obj3 != enumC7579tT3) {
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x002d. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0191 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(MayaAccessibilityService mayaAccessibilityService, AccessibilityNodeInfo accessibilityNodeInfo, String str, C1465Oc c1465Oc, CS cs) {
        C8595xX c8595xX;
        int i;
        String L;
        String str2;
        AX ax;
        Object obj;
        MayaAccessibilityService mayaAccessibilityService2;
        C1937Sq c1937Sq;
        InterfaceC0543Ff0 interfaceC0543Ff0;
        String str3;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        String str4;
        MayaAccessibilityService mayaAccessibilityService3;
        String str5;
        AX ax2;
        String str6;
        int i2;
        Object l;
        String str7;
        AX ax3;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        AccessibilityNodeInfo accessibilityNodeInfo4;
        Object obj2;
        String str8;
        int i3;
        AccessibilityNodeInfo accessibilityNodeInfo5 = accessibilityNodeInfo;
        if (cs instanceof C8595xX) {
            c8595xX = (C8595xX) cs;
            int i4 = c8595xX.a0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c8595xX.a0 = i4 - Integer.MIN_VALUE;
                Object obj3 = c8595xX.Y;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8595xX.a0;
                C0573Fm2 c0573Fm2 = C0573Fm2.a;
                switch (i) {
                    case 0:
                        LX2.c(obj3);
                        L = mayaAccessibilityService.L();
                        C1937Sq e = MayaAccessibilityService.e(accessibilityNodeInfo);
                        c8595xX.Q = this;
                        c8595xX.R = mayaAccessibilityService;
                        c8595xX.S = accessibilityNodeInfo5;
                        str2 = str;
                        c8595xX.T = str2;
                        c8595xX.U = c1465Oc;
                        c8595xX.V = L;
                        c8595xX.W = e;
                        c8595xX.a0 = 1;
                        Object U = mayaAccessibilityService.U(accessibilityNodeInfo5, 900L, c8595xX);
                        if (U == enumC7579tT) {
                            return enumC7579tT;
                        }
                        ax = this;
                        obj = U;
                        mayaAccessibilityService2 = mayaAccessibilityService;
                        c1937Sq = e;
                        interfaceC0543Ff0 = c1465Oc;
                        if (!((Boolean) obj).booleanValue()) {
                            x(c1937Sq, mayaAccessibilityService2, accessibilityNodeInfo5, "changed=true");
                            c8595xX.Q = c0573Fm2;
                            c8595xX.R = str2;
                            c8595xX.S = null;
                            c8595xX.T = null;
                            c8595xX.U = null;
                            c8595xX.V = null;
                            c8595xX.W = null;
                            c8595xX.X = 1;
                            c8595xX.a0 = 2;
                            obj3 = ax.d(mayaAccessibilityService2, L, c8595xX);
                            if (obj3 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            str6 = str2;
                            i2 = 1;
                            return C0573Fm2.c(c0573Fm2, i2 != 0, "Tapped " + str6 + "." + obj3);
                        }
                        if (interfaceC0543Ff0 != null) {
                            mayaAccessibilityService2.getClass();
                            if (accessibilityNodeInfo5 == null || !accessibilityNodeInfo5.isCheckable()) {
                                c8595xX.Q = ax;
                                c8595xX.R = mayaAccessibilityService2;
                                c8595xX.S = accessibilityNodeInfo5;
                                c8595xX.T = str2;
                                c8595xX.U = interfaceC0543Ff0;
                                c8595xX.V = L;
                                c8595xX.W = c1937Sq;
                                c8595xX.a0 = 3;
                                str3 = ".";
                                if (AbstractC4040fJ2.d(350L, c8595xX) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                AX ax4 = ax;
                                accessibilityNodeInfo2 = accessibilityNodeInfo5;
                                str4 = L;
                                mayaAccessibilityService3 = mayaAccessibilityService2;
                                str5 = str2;
                                ax2 = ax4;
                                c8595xX.Q = ax2;
                                c8595xX.R = mayaAccessibilityService3;
                                c8595xX.S = accessibilityNodeInfo2;
                                c8595xX.T = str5;
                                c8595xX.U = str4;
                                c8595xX.V = c1937Sq;
                                c8595xX.W = null;
                                c8595xX.a0 = 4;
                                l = interfaceC0543Ff0.l(c8595xX);
                                if (l != enumC7579tT) {
                                    return enumC7579tT;
                                }
                                String str9 = str5;
                                mayaAccessibilityService2 = mayaAccessibilityService3;
                                obj3 = l;
                                str7 = str9;
                                AccessibilityNodeInfo accessibilityNodeInfo6 = accessibilityNodeInfo2;
                                ax3 = ax2;
                                accessibilityNodeInfo3 = accessibilityNodeInfo6;
                                accessibilityNodeInfo4 = (AccessibilityNodeInfo) obj3;
                                if (accessibilityNodeInfo4 == null) {
                                    c8595xX.Q = ax3;
                                    c8595xX.R = mayaAccessibilityService2;
                                    c8595xX.S = accessibilityNodeInfo3;
                                    c8595xX.T = str7;
                                    c8595xX.U = str4;
                                    c8595xX.V = c1937Sq;
                                    c8595xX.a0 = 5;
                                    MayaAccessibilityService mayaAccessibilityService4 = MayaAccessibilityService.U;
                                    obj3 = mayaAccessibilityService2.U(accessibilityNodeInfo4, 900L, c8595xX);
                                    if (obj3 == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    obj2 = obj3;
                                    String str10 = str4;
                                    str8 = str7;
                                    if (!((Boolean) obj2).booleanValue()) {
                                        x(c1937Sq, mayaAccessibilityService2, accessibilityNodeInfo3, "changed=true retry=1");
                                        c8595xX.Q = c0573Fm2;
                                        c8595xX.R = str8;
                                        c8595xX.S = null;
                                        c8595xX.T = null;
                                        c8595xX.U = null;
                                        c8595xX.V = null;
                                        c8595xX.X = 1;
                                        c8595xX.a0 = 6;
                                        obj3 = ax3.d(mayaAccessibilityService2, str10, c8595xX);
                                        if (obj3 == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        i3 = 1;
                                        return C0573Fm2.c(c0573Fm2, i3 == 0, "Tapped " + str8 + str3 + obj3);
                                    }
                                    AccessibilityNodeInfo accessibilityNodeInfo7 = accessibilityNodeInfo3;
                                    str2 = str8;
                                    accessibilityNodeInfo5 = accessibilityNodeInfo7;
                                } else {
                                    accessibilityNodeInfo5 = accessibilityNodeInfo3;
                                    str2 = str7;
                                }
                            }
                        }
                        x(c1937Sq, mayaAccessibilityService2, accessibilityNodeInfo5, "changed=false");
                        return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(new StringBuilder("Tapped "), str2, " but nothing visibly changed — it may not have registered. Verify with read_screen_elements before assuming it's done."), true);
                    case 1:
                        c1937Sq = c8595xX.W;
                        String str11 = (String) c8595xX.V;
                        interfaceC0543Ff0 = (InterfaceC0543Ff0) c8595xX.U;
                        str2 = c8595xX.T;
                        AccessibilityNodeInfo accessibilityNodeInfo8 = c8595xX.S;
                        mayaAccessibilityService2 = (MayaAccessibilityService) c8595xX.R;
                        ax = (AX) c8595xX.Q;
                        LX2.c(obj3);
                        obj = obj3;
                        L = str11;
                        accessibilityNodeInfo5 = accessibilityNodeInfo8;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                        break;
                    case 2:
                        i2 = c8595xX.X;
                        str6 = (String) c8595xX.R;
                        c0573Fm2 = (C0573Fm2) c8595xX.Q;
                        LX2.c(obj3);
                        if (i2 != 0) {
                        }
                        return C0573Fm2.c(c0573Fm2, i2 != 0, "Tapped " + str6 + "." + obj3);
                    case 3:
                        c1937Sq = c8595xX.W;
                        str4 = (String) c8595xX.V;
                        interfaceC0543Ff0 = (InterfaceC0543Ff0) c8595xX.U;
                        str5 = c8595xX.T;
                        accessibilityNodeInfo2 = c8595xX.S;
                        MayaAccessibilityService mayaAccessibilityService5 = (MayaAccessibilityService) c8595xX.R;
                        ax2 = (AX) c8595xX.Q;
                        LX2.c(obj3);
                        mayaAccessibilityService3 = mayaAccessibilityService5;
                        str3 = ".";
                        c8595xX.Q = ax2;
                        c8595xX.R = mayaAccessibilityService3;
                        c8595xX.S = accessibilityNodeInfo2;
                        c8595xX.T = str5;
                        c8595xX.U = str4;
                        c8595xX.V = c1937Sq;
                        c8595xX.W = null;
                        c8595xX.a0 = 4;
                        l = interfaceC0543Ff0.l(c8595xX);
                        if (l != enumC7579tT) {
                        }
                        break;
                    case 4:
                        c1937Sq = (C1937Sq) c8595xX.V;
                        str4 = (String) c8595xX.U;
                        str7 = c8595xX.T;
                        AccessibilityNodeInfo accessibilityNodeInfo9 = c8595xX.S;
                        mayaAccessibilityService2 = (MayaAccessibilityService) c8595xX.R;
                        ax3 = (AX) c8595xX.Q;
                        LX2.c(obj3);
                        accessibilityNodeInfo3 = accessibilityNodeInfo9;
                        str3 = ".";
                        accessibilityNodeInfo4 = (AccessibilityNodeInfo) obj3;
                        if (accessibilityNodeInfo4 == null) {
                        }
                        break;
                    case 5:
                        c1937Sq = (C1937Sq) c8595xX.V;
                        str4 = (String) c8595xX.U;
                        str7 = c8595xX.T;
                        accessibilityNodeInfo3 = c8595xX.S;
                        MayaAccessibilityService mayaAccessibilityService6 = (MayaAccessibilityService) c8595xX.R;
                        AX ax5 = (AX) c8595xX.Q;
                        LX2.c(obj3);
                        mayaAccessibilityService2 = mayaAccessibilityService6;
                        ax3 = ax5;
                        str3 = ".";
                        obj2 = obj3;
                        String str102 = str4;
                        str8 = str7;
                        if (!((Boolean) obj2).booleanValue()) {
                        }
                        break;
                    case 6:
                        i3 = c8595xX.X;
                        str8 = (String) c8595xX.R;
                        c0573Fm2 = (C0573Fm2) c8595xX.Q;
                        LX2.c(obj3);
                        str3 = ".";
                        if (i3 == 0) {
                        }
                        return C0573Fm2.c(c0573Fm2, i3 == 0, "Tapped " + str8 + str3 + obj3);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c8595xX = new C8595xX(this, cs);
        Object obj32 = c8595xX.Y;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8595xX.a0;
        C0573Fm2 c0573Fm22 = C0573Fm2.a;
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0104 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x006a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x01c8 -> B:11:0x01ca). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(int i, CS cs, String str, String str2) {
        C8845yX c8845yX;
        int i2;
        String str3;
        Object a;
        AX ax;
        String str4;
        int i3;
        MayaAccessibilityService mayaAccessibilityService;
        long j;
        long j2;
        boolean z;
        boolean z2;
        String str5;
        int i4;
        int i5;
        MayaAccessibilityService mayaAccessibilityService2;
        boolean z3;
        boolean z4;
        EnumC7579tT enumC7579tT;
        C8565xP1 c8565xP1;
        int i6;
        C1727Qp1 c1727Qp1;
        String sb;
        int i7;
        if (cs instanceof C8845yX) {
            c8845yX = (C8845yX) cs;
            int i8 = c8845yX.b0;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c8845yX.b0 = i8 - Integer.MIN_VALUE;
                Object obj = c8845yX.Z;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                i2 = c8845yX.b0;
                String str6 = "_reason";
                if (i2 != 0) {
                    LX2.c(obj);
                    c8845yX.Q = this;
                    str3 = str;
                    c8845yX.R = str3;
                    c8845yX.S = str2;
                    c8845yX.T = i;
                    c8845yX.b0 = 1;
                    a = C3707e.a.a(2500L, c8845yX);
                    if (a == enumC7579tT2) {
                        return enumC7579tT2;
                    }
                    ax = this;
                    str4 = str2;
                    i3 = i;
                } else if (i2 == 1) {
                    i3 = c8845yX.T;
                    str4 = c8845yX.S;
                    String str7 = c8845yX.R;
                    ax = (AX) c8845yX.Q;
                    LX2.c(obj);
                    a = obj;
                    str3 = str7;
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i9 = c8845yX.U;
                    z = c8845yX.W;
                    j = c8845yX.Y;
                    j2 = c8845yX.X;
                    i5 = c8845yX.T;
                    z2 = c8845yX.V;
                    str5 = c8845yX.R;
                    mayaAccessibilityService2 = (MayaAccessibilityService) c8845yX.Q;
                    LX2.c(obj);
                    int i10 = i9;
                    EnumC7579tT enumC7579tT3 = enumC7579tT2;
                    String str8 = "_reason";
                    enumC7579tT2 = enumC7579tT3;
                    str6 = str8;
                    i4 = i10;
                    z3 = mayaAccessibilityService2.getRootInActiveWindow() != null;
                    if (!z3 && (!mayaAccessibilityService2.i(new C9095zX(str5, mayaAccessibilityService2)).isEmpty())) {
                        z4 = true;
                        int i11 = i4 + 1;
                        if (z2) {
                            str8 = str6;
                            if (z3 && z4) {
                                enumC7579tT = enumC7579tT2;
                                i7 = 1;
                            } else {
                                enumC7579tT = enumC7579tT2;
                                i7 = 2;
                            }
                            c8565xP1 = new C8565xP1(i7, z || z4);
                        } else {
                            enumC7579tT = enumC7579tT2;
                            str8 = str6;
                            if (!z3) {
                                c8565xP1 = new C8565xP1(2, z);
                            } else if (z4) {
                                c8565xP1 = new C8565xP1(2, true);
                            } else if (z) {
                                c8565xP1 = new C8565xP1(1, true);
                            } else {
                                c8565xP1 = new C8565xP1(i11 >= 3 ? 1 : 2, false);
                            }
                        }
                        i6 = c8565xP1.a;
                        z = c8565xP1.b;
                        if (i6 == 1) {
                            if (System.currentTimeMillis() >= j) {
                                if (z3) {
                                    c1727Qp1 = z2 ? new C1727Qp1(AbstractC8195vw.j("'", str5, "' ", i5, "s tak screen se hata hi nahi — abhi bhi chal raha hai lagta hai."), "not_found") : new C1727Qp1(AbstractC8195vw.j("'", str5, "' ", i5, "s me screen pe aaya hi nahi. read_screen_elements se dekho ab kya dikh raha hai."), "not_found");
                                } else {
                                    c1727Qp1 = new C1727Qp1(AbstractC8195vw.i("Screen dikh hi nahi rahi (", i5, "s tak koi window nahi mili — screen off hai ya secure app khuli hai), isliye '", str5, "' ka pata nahi. Screen on karke dobara bolo."), "blocked_by_os");
                                }
                                String str9 = (String) c1727Qp1.N;
                                String str10 = (String) c1727Qp1.O;
                                JSONObject s = AbstractC8195vw.s("success", "message", str9, false);
                                if (str10 != null && !AbstractC2396Xa2.p(str10)) {
                                    s.put(str8, str10);
                                }
                                return s;
                            }
                            c8845yX.Q = mayaAccessibilityService2;
                            c8845yX.R = str5;
                            c8845yX.S = null;
                            c8845yX.V = z2;
                            c8845yX.T = i5;
                            c8845yX.X = j2;
                            c8845yX.Y = j;
                            c8845yX.W = z;
                            c8845yX.U = i11;
                            c8845yX.b0 = 2;
                            enumC7579tT3 = enumC7579tT;
                            if (AbstractC4040fJ2.d(1200L, c8845yX) == enumC7579tT3) {
                                return enumC7579tT3;
                            }
                            i10 = i11;
                            enumC7579tT2 = enumC7579tT3;
                            str6 = str8;
                            i4 = i10;
                            if (mayaAccessibilityService2.getRootInActiveWindow() != null) {
                            }
                            if (!z3) {
                                z4 = true;
                                int i112 = i4 + 1;
                                if (z2) {
                                }
                                i6 = c8565xP1.a;
                                z = c8565xP1.b;
                                if (i6 == 1) {
                                    long currentTimeMillis = (System.currentTimeMillis() - j2) / 1000;
                                    if (!z2) {
                                        StringBuilder n = AbstractC8195vw.n("'", str5, "' screen pe aa gaya (", currentTimeMillis);
                                        n.append("s me) — aage badho.");
                                        sb = n.toString();
                                    } else if (z) {
                                        StringBuilder n2 = AbstractC8195vw.n("'", str5, "' screen se hat gaya (", currentTimeMillis);
                                        n2.append("s me) — aage badho.");
                                        sb = n2.toString();
                                    } else {
                                        StringBuilder n3 = AbstractC8195vw.n("'", str5, "' screen pe tha hi nahi jab maine dekha (", currentTimeMillis);
                                        n3.append("s) — shayad pehle hi hat chuka tha, ya galat screen hai. Pakka karna ho to read_screen_elements se dekho.");
                                        sb = n3.toString();
                                    }
                                    return AbstractC8195vw.s("success", "message", sb, true);
                                }
                            }
                        }
                    }
                    z4 = false;
                    int i1122 = i4 + 1;
                    if (z2) {
                    }
                    i6 = c8565xP1.a;
                    z = c8565xP1.b;
                    if (i6 == 1) {
                    }
                }
                mayaAccessibilityService = (MayaAccessibilityService) a;
                if (mayaAccessibilityService != null) {
                    ax.getClass();
                    return p();
                }
                String obj2 = AbstractC1564Pa2.s0(str3).toString();
                if (obj2.length() == 0) {
                    JSONObject s2 = AbstractC8195vw.s("success", "message", "Batao screen pe kya text dhoondhna hai.", false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s2.put("_reason", "needs_input");
                    }
                    return s2;
                }
                boolean o = AbstractC2396Xa2.o(AbstractC1564Pa2.s0(str4).toString(), "disappear");
                int l = BU2.l(i3, 1, 600);
                long currentTimeMillis2 = System.currentTimeMillis();
                j = (l * 1000) + currentTimeMillis2;
                j2 = currentTimeMillis2;
                z = false;
                z2 = o;
                str5 = obj2;
                i4 = 0;
                i5 = l;
                mayaAccessibilityService2 = mayaAccessibilityService;
                if (mayaAccessibilityService2.getRootInActiveWindow() != null) {
                }
                if (!z3) {
                }
                z4 = false;
                int i11222 = i4 + 1;
                if (z2) {
                }
                i6 = c8565xP1.a;
                z = c8565xP1.b;
                if (i6 == 1) {
                }
            }
        }
        c8845yX = new C8845yX(this, cs);
        Object obj3 = c8845yX.Z;
        EnumC7579tT enumC7579tT22 = EnumC7579tT.N;
        i2 = c8845yX.b0;
        String str62 = "_reason";
        if (i2 != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) a;
        if (mayaAccessibilityService != null) {
        }
    }
}
