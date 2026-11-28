package defpackage;

import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import com.getmaya.android.MayaApplication;
import com.getmaya.android.R;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class U5 implements InterfaceC6659pm2 {
    public final /* synthetic */ int a;
    public final List b;
    public final Object c;

    public U5(CM1 cm1) {
        this.a = 8;
        this.c = cm1;
        this.b = TK.m("add_rule", "update_rule", "delete_rule", "list_rules");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0007. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    private final Object h(String str, JSONObject jSONObject, CS cs) {
        R31 r31 = null;
        switch (str.hashCode()) {
            case -1235872806:
                if (str.equals("add_rule")) {
                    String k = AbstractC8195vw.k("rule", jSONObject);
                    if (k.length() == 0) {
                        return AbstractC8195vw.s("success", "message", "Rule khaali hai — user ne jo bola wo ek line me likh ke dobara bhejo.", false);
                    }
                    ((CM1) this.c).a(k);
                    return AbstractC8195vw.s("success", "message", "Rule save ho gaya: \"" + k + "\". Ab se isay HAMESHA follow karo — abhi se, is session me bhi. User ko chhota sa confirm bol do.", true);
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            case -1121870576:
                if (str.equals("delete_rule")) {
                    CM1 cm1 = (CM1) this.c;
                    String k2 = AbstractC8195vw.k("find", jSONObject);
                    synchronized (cm1.b) {
                        R31 c = cm1.c(k2);
                        if (c != null) {
                            List d = cm1.d();
                            YK.y(d, new V31(c, 1));
                            cm1.e(d);
                            r31 = c;
                        }
                    }
                    return r31 == null ? AbstractC8195vw.s("success", "message", "Aisa koi rule nahi mila — list_rules se check kar lo.", false) : AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Rule hata diya: \"", r31.b, "\". Ab isay follow mat karo."), true);
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            case -573494094:
                if (str.equals("update_rule")) {
                    String k3 = AbstractC8195vw.k("find", jSONObject);
                    String k4 = AbstractC8195vw.k("rule", jSONObject);
                    if (k4.length() == 0) {
                        return AbstractC8195vw.s("success", "message", "Naya rule text khaali hai.", false);
                    }
                    CM1 cm12 = (CM1) this.c;
                    synchronized (cm12.b) {
                        try {
                            R31 c2 = cm12.c(k3);
                            if (c2 != null) {
                                CM1.f(cm12, c2.a, k4, null, 4);
                                Iterator it = cm12.d().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        Object next = it.next();
                                        if (((R31) next).a == c2.a) {
                                            r31 = next;
                                        }
                                    }
                                }
                                r31 = r31;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return r31 == null ? AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", k3, "' jaisa koi rule nahi mila. list_rules se dekh lo ya user se pooch lo ki kaunsa rule badalna hai."), false) : AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Rule update ho gaya: \"", r31.b, "\". Naya version abhi se follow karo."), true);
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            case 706801174:
                if (str.equals("list_rules")) {
                    List b = ((CM1) this.c).b();
                    return b.isEmpty() ? AbstractC8195vw.s("success", "message", "User ne abhi tak koi rule set nahi kiya.", true) : AbstractC8195vw.s("success", "message", "User ke rules:\n".concat(SK.R(b, "\n", null, null, XD1.l0, 30)), true);
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            default:
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000e. Please report as an issue. */
    private final Object i(String str, JSONObject jSONObject, CS cs) {
        switch (str.hashCode()) {
            case -1205384657:
                if (str.equals("save_script_to_notes")) {
                    WW0 ww0 = (WW0) this.c;
                    String k = AbstractC8195vw.k("notes_app", jSONObject);
                    return ww0.B(AbstractC2396Xa2.p(k) ? null : k, cs);
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            case -88305178:
                if (str.equals("script_status")) {
                    ((WW0) this.c).getClass();
                    return AbstractC8195vw.s("success", "message", C7562tO2.K(), true);
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            case 640474479:
                if (str.equals("write_video_script")) {
                    String k2 = AbstractC8195vw.k("topic", jSONObject);
                    if (AbstractC2396Xa2.p(k2)) {
                        return AbstractC8195vw.s("success", "message", "Video kis topic pe hai, wo to batao 🥺", false);
                    }
                    int optInt = jSONObject.optInt("length_minutes", 0);
                    String k3 = AbstractC8195vw.k("audience", jSONObject);
                    if (optInt <= 0 || AbstractC2396Xa2.p(k3)) {
                        return AbstractC8195vw.s("success", "message", "ASK_FIRST — abhi script mat likho. Pehle user se ek hi line me do cheez poochho: (1) video kitne minute ki chahiye, (2) kiske liye hai / kaisa vibe (funny, serious, beginner-friendly). Jawab mil jaye to write_video_script dobara call karna, dono answers ke saath.", false);
                    }
                    WW0 ww02 = (WW0) this.c;
                    int l = BU2.l(optInt, 1, 30);
                    String k4 = AbstractC8195vw.k("tone", jSONObject);
                    String k5 = AbstractC8195vw.k("language", jSONObject);
                    if (AbstractC2396Xa2.p(k5)) {
                        k5 = "hinglish";
                    }
                    DP1 dp1 = new DP1(l, k2, k3, k4, k5, AbstractC8195vw.k("extra", jSONObject));
                    String k6 = AbstractC8195vw.k("notes_app", jSONObject);
                    if (AbstractC2396Xa2.p(k6)) {
                        k6 = null;
                    }
                    OP1 op1 = ww02.a.F1;
                    if (op1 == null) {
                        return AbstractC8195vw.s("success", "message", "Abhi session ready nahi hai — ek sec baad try karo.", false);
                    }
                    if (op1.e()) {
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Ek script pehle se likhi ja rahi hai — dobara start nahi ki. ", C7562tO2.K()), false);
                    }
                    ww02.a.G1 = k6;
                    M92 m92 = MayaForegroundService.p6;
                    T5 t5 = new T5(1, 48, "Script: ".concat(AbstractC1564Pa2.p0(48, k2)), "Script shuru…", H30.N);
                    m92.getClass();
                    m92.j(null, t5);
                    if (op1.e() || !op1.b.l()) {
                        return AbstractC8195vw.s("success", "message", "Script shuru nahi ho paayi — sub-agent brain (Gemini key ya custom provider) check karo.", false);
                    }
                    synchronized (C7562tO2.W) {
                        C7562tO2.Y = dp1;
                        C7562tO2.Z = AbstractC1564Pa2.p0(70, k2);
                        C7562tO2.a0 = "";
                        C7562tO2.b0 = null;
                        C7562tO2.c0 = "Plan ban raha hai";
                        C7562tO2.X = "running";
                    }
                    op1.j = KX2.d(op1.a, null, 0, new MP1(op1, dp1, null), 3);
                    return AbstractC8195vw.s("success", "message", AbstractC6454oy.e(l, BU2.l(l, 1, 30) * 140, "Script likhna shuru kar diya — ", " minute ki video ke liye (~", " shabd). 1-3 minute lagenge. Tum baat karte raho; jab ready hoga main khud bataungi aur notes app me likhte hue dikhaungi. Abhi user ko yahi bol do — script ka content mat banao khud se."), true);
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            case 1459307056:
                if (str.equals("cancel_script")) {
                    WW0 ww03 = (WW0) this.c;
                    OP1 op12 = ww03.a.F1;
                    if (op12 == null || !op12.e()) {
                        return AbstractC8195vw.s("success", "message", "Abhi koi script likhi hi nahi ja rahi.", false);
                    }
                    op12.c();
                    KX2.d(ww03.a.N, null, 0, new C6720q11((T5) MayaForegroundService.p6.getValue(), null), 3);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("success", true);
                    jSONObject2.put("message", "Script likhna rok diya.");
                    return jSONObject2;
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            default:
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
        }
    }

    private final Object j(String str, JSONObject jSONObject, CS cs) {
        switch (str.hashCode()) {
            case -1147934027:
                if (str.equals("analysis_status")) {
                    return AbstractC8195vw.s("success", "message", C2344Wn2.i.o(((WW0) this.c).a.getApplicationContext()).h(), true);
                }
                break;
            case 108833:
                if (str.equals("review_portfolio")) {
                    return ((WW0) this.c).v(EnumC2995b9.R, "portfolio", false, jSONObject.optBoolean("show_on_board", true));
                }
                break;
            case 779288235:
                if (str.equals("scan_watchlist")) {
                    return ((WW0) this.c).v(EnumC2995b9.Q, "watchlist", false, jSONObject.optBoolean("show_on_board", true));
                }
                break;
            case 1153601123:
                if (str.equals("analyze_stock")) {
                    String k = AbstractC8195vw.k("symbol", jSONObject);
                    return AbstractC2396Xa2.p(k) ? AbstractC8195vw.s("success", "message", "Kis stock ka analysis karna hai, wo to batao 🥺", false) : ((WW0) this.c).v(EnumC2995b9.P, k, jSONObject.optBoolean("deep", false), jSONObject.optBoolean("show_on_board", true));
                }
                break;
            case 1617878785:
                if (str.equals("cancel_analysis")) {
                    WW0 ww0 = (WW0) this.c;
                    C5166jo2 c5166jo2 = ww0.a.H1;
                    if (c5166jo2 == null || !c5166jo2.f()) {
                        return AbstractC8195vw.s("success", "message", "Abhi koi analysis chal hi nahi rahi.", false);
                    }
                    F82 f82 = c5166jo2.j;
                    if (f82 != null) {
                        f82.g(null);
                    }
                    c5166jo2.j = null;
                    String str2 = c5166jo2.k;
                    if (str2 != null) {
                        c5166jo2.d.e(str2, "cancelled", "User ne cancel kiya.");
                    }
                    c5166jo2.k = null;
                    KX2.d(ww0.a.N, null, 0, new W21((T5) MayaForegroundService.p6.getValue(), null), 3);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("success", true);
                    jSONObject2.put("message", "Analysis rok di.");
                    return jSONObject2;
                }
                break;
        }
        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0128 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object k(String str, JSONObject jSONObject, CS cs) {
        C3201by2 c3201by2;
        int i;
        String k;
        String k2;
        int i2;
        U5 u5;
        String str2;
        int i3;
        int i4;
        U5 u52;
        AbstractC2951ay2 abstractC2951ay2;
        AbstractC2951ay2 abstractC2951ay22;
        if (cs instanceof C3201by2) {
            c3201by2 = (C3201by2) cs;
            int i5 = c3201by2.W;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c3201by2.W = i5 - Integer.MIN_VALUE;
                Object obj = c3201by2.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3201by2.W;
                C2384Wx2 c2384Wx2 = C2384Wx2.a;
                if (i != 0) {
                    LX2.c(obj);
                    if (!TX2.b(str, "reply_to_voice_note")) {
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str), false);
                    }
                    k = AbstractC8195vw.k("text", jSONObject);
                    if (k.length() == 0) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Kya bhejna hai? Boss ke apne shabd do — main unhi ko translate karungi.", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    k2 = AbstractC8195vw.k("chat", jSONObject);
                    if (AbstractC2396Xa2.p(k2)) {
                        k2 = null;
                    }
                    i2 = (jSONObject.has("confirmed") && jSONObject.optBoolean("confirmed", false)) ? 1 : 0;
                    if (i2 != 0) {
                        c3201by2.Q = this;
                        c3201by2.R = k;
                        c3201by2.S = k2;
                        c3201by2.T = i2;
                        c3201by2.W = 1;
                        obj = MayaForegroundService.B0(c3201by2, ((C5843mW0) this.c).a, k);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        u5 = this;
                        int i6 = i2;
                        str2 = k2;
                        i3 = i6;
                    } else {
                        u5 = this;
                        C5843mW0 c5843mW0 = (C5843mW0) u5.c;
                        c3201by2.Q = u5;
                        c3201by2.R = null;
                        c3201by2.S = null;
                        c3201by2.T = i2;
                        c3201by2.W = 2;
                        obj = MayaForegroundService.m0(c5843mW0.a, k, k2, c3201by2);
                        if (obj != enumC7579tT) {
                            return enumC7579tT;
                        }
                        i4 = i2;
                        u52 = u5;
                        abstractC2951ay22 = (AbstractC2951ay2) obj;
                        if (!(abstractC2951ay22 instanceof C2488Xx2)) {
                        }
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i4 = c3201by2.T;
                        u52 = c3201by2.Q;
                        LX2.c(obj);
                        abstractC2951ay22 = (AbstractC2951ay2) obj;
                        if (!(abstractC2951ay22 instanceof C2488Xx2)) {
                            C1531Os1 c1531Os1 = ((C2488Xx2) abstractC2951ay22).a;
                            boolean z = i4 != 0;
                            u52.getClass();
                            StringBuilder sb = new StringBuilder("CONFIRM_REQUIRED — abhi kuch bheja NAHI hai.\n\nChat: ");
                            sb.append(c1531Os1.a);
                            sb.append("\nLanguage: ");
                            String str3 = c1531Os1.b;
                            sb.append(str3);
                            sb.append("\nMatlab (ye jayega): ");
                            AbstractC3637di0.o(sb, c1531Os1.e, "\n\nBoss ko YE sunao — chat ka naam aur upar wala matlab. Asli ", str3, " text mat padhna, usse Boss ko kuch samajh nahi aayega. Poochho \"bhej dun?\". Saaf 'haan' ke baad yahi tool dobara call karo — same text ke saath aur confirmed=true.");
                            if (z) {
                                sb.append("\n(Pehli hi call me confirmed=true tha, ya Boss ke shabd badal gaye — bina sunaye ye message nahi ja sakta, isliye rok diya.)");
                            }
                            return AbstractC8195vw.s("success", "message", sb.toString(), true);
                        }
                        if (abstractC2951ay22 instanceof C2592Yx2) {
                            C2592Yx2 c2592Yx2 = (C2592Yx2) abstractC2951ay22;
                            JSONObject s2 = AbstractC8195vw.s("success", "message", c2592Yx2.a, false);
                            String str4 = c2592Yx2.b;
                            if (str4 == null || AbstractC2396Xa2.p(str4)) {
                                return s2;
                            }
                            s2.put("_reason", str4);
                            return s2;
                        }
                        if (!TX2.b(abstractC2951ay22, c2384Wx2)) {
                            if (abstractC2951ay22 instanceof C2696Zx2) {
                                return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Bhej diya — '", ((C2696Zx2) abstractC2951ay22).a, "' ki chat me."), true);
                            }
                            throw new RuntimeException();
                        }
                        JSONObject s3 = AbstractC8195vw.s("success", "message", "Preview ban nahi paaya — dobara bolo ki kya bhejna hai.", false);
                        if (AbstractC2396Xa2.p("error")) {
                            return s3;
                        }
                        s3.put("_reason", "error");
                        return s3;
                    }
                    i3 = c3201by2.T;
                    str2 = c3201by2.S;
                    k = c3201by2.R;
                    u5 = c3201by2.Q;
                    LX2.c(obj);
                }
                abstractC2951ay2 = (AbstractC2951ay2) obj;
                if (!(abstractC2951ay2 instanceof C2696Zx2)) {
                    C2696Zx2 c2696Zx2 = (C2696Zx2) abstractC2951ay2;
                    return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(AbstractC8232w42.g("Bhej diya — '", c2696Zx2.a, "' ki chat me, "), c2696Zx2.b, " me. Boss ko chhoti si line me bata do ki chala gaya."), true);
                }
                if (abstractC2951ay2 instanceof C2592Yx2) {
                    C2592Yx2 c2592Yx22 = (C2592Yx2) abstractC2951ay2;
                    JSONObject s4 = AbstractC8195vw.s("success", "message", c2592Yx22.a, false);
                    String str5 = c2592Yx22.b;
                    if (str5 != null && !AbstractC2396Xa2.p(str5)) {
                        s4.put("_reason", str5);
                    }
                    return s4;
                }
                if (!TX2.b(abstractC2951ay2, c2384Wx2)) {
                    boolean z2 = abstractC2951ay2 instanceof C2488Xx2;
                }
                String str6 = str2;
                i2 = i3;
                k2 = str6;
                C5843mW0 c5843mW02 = (C5843mW0) u5.c;
                c3201by2.Q = u5;
                c3201by2.R = null;
                c3201by2.S = null;
                c3201by2.T = i2;
                c3201by2.W = 2;
                obj = MayaForegroundService.m0(c5843mW02.a, k, k2, c3201by2);
                if (obj != enumC7579tT) {
                }
            }
        }
        c3201by2 = new C3201by2(this, cs);
        Object obj2 = c3201by2.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3201by2.W;
        C2384Wx2 c2384Wx22 = C2384Wx2.a;
        if (i != 0) {
        }
        abstractC2951ay2 = (AbstractC2951ay2) obj2;
        if (!(abstractC2951ay2 instanceof C2696Zx2)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object l(String str, JSONObject jSONObject, CS cs) {
        LB2 lb2;
        int i;
        if (cs instanceof LB2) {
            lb2 = (LB2) cs;
            int i2 = lb2.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lb2.S = i2 - Integer.MIN_VALUE;
                Object obj = lb2.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = lb2.S;
                if (i != 0) {
                    LX2.c(obj);
                    if (!TX2.b(str, "whatsapp_handle_chat")) {
                        if (!TX2.b(str, "whatsapp_stop_handling")) {
                            return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str), false);
                        }
                        C5843mW0 c5843mW0 = (C5843mW0) this.c;
                        C4090fW0 c4090fW0 = c5843mW0.a.j1;
                        String str2 = c4090fW0 != null ? c4090fW0.a : null;
                        c5843mW0.a.j1 = null;
                        C3160bo0 c3160bo0 = MayaForegroundService.p5;
                        MayaForegroundService.v6 = null;
                        c5843mW0.a.k1.clear();
                        MayaForegroundService mayaForegroundService = c5843mW0.a;
                        F82 f82 = mayaForegroundService.l1;
                        if (f82 != null) {
                            f82.g(null);
                        }
                        mayaForegroundService.l1 = null;
                        return AbstractC8195vw.s("success", "message", str2 != null ? AbstractC1815Rl1.g("'", str2, "' wali chat ab main handle nahi kar rahi — wapas tumhare haath me 😊.") : "Abhi koi chat main handle nahi kar rahi thi.", true);
                    }
                    String k = AbstractC8195vw.k("name", jSONObject);
                    if (k.length() == 0) {
                        return AbstractC8195vw.s("success", "message", "Kis se baat karni hai — naam batao?", false);
                    }
                    C5843mW0 c5843mW02 = (C5843mW0) this.c;
                    boolean optBoolean = jSONObject.optBoolean("business", false);
                    boolean optBoolean2 = jSONObject.optBoolean("is_group", false);
                    lb2.S = 1;
                    obj = c5843mW02.f(k, optBoolean, optBoolean2, lb2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return AbstractC8195vw.s("success", "message", (String) obj, true);
            }
        }
        lb2 = new LB2(this, cs);
        Object obj2 = lb2.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = lb2.S;
        if (i != 0) {
        }
        return AbstractC8195vw.s("success", "message", (String) obj2, true);
    }

    public static JSONObject m(C6251o90 c6251o90) {
        JSONObject i = IB0.i("success", c6251o90.a);
        i.put("message", c6251o90.b);
        String str = c6251o90.c;
        if (str != null && !AbstractC2396Xa2.p(str)) {
            i.put("_reason", str);
        }
        return i;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return this.b;
            case 2:
                return this.b;
            case 3:
                return this.b;
            case 4:
                return this.b;
            case 5:
                return this.b;
            case 6:
                return this.b;
            case 7:
                return this.b;
            case 8:
                return this.b;
            case 9:
                return this.b;
            case 10:
                return this.b;
            case 11:
                return this.b;
            case 12:
                return this.b;
            case TYPE_UINT32_VALUE:
                return this.b;
            case TYPE_ENUM_VALUE:
                return this.b;
            case 15:
                return this.b;
            default:
                return this.b;
        }
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        switch (this.a) {
            case 0:
                return TK.m(C0573Fm2.a("run_agent_task"), C0573Fm2.a("cancel_agent_task"), C0573Fm2.a("guide_task"));
            case 1:
                return TK.m(C0573Fm2.a("start_commentary"), C0573Fm2.a("stop_commentary"));
            case 2:
                return TK.m(C0573Fm2.a("whose_face"), C0573Fm2.a("enroll_face"), C0573Fm2.a("who_is_in_photo"), C0573Fm2.a("photos_of_person"), C0573Fm2.a("copy_photos_to_folder"), C0573Fm2.a("share_photo_with_everyone_in_it"), C0573Fm2.a("watchman_mode"), C0573Fm2.a("list_faces"), C0573Fm2.a("forget_face"));
            case 3:
                return TK.m(C0573Fm2.a("huntercode_task"), C0573Fm2.a("huntercode_list_projects"), C0573Fm2.a("huntercode_open"), C0573Fm2.a("huntercode_push_github"), C0573Fm2.a("huntercode_deploy"));
            case 4:
                return TK.m(C0573Fm2.a("run_mission"), C0573Fm2.a("mission_status"), C0573Fm2.a("cancel_mission"));
            case 5:
                return Collections.singletonList(C0573Fm2.a("mute_mic"));
            case 6:
                return Collections.singletonList(C0573Fm2.a("switch_persona"));
            case 7:
                return TK.m(C0573Fm2.a("deep_research"), C0573Fm2.a("research_status"), C0573Fm2.a("cancel_research"));
            case 8:
                return TK.m(C0573Fm2.a("add_rule"), C0573Fm2.a("update_rule"), C0573Fm2.a("delete_rule"), C0573Fm2.a("list_rules"));
            case 9:
                return TK.m(C0573Fm2.a("read_screen_text"), C0573Fm2.a("start_screen_share"), C0573Fm2.a("stop_screen_share"));
            case 10:
                return TK.m(C0573Fm2.a("write_video_script"), C0573Fm2.a("script_status"), C0573Fm2.a("save_script_to_notes"), C0573Fm2.a("cancel_script"));
            case 11:
                return Collections.singletonList(C0573Fm2.a("take_selfie"));
            case 12:
                return TK.m(C0573Fm2.a("analyze_stock"), C0573Fm2.a("scan_watchlist"), C0573Fm2.a("review_portfolio"), C0573Fm2.a("analysis_status"), C0573Fm2.a("cancel_analysis"));
            case TYPE_UINT32_VALUE:
                return Collections.singletonList(C0573Fm2.a("reply_to_voice_note"));
            case TYPE_ENUM_VALUE:
                return TK.m(C0573Fm2.a("watch_for"), C0573Fm2.a("list_watches"), C0573Fm2.a("cancel_watch"));
            case 15:
                return TK.m(C0573Fm2.a("whatsapp_handle_chat"), C0573Fm2.a("whatsapp_stop_handling"));
            default:
                return TK.m(C0573Fm2.a("open_whiteboard"), C0573Fm2.a("close_whiteboard"), C0573Fm2.a("draw_on_whiteboard"), C0573Fm2.a("clear_whiteboard"));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:408:0x0836. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:437:0x089c. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0712  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0719  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0839  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0841  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x0848  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x084f  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0856  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x085d  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x0864  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x086b  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0879  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x0880  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x0887  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x088d  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x0c1b  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x0c23  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0187  */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        C9109za1 c9109za1;
        boolean x;
        boolean o;
        String b;
        String str2;
        U41 u41;
        C6501p90 c6501p90;
        JSONObject s;
        U5 u5;
        U5 u52;
        U5 u53;
        U5 u54;
        U5 u55;
        U5 u56;
        U5 u57;
        U5 u58;
        U5 u59;
        C6251o90 c6251o90;
        boolean z;
        EnumC0392Dt1 enumC0392Dt1;
        List m0;
        String obj;
        C5332kT1 c5332kT1;
        int i;
        C5081jT1 c5081jT1;
        JSONObject i2;
        String str3;
        int i3 = 10;
        char c = 1;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                int hashCode = str.hashCode();
                if (hashCode != -547558221) {
                    if (hashCode != -234357404) {
                        if (hashCode == 65548520 && str.equals("guide_task")) {
                            String k = AbstractC8195vw.k("instruction", jSONObject);
                            if (AbstractC2396Xa2.p(k)) {
                                return AbstractC8195vw.s("success", "message", "Kya batana hai wo to bolo.", false);
                            }
                            C5843mW0 c5843mW0 = (C5843mW0) this.c;
                            C9109za1 c9109za12 = c5843mW0.a.D1;
                            if (c9109za12 != null) {
                                if (!c9109za12.k()) {
                                    c9109za12 = null;
                                }
                                if (c9109za12 != null) {
                                    if (!AbstractC2396Xa2.p(k)) {
                                        c9109za12.p = k;
                                    }
                                    return AbstractC8195vw.s("success", "message", "Theek hai, chal rahe kaam ko wahin bata diya — usi hisaab se aage karegi.", true);
                                }
                            }
                            S5 s5 = c5843mW0.a.C1;
                            if (s5 != null) {
                                S5 s52 = s5.m() ? s5 : null;
                                if (s52 != null) {
                                    if (!AbstractC2396Xa2.p(k)) {
                                        s52.k = k;
                                    }
                                    return AbstractC8195vw.s("success", "message", "Theek hai, chal rahe kaam ko wahin bata diya — usi hisaab se aage karegi.", true);
                                }
                            }
                            return AbstractC8195vw.s("success", "message", "Abhi koi task chal hi nahi raha — guide karne ke liye pehle task start karo.", false);
                        }
                    } else if (str.equals("cancel_agent_task")) {
                        C5843mW0 c5843mW02 = (C5843mW0) this.c;
                        S5 s53 = c5843mW02.a.C1;
                        if (s53 != null) {
                            if (!s53.m()) {
                                s53 = null;
                            }
                            if (s53 != null) {
                                s53.e();
                                KX2.d(c5843mW02.a.N, null, 0, new C5593lW0((T5) MayaForegroundService.p6.getValue(), null), 3);
                                o = true;
                                if (!o) {
                                    return AbstractC8195vw.s("success", "message", "Task cancel kar diya.", true);
                                }
                                JSONObject s2 = AbstractC8195vw.s("success", "message", "Koi task chal hi nahi raha tha.", false);
                                if (AbstractC2396Xa2.p("nothing_to_do")) {
                                    return s2;
                                }
                                s2.put("_reason", "nothing_to_do");
                                return s2;
                            }
                        }
                        o = MayaForegroundService.o(c5843mW02.a);
                        if (!o) {
                        }
                    }
                } else if (str.equals("run_agent_task")) {
                    String k2 = AbstractC8195vw.k("task", jSONObject);
                    if (AbstractC2396Xa2.p(k2)) {
                        return AbstractC8195vw.s("success", "message", "Task khaali hai — bata kya karna hai.", false);
                    }
                    S5 s54 = ((C5843mW0) this.c).a.C1;
                    if ((s54 != null && s54.m()) == true) {
                        return AbstractC8195vw.s("success", "message", "Pehle wala task abhi chal raha hai — uske khatam hone do ya cancel karo.", false);
                    }
                    C5843mW0 c5843mW03 = (C5843mW0) this.c;
                    S5 s55 = c5843mW03.a.C1;
                    if (s55 != null && ((c9109za1 = c5843mW03.a.D1) == null || !c9109za1.k())) {
                        c5843mW03.a.getClass();
                        String str4 = (String) SK.M(new C6534pH1("[.,\\n]").h(0, AbstractC1564Pa2.s0(k2).toString()));
                        String obj2 = str4 != null ? AbstractC1564Pa2.s0(AbstractC1564Pa2.p0(48, str4)).toString() : null;
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        if (AbstractC2396Xa2.p(obj2)) {
                            obj2 = "Task";
                        }
                        Set set = S5.l;
                        x = s55.x(obj2, k2, null, null);
                    } else {
                        x = false;
                    }
                    return x ? AbstractC8195vw.s("success", "message", "Background agent ko task de diya - wo abhi SHURU hua hai, kuch poora nahi hua. Ho jaane ya atakne pe report aayegi; tab tak user ko sirf itna bolo ki kaam shuru kiya hai, 'ho gaya' ya 'upload ho raha hai' jaisa kuch MAT bolo.", true).put("started", true) : AbstractC8195vw.s("success", "message", "Task shuru nahi ho paya — sub-agent key (Groq/OpenRouter) Settings > Advanced me check karo.", false);
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            case 1:
                if (!TX2.b(str, "start_commentary")) {
                    if (!TX2.b(str, "stop_commentary")) {
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str), false);
                    }
                    C5843mW0 c5843mW04 = (C5843mW0) this.c;
                    c5843mW04.getClass();
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    MayaForegroundService mayaForegroundService = c5843mW04.a;
                    mayaForegroundService.l3();
                    mayaForegroundService.H4.c();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("success", true);
                    jSONObject2.put("message", "Commentary band kar di.");
                    return jSONObject2;
                }
                String optString = jSONObject.optString("game", "");
                if (!(!AbstractC2396Xa2.p(optString))) {
                    optString = null;
                }
                C5843mW0 c5843mW05 = (C5843mW0) this.c;
                XO xo = c5843mW05.a.Q;
                if ((xo == null || !xo.g()) && (b = c5843mW05.a.H4.b(Float.valueOf(2.0f))) != null) {
                    if (c5843mW05.a.H4.a) {
                        c5843mW05.a.f1 = true;
                        c5843mW05.a.g1 = optString;
                    }
                    str2 = b;
                } else {
                    c5843mW05.a.f1 = true;
                    c5843mW05.a.g1 = optString;
                    String D1 = c5843mW05.a.D1(optString);
                    if (D1 != null && (u41 = c5843mW05.a.O) != null) {
                        U41.V(u41, D1, false, false, 6);
                    }
                    c5843mW05.a.a3();
                    str2 = null;
                }
                return str2 == null ? AbstractC8195vw.s("success", "message", "Commentary mode ON — ab main screen dekh ke chalti rahungi.", true) : AbstractC8195vw.s("success", "message", str2, false);
            case 2:
                if (cs instanceof C6501p90) {
                    c6501p90 = (C6501p90) cs;
                    int i4 = c6501p90.T;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        c6501p90.T = i4 - Integer.MIN_VALUE;
                        Object obj3 = c6501p90.R;
                        EnumC7579tT enumC7579tT = EnumC7579tT.N;
                        switch (c6501p90.T) {
                            case 0:
                                LX2.c(obj3);
                                int hashCode2 = str.hashCode();
                                C5100jY0 c5100jY0 = (C5100jY0) this.c;
                                switch (hashCode2) {
                                    case -1614459124:
                                        if (str.equals("who_is_in_photo")) {
                                            String k3 = AbstractC8195vw.k("photo", jSONObject);
                                            if (k3.length() == 0) {
                                                k3 = AbstractC8195vw.k("path", jSONObject);
                                            }
                                            c6501p90.Q = this;
                                            c6501p90.T = 4;
                                            obj3 = c5100jY0.m(k3, c6501p90);
                                            if (obj3 == enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                            u5 = this;
                                            u5.getClass();
                                            s = m((C6251o90) obj3);
                                            return s;
                                        }
                                        s = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                                        return s;
                                    case -1383647907:
                                        if (str.equals("share_photo_with_everyone_in_it")) {
                                            String k4 = AbstractC8195vw.k("photos", jSONObject);
                                            int optInt = jSONObject.optInt("newest", 1);
                                            String k5 = AbstractC8195vw.k("caption", jSONObject);
                                            boolean optBoolean = jSONObject.optBoolean("confirmed", false);
                                            c6501p90.Q = this;
                                            c6501p90.T = 7;
                                            obj3 = ((C5100jY0) this.c).j(k4, optInt, k5, optBoolean, c6501p90);
                                            if (obj3 == enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                            u52 = this;
                                            u52.getClass();
                                            s = m((C6251o90) obj3);
                                            return s;
                                        }
                                        s = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                                        return s;
                                    case -1153705617:
                                        if (str.equals("forget_face")) {
                                            String k6 = AbstractC8195vw.k("name", jSONObject);
                                            boolean optBoolean2 = jSONObject.optBoolean("confirmed", false);
                                            c6501p90.Q = this;
                                            c6501p90.T = 11;
                                            obj3 = c5100jY0.d(c6501p90, k6, optBoolean2);
                                            if (obj3 == enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                            u53 = this;
                                            u53.getClass();
                                            s = m((C6251o90) obj3);
                                            return s;
                                        }
                                        s = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                                        return s;
                                    case -1009886210:
                                        if (str.equals("copy_photos_to_folder")) {
                                            String k7 = AbstractC8195vw.k("name", jSONObject);
                                            String k8 = AbstractC8195vw.k("folder", jSONObject);
                                            c6501p90.Q = this;
                                            c6501p90.T = 6;
                                            obj3 = c5100jY0.b(k7, k8, c6501p90);
                                            if (obj3 == enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                            u54 = this;
                                            u54.getClass();
                                            s = m((C6251o90) obj3);
                                            return s;
                                        }
                                        s = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                                        return s;
                                    case -709101994:
                                        if (str.equals("enroll_face")) {
                                            String k9 = AbstractC8195vw.k("name", jSONObject);
                                            String lowerCase = AbstractC8195vw.k("role", jSONObject).toLowerCase(Locale.ROOT);
                                            c6501p90.Q = this;
                                            c6501p90.T = 2;
                                            obj3 = c5100jY0.c(k9, lowerCase, c6501p90);
                                            if (obj3 == enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                            u55 = this;
                                            u55.getClass();
                                            s = m((C6251o90) obj3);
                                            return s;
                                        }
                                        s = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                                        return s;
                                    case -62121161:
                                        if (str.equals("watchman_mode")) {
                                            String lowerCase2 = AbstractC8195vw.k("action", jSONObject).toLowerCase(Locale.ROOT);
                                            if (AbstractC2396Xa2.u(lowerCase2, "stop", false)) {
                                                c6501p90.Q = this;
                                                c6501p90.T = 8;
                                                obj3 = c5100jY0.k(false, false, c6501p90);
                                                if (obj3 == enumC7579tT) {
                                                    return enumC7579tT;
                                                }
                                                u56 = this;
                                                c6251o90 = (C6251o90) obj3;
                                                u56.getClass();
                                                s = m(c6251o90);
                                                return s;
                                            }
                                            if (AbstractC2396Xa2.u(lowerCase2, "who", false) || AbstractC2396Xa2.u(lowerCase2, "kaun", false)) {
                                                c6501p90.Q = this;
                                                c6501p90.T = 9;
                                                obj3 = c5100jY0.l(c6501p90);
                                                if (obj3 == enumC7579tT) {
                                                    return enumC7579tT;
                                                }
                                                u56 = this;
                                                c6251o90 = (C6251o90) obj3;
                                                u56.getClass();
                                                s = m(c6251o90);
                                                return s;
                                            }
                                            if (jSONObject.has("names") && jSONObject.optBoolean("names")) {
                                                z2 = true;
                                            }
                                            c6501p90.Q = this;
                                            c6501p90.T = 10;
                                            obj3 = c5100jY0.k(true, z2, c6501p90);
                                            if (obj3 == enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                            u56 = this;
                                            c6251o90 = (C6251o90) obj3;
                                            u56.getClass();
                                            s = m(c6251o90);
                                            return s;
                                        }
                                        s = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                                        return s;
                                    case 658059391:
                                        if (str.equals("photos_of_person")) {
                                            String k10 = AbstractC8195vw.k("name", jSONObject);
                                            c6501p90.Q = this;
                                            c6501p90.T = 5;
                                            obj3 = c5100jY0.i(k10, c6501p90);
                                            if (obj3 == enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                            u57 = this;
                                            u57.getClass();
                                            s = m((C6251o90) obj3);
                                            return s;
                                        }
                                        s = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                                        return s;
                                    case 695114453:
                                        if (str.equals("list_faces")) {
                                            c6501p90.Q = this;
                                            c6501p90.T = 3;
                                            obj3 = c5100jY0.e(c6501p90);
                                            if (obj3 == enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                            u58 = this;
                                            u58.getClass();
                                            s = m((C6251o90) obj3);
                                            return s;
                                        }
                                        s = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                                        return s;
                                    case 1237567148:
                                        if (str.equals("whose_face")) {
                                            String str5 = AbstractC2396Xa2.u(AbstractC8195vw.k("camera", jSONObject).toLowerCase(Locale.ROOT), "back", false) ? "back" : "front";
                                            c6501p90.Q = this;
                                            c6501p90.T = 1;
                                            obj3 = c5100jY0.n(str5, c6501p90);
                                            if (obj3 == enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                            u59 = this;
                                            u59.getClass();
                                            s = m((C6251o90) obj3);
                                            return s;
                                        }
                                        s = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                                        return s;
                                    default:
                                        s = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                                        return s;
                                }
                            case 1:
                                u59 = c6501p90.Q;
                                LX2.c(obj3);
                                u59.getClass();
                                s = m((C6251o90) obj3);
                                return s;
                            case 2:
                                u55 = c6501p90.Q;
                                LX2.c(obj3);
                                u55.getClass();
                                s = m((C6251o90) obj3);
                                return s;
                            case 3:
                                u58 = c6501p90.Q;
                                LX2.c(obj3);
                                u58.getClass();
                                s = m((C6251o90) obj3);
                                return s;
                            case 4:
                                u5 = c6501p90.Q;
                                LX2.c(obj3);
                                u5.getClass();
                                s = m((C6251o90) obj3);
                                return s;
                            case 5:
                                u57 = c6501p90.Q;
                                LX2.c(obj3);
                                u57.getClass();
                                s = m((C6251o90) obj3);
                                return s;
                            case 6:
                                u54 = c6501p90.Q;
                                LX2.c(obj3);
                                u54.getClass();
                                s = m((C6251o90) obj3);
                                return s;
                            case 7:
                                u52 = c6501p90.Q;
                                LX2.c(obj3);
                                u52.getClass();
                                s = m((C6251o90) obj3);
                                return s;
                            case 8:
                                u56 = c6501p90.Q;
                                LX2.c(obj3);
                                c6251o90 = (C6251o90) obj3;
                                u56.getClass();
                                s = m(c6251o90);
                                return s;
                            case 9:
                                u56 = c6501p90.Q;
                                LX2.c(obj3);
                                c6251o90 = (C6251o90) obj3;
                                u56.getClass();
                                s = m(c6251o90);
                                return s;
                            case 10:
                                u56 = c6501p90.Q;
                                LX2.c(obj3);
                                c6251o90 = (C6251o90) obj3;
                                u56.getClass();
                                s = m(c6251o90);
                                return s;
                            case 11:
                                u53 = c6501p90.Q;
                                LX2.c(obj3);
                                u53.getClass();
                                s = m((C6251o90) obj3);
                                return s;
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                }
                c6501p90 = new C6501p90(this, cs);
                Object obj32 = c6501p90.R;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                switch (c6501p90.T) {
                }
            case 3:
                switch (str.hashCode()) {
                    case -368957226:
                        if (str.equals("huntercode_push_github")) {
                            return q(jSONObject, cs);
                        }
                        break;
                    case -133444132:
                        if (str.equals("huntercode_open")) {
                            return p(jSONObject);
                        }
                        break;
                    case -133309161:
                        if (str.equals("huntercode_task")) {
                            return s(jSONObject, cs);
                        }
                        break;
                    case 284457977:
                        if (str.equals("huntercode_deploy")) {
                            return g(jSONObject, cs);
                        }
                        break;
                    case 1237067689:
                        if (str.equals("huntercode_list_projects")) {
                            return o(cs);
                        }
                        break;
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            case 4:
                int hashCode3 = str.hashCode();
                WW0 ww0 = (WW0) this.c;
                if (hashCode3 != -511658491) {
                    if (hashCode3 != 1431780551) {
                        if (hashCode3 == 1964910552 && str.equals("run_mission")) {
                            String k11 = AbstractC8195vw.k("task", jSONObject);
                            String k12 = AbstractC8195vw.k("skill", jSONObject);
                            String str6 = AbstractC2396Xa2.p(k12) ? null : k12;
                            boolean z3 = jSONObject.has("termux") && jSONObject.optBoolean("termux", false);
                            if (AbstractC2396Xa2.p(k11)) {
                                return AbstractC8195vw.s("success", "message", "Mission khaali hai — pehle batao poora kaam kya hai.", false);
                            }
                            ww0.getClass();
                            C3160bo0 c3160bo02 = MayaForegroundService.p5;
                            return ww0.a.f3(k11, str6, z3);
                        }
                    } else if (str.equals("cancel_mission")) {
                        return MayaForegroundService.o(ww0.a) ? AbstractC8195vw.s("success", "message", "Mission cancel kar diya.", true) : AbstractC8195vw.s("success", "message", "Koi mission chal hi nahi raha tha.", false);
                    }
                } else if (str.equals("mission_status")) {
                    return AbstractC8195vw.s("success", "message", ww0.h(), true);
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            case 5:
                if (!TX2.b(str, "mute_mic")) {
                    return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str), false);
                }
                String c2 = C8266wD0.c(3, 0L);
                if (AbstractC5749m82.i(c2, AbstractC5749m82.L) == 2) {
                    if (c2 == null) {
                        c2 = "";
                    }
                    JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Nahi kiya — user ne 'mute' nahi bola tha (suna: \"", AbstractC1564Pa2.p0(60, c2), "\"). Agar tumne abhi 'mute ho rahi hoon' bola tha to seedha keh do ki mute nahi hui aur tum sun rahi ho. Baat jaari rakho; user sach me 'mute' bole tabhi ye tool call karo."), false);
                    if (AbstractC2396Xa2.p("needs_input")) {
                        return s3;
                    }
                    s3.put("_reason", "needs_input");
                    return s3;
                }
                MayaForegroundService mayaForegroundService2 = ((C5843mW0) this.c).a;
                U41 u412 = mayaForegroundService2.O;
                if (u412 != null) {
                    if (mayaForegroundService2.y0 || mayaForegroundService2.d0) {
                        z = mayaForegroundService2.y0;
                    } else if (mayaForegroundService2.c0 && !mayaForegroundService2.t0) {
                        mayaForegroundService2.y0 = true;
                        M92 m92 = MayaForegroundService.y6;
                        Boolean bool = Boolean.TRUE;
                        m92.getClass();
                        m92.j(null, bool);
                        u412.e0.n0();
                        mayaForegroundService2.E2();
                        mayaForegroundService2.i3();
                        mayaForegroundService2.j3();
                        mayaForegroundService2.z3(R.string.system_status_muted);
                        W5.c("MUTE by voice — mic handed to wake listener, session alive");
                        z = true;
                    }
                    return !z ? AbstractC8195vw.s("success", "message", "Ok jaan, main mute ho rahi hoon 🔇 — 'Hey Maya' bolke wapas jaga lena 💕", true) : AbstractC8195vw.s("success", "message", "Abhi mute nahi kar paayi (session active nahi ya wake-word band hai). Settings me wake word on hona chahiye.", false);
                }
                z = false;
                if (!z) {
                }
                break;
            case 6:
                if (!TX2.b(str, "switch_persona")) {
                    return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str), false);
                }
                if (AbstractC5160jn0.b(C8266wD0.c(3, 0L))) {
                    W5.c("PERSONA switch refused: the user's words ask for a voice, not a persona");
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("success", false);
                    jSONObject3.put("message", "User ne kisi persona ka naam nahi liya - usne sirf AWAAZ badalne ko kaha. Persona NAHI badla, aur 'Friday ko bulaun?' ya 'Venom ko bulaun?' mat poochho. Isi persona ki awaaz badalne ke liye ABHI: run_tool(tool=\"maya_settings\", args_json='{\"action\":\"set\",\"key\":\"voice\",\"value\":\"next\"}') - value me 'next' (koi doosri awaaz), ya user ka bola hua andaaz ('sweet', 'bhaari', 'soft', 'young'), ya awaaz ka naam. Persona tabhi badlo jab user khud naam le (Friday, Venom, Jarvis, Maya) ya ladke / ladki ki awaaz maange.");
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        jSONObject3.put("_reason", "needs_input");
                    }
                    return jSONObject3;
                }
                String optString2 = jSONObject.optString("persona");
                List list = AbstractC0600Ft1.a;
                String lowerCase3 = (optString2 == null || (obj = AbstractC1564Pa2.s0(optString2).toString()) == null) ? null : obj.toLowerCase(Locale.ROOT);
                if (lowerCase3 == null) {
                    lowerCase3 = "";
                }
                if (lowerCase3.length() == 0) {
                    enumC0392Dt1 = null;
                } else {
                    List<C7935ut1> list2 = AbstractC0600Ft1.a;
                    for (C7935ut1 c7935ut1 : list2) {
                        if (!lowerCase3.equals(c7935ut1.a.N)) {
                            List list3 = c7935ut1.d;
                            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                Iterator it = list3.iterator();
                                while (it.hasNext()) {
                                    if (TX2.b((String) it.next(), lowerCase3)) {
                                    }
                                }
                            }
                        }
                        enumC0392Dt1 = c7935ut1.a;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (C7935ut1 c7935ut12 : list2) {
                        List list4 = c7935ut12.d;
                        ArrayList arrayList2 = new ArrayList(UK.t(list4, i3));
                        Iterator it2 = list4.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(new C1727Qp1((String) it2.next(), c7935ut12.a));
                        }
                        YK.w(arrayList2, arrayList);
                        i3 = 10;
                    }
                    Iterator it3 = SK.k0(arrayList, new C8403wl1(7)).iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            C1727Qp1 c1727Qp1 = (C1727Qp1) it3.next();
                            String str7 = (String) c1727Qp1.N;
                            EnumC0392Dt1 enumC0392Dt12 = (EnumC0392Dt1) c1727Qp1.O;
                            if ((!AbstractC2396Xa2.p(str7)) && AbstractC1564Pa2.x(lowerCase3, str7, false)) {
                                enumC0392Dt1 = enumC0392Dt12;
                            }
                        } else {
                            enumC0392Dt1 = null;
                        }
                    }
                }
                boolean optBoolean3 = jSONObject.optBoolean("confirmed", false);
                EnumC0392Dt1 enumC0392Dt13 = ((WW0) this.c).a.J2;
                Objects.toString(enumC0392Dt1);
                Objects.toString(enumC0392Dt13);
                if (enumC0392Dt1 == null) {
                    return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", optString2, "' naam ka koi persona nahi hai. Available: Maya, Friday, Venom."), false);
                }
                if (enumC0392Dt1 == ((WW0) this.c).a.J2) {
                    return AbstractC8195vw.s("success", "message", AbstractC5894mj.j(AbstractC0600Ft1.a(enumC0392Dt1).b, " toh already yahin hai!"), true);
                }
                String str8 = AbstractC0600Ft1.a(enumC0392Dt1).b;
                if (!optBoolean3) {
                    return AbstractC8195vw.s("success", "message", AT0.i("CONFIRM_REQUIRED — abhi switch mat karo. Pehle user se chhota sa poochho \"", str8, " ko bulaun?\" aur uske saaf 'haan' ka intezaar karo. Jab wo confirm kar de, tabhi switch_persona dobara call karo persona='", enumC0392Dt1.N, "' aur confirmed=true ke saath."), true);
                }
                WW0 ww02 = (WW0) this.c;
                EnumC0392Dt1 enumC0392Dt14 = ww02.a.J2;
                U41 u413 = ww02.a.O;
                enumC0392Dt1.toString();
                Objects.toString(enumC0392Dt14);
                if (enumC0392Dt1 != ww02.a.J2) {
                    MayaForegroundService mayaForegroundService3 = ww02.a;
                    if (mayaForegroundService3.O != null) {
                        String str9 = AbstractC0600Ft1.a(enumC0392Dt1).b;
                        String str10 = AbstractC0600Ft1.a(mayaForegroundService3.J2).b;
                        synchronized (mayaForegroundService3.W2) {
                            try {
                                ArrayList arrayList3 = mayaForegroundService3.W2;
                                ArrayList arrayList4 = new ArrayList();
                                Iterator it4 = arrayList3.iterator();
                                while (it4.hasNext()) {
                                    Object next = it4.next();
                                    if (!AbstractC2396Xa2.u(((QC) next).b, "[", false)) {
                                        arrayList4.add(next);
                                    }
                                }
                                m0 = SK.m0(2, arrayList4);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        String R = m0.isEmpty() ? "halki si baat ho rahi thi" : SK.R(m0, "; ", null, null, new C3334cV0(str10, c == true ? 1 : 0), 30);
                        String r2 = MayaForegroundService.r2(AbstractC0600Ft1.b(enumC0392Dt1) ? "servicePersonaFeminine" : "servicePersonaMasculine", new C1727Qp1[0]);
                        if (r2 == null) {
                            r2 = "";
                        }
                        String r22 = MayaForegroundService.r2("servicePersonaSwitch", new C1727Qp1("name", str9), new C1727Qp1("genderRule", r2), new C1727Qp1("speaker", str10), new C1727Qp1("context", R));
                        ww02.a.J2 = enumC0392Dt1;
                        M92 m922 = MayaForegroundService.I6;
                        m922.getClass();
                        m922.j(null, enumC0392Dt1);
                        ww02.a.K2 = r22;
                        ww02.a.M2 = false;
                        MayaForegroundService mayaForegroundService4 = ww02.a;
                        mayaForegroundService4.b2 = 0;
                        InterfaceC1974Sz0 interfaceC1974Sz0 = mayaForegroundService4.a2;
                        if (interfaceC1974Sz0 != null) {
                            interfaceC1974Sz0.g(null);
                        }
                        MayaForegroundService mayaForegroundService5 = ww02.a;
                        mayaForegroundService5.a2 = KX2.d(mayaForegroundService5.N, null, 0, new F01(mayaForegroundService5, null), 3);
                    }
                }
                return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Theek hai, ", str8, " ko bula raha hoon..."), true);
            case 7:
                int hashCode4 = str.hashCode();
                if (hashCode4 != -2003538496) {
                    C3160bo0 c3160bo03 = C0628Ga1.k;
                    if (hashCode4 != -1021591666) {
                        if (hashCode4 == 2008225558 && str.equals("research_status")) {
                            return AbstractC8195vw.s("success", "message", c3160bo03.p(((C5843mW0) this.c).a.getApplicationContext()).m(), true);
                        }
                    } else if (str.equals("deep_research")) {
                        String k13 = AbstractC8195vw.k("topic", jSONObject);
                        if (AbstractC2396Xa2.p(k13)) {
                            return AbstractC8195vw.s("success", "message", "Kis cheez pe research karni hai, wo to batao 🥺", false);
                        }
                        C5843mW0 c5843mW06 = (C5843mW0) this.c;
                        boolean optBoolean4 = jSONObject.optBoolean("deep", false);
                        boolean optBoolean5 = jSONObject.optBoolean("show_on_board", true);
                        C4796iK1 c4796iK1 = c5843mW06.a.E1;
                        if (c4796iK1 == null) {
                            return AbstractC8195vw.s("success", "message", "Abhi session ready nahi hai — ek sec baad try karo.", false);
                        }
                        if (c4796iK1.e()) {
                            return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Ek research pehle se chal rahi hai — dobara start nahi ki. ", c3160bo03.p(c5843mW06.a.getApplicationContext()).m()), false);
                        }
                        C6323oR0 c6323oR0 = c5843mW06.a.M1;
                        if (c6323oR0 != null && c6323oR0.j()) {
                            return AbstractC8195vw.s("success", "message", "Abhi marketing ka kaam chal raha hai — pehle wo khatam hone do, phir research chalati hoon.", false);
                        }
                        c5843mW06.a.K1 = optBoolean5;
                        M92 m923 = MayaForegroundService.p6;
                        T5 t5 = new T5(1, 48, "Research: ".concat(AbstractC1564Pa2.p0(48, k13)), "Research shuru…", H30.N);
                        m923.getClass();
                        m923.j(null, t5);
                        if (!c4796iK1.e()) {
                            if (c4796iK1.b.l()) {
                                c4796iK1.h = KX2.d(c4796iK1.a, null, 0, new C4043fK1(c4796iK1, k13, optBoolean4, null), 3);
                                return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Research shuru kar di — ", optBoolean4 ? "gehri" : "normal", " wali. 3-8 minute lagenge, background me chalti rahegi. Tum baat karte raho, done hote hi main khud bata dungi. Beech me research_status se poochh sakti ho."), true);
                            }
                            c4796iK1.g.i(Boolean.FALSE, k13, "Research ke liye sub-agent brain chahiye — Gemini key Settings me daal do.");
                        }
                        return AbstractC8195vw.s("success", "message", "Research shuru nahi ho paayi — sub-agent brain (Gemini key ya custom provider) check karo.", false);
                    }
                } else if (str.equals("cancel_research")) {
                    C5843mW0 c5843mW07 = (C5843mW0) this.c;
                    C4796iK1 c4796iK12 = c5843mW07.a.E1;
                    if (c4796iK12 == null || !c4796iK12.e()) {
                        return AbstractC8195vw.s("success", "message", "Abhi koi research chal hi nahi rahi.", false);
                    }
                    F82 f82 = c4796iK12.h;
                    if (f82 != null) {
                        f82.g(null);
                    }
                    c4796iK12.h = null;
                    String str11 = c4796iK12.i;
                    if (str11 != null) {
                        c4796iK12.d.d(str11, "cancelled", "User ne cancel kiya.");
                    }
                    c4796iK12.i = null;
                    KX2.d(c5843mW07.a.N, null, 0, new V01((T5) MayaForegroundService.p6.getValue(), null), 3);
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("success", true);
                    jSONObject4.put("message", "Research rok di.");
                    return jSONObject4;
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            case 8:
                return h(str, jSONObject, cs);
            case 9:
                int hashCode5 = str.hashCode();
                if (hashCode5 != -504183031) {
                    if (hashCode5 != 1821009769) {
                        if (hashCode5 == 2132322295 && str.equals("read_screen_text")) {
                            return r(cs);
                        }
                    } else if (str.equals("stop_screen_share")) {
                        ((C0267Co0) this.c).c();
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("success", true);
                        jSONObject5.put("message", "Screen sharing stopped.");
                        return jSONObject5;
                    }
                } else if (str.equals("start_screen_share")) {
                    String b2 = ((C0267Co0) this.c).b(null);
                    if (b2 == null) {
                        return AbstractC8195vw.s("success", "message", "Screen sharing started — you can now see the screen.", true);
                    }
                    if (((C0267Co0) this.c).a) {
                        return e(cs);
                    }
                    JSONObject s4 = AbstractC8195vw.s("success", "message", b2, false);
                    if (AbstractC2396Xa2.p("error")) {
                        return s4;
                    }
                    s4.put("_reason", "error");
                    return s4;
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            case 10:
                return i(str, jSONObject, cs);
            case 11:
                if (cs instanceof C5332kT1) {
                    c5332kT1 = (C5332kT1) cs;
                    int i5 = c5332kT1.S;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        c5332kT1.S = i5 - Integer.MIN_VALUE;
                        Object obj4 = c5332kT1.Q;
                        EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
                        i = c5332kT1.S;
                        if (i != 0) {
                            LX2.c(obj4);
                            if (!TX2.b(str, "take_selfie")) {
                                return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str), false);
                            }
                            String k14 = AbstractC8195vw.k("send_to", jSONObject);
                            String k15 = AbstractC8195vw.k("caption", jSONObject);
                            boolean optBoolean6 = jSONObject.optBoolean("confirmed", false);
                            C5843mW0 c5843mW08 = (C5843mW0) this.c;
                            if (optBoolean6) {
                                c5332kT1.S = 1;
                                obj4 = c5843mW08.d(k14, k15, c5332kT1);
                                if (obj4 == enumC7579tT3) {
                                    return enumC7579tT3;
                                }
                                c5081jT1 = (C5081jT1) obj4;
                            } else {
                                c5332kT1.S = 2;
                                obj4 = c5843mW08.e(k14, k15, c5332kT1);
                                if (obj4 == enumC7579tT3) {
                                    return enumC7579tT3;
                                }
                                c5081jT1 = (C5081jT1) obj4;
                            }
                        } else if (i == 1) {
                            LX2.c(obj4);
                            c5081jT1 = (C5081jT1) obj4;
                        } else {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj4);
                            c5081jT1 = (C5081jT1) obj4;
                        }
                        i2 = IB0.i("success", c5081jT1.a);
                        i2.put("message", c5081jT1.b);
                        str3 = c5081jT1.c;
                        if (str3 == null && !AbstractC2396Xa2.p(str3)) {
                            i2.put("_reason", str3);
                            return i2;
                        }
                    }
                }
                c5332kT1 = new C5332kT1(this, cs);
                Object obj42 = c5332kT1.Q;
                EnumC7579tT enumC7579tT32 = EnumC7579tT.N;
                i = c5332kT1.S;
                if (i != 0) {
                }
                i2 = IB0.i("success", c5081jT1.a);
                i2.put("message", c5081jT1.b);
                str3 = c5081jT1.c;
                return str3 == null ? i2 : i2;
            case 12:
                return j(str, jSONObject, cs);
            case TYPE_UINT32_VALUE:
                return k(str, jSONObject, cs);
            case TYPE_ENUM_VALUE:
                int hashCode6 = str.hashCode();
                if (hashCode6 != -1473310006) {
                    if (hashCode6 != -280329895) {
                        if (hashCode6 == 208384796 && str.equals("list_watches")) {
                            return n(cs);
                        }
                    } else if (str.equals("watch_for")) {
                        return d(jSONObject, cs);
                    }
                } else if (str.equals("cancel_watch")) {
                    return f(jSONObject.optString("keyword"), cs);
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            case 15:
                return l(str, jSONObject, cs);
            default:
                int hashCode7 = str.hashCode();
                WW0 ww03 = (WW0) this.c;
                switch (hashCode7) {
                    case -1853497084:
                        if (str.equals("close_whiteboard")) {
                            ww03.getClass();
                            M92 m924 = MayaForegroundService.A6;
                            Boolean bool2 = Boolean.FALSE;
                            m924.getClass();
                            m924.j(null, bool2);
                            JSONObject jSONObject6 = new JSONObject();
                            jSONObject6.put("success", true);
                            jSONObject6.put("message", "Whiteboard band kar diya.");
                            return jSONObject6;
                        }
                        break;
                    case -859372798:
                        if (str.equals("draw_on_whiteboard")) {
                            String optString3 = jSONObject.optString("content");
                            if (AbstractC2396Xa2.p(optString3)) {
                                return AbstractC8195vw.s("success", "message", "Board pe likhne ke liye content chahiye.", false);
                            }
                            ww03.t(optString3, jSONObject.optBoolean("append", false));
                            JSONObject jSONObject7 = new JSONObject();
                            jSONObject7.put("success", true);
                            jSONObject7.put("message", "Board pe likh diya.");
                            return jSONObject7;
                        }
                        break;
                    case 1571484047:
                        if (str.equals("clear_whiteboard")) {
                            ww03.getClass();
                            M92 m925 = MayaForegroundService.C6;
                            C6769qD2 c6769qD2 = new C6769qD2();
                            m925.getClass();
                            m925.j(null, c6769qD2);
                            C0066Aq v = C0066Aq.g.v(ww03.a.getApplicationContext());
                            I30 i30 = I30.N;
                            M92 m926 = v.b;
                            m926.getClass();
                            m926.j(null, i30);
                            JSONObject jSONObject8 = new JSONObject();
                            jSONObject8.put("success", true);
                            jSONObject8.put("message", "Board saaf kar diya.");
                            return jSONObject8;
                        }
                        break;
                    case 2141294962:
                        if (str.equals("open_whiteboard")) {
                            ww03.getClass();
                            M92 m927 = MayaForegroundService.A6;
                            Boolean bool3 = Boolean.TRUE;
                            m927.getClass();
                            m927.j(null, bool3);
                            JSONObject jSONObject9 = new JSONObject();
                            jSONObject9.put("success", true);
                            jSONObject9.put("message", "Whiteboard khol diya.");
                            return jSONObject9;
                        }
                        break;
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v8, types: [int, boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object d(JSONObject jSONObject, CS cs) {
        C5257kA2 c5257kA2;
        int i;
        ?? r1;
        double d;
        int ordinal;
        String g;
        if (cs instanceof C5257kA2) {
            c5257kA2 = (C5257kA2) cs;
            int i2 = c5257kA2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5257kA2.T = i2 - Integer.MIN_VALUE;
                C5257kA2 c5257kA22 = c5257kA2;
                Object obj = c5257kA22.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5257kA22.T;
                if (i != 0) {
                    LX2.c(obj);
                    C2566Yr0 c2566Yr0 = EnumC2288Vz2.O;
                    String optString = jSONObject.optString("kind");
                    c2566Yr0.getClass();
                    EnumC2288Vz2 z = C2566Yr0.z(optString);
                    if (z == null) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "kind samajh nahi aaya — 'screen_text', 'app_opens', 'notification' ya 'screen_change' bhejo.", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    String k = AbstractC8195vw.k("what", jSONObject);
                    String k2 = AbstractC8195vw.k("needle", jSONObject);
                    if (z != EnumC2288Vz2.S && AbstractC2396Xa2.p(k2) && (z != EnumC2288Vz2.R || !(!AbstractC2396Xa2.p(jSONObject.optString("app"))))) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", "Kya dhoondhna hai wo 'needle' me bhejo (screen ke shabd, app ka naam, ya notification ke shabd).", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s2.put("_reason", "needs_input");
                        }
                        return s2;
                    }
                    double j = BU2.j(jSONObject.optDouble("hours", 12.0d), 0.1d, 48.0d);
                    String str = AbstractC2396Xa2.p(k) ? AbstractC2396Xa2.p(k2) ? z.N : k2 : k;
                    c5257kA22.Q = j;
                    c5257kA22.T = 1;
                    r1 = 1;
                    obj = ((C4506hA2) this.c).b(z, str, k2, jSONObject.optString("app"), jSONObject.optString("say"), !jSONObject.optBoolean("repeat", false), (long) (3600000 * j), c5257kA22);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    d = j;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    d = c5257kA22.Q;
                    LX2.c(obj);
                    r1 = 1;
                }
                C2392Wz2 c2392Wz2 = (C2392Wz2) obj;
                ordinal = c2392Wz2.b.ordinal();
                String str2 = c2392Wz2.d;
                if (ordinal != 0) {
                    g = AbstractC1815Rl1.g("screen pe '", str2, "' dikhte hi");
                } else if (ordinal == r1) {
                    g = AbstractC1815Rl1.g("'", str2, "' khulte hi");
                } else if (ordinal == 2) {
                    String str3 = c2392Wz2.e;
                    g = AbstractC1815Rl1.g("notification aate hi", ((AbstractC2396Xa2.p(str3) ? 1 : 0) ^ r1) != 0 ? AbstractC1815Rl1.g(" (", str3, ")") : "", ((AbstractC2396Xa2.p(str2) ? 1 : 0) ^ r1) != 0 ? AbstractC1815Rl1.g(" jisme '", str2, "' ho") : "");
                } else {
                    if (ordinal != 3) {
                        throw new RuntimeException();
                    }
                    g = "screen badalte hi";
                }
                String str4 = !c2392Wz2.i ? "Ek baar batane ke baad watch khatam." : "Har baar batati rahungi.";
                String format = String.format("%.0f", Arrays.copyOf(new Object[]{new Double(d)}, (int) r1));
                StringBuilder sb = new StringBuilder("Watch laga diya (#");
                sb.append(c2392Wz2.a);
                sb.append("): ");
                sb.append(g);
                sb.append(" main tumhe jaga dungi, tum user ko bata dena. Ab user ko ek line me confirm karo — 'theek hai, ");
                AbstractC3637di0.o(sb, c2392Wz2.c, " — bata dungi' jaisa — aur normal baat pe wapas aa jao. Baar-baar iska zikr mat karo. ", str4, " ");
                return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(sb, format, " ghante tak dekhungi."), r1);
            }
        }
        c5257kA2 = new C5257kA2(this, cs);
        C5257kA2 c5257kA222 = c5257kA2;
        Object obj2 = c5257kA222.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5257kA222.T;
        if (i != 0) {
        }
        C2392Wz2 c2392Wz22 = (C2392Wz2) obj2;
        ordinal = c2392Wz22.b.ordinal();
        String str22 = c2392Wz22.d;
        if (ordinal != 0) {
        }
        if (!c2392Wz22.i) {
        }
        String format2 = String.format("%.0f", Arrays.copyOf(new Object[]{new Double(d)}, (int) r1));
        StringBuilder sb2 = new StringBuilder("Watch laga diya (#");
        sb2.append(c2392Wz22.a);
        sb2.append("): ");
        sb2.append(g);
        sb2.append(" main tumhe jaga dungi, tum user ko bata dena. Ab user ko ek line me confirm karo — 'theek hai, ");
        AbstractC3637di0.o(sb2, c2392Wz22.c, " — bata dungi' jaisa — aur normal baat pe wapas aa jao. Baar-baar iska zikr mat karo. ", str4, " ");
        return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(sb2, format2, " ghante tak dekhungi."), r1);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object e(CS cs) {
        C6566pP1 c6566pP1;
        int i;
        U5 u5;
        int ordinal;
        Object rk1;
        Object rk12;
        if (cs instanceof C6566pP1) {
            c6566pP1 = (C6566pP1) cs;
            int i2 = c6566pP1.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6566pP1.T = i2 - Integer.MIN_VALUE;
                Object obj = c6566pP1.R;
                Object obj2 = EnumC7579tT.N;
                i = c6566pP1.T;
                if (i != 0) {
                    LX2.c(obj);
                    BD1 bd1 = BD1.a;
                    C5776mF1 c5776mF1 = new C5776mF1(this, 4);
                    c6566pP1.Q = this;
                    c6566pP1.T = 1;
                    obj = bd1.a(c5776mF1, AD1.V, c6566pP1);
                    if (obj == obj2) {
                        return obj2;
                    }
                    u5 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    u5 = c6566pP1.Q;
                    LX2.c(obj);
                }
                EnumC8767yD1 enumC8767yD1 = (EnumC8767yD1) obj;
                File file = W5.a;
                W5.c("SCREEN consent verdict=".concat(enumC8767yD1.name().toLowerCase(Locale.ROOT)));
                ordinal = enumC8767yD1.ordinal();
                if (ordinal != 0) {
                    return AbstractC8195vw.s("success", "message", BD1.b(enumC8767yD1, ""), true);
                }
                if (ordinal == 1) {
                    JSONObject s = AbstractC8195vw.s("success", "message", BD1.b(enumC8767yD1, ""), false);
                    if (AbstractC2396Xa2.p("blocked_by_policy")) {
                        return s;
                    }
                    s.put("_reason", "blocked_by_policy");
                    return s;
                }
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", BD1.b(enumC8767yD1, ""), false);
                        if (AbstractC2396Xa2.p("error")) {
                            return s2;
                        }
                        s2.put("_reason", "error");
                        return s2;
                    }
                    if (ordinal != 4) {
                        throw new RuntimeException();
                    }
                    JSONObject s3 = AbstractC8195vw.s("success", "message", BD1.b(enumC8767yD1, ""), false);
                    if (AbstractC2396Xa2.p("needs_permission")) {
                        return s3;
                    }
                    s3.put("_reason", "needs_permission");
                    return s3;
                }
                BD1 bd12 = BD1.a;
                MayaForegroundService mayaForegroundService = (MayaForegroundService) ((C0267Co0) u5.c).b;
                try {
                    rk1 = Boolean.valueOf(Settings.canDrawOverlays(mayaForegroundService));
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                Object obj3 = Boolean.TRUE;
                if (rk1 instanceof RK1) {
                    rk1 = obj3;
                }
                boolean booleanValue = ((Boolean) rk1).booleanValue();
                try {
                    List list = AbstractC0470En.a;
                    rk12 = AbstractC0470En.c(mayaForegroundService.getApplicationContext());
                } catch (Throwable th2) {
                    rk12 = new RK1(th2);
                }
                Object obj4 = EnumC0366Dn.Q;
                if (rk12 instanceof RK1) {
                    rk12 = obj4;
                }
                JSONObject s4 = AbstractC8195vw.s("success", "message", BD1.b(enumC8767yD1, (booleanValue ? "" : " Ya phone ki Settings me Maya ko 'Display over other apps' ki permission de do, tab ye dialog background se bhi aa jayega.").concat(AbstractC0470En.a((EnumC0366Dn) rk12))), false);
                if (AbstractC2396Xa2.p("blocked_by_os")) {
                    return s4;
                }
                s4.put("_reason", "blocked_by_os");
                return s4;
            }
        }
        c6566pP1 = new C6566pP1(this, cs);
        Object obj5 = c6566pP1.R;
        Object obj22 = EnumC7579tT.N;
        i = c6566pP1.T;
        if (i != 0) {
        }
        EnumC8767yD1 enumC8767yD12 = (EnumC8767yD1) obj5;
        File file2 = W5.a;
        W5.c("SCREEN consent verdict=".concat(enumC8767yD12.name().toLowerCase(Locale.ROOT)));
        ordinal = enumC8767yD12.ordinal();
        if (ordinal != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object f(String str, CS cs) {
        C5507lA2 c5507lA2;
        int i;
        int intValue;
        if (cs instanceof C5507lA2) {
            c5507lA2 = (C5507lA2) cs;
            int i2 = c5507lA2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5507lA2.T = i2 - Integer.MIN_VALUE;
                Object obj = c5507lA2.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5507lA2.T;
                if (i != 0) {
                    LX2.c(obj);
                    c5507lA2.Q = str;
                    c5507lA2.T = 1;
                    obj = ((C4506hA2) this.c).c(str, c5507lA2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c5507lA2.Q;
                    LX2.c(obj);
                }
                intValue = ((Number) obj).intValue();
                if (intValue <= 0) {
                    return AbstractC8195vw.s("success", "message", AbstractC8195vw.f(intValue, " watch hata di."), true);
                }
                JSONObject s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str, "' se milti koi watch nahi mili."), false);
                if (AbstractC2396Xa2.p("not_found")) {
                    return s;
                }
                s.put("_reason", "not_found");
                return s;
            }
        }
        c5507lA2 = new C5507lA2(this, cs);
        Object obj2 = c5507lA2.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5507lA2.T;
        if (i != 0) {
        }
        intValue = ((Number) obj2).intValue();
        if (intValue <= 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object g(JSONObject jSONObject, CS cs) {
        C2666Zq0 c2666Zq0;
        int i;
        C1314Mq0 c1314Mq0;
        String str;
        if (cs instanceof C2666Zq0) {
            c2666Zq0 = (C2666Zq0) cs;
            int i2 = c2666Zq0.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2666Zq0.S = i2 - Integer.MIN_VALUE;
                Object obj = c2666Zq0.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2666Zq0.S;
                if (i != 0) {
                    LX2.c(obj);
                    String optString = jSONObject.optString("name");
                    if (AbstractC2396Xa2.p(optString)) {
                        return AbstractC8195vw.s("success", "message", "Deploy ke liye project name chahiye.", false);
                    }
                    c2666Zq0.S = 1;
                    obj = ((C2562Yq0) this.c).c(optString, c2666Zq0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                c1314Mq0 = (C1314Mq0) obj;
                if (c1314Mq0.a) {
                    String str2 = c1314Mq0.e;
                    if (str2 == null) {
                        str2 = "Deploy fail ho gaya.";
                    }
                    return AbstractC8195vw.s("success", "message", str2, false);
                }
                String str3 = c1314Mq0.b;
                if (AbstractC2396Xa2.p(str3)) {
                    str3 = "Deploy ho gaya.";
                }
                String str4 = c1314Mq0.d;
                if (str4 == null || (str = AbstractC1815Rl1.g(" (", str4, ")")) == null) {
                    str = "";
                }
                return AbstractC8195vw.s("success", "message", ((Object) str3) + str, true);
            }
        }
        c2666Zq0 = new C2666Zq0(this, cs);
        Object obj2 = c2666Zq0.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2666Zq0.S;
        if (i != 0) {
        }
        c1314Mq0 = (C1314Mq0) obj2;
        if (c1314Mq0.a) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object n(CS cs) {
        C5757mA2 c5757mA2;
        int i;
        List list;
        if (cs instanceof C5757mA2) {
            c5757mA2 = (C5757mA2) cs;
            int i2 = c5757mA2.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5757mA2.S = i2 - Integer.MIN_VALUE;
                Object obj = c5757mA2.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5757mA2.S;
                if (i != 0) {
                    LX2.c(obj);
                    c5757mA2.S = 1;
                    C4506hA2 c4506hA2 = (C4506hA2) this.c;
                    c4506hA2.getClass();
                    obj = KX2.h(AbstractC7349sY.b, new C3252cA2(c4506hA2, null), c5757mA2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                list = (List) obj;
                if (list.isEmpty()) {
                    return AbstractC8195vw.s("success", "message", "Lagi hui watches:\n".concat(SK.R(list, "\n", null, null, C7686tt2.m0, 30)), true);
                }
                JSONObject s = AbstractC8195vw.s("success", "message", "Abhi koi watch nahi lagi hai.", true);
                if (!AbstractC2396Xa2.p("nothing_to_do")) {
                    s.put("_reason", "nothing_to_do");
                }
                return s;
            }
        }
        c5757mA2 = new C5757mA2(this, cs);
        Object obj2 = c5757mA2.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5757mA2.S;
        if (i != 0) {
        }
        list = (List) obj2;
        if (list.isEmpty()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object o(CS cs) {
        C2921ar0 c2921ar0;
        int i;
        if (cs instanceof C2921ar0) {
            c2921ar0 = (C2921ar0) cs;
            int i2 = c2921ar0.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2921ar0.S = i2 - Integer.MIN_VALUE;
                Object obj = c2921ar0.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2921ar0.S;
                if (i != 0) {
                    LX2.c(obj);
                    C2562Yq0 c2562Yq0 = (C2562Yq0) this.c;
                    if (!c2562Yq0.f()) {
                        return AbstractC8195vw.s("success", "message", "HunterCode ek optional app hai aur install nahi hai. Maya ke apne projects dekhne hain to `list_websites` bolo.", false);
                    }
                    c2921ar0.S = 1;
                    obj = c2562Yq0.g(c2921ar0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                List list = (List) obj;
                return AbstractC8195vw.s("success", "message", !list.isEmpty() ? "Abhi koi HunterCode project nahi hai." : "HunterCode projects: ".concat(SK.R(list, ", ", null, null, null, 62)), true);
            }
        }
        c2921ar0 = new C2921ar0(this, cs);
        Object obj2 = c2921ar0.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2921ar0.S;
        if (i != 0) {
        }
        List list2 = (List) obj2;
        return AbstractC8195vw.s("success", "message", !list2.isEmpty() ? "Abhi koi HunterCode project nahi hai." : "HunterCode projects: ".concat(SK.R(list2, ", ", null, null, null, 62)), true);
    }

    public JSONObject p(JSONObject jSONObject) {
        Intent addFlags;
        String optString = jSONObject.optString("prompt");
        if (AbstractC2396Xa2.p(optString)) {
            optString = null;
        }
        String optString2 = jSONObject.optString("project");
        if (AbstractC2396Xa2.p(optString2)) {
            optString2 = null;
        }
        String optString3 = jSONObject.optString("mode");
        if (AbstractC2396Xa2.p(optString3)) {
            optString3 = "agent";
        }
        Context context = ((C2562Yq0) this.c).a;
        try {
            addFlags = new Intent("com.huntercode.mobile.action.RUN_TASK").setPackage("com.huntercode.mobile").addFlags(268435456);
            if (optString != null) {
                if (!(!AbstractC2396Xa2.p(optString))) {
                    optString = null;
                }
                if (optString != null) {
                    addFlags.putExtra("prompt", optString);
                }
            }
            if (optString2 != null) {
                if (!(!AbstractC2396Xa2.p(optString2))) {
                    optString2 = null;
                }
                if (optString2 != null) {
                    addFlags.putExtra("project", optString2);
                }
            }
            addFlags.putExtra("mode", optString3);
        } catch (Exception unused) {
        }
        if (addFlags.resolveActivity(context.getPackageManager()) == null) {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.huntercode.mobile");
            Intent addFlags2 = launchIntentForPackage != null ? launchIntentForPackage.addFlags(268435456) : null;
            if (addFlags2 != null) {
                context.startActivity(addFlags2);
            }
            return AbstractC8195vw.s("success", "message", "HunterCode khul nahi payi (optional app hai, shayad install nahi hai). Kaam main khud kar sakti hoon — `create_website` ya `create_code_project` use karo.", false);
        }
        context.startActivity(addFlags);
        return AbstractC8195vw.s("success", "message", "HunterCode khol diya.", true);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object q(JSONObject jSONObject, CS cs) {
        C3172br0 c3172br0;
        int i;
        C1314Mq0 c1314Mq0;
        String str;
        if (cs instanceof C3172br0) {
            c3172br0 = (C3172br0) cs;
            int i2 = c3172br0.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3172br0.S = i2 - Integer.MIN_VALUE;
                C3172br0 c3172br02 = c3172br0;
                Object obj = c3172br02.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3172br02.S;
                if (i != 0) {
                    LX2.c(obj);
                    String optString = jSONObject.optString("owner");
                    String optString2 = jSONObject.optString("repo");
                    if (AbstractC2396Xa2.p(optString) || AbstractC2396Xa2.p(optString2)) {
                        return AbstractC8195vw.s("success", "message", "GitHub owner aur repo dono chahiye.", false);
                    }
                    String optString3 = jSONObject.optString("branch");
                    if (AbstractC2396Xa2.p(optString3)) {
                        optString3 = "main";
                    }
                    String str2 = optString3;
                    String optString4 = jSONObject.optString("message");
                    if (AbstractC2396Xa2.p(optString4)) {
                        optString4 = "Update from Maya";
                    }
                    String str3 = optString4;
                    boolean optBoolean = jSONObject.has("create_if_missing") ? jSONObject.optBoolean("create_if_missing") : true;
                    c3172br02.S = 1;
                    obj = ((C2562Yq0) this.c).i(optString, optString2, str2, str3, optBoolean, c3172br02);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                c1314Mq0 = (C1314Mq0) obj;
                if (c1314Mq0.a) {
                    String str4 = c1314Mq0.e;
                    if (str4 == null) {
                        str4 = "Push fail ho gaya.";
                    }
                    return AbstractC8195vw.s("success", "message", str4, false);
                }
                String str5 = c1314Mq0.b;
                if (AbstractC2396Xa2.p(str5)) {
                    str5 = "GitHub pe push ho gaya.";
                }
                String str6 = c1314Mq0.d;
                if (str6 == null || (str = AbstractC1815Rl1.g(" (", str6, ")")) == null) {
                    str = "";
                }
                return AbstractC8195vw.s("success", "message", ((Object) str5) + str, true);
            }
        }
        c3172br0 = new C3172br0(this, cs);
        C3172br0 c3172br022 = c3172br0;
        Object obj2 = c3172br022.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3172br022.S;
        if (i != 0) {
        }
        c1314Mq0 = (C1314Mq0) obj2;
        if (c1314Mq0.a) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object r(CS cs) {
        C6816qP1 c6816qP1;
        int i;
        MayaAccessibilityService mayaAccessibilityService;
        if (cs instanceof C6816qP1) {
            c6816qP1 = (C6816qP1) cs;
            int i2 = c6816qP1.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6816qP1.S = i2 - Integer.MIN_VALUE;
                Object obj = c6816qP1.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6816qP1.S;
                if (i != 0) {
                    LX2.c(obj);
                    C3707e c3707e = C3707e.a;
                    c6816qP1.S = 1;
                    obj = C3707e.a.a(2500L, c6816qP1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService != null) {
                    C3707e c3707e2 = C3707e.a;
                    String f = C3707e.f();
                    Context context = MayaApplication.N;
                    String k = C3707e.k(C3707e.l(MayaApplication.N));
                    JSONObject s = AbstractC8195vw.s("success", "message", f, false);
                    if (!AbstractC2396Xa2.p(k)) {
                        s.put("_reason", k);
                    }
                    return s;
                }
                C5080jT0 F = mayaAccessibilityService.F();
                File file = W5.a;
                String str = F.a;
                int length = str.length();
                String J = mayaAccessibilityService.J();
                StringBuilder h = AbstractC1815Rl1.h("SCREEN text chars=", length, " shown=");
                h.append(F.b);
                h.append(" tree=");
                int i3 = F.c;
                h.append(i3);
                h.append(" pkg=");
                h.append(J);
                W5.c(h.toString());
                if (AbstractC2396Xa2.p(str) && 1 <= i3 && i3 < 4) {
                    JSONObject s2 = AbstractC8195vw.s("success", "message", AT0.d(i3, "Is screen ka text accessibility se nahi padha ja sakta (poori tree me sirf ", " node) - screen khaali nahi hai, app use chhupata hai. Padhna ho to screen dekho (screen share ka frame / start_screen_share). ", AbstractC1815Rl1.g("Kaam phir bhi hota hai: (1) screen DEKHO - screen share chalu ho to uska taaza frame, warna start_screen_share; (2) jo button/field dikhe us pe tap_coordinates(x, y, space='image'); ", mayaAccessibilityService.s().a() ? "(3) likhna ho to field pe tap karke keyboard khulne do, phir type_text - wo keyboard wale field me seedha likh deti hai. " : "(3) is phone pe chhupe field me type nahi hota: likhna ho to write_clipboard se text copy karo aur user se field pe Paste karwao. ", "User ko 'kuch nahi dikh raha' ya 'button nahi mila' MAT bolo.")), false);
                    if (!AbstractC2396Xa2.p("nothing_to_do")) {
                        s2.put("_reason", "nothing_to_do");
                    }
                    return s2;
                }
                if (!AbstractC2396Xa2.p(str)) {
                    return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Text currently on screen (only what is visible right now):\n", AbstractC1564Pa2.p0(4000, str), str.length() > 4000 ? "\n[Screen pe isse zyada text hai — neeche ka padhne ke liye scroll_screen('down') karke dobara padho.]" : ""), true);
                }
                JSONObject s3 = AbstractC8195vw.s("success", "message", "Is screen pe padhne layak koi text nahi mila (shayad game, video, photo, ya app text ko tasveer ki tarah dikhata hai). Dekhna ho to start_screen_share se dekho.", false);
                if (!AbstractC2396Xa2.p("nothing_to_do")) {
                    s3.put("_reason", "nothing_to_do");
                }
                return s3;
            }
        }
        c6816qP1 = new C6816qP1(this, cs);
        Object obj2 = c6816qP1.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6816qP1.S;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj2;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object s(JSONObject jSONObject, CS cs) {
        C3422cr0 c3422cr0;
        int i;
        C1314Mq0 c1314Mq0;
        if (cs instanceof C3422cr0) {
            c3422cr0 = (C3422cr0) cs;
            int i2 = c3422cr0.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3422cr0.S = i2 - Integer.MIN_VALUE;
                Object obj = c3422cr0.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3422cr0.S;
                if (i != 0) {
                    LX2.c(obj);
                    String optString = jSONObject.optString("prompt");
                    if (AbstractC2396Xa2.p(optString)) {
                        return AbstractC8195vw.s("success", "message", "Coding task ke liye prompt chahiye.", false);
                    }
                    if (jSONObject.has("watch") ? jSONObject.optBoolean("watch") : true) {
                        return p(jSONObject);
                    }
                    String optString2 = jSONObject.optString("project");
                    if (AbstractC2396Xa2.p(optString2)) {
                        optString2 = null;
                    }
                    String optString3 = jSONObject.optString("mode");
                    if (AbstractC2396Xa2.p(optString3)) {
                        optString3 = "agent";
                    }
                    c3422cr0.S = 1;
                    obj = ((C2562Yq0) this.c).k(optString, optString2, optString3, c3422cr0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                c1314Mq0 = (C1314Mq0) obj;
                if (c1314Mq0.a) {
                    String str = c1314Mq0.e;
                    if (str == null) {
                        str = "Coding task fail ho gaya.";
                    }
                    return AbstractC8195vw.s("success", "message", str, false);
                }
                StringBuilder sb = new StringBuilder();
                String str2 = c1314Mq0.c;
                if (!AbstractC2396Xa2.p(str2)) {
                    sb.append("\n[changes] ".concat(str2));
                }
                String str3 = c1314Mq0.d;
                if (str3 != null) {
                    sb.append("\n[url] ".concat(str3));
                }
                String sb2 = sb.toString();
                String str4 = c1314Mq0.b;
                if (AbstractC2396Xa2.p(str4)) {
                    str4 = "Ho gaya.";
                }
                return AbstractC8195vw.s("success", "message", ((Object) str4) + sb2, true);
            }
        }
        c3422cr0 = new C3422cr0(this, cs);
        Object obj2 = c3422cr0.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3422cr0.S;
        if (i != 0) {
        }
        c1314Mq0 = (C1314Mq0) obj2;
        if (c1314Mq0.a) {
        }
    }

    public U5(WW0 ww0, short s) {
        this.a = 16;
        this.c = ww0;
        this.b = TK.m("open_whiteboard", "close_whiteboard", "draw_on_whiteboard", "clear_whiteboard");
    }

    public U5(C4506hA2 c4506hA2) {
        this.a = 14;
        this.c = c4506hA2;
        this.b = TK.m("watch_for", "list_watches", "cancel_watch");
    }

    public U5(C5843mW0 c5843mW0, char c) {
        this.a = 5;
        this.c = c5843mW0;
        this.b = Collections.singletonList("mute_mic");
    }

    public U5(C5100jY0 c5100jY0) {
        this.a = 2;
        this.c = c5100jY0;
        this.b = TK.m("whose_face", "enroll_face", "list_faces", "forget_face", "who_is_in_photo", "photos_of_person", "watchman_mode", "copy_photos_to_folder", "share_photo_with_everyone_in_it");
    }

    public U5(C5843mW0 c5843mW0, byte b, byte b2) {
        this.a = 15;
        this.c = c5843mW0;
        this.b = TK.m("whatsapp_handle_chat", "whatsapp_stop_handling");
    }

    public U5(C5843mW0 c5843mW0, short s) {
        this.a = 11;
        this.c = c5843mW0;
        this.b = Collections.singletonList("take_selfie");
    }

    public U5(WW0 ww0, byte b) {
        this.a = 6;
        this.c = ww0;
        this.b = Collections.singletonList("switch_persona");
    }

    public U5(C5843mW0 c5843mW0, byte b) {
        this.a = 1;
        this.c = c5843mW0;
        this.b = TK.m("start_commentary", "stop_commentary");
    }

    public U5(C5843mW0 c5843mW0, int i) {
        this.a = 7;
        this.c = c5843mW0;
        this.b = TK.m("deep_research", "research_status", "cancel_research");
    }

    public U5(WW0 ww0) {
        this.a = 4;
        this.c = ww0;
        this.b = TK.m("run_mission", "mission_status", "cancel_mission");
    }

    public U5(C5843mW0 c5843mW0) {
        this.a = 0;
        this.c = c5843mW0;
        this.b = TK.m("run_agent_task", "cancel_agent_task", "guide_task");
    }

    public U5(Context context) {
        this.a = 3;
        this.c = new C2562Yq0(context);
        this.b = TK.m("huntercode_task", "huntercode_list_projects", "huntercode_open", "huntercode_push_github", "huntercode_deploy");
    }

    public U5(WW0 ww0, int i) {
        this.a = 12;
        this.c = ww0;
        this.b = TK.m("analyze_stock", "scan_watchlist", "review_portfolio", "analysis_status", "cancel_analysis");
    }

    public U5(C5843mW0 c5843mW0, byte b, boolean z) {
        this.a = 13;
        this.c = c5843mW0;
        this.b = Collections.singletonList("reply_to_voice_note");
    }

    public U5(WW0 ww0, char c) {
        this.a = 10;
        this.c = ww0;
        this.b = TK.m("write_video_script", "script_status", "save_script_to_notes", "cancel_script");
    }

    public U5(C0267Co0 c0267Co0) {
        this.a = 9;
        this.c = c0267Co0;
        this.b = TK.m("read_screen_text", "start_screen_share", "stop_screen_share");
    }
}
