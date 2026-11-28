package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class BG0 implements InterfaceC6659pm2 {
    public static final SimpleDateFormat f = new SimpleDateFormat("EEE d MMM", Locale.ENGLISH);
    public static final List g = TK.m("com.whatsapp", "com.whatsapp.w4b");
    public final C5843mW0 a;
    public final Context b;
    public final C0021Ae2 c = new C0021Ae2(new C6279oG0(this, 0));
    public final C0021Ae2 d = new C0021Ae2(new C6279oG0(this, 1));
    public final ArrayList e;

    public BG0(C5843mW0 c5843mW0, Context context) {
        this.a = c5843mW0;
        this.b = context;
        List m = TK.m(C0573Fm2.a("manage_leads"), C0573Fm2.a("lead_followup"), C0573Fm2.a("send_lead_message"), C0573Fm2.a("message_template"), C0573Fm2.a("draft_review_reply"));
        ArrayList arrayList = new ArrayList(UK.t(m, 10));
        Iterator it = m.iterator();
        while (it.hasNext()) {
            arrayList.add(((JSONObject) it.next()).getString("name"));
        }
        this.e = arrayList;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0042. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:100:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0228  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static VF0 d(VF0 vf0, String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String p0;
        int length;
        int i;
        Iterator it = PX2.d(str).iterator();
        VF0 vf02 = vf0;
        while (it.hasNext()) {
            C1727Qp1 c1727Qp1 = (C1727Qp1) it.next();
            String str8 = (String) c1727Qp1.N;
            String p02 = AbstractC1564Pa2.p0(160, PX2.c((String) c1727Qp1.O));
            String replace = AbstractC1564Pa2.s0(str8).toString().toLowerCase(Locale.ROOT).replace('_', ' ');
            switch (replace.hashCode()) {
                case -2076650431:
                    str2 = p02;
                    if (!replace.equals("timeline")) {
                        break;
                    } else {
                        vf02 = VF0.a(vf02, 0L, 0L, null, null, null, null, null, null, null, str2, null, null, 0L, 0L, 0L, 0L, 0, 130559);
                        break;
                    }
                case -1378177211:
                    str3 = p02;
                    if (!replace.equals("budget")) {
                        break;
                    } else {
                        vf02 = VF0.a(vf02, 0L, 0L, null, null, null, null, null, str3, null, null, null, null, 0L, 0L, 0L, 0L, 0, 130943);
                        break;
                    }
                case -1068855134:
                    str4 = p02;
                    if (!replace.equals("mobile")) {
                        break;
                    } else {
                        StringBuilder sb = new StringBuilder();
                        length = str4.length();
                        i = 0;
                        while (i < length) {
                            String str9 = str4;
                            char charAt = str9.charAt(i);
                            if (Character.isDigit(charAt) || charAt == '+') {
                                sb.append(charAt);
                            }
                            i++;
                            str4 = str9;
                        }
                        vf02 = VF0.a(vf02, 0L, 0L, null, AbstractC1564Pa2.p0(16, sb.toString()), null, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131063);
                        break;
                    }
                case -1034364087:
                    str4 = p02;
                    if (!replace.equals("number")) {
                        break;
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        length = str4.length();
                        i = 0;
                        while (i < length) {
                        }
                        vf02 = VF0.a(vf02, 0L, 0L, null, AbstractC1564Pa2.p0(16, sb2.toString()), null, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131063);
                        break;
                    }
                case -896505829:
                    str5 = p02;
                    if (!replace.equals("source")) {
                        break;
                    } else {
                        vf02 = VF0.a(vf02, 0L, 0L, null, null, null, str5, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131039);
                        break;
                    }
                case -836906175:
                    if (!replace.equals("urgent")) {
                        break;
                    } else {
                        str2 = p02;
                        vf02 = VF0.a(vf02, 0L, 0L, null, null, null, null, null, null, null, str2, null, null, 0L, 0L, 0L, 0L, 0, 130559);
                        break;
                    }
                case -309474065:
                    str6 = p02;
                    if (!replace.equals("product")) {
                        break;
                    } else {
                        vf02 = VF0.a(vf02, 0L, 0L, null, null, null, null, str6, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131007);
                        break;
                    }
                case -174288055:
                    str7 = p02;
                    if (!replace.equals("urgency")) {
                        break;
                    } else {
                        str2 = str7;
                        vf02 = VF0.a(vf02, 0L, 0L, null, null, null, null, null, null, null, str2, null, null, 0L, 0L, 0L, 0L, 0, 130559);
                        break;
                    }
                case 105932:
                    str7 = p02;
                    if (!replace.equals("kab")) {
                        break;
                    } else {
                        str2 = str7;
                        vf02 = VF0.a(vf02, 0L, 0L, null, null, null, null, null, null, null, str2, null, null, 0L, 0L, 0L, 0L, 0, 130559);
                        break;
                    }
                case 3002509:
                    if (!replace.equals("area")) {
                        break;
                    } else {
                        vf02 = VF0.a(vf02, 0L, 0L, null, null, null, null, null, null, p02, null, null, null, 0L, 0L, 0L, 0L, 0, 130815);
                        break;
                    }
                case 3053931:
                    if (!replace.equals("city")) {
                        break;
                    } else {
                        vf02 = VF0.a(vf02, 0L, 0L, null, null, null, null, null, null, p02, null, null, null, 0L, 0L, 0L, 0L, 0, 130815);
                        break;
                    }
                case 3151786:
                    if (!replace.equals("from")) {
                        break;
                    } else {
                        str5 = p02;
                        vf02 = VF0.a(vf02, 0L, 0L, null, null, null, str5, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131039);
                        break;
                    }
                case 3283970:
                    if (!replace.equals("kaam")) {
                        break;
                    } else {
                        str6 = p02;
                        vf02 = VF0.a(vf02, 0L, 0L, null, null, null, null, str6, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131007);
                        break;
                    }
                case 3343799:
                    if (!replace.equals("mail")) {
                        break;
                    } else {
                        vf02 = VF0.a(vf02, 0L, 0L, null, null, p02, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131055);
                        break;
                    }
                case 3373343:
                    if (!replace.equals("naam")) {
                        break;
                    } else {
                        p0 = AbstractC1564Pa2.p0(80, p02);
                        if (AbstractC2396Xa2.p(p0)) {
                            p0 = vf02.c;
                        }
                        vf02 = VF0.a(vf02, 0L, 0L, p0, null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131067);
                        break;
                    }
                case 3373707:
                    if (!replace.equals("name")) {
                        break;
                    } else {
                        p0 = AbstractC1564Pa2.p0(80, p02);
                        if (AbstractC2396Xa2.p(p0)) {
                        }
                        vf02 = VF0.a(vf02, 0L, 0L, p0, null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131067);
                        break;
                    }
                    break;
                case 3377302:
                    if (!replace.equals("need")) {
                        break;
                    } else {
                        str6 = p02;
                        vf02 = VF0.a(vf02, 0L, 0L, null, null, null, null, str6, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131007);
                        break;
                    }
                case 96619420:
                    if (!replace.equals("email")) {
                        break;
                    } else {
                        vf02 = VF0.a(vf02, 0L, 0L, null, null, p02, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131055);
                        break;
                    }
                case 100885047:
                    if (!replace.equals("jagah")) {
                        break;
                    } else {
                        vf02 = VF0.a(vf02, 0L, 0L, null, null, null, null, null, null, p02, null, null, null, 0L, 0L, 0L, 0L, 0, 130815);
                        break;
                    }
                case 106428646:
                    if (!replace.equals("paisa")) {
                        break;
                    } else {
                        str3 = p02;
                        vf02 = VF0.a(vf02, 0L, 0L, null, null, null, null, null, str3, null, null, null, null, 0L, 0L, 0L, 0L, 0, 130943);
                        break;
                    }
                case 106642798:
                    if (!replace.equals("phone")) {
                        break;
                    } else {
                        str4 = p02;
                        StringBuilder sb22 = new StringBuilder();
                        length = str4.length();
                        i = 0;
                        while (i < length) {
                        }
                        vf02 = VF0.a(vf02, 0L, 0L, null, AbstractC1564Pa2.p0(16, sb22.toString()), null, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131063);
                        break;
                    }
                case 141134844:
                    if (!replace.equals("kya chahiye")) {
                        break;
                    } else {
                        str6 = p02;
                        vf02 = VF0.a(vf02, 0L, 0L, null, null, null, null, str6, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131007);
                        break;
                    }
                case 363387971:
                    if (!replace.equals("requirement")) {
                        break;
                    } else {
                        str6 = p02;
                        vf02 = VF0.a(vf02, 0L, 0L, null, null, null, null, str6, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131007);
                        break;
                    }
                case 760980627:
                    if (!replace.equals("kahan se")) {
                        break;
                    } else {
                        str5 = p02;
                        vf02 = VF0.a(vf02, 0L, 0L, null, null, null, str5, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131039);
                        break;
                    }
                case 951526432:
                    if (!replace.equals("contact")) {
                        break;
                    } else {
                        str4 = p02;
                        StringBuilder sb222 = new StringBuilder();
                        length = str4.length();
                        i = 0;
                        while (i < length) {
                        }
                        vf02 = VF0.a(vf02, 0L, 0L, null, AbstractC1564Pa2.p0(16, sb222.toString()), null, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131063);
                        break;
                    }
                case 1901043637:
                    if (!replace.equals("location")) {
                        break;
                    } else {
                        vf02 = VF0.a(vf02, 0L, 0L, null, null, null, null, null, null, p02, null, null, null, 0L, 0L, 0L, 0L, 0, 130815);
                        break;
                    }
                case 1934780818:
                    if (!replace.equals("whatsapp")) {
                        break;
                    } else {
                        str4 = p02;
                        StringBuilder sb2222 = new StringBuilder();
                        length = str4.length();
                        i = 0;
                        while (i < length) {
                        }
                        vf02 = VF0.a(vf02, 0L, 0L, null, AbstractC1564Pa2.p0(16, sb2222.toString()), null, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131063);
                        break;
                    }
                case 1984153269:
                    if (!replace.equals("service")) {
                        break;
                    } else {
                        str6 = p02;
                        vf02 = VF0.a(vf02, 0L, 0L, null, null, null, null, str6, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131007);
                        break;
                    }
            }
        }
        return vf02;
    }

    public static final void e(StringBuilder sb, String str, String str2) {
        if (!AbstractC2396Xa2.p(str2)) {
            sb.append(" | " + str + ": " + str2);
        }
    }

    public static final C8251w91 p(List list, String str, JSONObject jSONObject) {
        Object obj;
        Object obj2;
        Iterator it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (TX2.b(((C8251w91) obj2).b, str)) {
                break;
            }
        }
        C8251w91 c8251w91 = (C8251w91) obj2;
        if (c8251w91 != null) {
            return c8251w91;
        }
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (AbstractC1564Pa2.x(((C8251w91) next).c, AbstractC1564Pa2.s0(jSONObject.optString("key")).toString(), true)) {
                obj = next;
                break;
            }
        }
        return (C8251w91) obj;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.e;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("manage_leads"), C0573Fm2.a("lead_followup"), C0573Fm2.a("send_lead_message"), C0573Fm2.a("message_template"), C0573Fm2.a("draft_review_reply"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x008a. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x001e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        C6779qG0 c6779qG0;
        BG0 bg0;
        C8683xt c8683xt;
        if (cs instanceof C6779qG0) {
            c6779qG0 = (C6779qG0) cs;
            int i = c6779qG0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6779qG0.V = i - Integer.MIN_VALUE;
                Object obj = c6779qG0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                switch (c6779qG0.V) {
                    case 0:
                        LX2.c(obj);
                        C1221Lt c1221Lt = (C1221Lt) this.c.getValue();
                        c6779qG0.Q = this;
                        c6779qG0.R = str;
                        c6779qG0.S = jSONObject;
                        c6779qG0.V = 1;
                        obj = c1221Lt.a(c6779qG0);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        bg0 = this;
                        c8683xt = (C8683xt) obj;
                        if (c8683xt != null) {
                            JSONObject s = AbstractC8195vw.s("success", "message", "Abhi koi business profile saved nahi hai - pehle business_profile(action='new') se banao; leads usi business ke saath jude rehte hain.", false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s.put("_reason", "needs_input");
                            }
                            return s;
                        }
                        switch (str.hashCode()) {
                            case -1760085105:
                                if (str.equals("lead_followup")) {
                                    c6779qG0.Q = null;
                                    c6779qG0.R = null;
                                    c6779qG0.S = null;
                                    c6779qG0.V = 3;
                                    obj = bg0.h(jSONObject, c8683xt, c6779qG0);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case -1507727071:
                                if (str.equals("draft_review_reply")) {
                                    c6779qG0.Q = null;
                                    c6779qG0.R = null;
                                    c6779qG0.S = null;
                                    c6779qG0.V = 6;
                                    obj = bg0.m(jSONObject, c6779qG0);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case -778354309:
                                if (str.equals("send_lead_message")) {
                                    c6779qG0.Q = null;
                                    c6779qG0.R = null;
                                    c6779qG0.S = null;
                                    c6779qG0.V = 4;
                                    obj = bg0.n(jSONObject, c8683xt, c6779qG0);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 68621746:
                                if (str.equals("message_template")) {
                                    c6779qG0.Q = null;
                                    c6779qG0.R = null;
                                    c6779qG0.S = null;
                                    c6779qG0.V = 5;
                                    obj = bg0.o(jSONObject, c8683xt, c6779qG0);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 695463229:
                                if (str.equals("manage_leads")) {
                                    c6779qG0.Q = null;
                                    c6779qG0.R = null;
                                    c6779qG0.S = null;
                                    c6779qG0.V = 2;
                                    obj = bg0.l(jSONObject, c8683xt, c6779qG0);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            default:
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                        }
                    case 1:
                        jSONObject = c6779qG0.S;
                        str = c6779qG0.R;
                        bg0 = c6779qG0.Q;
                        LX2.c(obj);
                        c8683xt = (C8683xt) obj;
                        if (c8683xt != null) {
                        }
                        break;
                    case 2:
                        LX2.c(obj);
                    case 3:
                        LX2.c(obj);
                    case 4:
                        LX2.c(obj);
                    case 5:
                        LX2.c(obj);
                    case 6:
                        LX2.c(obj);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c6779qG0 = new C6779qG0(this, cs);
        Object obj2 = c6779qG0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        switch (c6779qG0.V) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(VF0 vf0, C8683xt c8683xt, String str, CS cs) {
        C6529pG0 c6529pG0;
        int i;
        BG0 bg0;
        Iterator it;
        Object obj;
        C8251w91 c8251w91;
        C8251w91 c8251w912;
        if (cs instanceof C6529pG0) {
            c6529pG0 = (C6529pG0) cs;
            int i2 = c6529pG0.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6529pG0.W = i2 - Integer.MIN_VALUE;
                Object obj2 = c6529pG0.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6529pG0.W;
                if (i != 0) {
                    LX2.c(obj2);
                    C6029nG0 i3 = i();
                    c6529pG0.Q = this;
                    c6529pG0.R = vf0;
                    c6529pG0.S = c8683xt;
                    c6529pG0.T = str;
                    c6529pG0.W = 1;
                    i3.getClass();
                    obj2 = KX2.h(AbstractC7349sY.b, new C3274cG0(i3, null), c6529pG0);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    bg0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c6529pG0.T;
                    c8683xt = c6529pG0.S;
                    vf0 = c6529pG0.R;
                    bg0 = c6529pG0.Q;
                    LX2.c(obj2);
                }
                List list = (List) obj2;
                if (AbstractC2396Xa2.p(str)) {
                    List list2 = C5719m10.a;
                    int i4 = vf0.q;
                    int size = bg0.i().h.size();
                    str = i4 <= 0 ? "acknowledgement" : (i4 < size + (-1) || size <= 1) ? "follow_up" : "no_response";
                }
                it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (AbstractC2396Xa2.o(((C8251w91) obj).b, str)) {
                        break;
                    }
                }
                c8251w91 = (C8251w91) obj;
                if (c8251w91 == null) {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            c8251w912 = 0;
                            break;
                        }
                        c8251w912 = it2.next();
                        if (AbstractC1564Pa2.x(((C8251w91) c8251w912).c, str, true)) {
                            break;
                        }
                    }
                    c8251w91 = c8251w912;
                    if (c8251w91 == null) {
                        return null;
                    }
                }
                List list3 = AbstractC8501x91.a;
                I30 i30 = I30.N;
                LinkedHashMap a = AbstractC8501x91.a(vf0, c8683xt, i30);
                C6534pH1 c6534pH1 = AbstractC8791yJ1.a;
                return AbstractC8791yJ1.b(a, i30, c8251w91.d);
            }
        }
        c6529pG0 = new C6529pG0(this, cs);
        Object obj22 = c6529pG0.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6529pG0.W;
        if (i != 0) {
        }
        List list4 = (List) obj22;
        if (AbstractC2396Xa2.p(str)) {
        }
        it = list4.iterator();
        while (true) {
            if (it.hasNext()) {
            }
        }
        c8251w91 = (C8251w91) obj;
        if (c8251w91 == null) {
        }
        List list32 = AbstractC8501x91.a;
        I30 i302 = I30.N;
        LinkedHashMap a2 = AbstractC8501x91.a(vf0, c8683xt, i302);
        C6534pH1 c6534pH12 = AbstractC8791yJ1.a;
        return AbstractC8791yJ1.b(a2, i302, c8251w91.d);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(C8683xt c8683xt, CS cs) {
        C7028rG0 c7028rG0;
        int i;
        BG0 bg0;
        C8683xt c8683xt2;
        List list;
        String str;
        String str2;
        List list2;
        if (cs instanceof C7028rG0) {
            c7028rG0 = (C7028rG0) cs;
            int i2 = c7028rG0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7028rG0.U = i2 - Integer.MIN_VALUE;
                Object obj = c7028rG0.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7028rG0.U;
                String str3 = "message";
                String str4 = "success";
                if (i != 0) {
                    LX2.c(obj);
                    C6029nG0 i3 = i();
                    long j = c8683xt.a;
                    c7028rG0.Q = this;
                    c7028rG0.R = c8683xt;
                    c7028rG0.U = 1;
                    obj = i3.d(j, c7028rG0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    bg0 = this;
                    c8683xt2 = c8683xt;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        list2 = (List) c7028rG0.Q;
                        LX2.c(obj);
                        str = "message";
                        str2 = "success";
                        return AbstractC8195vw.s(str2, str, list2.size() + " leads ki Excel ban gayi: \"" + ((String) obj) + "\" - Documents me hai, wahan se share kar sakte ho. Isme customers ke phone numbers hain, dhyaan se share karna.", true);
                    }
                    C8683xt c8683xt3 = c7028rG0.R;
                    BG0 bg02 = (BG0) c7028rG0.Q;
                    LX2.c(obj);
                    c8683xt2 = c8683xt3;
                    bg0 = bg02;
                }
                list = (List) obj;
                if (!list.isEmpty()) {
                    JSONObject s = AbstractC8195vw.s("success", "message", "Export karne ko koi lead nahi hai.", false);
                    if (!AbstractC2396Xa2.p("nothing_to_do")) {
                        s.put("_reason", "nothing_to_do");
                    }
                    return s;
                }
                long currentTimeMillis = System.currentTimeMillis();
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
                List singletonList = Collections.singletonList(TK.m("Name", "Phone", "Email", "Service", "Budget", "Location", "Urgency", "Source", "Stage", "Score", "Created", "Last contact", "Next follow-up", "Notes"));
                List k0 = SK.k0(list, new C4528hG0(2));
                ArrayList arrayList = new ArrayList(UK.t(k0, 10));
                Iterator it = k0.iterator();
                while (it.hasNext()) {
                    VF0 vf0 = (VF0) it.next();
                    YF0 f2 = AbstractC5607lZ2.f(vf0, c8683xt2, currentTimeMillis, bg0.j());
                    String str5 = vf0.k.O;
                    Iterator it2 = it;
                    String str6 = str3;
                    String m = AbstractC5894mj.m(AbstractC1815Rl1.i(IB0.a(f2.b), " ("), f2.a, ")");
                    String str7 = str4;
                    String format = simpleDateFormat.format(new Date(vf0.m));
                    long j2 = vf0.o;
                    String i4 = j2 > 0 ? AbstractC3830eU.i(j2, simpleDateFormat) : "";
                    long j3 = vf0.p;
                    arrayList.add(TK.m(vf0.c, vf0.d, vf0.e, vf0.g, vf0.h, vf0.i, vf0.j, vf0.f, str5, m, format, i4, j3 > 0 ? AbstractC3830eU.i(j3, simpleDateFormat) : "", SK.R(vf0.l, " | ", null, null, C0619Fy0.q0, 30)));
                    it = it2;
                    str3 = str6;
                    str4 = str7;
                    enumC7579tT = enumC7579tT;
                    list = list;
                    c7028rG0 = c7028rG0;
                }
                List list3 = list;
                C7028rG0 c7028rG02 = c7028rG0;
                EnumC7579tT enumC7579tT2 = enumC7579tT;
                str = str3;
                str2 = str4;
                ArrayList d0 = SK.d0(arrayList, singletonList);
                LV lv = AbstractC7349sY.b;
                C7278sG0 c7278sG0 = new C7278sG0(bg0, c8683xt2, simpleDateFormat, currentTimeMillis, d0, null);
                c7028rG02.Q = list3;
                c7028rG02.R = null;
                c7028rG02.U = 2;
                Object h = KX2.h(lv, c7278sG0, c7028rG02);
                if (h == enumC7579tT2) {
                    return enumC7579tT2;
                }
                list2 = list3;
                obj = h;
                return AbstractC8195vw.s(str2, str, list2.size() + " leads ki Excel ban gayi: \"" + ((String) obj) + "\" - Documents me hai, wahan se share kar sakte ho. Isme customers ke phone numbers hain, dhyaan se share karna.", true);
            }
        }
        c7028rG0 = new C7028rG0(this, cs);
        Object obj2 = c7028rG0.S;
        EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
        i = c7028rG0.U;
        String str32 = "message";
        String str42 = "success";
        if (i != 0) {
        }
        list = (List) obj2;
        if (!list.isEmpty()) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x015b, code lost:
    
        if (r3.equals("set_drip") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0167, code lost:
    
        r2 = defpackage.C5719m10.a;
        r1 = r1.optString("days");
        r2 = new java.util.ArrayList(r1.length());
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0177, code lost:
    
        r7 = ' ';
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x017d, code lost:
    
        if (r3 >= r1.length()) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x017f, code lost:
    
        r5 = r1.charAt(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0187, code lost:
    
        if (java.lang.Character.isDigit(r5) == false) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0189, code lost:
    
        r7 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x018a, code lost:
    
        r2.add(java.lang.Character.valueOf(r7));
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0194, code lost:
    
        r1 = defpackage.AbstractC1564Pa2.d0(defpackage.SK.R(r2, "", null, null, null, 62), new char[]{' '}, 0, 6);
        r2 = new java.util.ArrayList();
        r1 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x01bc, code lost:
    
        if (r1.hasNext() == false) goto L281;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x01be, code lost:
    
        r3 = defpackage.AbstractC2292Wa2.k(10, (java.lang.String) r1.next());
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x01ca, code lost:
    
        if (r3 == null) goto L283;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x01cc, code lost:
    
        r2.add(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x01d0, code lost:
    
        r1 = new java.util.ArrayList();
        r2 = r2.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x01dd, code lost:
    
        if (r2.hasNext() == false) goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x01df, code lost:
    
        r3 = r2.next();
        r5 = ((java.lang.Number) r3).intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x01ea, code lost:
    
        if (r5 < 0) goto L289;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x01ee, code lost:
    
        if (r5 >= 91) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x01f0, code lost:
    
        r1.add(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x01f4, code lost:
    
        r1 = defpackage.SK.j0(defpackage.SK.E(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x0202, code lost:
    
        if ((!r1.isEmpty()) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0205, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x0206, code lost:
    
        if (r1 == null) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0208, code lost:
    
        r1 = defpackage.SK.l0(r1, 8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0210, code lost:
    
        if (r1 != null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0212, code lost:
    
        r1 = defpackage.AbstractC8195vw.s("success", "message", "Sequence ke din batao, jaise '0, 2, 5'.", false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x021d, code lost:
    
        if (defpackage.AbstractC2396Xa2.p("needs_input") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x0220, code lost:
    
        r1.put("_reason", "needs_input");
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x0223, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x0224, code lost:
    
        r2 = i();
        r8.Q = r1;
        r8.Y = 10;
        r2.getClass();
        r2 = defpackage.KX2.h(defpackage.AbstractC7349sY.b, new defpackage.C5529lG0(r2, r1, null), r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x023d, code lost:
    
        if (r2 != r9) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x0240, code lost:
    
        r2 = defpackage.C0589Fq2.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0242, code lost:
    
        if (r2 != r9) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x0244, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x020f, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x0164, code lost:
    
        if (r3.equals("sequence") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0265, code lost:
    
        if (r3.equals("write") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x0296, code lost:
    
        r11 = r2.a;
        r3 = r1.optString("lead");
        r5 = i();
        r8.Q = r62;
        r8.R = r1;
        r8.S = r2;
        r8.T = r3;
        r8.Y = 2;
        r5 = r5.c(r11, r3, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x02af, code lost:
    
        if (r5 != r9) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x02b1, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x02b2, code lost:
    
        r10 = r62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0292, code lost:
    
        if (r3.equals("draft") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x03ae, code lost:
    
        if (r3.equals("sent") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x03c2, code lost:
    
        r2 = r2.a;
        r1 = r1.optString("lead");
        r10 = i();
        r8.Q = r62;
        r8.R = r1;
        r17 = "_reason";
        r13 = r10;
        r8.U = r13;
        r20 = "needs_input";
        r8.Y = 4;
        r3 = r10.c(r2, r1, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x03e0, code lost:
    
        if (r3 != r9) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x03e2, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x03e3, code lost:
    
        r10 = r62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x03be, code lost:
    
        if (r3.equals("done") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x050f, code lost:
    
        if (r3.equals("due") == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x0511, code lost:
    
        r7 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x0521, code lost:
    
        if (r3.equals("") == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x05ff, code lost:
    
        if (r3.equals("snooze") == false) goto L212;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:176:0x014d. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0054. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0582 A[LOOP:2: B:165:0x057c->B:167:0x0582, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0706 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x072f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x04af A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(JSONObject jSONObject, C8683xt c8683xt, CS cs) {
        C7528tG0 c7528tG0;
        int i;
        String str;
        String str2;
        String str3;
        CharSequence charSequence;
        String str4;
        long j;
        String str5;
        long j2;
        CharSequence charSequence2;
        String str6;
        String str7;
        BG0 bg0;
        String optString;
        BG0 bg02;
        BG0 bg03;
        BG0 bg04;
        Iterator it;
        List k0;
        String str8;
        String str9;
        JSONObject jSONObject2;
        VF0 vf0;
        Object obj;
        C8541xJ1 c8541xJ1;
        VF0 vf02;
        int i2;
        long j3;
        Context context;
        int size;
        long l;
        Object obj2;
        BG0 bg05;
        VF0 vf03;
        Context context2;
        JSONObject jSONObject3 = jSONObject;
        C8683xt c8683xt2 = c8683xt;
        if (cs instanceof C7528tG0) {
            c7528tG0 = (C7528tG0) cs;
            int i3 = c7528tG0.Y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c7528tG0.Y = i3 - Integer.MIN_VALUE;
                Object obj3 = c7528tG0.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7528tG0.Y;
                C0619Fy0 c0619Fy0 = C0619Fy0.r0;
                switch (i) {
                    case 0:
                        LX2.c(obj3);
                        long currentTimeMillis = System.currentTimeMillis();
                        str = " ko yaad dilaungi.";
                        String lowerCase = AbstractC8195vw.k("action", jSONObject3).toLowerCase(Locale.ROOT);
                        switch (lowerCase.hashCode()) {
                            case -897610266:
                                str2 = "\"";
                                str3 = "_reason";
                                charSequence = "needs_input";
                                str4 = " ka follow-up ";
                                j = currentTimeMillis;
                                break;
                            case 0:
                                str5 = "_reason";
                                charSequence = "needs_input";
                                j2 = currentTimeMillis;
                                break;
                            case 99828:
                                str5 = "_reason";
                                charSequence = "needs_input";
                                j2 = currentTimeMillis;
                                break;
                            case 3089282:
                                charSequence2 = "ambiguous";
                                str6 = "Ek se zyada lead match hue - pucho kaun sa: ";
                                str7 = "\" naam ka lead nahi mila.";
                                break;
                            case 3526552:
                                charSequence2 = "ambiguous";
                                str6 = "Ek se zyada lead match hue - pucho kaun sa: ";
                                str7 = "\" naam ka lead nahi mila.";
                                break;
                            case 95844769:
                                break;
                            case 102744716:
                                if (lowerCase.equals("later")) {
                                    str2 = "\"";
                                    str3 = "_reason";
                                    charSequence = "needs_input";
                                    str4 = " ka follow-up ";
                                    j = currentTimeMillis;
                                    long j4 = c8683xt2.a;
                                    optString = jSONObject3.optString("lead");
                                    C6029nG0 i4 = i();
                                    c7528tG0.Q = this;
                                    c7528tG0.R = jSONObject3;
                                    c7528tG0.S = optString;
                                    c7528tG0.U = j;
                                    c7528tG0.Y = 7;
                                    obj3 = i4.c(j4, optString, c7528tG0);
                                    if (obj3 == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    bg02 = this;
                                    List list = (List) obj3;
                                    size = list.size();
                                    if (size != 0) {
                                        CharSequence charSequence3 = charSequence;
                                        String g2 = AbstractC2396Xa2.p(optString) ? "Kaun sa lead? Naam ya number batao." : AbstractC1815Rl1.g(str2, optString, "\" naam ka lead nahi mila.");
                                        if (!AbstractC2396Xa2.p(optString)) {
                                            charSequence3 = "not_found";
                                        }
                                        JSONObject s = AbstractC8195vw.s("success", "message", g2, false);
                                        if (!AbstractC2396Xa2.p(charSequence3)) {
                                            s.put(str3, charSequence3);
                                        }
                                        return s;
                                    }
                                    if (size != 1) {
                                        JSONObject s2 = AbstractC8195vw.s("success", "message", "Ek se zyada lead match hue - pucho kaun sa: ".concat(SK.R(SK.l0(list, 6), "; ", null, null, c0619Fy0, 30)), false);
                                        if (!AbstractC2396Xa2.p("ambiguous")) {
                                            s2.put(str3, "ambiguous");
                                        }
                                        return s2;
                                    }
                                    VF0 vf04 = (VF0) list.get(0);
                                    String optString2 = jSONObject3.optString("days");
                                    StringBuilder sb = new StringBuilder();
                                    int length = optString2.length();
                                    for (int i5 = 0; i5 < length; i5++) {
                                        char charAt = optString2.charAt(i5);
                                        if (Character.isDigit(charAt)) {
                                            sb.append(charAt);
                                        }
                                    }
                                    if (AbstractC2292Wa2.k(10, sb.toString()) == null) {
                                        JSONObject s3 = AbstractC8195vw.s("success", "message", "Kitne din baad yaad dilau?", false);
                                        if (!AbstractC2396Xa2.p(charSequence)) {
                                            s3.put(str3, charSequence);
                                        }
                                        return s3;
                                    }
                                    l = (BU2.l(r1.intValue(), 1, 90) * 86400000) + j;
                                    C6029nG0 i6 = bg02.i();
                                    VF0 a = VF0.a(vf04, 0L, 0L, null, null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, l, 0, 98303);
                                    c7528tG0.Q = bg02;
                                    c7528tG0.R = vf04;
                                    obj2 = null;
                                    c7528tG0.S = null;
                                    c7528tG0.U = l;
                                    c7528tG0.Y = 8;
                                    if (i6.i(a, c7528tG0) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    bg05 = bg02;
                                    vf03 = vf04;
                                    AS as = AbstractC9072zR0.a;
                                    context2 = bg05.b;
                                    c7528tG0.Q = vf03;
                                    c7528tG0.R = obj2;
                                    c7528tG0.U = l;
                                    c7528tG0.Y = 9;
                                    if (AbstractC9072zR0.c(context2, c7528tG0) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    return AbstractC8195vw.s("success", "message", AbstractC2628Zg2.l(vf03.c, str4, AbstractC3830eU.i(l, f), str), true);
                                }
                                str3 = "_reason";
                                charSequence = "needs_input";
                                JSONObject s4 = AbstractC8195vw.s("success", "message", "action samajh nahi aaya - due, draft, done, snooze ya set_drip.", false);
                                if (AbstractC2396Xa2.p(charSequence)) {
                                    return s4;
                                }
                                s4.put(str3, charSequence);
                                return s4;
                            case 110534465:
                                if (lowerCase.equals("today")) {
                                    j2 = currentTimeMillis;
                                    C6029nG0 i7 = i();
                                    long j5 = c8683xt2.a;
                                    c7528tG0.Q = this;
                                    c7528tG0.R = c8683xt2;
                                    c7528tG0.U = j2;
                                    c7528tG0.Y = 1;
                                    obj3 = i7.d(j5, c7528tG0);
                                    if (obj3 == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    bg03 = this;
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj4 : (Iterable) obj3) {
                                        VF0 vf05 = (VF0) obj4;
                                        if (!vf05.k.a()) {
                                            long j6 = vf05.p;
                                            if (1 <= j6 && j6 <= j2) {
                                                arrayList.add(obj4);
                                            }
                                        }
                                    }
                                    ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
                                    it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        VF0 vf06 = (VF0) it.next();
                                        arrayList2.add(new C1727Qp1(vf06, AbstractC5607lZ2.f(vf06, c8683xt2, j2, bg03.j())));
                                    }
                                    k0 = SK.k0(arrayList2, new C4528hG0(3));
                                    if (!k0.isEmpty()) {
                                        return AbstractC8195vw.s("success", "message", "Abhi kisi ka follow-up due nahi hai.", true);
                                    }
                                    return AbstractC8195vw.s("success", "message", k0.size() + " follow-ups due hain:\n" + SK.R(SK.l0(k0, 12), "\n", null, null, new C1537Ou(bg03, j2, 4), 30) + "\nKis ke liye draft banau? Main sirf draft karungi, bhejoge tum.", true);
                                }
                                str3 = "_reason";
                                charSequence = "needs_input";
                                JSONObject s42 = AbstractC8195vw.s("success", "message", "action samajh nahi aaya - due, draft, done, snooze ya set_drip.", false);
                                if (AbstractC2396Xa2.p(charSequence)) {
                                }
                                break;
                            case 113399775:
                                break;
                            case 1349547969:
                                break;
                            case 1415092210:
                                break;
                            default:
                                str3 = "_reason";
                                charSequence = "needs_input";
                                JSONObject s422 = AbstractC8195vw.s("success", "message", "action samajh nahi aaya - due, draft, done, snooze ya set_drip.", false);
                                if (AbstractC2396Xa2.p(charSequence)) {
                                }
                                break;
                        }
                    case 1:
                        long j7 = c7528tG0.U;
                        C8683xt c8683xt3 = (C8683xt) c7528tG0.R;
                        bg03 = (BG0) c7528tG0.Q;
                        LX2.c(obj3);
                        j2 = j7;
                        c8683xt2 = c8683xt3;
                        ArrayList arrayList3 = new ArrayList();
                        while (r3.hasNext()) {
                        }
                        ArrayList arrayList22 = new ArrayList(UK.t(arrayList3, 10));
                        it = arrayList3.iterator();
                        while (it.hasNext()) {
                        }
                        k0 = SK.k0(arrayList22, new C4528hG0(3));
                        if (!k0.isEmpty()) {
                        }
                        break;
                    case 2:
                        String str10 = c7528tG0.T;
                        c8683xt2 = (C8683xt) c7528tG0.S;
                        JSONObject jSONObject4 = (JSONObject) c7528tG0.R;
                        bg04 = (BG0) c7528tG0.Q;
                        LX2.c(obj3);
                        String optString3 = str10;
                        jSONObject3 = jSONObject4;
                        Object c = obj3;
                        List list2 = (List) c;
                        int size2 = list2.size();
                        if (size2 == 0) {
                            String g3 = AbstractC2396Xa2.p(optString3) ? "Kaun sa lead? Naam ya number batao." : AbstractC1815Rl1.g("\"", optString3, "\" naam ka lead nahi mila.");
                            String str11 = AbstractC2396Xa2.p(optString3) ? "needs_input" : "not_found";
                            JSONObject s5 = AbstractC8195vw.s("success", "message", g3, false);
                            if (!AbstractC2396Xa2.p(str11)) {
                                s5.put("_reason", str11);
                            }
                            return s5;
                        }
                        if (size2 != 1) {
                            JSONObject s6 = AbstractC8195vw.s("success", "message", "Ek se zyada lead match hue - pucho kaun sa: ".concat(SK.R(SK.l0(list2, 6), "; ", null, null, c0619Fy0, 30)), false);
                            if (!AbstractC2396Xa2.p("ambiguous")) {
                                s6.put("_reason", "ambiguous");
                            }
                            return s6;
                        }
                        str8 = "_reason";
                        VF0 vf07 = (VF0) list2.get(0);
                        str9 = "template";
                        String k = AbstractC8195vw.k(str9, jSONObject3);
                        c7528tG0.Q = bg04;
                        c7528tG0.R = jSONObject3;
                        c7528tG0.S = vf07;
                        c7528tG0.T = null;
                        c7528tG0.Y = 3;
                        Object f2 = bg04.f(vf07, c8683xt2, k, c7528tG0);
                        if (f2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        jSONObject2 = jSONObject3;
                        vf0 = vf07;
                        obj = f2;
                        c8541xJ1 = (C8541xJ1) obj;
                        if (c8541xJ1 == null) {
                            bg04.getClass();
                            return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(AbstractC8195vw.o("DRAFT for ", vf0.c, AbstractC2396Xa2.p(vf0.d) ? " (phone number nahi hai)" : "", ":\n", c8541xJ1.a), "\n", c8541xJ1.b.isEmpty() ? "User ko padh ke sunao. Theek lage to send_lead_message se WhatsApp khol dungi - send wo khud dabayenge." : AbstractC1815Rl1.g("ABHI ADHOORA hai - ye fields khaali hain: ", SK.R(c8541xJ1.b, ", ", null, null, null, 62), ". User se pucho, aise mat bhejna.")), true);
                        }
                        JSONObject s7 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("\"", jSONObject2.optString(str9), "\" naam ka template nahi mila - message_template list se dekh lo."), false);
                        if (!AbstractC2396Xa2.p("not_found")) {
                            s7.put(str8, "not_found");
                        }
                        return s7;
                    case 3:
                        vf0 = (VF0) c7528tG0.S;
                        jSONObject2 = (JSONObject) c7528tG0.R;
                        BG0 bg06 = (BG0) c7528tG0.Q;
                        LX2.c(obj3);
                        bg04 = bg06;
                        str9 = "template";
                        obj = obj3;
                        str8 = "_reason";
                        c8541xJ1 = (C8541xJ1) obj;
                        if (c8541xJ1 == null) {
                        }
                        break;
                    case 4:
                        long j8 = c7528tG0.U;
                        String str12 = (String) c7528tG0.R;
                        bg0 = (BG0) c7528tG0.Q;
                        LX2.c(obj3);
                        str = " ko yaad dilaungi.";
                        String str13 = "_reason";
                        CharSequence charSequence4 = "needs_input";
                        str6 = "Ek se zyada lead match hue - pucho kaun sa: ";
                        str7 = "\" naam ka lead nahi mila.";
                        long j9 = j8;
                        String optString4 = str12;
                        charSequence2 = "ambiguous";
                        List list3 = (List) obj3;
                        int size3 = list3.size();
                        if (size3 == 0) {
                            String str14 = str13;
                            String g4 = AbstractC2396Xa2.p(optString4) ? "Kaun sa lead? Naam ya number batao." : AbstractC1815Rl1.g("\"", optString4, str7);
                            String str15 = AbstractC2396Xa2.p(optString4) ? charSequence4 : "not_found";
                            JSONObject s8 = AbstractC8195vw.s("success", "message", g4, false);
                            if (!AbstractC2396Xa2.p(str15)) {
                                s8.put(str14, str15);
                            }
                            return s8;
                        }
                        if (size3 != 1) {
                            String str16 = str13;
                            JSONObject s9 = AbstractC8195vw.s("success", "message", str6.concat(SK.R(SK.l0(list3, 6), "; ", null, null, c0619Fy0, 30)), false);
                            if (!AbstractC2396Xa2.p(charSequence2)) {
                                s9.put(str16, charSequence2);
                            }
                            return s9;
                        }
                        VF0 vf08 = (VF0) list3.get(0);
                        int i8 = vf08.q + 1;
                        List list4 = C5719m10.a;
                        long a2 = C5719m10.a(vf08.m, i8, bg0.i().h, j9);
                        C6029nG0 i9 = bg0.i();
                        ZF0 zf0 = vf08.k;
                        if (zf0 == ZF0.Q) {
                            zf0 = ZF0.R;
                        }
                        VF0 a3 = VF0.a(vf08, 0L, 0L, null, null, null, null, null, null, null, null, zf0, SK.m0(40, SK.e0(new WF0(j9, AbstractC5894mj.i("Follow-up ", i8, " bheja")), vf08.l)), 0L, 0L, j9, a2, i8, 13311);
                        c7528tG0.Q = bg0;
                        c7528tG0.R = vf08;
                        c7528tG0.V = i8;
                        c7528tG0.U = a2;
                        c7528tG0.Y = 5;
                        if (i9.i(a3, c7528tG0) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        vf02 = vf08;
                        i2 = i8;
                        j3 = a2;
                        AS as2 = AbstractC9072zR0.a;
                        context = bg0.b;
                        c7528tG0.Q = vf02;
                        c7528tG0.R = null;
                        c7528tG0.V = i2;
                        c7528tG0.U = j3;
                        c7528tG0.Y = 6;
                        if (AbstractC9072zR0.c(context, c7528tG0) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        return AbstractC8195vw.s("success", "message", AbstractC3637di0.l(vf02.c, i2, " ka follow-up ", " done mark kar diya.", j3 > 0 ? AbstractC1815Rl1.g(" Agla ", AbstractC3830eU.i(j3, f), str) : " Sequence poora ho gaya - ab koi automatic reminder nahi."), true);
                    case 5:
                        j3 = c7528tG0.U;
                        i2 = c7528tG0.V;
                        vf02 = (VF0) c7528tG0.R;
                        bg0 = (BG0) c7528tG0.Q;
                        LX2.c(obj3);
                        str = " ko yaad dilaungi.";
                        AS as22 = AbstractC9072zR0.a;
                        context = bg0.b;
                        c7528tG0.Q = vf02;
                        c7528tG0.R = null;
                        c7528tG0.V = i2;
                        c7528tG0.U = j3;
                        c7528tG0.Y = 6;
                        if (AbstractC9072zR0.c(context, c7528tG0) == enumC7579tT) {
                        }
                        return AbstractC8195vw.s("success", "message", AbstractC3637di0.l(vf02.c, i2, " ka follow-up ", " done mark kar diya.", j3 > 0 ? AbstractC1815Rl1.g(" Agla ", AbstractC3830eU.i(j3, f), str) : " Sequence poora ho gaya - ab koi automatic reminder nahi."), true);
                    case 6:
                        j3 = c7528tG0.U;
                        i2 = c7528tG0.V;
                        vf02 = (VF0) c7528tG0.Q;
                        LX2.c(obj3);
                        str = " ko yaad dilaungi.";
                        return AbstractC8195vw.s("success", "message", AbstractC3637di0.l(vf02.c, i2, " ka follow-up ", " done mark kar diya.", j3 > 0 ? AbstractC1815Rl1.g(" Agla ", AbstractC3830eU.i(j3, f), str) : " Sequence poora ho gaya - ab koi automatic reminder nahi."), true);
                    case 7:
                        long j10 = c7528tG0.U;
                        optString = (String) c7528tG0.S;
                        JSONObject jSONObject5 = (JSONObject) c7528tG0.R;
                        BG0 bg07 = (BG0) c7528tG0.Q;
                        LX2.c(obj3);
                        bg02 = bg07;
                        jSONObject3 = jSONObject5;
                        str = " ko yaad dilaungi.";
                        charSequence = "needs_input";
                        str4 = " ka follow-up ";
                        str2 = "\"";
                        str3 = "_reason";
                        j = j10;
                        List list5 = (List) obj3;
                        size = list5.size();
                        if (size != 0) {
                        }
                        break;
                    case 8:
                        l = c7528tG0.U;
                        vf03 = (VF0) c7528tG0.R;
                        bg05 = (BG0) c7528tG0.Q;
                        LX2.c(obj3);
                        str = " ko yaad dilaungi.";
                        str4 = " ka follow-up ";
                        obj2 = null;
                        AS as3 = AbstractC9072zR0.a;
                        context2 = bg05.b;
                        c7528tG0.Q = vf03;
                        c7528tG0.R = obj2;
                        c7528tG0.U = l;
                        c7528tG0.Y = 9;
                        if (AbstractC9072zR0.c(context2, c7528tG0) == enumC7579tT) {
                        }
                        return AbstractC8195vw.s("success", "message", AbstractC2628Zg2.l(vf03.c, str4, AbstractC3830eU.i(l, f), str), true);
                    case 9:
                        l = c7528tG0.U;
                        vf03 = (VF0) c7528tG0.Q;
                        LX2.c(obj3);
                        str = " ko yaad dilaungi.";
                        str4 = " ka follow-up ";
                        return AbstractC8195vw.s("success", "message", AbstractC2628Zg2.l(vf03.c, str4, AbstractC3830eU.i(l, f), str), true);
                    case 10:
                        List list6 = (List) c7528tG0.Q;
                        LX2.c(obj3);
                        return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Follow-up sequence ab Day ", SK.R(list6, ", Day ", null, null, null, 62), " hai. Naye leads pe lagega; purano ka agla reminder jaisa tha waisa rahega."), true);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c7528tG0 = new C7528tG0(this, cs);
        Object obj32 = c7528tG0.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7528tG0.Y;
        C0619Fy0 c0619Fy02 = C0619Fy0.r0;
        switch (i) {
        }
    }

    public final C6029nG0 i() {
        return (C6029nG0) this.d.getValue();
    }

    public final XF0 j() {
        C6327oS0 c6327oS0 = AbstractC6577pS0.a;
        return AbstractC6577pS0.b(this.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(C8683xt c8683xt, ZF0 zf0, long j, CS cs) {
        C7778uG0 c7778uG0;
        int i;
        ZF0 zf02;
        long j2;
        BG0 bg0;
        List list;
        String str;
        C8683xt c8683xt2 = c8683xt;
        if (cs instanceof C7778uG0) {
            c7778uG0 = (C7778uG0) cs;
            int i2 = c7778uG0.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7778uG0.W = i2 - Integer.MIN_VALUE;
                Object obj = c7778uG0.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7778uG0.W;
                if (i != 0) {
                    LX2.c(obj);
                    C6029nG0 i3 = i();
                    long j3 = c8683xt2.a;
                    c7778uG0.Q = this;
                    c7778uG0.R = c8683xt2;
                    zf02 = zf0;
                    c7778uG0.S = zf02;
                    j2 = j;
                    c7778uG0.T = j2;
                    c7778uG0.W = 1;
                    obj = i3.d(j3, c7778uG0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    bg0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j4 = c7778uG0.T;
                    ZF0 zf03 = c7778uG0.S;
                    C8683xt c8683xt3 = c7778uG0.R;
                    bg0 = c7778uG0.Q;
                    LX2.c(obj);
                    j2 = j4;
                    zf02 = zf03;
                    c8683xt2 = c8683xt3;
                }
                list = (List) obj;
                int i4 = 0;
                if (!list.isEmpty()) {
                    JSONObject s = AbstractC8195vw.s("success", "message", "Abhi koi lead nahi hai - koi enquiry aayi ho to bolo, add kar dungi.", false);
                    if (!AbstractC2396Xa2.p("nothing_to_do")) {
                        s.put("_reason", "nothing_to_do");
                    }
                    return s;
                }
                C2980b50 c2980b50 = ZF0.X;
                ArrayList arrayList = new ArrayList();
                c2980b50.getClass();
                C2957b0 c2957b0 = new C2957b0(c2980b50, 0);
                while (c2957b0.hasNext()) {
                    ZF0 zf04 = (ZF0) c2957b0.next();
                    if (!list.isEmpty()) {
                        Iterator it = list.iterator();
                        int i5 = i4;
                        while (it.hasNext()) {
                            if (((VF0) it.next()).k == zf04 && (i5 = i5 + 1) < 0) {
                                TK.r();
                                throw null;
                            }
                        }
                        i4 = i5;
                    }
                    Integer num = new Integer(i4);
                    if (num.intValue() <= 0) {
                        num = null;
                    }
                    String str2 = num != null ? num.intValue() + " " + zf04.O : null;
                    if (str2 != null) {
                        arrayList.add(str2);
                    }
                    i4 = 0;
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    VF0 vf0 = (VF0) obj2;
                    if (zf02 != null) {
                        if (vf0.k == zf02) {
                            arrayList2.add(obj2);
                        }
                    } else if (!vf0.k.a()) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(UK.t(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    VF0 vf02 = (VF0) it2.next();
                    arrayList3.add(new C1727Qp1(vf02, AbstractC5607lZ2.f(vf02, c8683xt2, j2, bg0.j())));
                }
                List l0 = SK.l0(SK.k0(arrayList3, new C7107ra(new C4528hG0(4), 11)), 12);
                if (!l0.isEmpty()) {
                    return AbstractC8195vw.s("success", "message", AT0.i("Pipeline: ", SK.R(arrayList, ", ", null, null, null, 62), ".\n", SK.R(l0, "\n", null, null, new C0938Ja(5, j2), 30), "\nBolte waqt sirf top 3-4 batao, aur jin ka follow-up due hai wo pehle."), true);
                }
                String R = SK.R(arrayList, ", ", null, null, null, 62);
                if (zf02 == null || (str = zf02.O) == null) {
                    str = "Open";
                }
                return AbstractC8195vw.s("success", "message", AT0.i("Pipeline: ", R, ". ", str, " me abhi koi nahi."), true);
            }
        }
        c7778uG0 = new C7778uG0(this, cs);
        Object obj3 = c7778uG0.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7778uG0.W;
        if (i != 0) {
        }
        list = (List) obj3;
        int i42 = 0;
        if (!list.isEmpty()) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x04d6, code lost:
    
        if (r4.equals("edit") == false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x04d8, code lost:
    
        r15 = r56;
        r13 = r57;
        r11 = r58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x04e0, code lost:
    
        r22 = r10;
        r23 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0564, code lost:
    
        r10 = r1.a;
        r4 = r0.optString("lead");
        r8 = i();
        r5.Q = r62;
        r5.R = r0;
        r5.S = r1;
        r5.T = r4;
        r5.U = r2;
        r5.X = 3;
        r8 = r8.c(r10, r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x057f, code lost:
    
        if (r8 != r7) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x0581, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x0582, code lost:
    
        r13 = r62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x04f8, code lost:
    
        if (r4.equals("new") == false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x04fb, code lost:
    
        r21 = r13;
        r12 = " (";
        r14 = r29;
        r15 = r56;
        r13 = r57;
        r11 = r58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x0968, code lost:
    
        r31 = defpackage.AbstractC1564Pa2.p0(80, defpackage.PX2.c(r0.optString("lead")));
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x097a, code lost:
    
        if (r31.length() != 0) goto L333;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x097c, code lost:
    
        r0 = defpackage.AbstractC8195vw.s(r11, r13, "Lead ka naam kya hai?", false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x0987, code lost:
    
        if (defpackage.AbstractC2396Xa2.p(r9) == false) goto L331;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x098a, code lost:
    
        r0.put(r15, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x098d, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x098e, code lost:
    
        r0 = d(new defpackage.VF0(r1.a, r31, null, null, null, null, null, 131064), r0.optString(r14));
        r4 = i();
        r5.Q = r62;
        r5.R = r1;
        r5.U = r2;
        r5.X = 1;
        r4.getClass();
        r0 = defpackage.KX2.h(defpackage.AbstractC7349sY.b, new defpackage.C3024bG0(r4, r0, null), r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x09ca, code lost:
    
        if (r0 != r7) goto L336;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x09cc, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x09cd, code lost:
    
        r8 = r62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x051b, code lost:
    
        if (r4.equals("add") == false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x052b, code lost:
    
        if (r4.equals("") == false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x0560, code lost:
    
        if (r4.equals("update") == false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x0952, code lost:
    
        if (r4.equals("create") == false) goto L322;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:256:0x01d2. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0058. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0462 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x08d3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0a43  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0846  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0a50  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0a5d  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0a6a  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0a7d  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0a80  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0963  */
    /* JADX WARN: Removed duplicated region for block: B:263:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0357 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x06c4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x083b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:328:0x083c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0912  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x06ce  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x07dd  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(JSONObject jSONObject, C8683xt c8683xt, CS cs) {
        C8028vG0 c8028vG0;
        int i;
        long currentTimeMillis;
        String str;
        String str2;
        String str3;
        String str4;
        CharSequence charSequence;
        String str5;
        String str6;
        CharSequence charSequence2;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String optString;
        Object c;
        Object obj;
        BG0 bg0;
        CharSequence charSequence3;
        String str15;
        String str16;
        String str17;
        String str18;
        CharSequence charSequence4;
        String str19;
        String str20;
        String str21;
        String optString2;
        Object c2;
        BG0 bg02;
        String optString3;
        Object c3;
        BG0 bg03;
        String str22;
        String optString4;
        Object c4;
        BG0 bg04;
        C8683xt c8683xt2;
        long j;
        VF0 vf0;
        BG0 bg05;
        String str23;
        String str24;
        C8683xt c8683xt3;
        BG0 bg06;
        VF0 vf02;
        long j2;
        int size;
        String str25;
        String str26;
        VF0 vf03;
        ZF0 v;
        BG0 bg07;
        Context context;
        int size2;
        String str27;
        VF0 vf04;
        int size3;
        int size4;
        String str28;
        String str29;
        Object obj2;
        VF0 vf05;
        Context context2;
        JSONObject jSONObject2 = jSONObject;
        C8683xt c8683xt4 = c8683xt;
        if (cs instanceof C8028vG0) {
            c8028vG0 = (C8028vG0) cs;
            int i2 = c8028vG0.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8028vG0.X = i2 - Integer.MIN_VALUE;
                C8028vG0 c8028vG02 = c8028vG0;
                Object obj3 = c8028vG02.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8028vG02.X;
                C0619Fy0 c0619Fy0 = C0619Fy0.r0;
                CharSequence charSequence5 = "nothing_to_do";
                CharSequence charSequence6 = "ambiguous";
                String str30 = "Ek se zyada lead match hue - pucho kaun sa: ";
                String str31 = "message";
                String str32 = "success";
                switch (i) {
                    case 0:
                        LX2.c(obj3);
                        currentTimeMillis = System.currentTimeMillis();
                        str = "success";
                        String lowerCase = AbstractC8195vw.k("action", jSONObject2).toLowerCase(Locale.ROOT);
                        str2 = "fields";
                        switch (lowerCase.hashCode()) {
                            case -1352294148:
                                str3 = "";
                                str4 = " (";
                                charSequence = "needs_input";
                                str5 = "_reason";
                                str6 = str31;
                                str32 = str;
                                String str33 = str2;
                                break;
                            case -1335458389:
                                charSequence2 = charSequence6;
                                str7 = str30;
                                charSequence = "needs_input";
                                str8 = "_reason";
                                str9 = str31;
                                if (!lowerCase.equals("delete")) {
                                    str5 = str8;
                                    str6 = str9;
                                    str32 = str;
                                    JSONObject s = AbstractC8195vw.s(str32, str6, "action samajh nahi aaya - add, update, stage, note, show, list, export ya delete.", false);
                                    if (!AbstractC2396Xa2.p(charSequence)) {
                                        return s;
                                    }
                                    s.put(str5, charSequence);
                                    return s;
                                }
                                str31 = str9;
                                long j3 = c8683xt4.a;
                                optString = jSONObject2.optString("lead");
                                C6029nG0 i3 = i();
                                c8028vG02.Q = this;
                                c8028vG02.R = jSONObject2;
                                c8028vG02.S = optString;
                                c8028vG02.X = 13;
                                c = i3.c(j3, optString, c8028vG02);
                                if (c != enumC7579tT) {
                                    return enumC7579tT;
                                }
                                obj = c;
                                bg0 = this;
                                List list = (List) obj;
                                size4 = list.size();
                                if (size4 != 0) {
                                    String str34 = str31;
                                    String str35 = str;
                                    String g2 = AbstractC2396Xa2.p(optString) ? "Kaun sa lead? Naam ya number batao." : AbstractC1815Rl1.g("\"", optString, "\" naam ka lead nahi mila.");
                                    if (!AbstractC2396Xa2.p(optString)) {
                                        charSequence = "not_found";
                                    }
                                    JSONObject s2 = AbstractC8195vw.s(str35, str34, g2, false);
                                    if (!AbstractC2396Xa2.p(charSequence)) {
                                        s2.put(str8, charSequence);
                                    }
                                    return s2;
                                }
                                if (size4 != 1) {
                                    CharSequence charSequence7 = charSequence2;
                                    JSONObject s3 = AbstractC8195vw.s(str, str31, str7.concat(SK.R(SK.l0(list, 6), "; ", null, null, c0619Fy0, 30)), false);
                                    if (!AbstractC2396Xa2.p(charSequence7)) {
                                        s3.put(str8, charSequence7);
                                    }
                                    return s3;
                                }
                                str28 = str31;
                                str29 = str;
                                VF0 vf06 = (VF0) list.get(0);
                                String e = AT0.e(vf06.a, "delete_lead:");
                                boolean has = jSONObject2.has("confirmed");
                                String str36 = vf06.c;
                                if (has && jSONObject2.optBoolean("confirmed", false)) {
                                    JT1 jt1 = JT1.a;
                                    if (JT1.b(e, str36)) {
                                        C6029nG0 i4 = bg0.i();
                                        c8028vG02.Q = bg0;
                                        c8028vG02.R = vf06;
                                        obj2 = null;
                                        c8028vG02.S = null;
                                        c8028vG02.X = 14;
                                        i4.getClass();
                                        if (KX2.h(AbstractC7349sY.b, new C3525dG0(i4, vf06.a, null), c8028vG02) == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        vf05 = vf06;
                                        AS as = AbstractC9072zR0.a;
                                        context2 = bg0.b;
                                        c8028vG02.Q = vf05;
                                        c8028vG02.R = obj2;
                                        c8028vG02.X = 15;
                                        if (AbstractC9072zR0.c(context2, c8028vG02) == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        return AbstractC8195vw.s(str29, str28, AbstractC5894mj.j(vf05.c, " ka lead delete ho gaya."), true);
                                    }
                                }
                                JT1.e(JT1.a, e, str36);
                                JSONObject s4 = AbstractC8195vw.s(str29, str28, AbstractC5894mj.m(AbstractC8195vw.o("CONFIRM_REQUIRED - ", str36, " (", vf06.k.O, ") ka lead aur uske "), vf06.l.size(), " notes hamesha ke liye delete honge. User se pucho; haan bole to confirmed=true ke saath dobara."), false);
                                if (!AbstractC2396Xa2.p(charSequence)) {
                                    s4.put(str8, charSequence);
                                }
                                return s4;
                            case -1335224239:
                                str10 = str30;
                                charSequence = "needs_input";
                                str11 = "_reason";
                                str9 = str31;
                                if (lowerCase.equals("detail")) {
                                    str31 = str9;
                                    long j4 = c8683xt4.a;
                                    optString3 = jSONObject2.optString("lead");
                                    C6029nG0 i5 = i();
                                    c8028vG02.Q = this;
                                    c8028vG02.R = c8683xt4;
                                    c8028vG02.S = optString3;
                                    c8028vG02.U = currentTimeMillis;
                                    c8028vG02.X = 10;
                                    c3 = i5.c(j4, optString3, c8028vG02);
                                    if (c3 != enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    bg03 = this;
                                    List list2 = (List) c3;
                                    size3 = list2.size();
                                    if (size3 != 0) {
                                        String str37 = str11;
                                        String str38 = str31;
                                        String str39 = str;
                                        String g3 = AbstractC2396Xa2.p(optString3) ? "Kaun sa lead? Naam ya number batao." : AbstractC1815Rl1.g("\"", optString3, "\" naam ka lead nahi mila.");
                                        if (!AbstractC2396Xa2.p(optString3)) {
                                            charSequence = "not_found";
                                        }
                                        JSONObject s5 = AbstractC8195vw.s(str39, str38, g3, false);
                                        if (!AbstractC2396Xa2.p(charSequence)) {
                                            s5.put(str37, charSequence);
                                        }
                                        return s5;
                                    }
                                    if (size3 != 1) {
                                        String str40 = str11;
                                        JSONObject s6 = AbstractC8195vw.s(str, str31, str10.concat(SK.R(SK.l0(list2, 6), "; ", null, null, c0619Fy0, 30)), false);
                                        if (!AbstractC2396Xa2.p(charSequence6)) {
                                            s6.put(str40, charSequence6);
                                        }
                                        return s6;
                                    }
                                    String str41 = str31;
                                    String str42 = str;
                                    VF0 vf07 = (VF0) list2.get(0);
                                    bg03.getClass();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(AbstractC3830eU.l(vf07.c, " [", vf07.k.O, "] - score ", AbstractC5607lZ2.d(AbstractC5607lZ2.f(vf07, c8683xt4, currentTimeMillis, bg03.j()))));
                                    e(sb, "Phone", vf07.d);
                                    e(sb, "Email", vf07.e);
                                    e(sb, "Service", vf07.g);
                                    e(sb, "Budget", vf07.h);
                                    e(sb, "Location", vf07.i);
                                    e(sb, "Urgency", vf07.j);
                                    e(sb, "Source", vf07.f);
                                    int i6 = (int) ((currentTimeMillis - vf07.m) / 86400000);
                                    if (i6 < 0) {
                                        i6 = 0;
                                    }
                                    AbstractC8232w42.m(" | Aaya: ", i6, " din pehle", sb);
                                    long j5 = vf07.o;
                                    if (j5 > 0) {
                                        int i7 = (int) ((currentTimeMillis - j5) / 86400000);
                                        AbstractC8232w42.m(" | Last contact: ", i7 < 0 ? 0 : i7, " din pehle", sb);
                                    }
                                    long j6 = vf07.p;
                                    if (j6 > 0) {
                                        sb.append(" | Agla follow-up: " + (j6 <= currentTimeMillis ? "DUE" : AbstractC3830eU.i(j6, f)));
                                    }
                                    List list3 = vf07.l;
                                    if (!list3.isEmpty()) {
                                        sb.append("\nNotes: ".concat(SK.R(SK.m0(5, list3), " / ", null, null, C0619Fy0.p0, 30)));
                                    }
                                    return AbstractC8195vw.s(str42, str41, sb.toString(), true);
                                }
                                str5 = str11;
                                str6 = str9;
                                str32 = str;
                                JSONObject s7 = AbstractC8195vw.s(str32, str6, "action samajh nahi aaya - add, update, stage, note, show, list, export ya delete.", false);
                                if (!AbstractC2396Xa2.p(charSequence)) {
                                }
                                break;
                            case -1289153612:
                                charSequence = "needs_input";
                                str12 = "_reason";
                                str13 = str31;
                                str14 = str;
                                if (lowerCase.equals("export")) {
                                    c8028vG02.X = 12;
                                    obj3 = g(c8683xt4, c8028vG02);
                                    return obj3 == enumC7579tT ? enumC7579tT : obj3;
                                }
                                str5 = str12;
                                str6 = str13;
                                str32 = str14;
                                JSONObject s72 = AbstractC8195vw.s(str32, str6, "action samajh nahi aaya - add, update, stage, note, show, list, export ya delete.", false);
                                if (!AbstractC2396Xa2.p(charSequence)) {
                                }
                                break;
                            case -934610812:
                                str7 = str30;
                                charSequence = "needs_input";
                                str12 = "_reason";
                                str13 = str31;
                                str14 = str;
                                if (lowerCase.equals("remove")) {
                                    str = str14;
                                    str31 = str13;
                                    str8 = str12;
                                    charSequence2 = charSequence6;
                                    long j32 = c8683xt4.a;
                                    optString = jSONObject2.optString("lead");
                                    C6029nG0 i32 = i();
                                    c8028vG02.Q = this;
                                    c8028vG02.R = jSONObject2;
                                    c8028vG02.S = optString;
                                    c8028vG02.X = 13;
                                    c = i32.c(j32, optString, c8028vG02);
                                    if (c != enumC7579tT) {
                                    }
                                }
                                str5 = str12;
                                str6 = str13;
                                str32 = str14;
                                JSONObject s722 = AbstractC8195vw.s(str32, str6, "action samajh nahi aaya - add, update, stage, note, show, list, export ya delete.", false);
                                if (!AbstractC2396Xa2.p(charSequence)) {
                                }
                                break;
                            case -838846263:
                                charSequence3 = charSequence6;
                                str15 = str30;
                                charSequence = "needs_input";
                                str16 = "_reason";
                                str17 = str31;
                                str18 = str;
                                break;
                            case 0:
                                charSequence = "needs_input";
                                str16 = "_reason";
                                str17 = str31;
                                str18 = str;
                                break;
                            case 96417:
                                str3 = "";
                                charSequence4 = charSequence5;
                                charSequence = "needs_input";
                                str16 = "_reason";
                                str17 = str31;
                                str18 = str;
                                break;
                            case 108960:
                                str3 = "";
                                charSequence4 = charSequence5;
                                charSequence = "needs_input";
                                str16 = "_reason";
                                str17 = str31;
                                str18 = str;
                                break;
                            case 3108362:
                                charSequence3 = charSequence6;
                                str15 = str30;
                                charSequence = "needs_input";
                                str16 = "_reason";
                                str17 = str31;
                                str18 = str;
                                break;
                            case 3322014:
                                charSequence = "needs_input";
                                if (!lowerCase.equals("list")) {
                                    str6 = str31;
                                    str5 = "_reason";
                                    str32 = str;
                                    JSONObject s7222 = AbstractC8195vw.s(str32, str6, "action samajh nahi aaya - add, update, stage, note, show, list, export ya delete.", false);
                                    if (!AbstractC2396Xa2.p(charSequence)) {
                                    }
                                }
                                C3160bo0 c3160bo0 = ZF0.P;
                                String optString5 = jSONObject2.optString("stage");
                                c3160bo0.getClass();
                                ZF0 v2 = C3160bo0.v(optString5);
                                c8028vG02.X = 11;
                                obj3 = k(c8683xt, v2, currentTimeMillis, c8028vG02);
                                return obj3 == enumC7579tT ? enumC7579tT : obj3;
                            case 3357649:
                                str19 = str30;
                                charSequence = "needs_input";
                                str20 = "_reason";
                                str21 = str31;
                                if (!lowerCase.equals("move")) {
                                    str32 = str;
                                    str5 = str20;
                                    str6 = str21;
                                    JSONObject s72222 = AbstractC8195vw.s(str32, str6, "action samajh nahi aaya - add, update, stage, note, show, list, export ya delete.", false);
                                    if (!AbstractC2396Xa2.p(charSequence)) {
                                    }
                                }
                                str22 = "";
                                long j7 = c8683xt4.a;
                                optString4 = jSONObject2.optString("lead");
                                C6029nG0 i8 = i();
                                c8028vG02.Q = this;
                                c8028vG02.R = jSONObject2;
                                c8028vG02.S = optString4;
                                c8028vG02.U = currentTimeMillis;
                                c8028vG02.X = 5;
                                c4 = i8.c(j7, optString4, c8028vG02);
                                if (c4 != enumC7579tT) {
                                    return enumC7579tT;
                                }
                                bg04 = this;
                                List list4 = (List) c4;
                                size = list4.size();
                                if (size != 0) {
                                    String str43 = str;
                                    String str44 = str20;
                                    String str45 = str21;
                                    String g4 = AbstractC2396Xa2.p(optString4) ? "Kaun sa lead? Naam ya number batao." : AbstractC1815Rl1.g("\"", optString4, "\" naam ka lead nahi mila.");
                                    if (!AbstractC2396Xa2.p(optString4)) {
                                        charSequence = "not_found";
                                    }
                                    JSONObject s8 = AbstractC8195vw.s(str43, str45, g4, false);
                                    if (!AbstractC2396Xa2.p(charSequence)) {
                                        s8.put(str44, charSequence);
                                    }
                                    return s8;
                                }
                                if (size != 1) {
                                    JSONObject s9 = AbstractC8195vw.s(str, str21, str19.concat(SK.R(SK.l0(list4, 6), "; ", null, null, c0619Fy0, 30)), false);
                                    if (!AbstractC2396Xa2.p(charSequence6)) {
                                        s9.put(str20, charSequence6);
                                    }
                                    return s9;
                                }
                                str25 = str;
                                String str46 = str20;
                                str26 = str21;
                                vf03 = (VF0) list4.get(0);
                                C3160bo0 c3160bo02 = ZF0.P;
                                String optString6 = jSONObject2.optString("stage");
                                c3160bo02.getClass();
                                v = C3160bo0.v(optString6);
                                if (v == null) {
                                    JSONObject s10 = AbstractC8195vw.s(str25, str26, "Stage kya karna hai - new, contacted, qualified, proposal, won ya lost?", false);
                                    if (!AbstractC2396Xa2.p(charSequence)) {
                                        s10.put(str46, charSequence);
                                    }
                                    return s10;
                                }
                                ZF0 zf0 = vf03.k;
                                String str47 = v.O;
                                if (v == zf0) {
                                    JSONObject s11 = AbstractC8195vw.s(str25, str26, AbstractC5894mj.n(new StringBuilder(), vf03.c, " pehle se ", str47, " hai."), false);
                                    if (!AbstractC2396Xa2.p(charSequence5)) {
                                        s11.put(str46, charSequence5);
                                    }
                                    return s11;
                                }
                                VF0 a = VF0.a(vf03, 0L, 0L, null, null, null, null, null, null, null, null, v, SK.e0(new WF0(currentTimeMillis, AbstractC3830eU.k("Stage: ", vf03.k.O, " -> ", str47)), vf03.l), 0L, 0L, v == ZF0.R ? currentTimeMillis : vf03.o, v.a() ? 0L : vf03.p, 0, 78847);
                                C6029nG0 i9 = bg04.i();
                                c8028vG02.Q = bg04;
                                c8028vG02.R = vf03;
                                c8028vG02.S = v;
                                c8028vG02.X = 6;
                                if (i9.i(a, c8028vG02) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                bg07 = bg04;
                                AS as2 = AbstractC9072zR0.a;
                                context = bg07.b;
                                c8028vG02.Q = vf03;
                                c8028vG02.R = v;
                                c8028vG02.S = null;
                                c8028vG02.X = 7;
                                if (AbstractC9072zR0.c(context, c8028vG02) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                return AbstractC8195vw.s(str25, str26, AbstractC3830eU.l(vf03.c, " ab ", v.O, " me hai.", v.a() ? " Iske follow-ups band kar diye." : str22), true);
                            case 3387378:
                                if (lowerCase.equals("note")) {
                                    long j8 = c8683xt4.a;
                                    optString2 = jSONObject2.optString("lead");
                                    C6029nG0 i10 = i();
                                    c8028vG02.Q = this;
                                    c8028vG02.R = jSONObject2;
                                    c8028vG02.S = optString2;
                                    c8028vG02.U = currentTimeMillis;
                                    c8028vG02.X = 8;
                                    c2 = i10.c(j8, optString2, c8028vG02);
                                    if (c2 == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    bg02 = this;
                                    List list5 = (List) c2;
                                    size2 = list5.size();
                                    if (size2 != 0) {
                                        String str48 = str;
                                        String g5 = AbstractC2396Xa2.p(optString2) ? "Kaun sa lead? Naam ya number batao." : AbstractC1815Rl1.g("\"", optString2, "\" naam ka lead nahi mila.");
                                        String str49 = AbstractC2396Xa2.p(optString2) ? "needs_input" : "not_found";
                                        JSONObject s12 = AbstractC8195vw.s(str48, str31, g5, false);
                                        if (!AbstractC2396Xa2.p(str49)) {
                                            s12.put("_reason", str49);
                                        }
                                        return s12;
                                    }
                                    if (size2 != 1) {
                                        JSONObject s13 = AbstractC8195vw.s(str, str31, str30.concat(SK.R(SK.l0(list5, 6), "; ", null, null, c0619Fy0, 30)), false);
                                        if (!AbstractC2396Xa2.p(charSequence6)) {
                                            s13.put("_reason", charSequence6);
                                        }
                                        return s13;
                                    }
                                    str27 = str31;
                                    str32 = str;
                                    VF0 vf08 = (VF0) list5.get(0);
                                    String p0 = AbstractC1564Pa2.p0(400, PX2.c(jSONObject2.optString("note")));
                                    if (p0.length() == 0) {
                                        JSONObject s14 = AbstractC8195vw.s(str32, str27, "Note me kya likhna hai?", false);
                                        if (!AbstractC2396Xa2.p("needs_input")) {
                                            s14.put("_reason", "needs_input");
                                        }
                                        return s14;
                                    }
                                    C6029nG0 i11 = bg02.i();
                                    VF0 a2 = VF0.a(vf08, 0L, 0L, null, null, null, null, null, null, null, null, null, SK.m0(40, SK.e0(new WF0(currentTimeMillis, p0), vf08.l)), 0L, 0L, 0L, 0L, 0, 129023);
                                    c8028vG02.Q = vf08;
                                    c8028vG02.R = null;
                                    c8028vG02.S = null;
                                    c8028vG02.X = 9;
                                    if (i11.i(a2, c8028vG02) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    vf04 = vf08;
                                    return AbstractC8195vw.s(str32, str27, AbstractC5894mj.j(vf04.c, " pe note likh diya."), true);
                                }
                                charSequence = "needs_input";
                                str5 = "_reason";
                                str6 = str31;
                                str32 = str;
                                JSONObject s722222 = AbstractC8195vw.s(str32, str6, "action samajh nahi aaya - add, update, stage, note, show, list, export ya delete.", false);
                                if (!AbstractC2396Xa2.p(charSequence)) {
                                }
                                break;
                            case 3529469:
                                if (lowerCase.equals("show")) {
                                    str10 = str30;
                                    charSequence = "needs_input";
                                    str11 = "_reason";
                                    long j42 = c8683xt4.a;
                                    optString3 = jSONObject2.optString("lead");
                                    C6029nG0 i52 = i();
                                    c8028vG02.Q = this;
                                    c8028vG02.R = c8683xt4;
                                    c8028vG02.S = optString3;
                                    c8028vG02.U = currentTimeMillis;
                                    c8028vG02.X = 10;
                                    c3 = i52.c(j42, optString3, c8028vG02);
                                    if (c3 != enumC7579tT) {
                                    }
                                }
                                charSequence = "needs_input";
                                str5 = "_reason";
                                str6 = str31;
                                str32 = str;
                                JSONObject s7222222 = AbstractC8195vw.s(str32, str6, "action samajh nahi aaya - add, update, stage, note, show, list, export ya delete.", false);
                                if (!AbstractC2396Xa2.p(charSequence)) {
                                }
                                break;
                            case 109757182:
                                if (lowerCase.equals("stage")) {
                                    str19 = str30;
                                    charSequence = "needs_input";
                                    str20 = "_reason";
                                    str21 = str31;
                                    str22 = "";
                                    long j72 = c8683xt4.a;
                                    optString4 = jSONObject2.optString("lead");
                                    C6029nG0 i82 = i();
                                    c8028vG02.Q = this;
                                    c8028vG02.R = jSONObject2;
                                    c8028vG02.S = optString4;
                                    c8028vG02.U = currentTimeMillis;
                                    c8028vG02.X = 5;
                                    c4 = i82.c(j72, optString4, c8028vG02);
                                    if (c4 != enumC7579tT) {
                                    }
                                }
                                charSequence = "needs_input";
                                str5 = "_reason";
                                str6 = str31;
                                str32 = str;
                                JSONObject s72222222 = AbstractC8195vw.s(str32, str6, "action samajh nahi aaya - add, update, stage, note, show, list, export ya delete.", false);
                                if (!AbstractC2396Xa2.p(charSequence)) {
                                }
                                break;
                            default:
                                charSequence = "needs_input";
                                str5 = "_reason";
                                str6 = str31;
                                str32 = str;
                                JSONObject s722222222 = AbstractC8195vw.s(str32, str6, "action samajh nahi aaya - add, update, stage, note, show, list, export ya delete.", false);
                                if (!AbstractC2396Xa2.p(charSequence)) {
                                }
                                break;
                        }
                    case 1:
                        long j9 = c8028vG02.U;
                        C8683xt c8683xt5 = (C8683xt) c8028vG02.R;
                        BG0 bg08 = (BG0) c8028vG02.Q;
                        LX2.c(obj3);
                        str3 = "";
                        str4 = " (";
                        str5 = "_reason";
                        str6 = str31;
                        Object h = obj3;
                        c8683xt4 = c8683xt5;
                        currentTimeMillis = j9;
                        C1727Qp1 c1727Qp1 = (C1727Qp1) h;
                        VF0 vf09 = (VF0) c1727Qp1.N;
                        if (!((Boolean) c1727Qp1.O).booleanValue()) {
                            JSONObject s15 = AbstractC8195vw.s(str32, str6, AT0.i("Is number ka lead pehle se hai: ", vf09.c, str4, vf09.k.O, "). Naya nahi banaya - update karna ho to batao."), false);
                            if (!AbstractC2396Xa2.p(charSequence5)) {
                                s15.put(str5, charSequence5);
                            }
                            return s15;
                        }
                        AbstractC8195vw.e(0, bg08.b, "maya_marketing").putLong("followups_announced_at", System.currentTimeMillis()).apply();
                        AS as3 = AbstractC9072zR0.a;
                        c8028vG02.Q = bg08;
                        c8028vG02.R = c8683xt4;
                        c8028vG02.S = vf09;
                        c8028vG02.U = currentTimeMillis;
                        c8028vG02.X = 2;
                        if (AbstractC9072zR0.c(bg08.b, c8028vG02) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c8683xt2 = c8683xt4;
                        j = currentTimeMillis;
                        vf0 = vf09;
                        bg05 = bg08;
                        YF0 f2 = AbstractC5607lZ2.f(vf0, c8683xt2, j, bg05.j());
                        C5040jJ0 c5040jJ0 = new C5040jJ0();
                        if (AbstractC2396Xa2.p(vf0.d)) {
                            c5040jJ0.add("phone");
                        }
                        if (AbstractC2396Xa2.p(vf0.g)) {
                            c5040jJ0.add("kya chahiye");
                        }
                        if (AbstractC2396Xa2.p(vf0.h)) {
                            c5040jJ0.add("budget");
                        }
                        if (AbstractC2396Xa2.p(vf0.j)) {
                            c5040jJ0.add("kitna urgent");
                        }
                        C5040jJ0 e2 = AbstractC4716i03.e(c5040jJ0);
                        String d = AbstractC5607lZ2.d(f2);
                        String g6 = !e2.isEmpty() ? str3 : AbstractC1815Rl1.g(" Ye nahi pata: ", SK.R(e2, ", ", null, null, null, 62), " - pooch lo to score sahi banega.");
                        StringBuilder sb2 = new StringBuilder();
                        AbstractC3637di0.o(sb2, vf0.c, " ka lead add ho gaya. Score: ", d, ". Acknowledgement message abhi due hai - bolo to draft kar du.");
                        sb2.append(g6);
                        return AbstractC8195vw.s(str32, str6, sb2.toString(), true);
                    case 2:
                        j = c8028vG02.U;
                        vf0 = (VF0) c8028vG02.S;
                        c8683xt2 = (C8683xt) c8028vG02.R;
                        bg05 = (BG0) c8028vG02.Q;
                        LX2.c(obj3);
                        str3 = "";
                        str6 = str31;
                        YF0 f22 = AbstractC5607lZ2.f(vf0, c8683xt2, j, bg05.j());
                        C5040jJ0 c5040jJ02 = new C5040jJ0();
                        if (AbstractC2396Xa2.p(vf0.d)) {
                        }
                        if (AbstractC2396Xa2.p(vf0.g)) {
                        }
                        if (AbstractC2396Xa2.p(vf0.h)) {
                        }
                        if (AbstractC2396Xa2.p(vf0.j)) {
                        }
                        C5040jJ0 e22 = AbstractC4716i03.e(c5040jJ02);
                        String d2 = AbstractC5607lZ2.d(f22);
                        if (!e22.isEmpty()) {
                        }
                        StringBuilder sb22 = new StringBuilder();
                        AbstractC3637di0.o(sb22, vf0.c, " ka lead add ho gaya. Score: ", d2, ". Acknowledgement message abhi due hai - bolo to draft kar du.");
                        sb22.append(g6);
                        return AbstractC8195vw.s(str32, str6, sb22.toString(), true);
                    case 3:
                        long j10 = c8028vG02.U;
                        String str50 = c8028vG02.T;
                        C8683xt c8683xt6 = (C8683xt) c8028vG02.S;
                        JSONObject jSONObject3 = (JSONObject) c8028vG02.R;
                        BG0 bg09 = (BG0) c8028vG02.Q;
                        LX2.c(obj3);
                        String optString7 = str50;
                        str2 = "fields";
                        str18 = "success";
                        str16 = "_reason";
                        str17 = str31;
                        Object c5 = obj3;
                        currentTimeMillis = j10;
                        c8683xt4 = c8683xt6;
                        jSONObject2 = jSONObject3;
                        charSequence = "needs_input";
                        List list6 = (List) c5;
                        int size5 = list6.size();
                        if (size5 == 0) {
                            String str51 = str16;
                            String str52 = str17;
                            String str53 = str18;
                            String g7 = AbstractC2396Xa2.p(optString7) ? "Kaun sa lead? Naam ya number batao." : AbstractC1815Rl1.g("\"", optString7, "\" naam ka lead nahi mila.");
                            if (!AbstractC2396Xa2.p(optString7)) {
                                charSequence = "not_found";
                            }
                            JSONObject s16 = AbstractC8195vw.s(str53, str52, g7, false);
                            if (!AbstractC2396Xa2.p(charSequence)) {
                                s16.put(str51, charSequence);
                            }
                            return s16;
                        }
                        if (size5 != 1) {
                            CharSequence charSequence8 = charSequence6;
                            JSONObject s17 = AbstractC8195vw.s(str18, str17, str30.concat(SK.R(SK.l0(list6, 6), "; ", null, null, c0619Fy0, 30)), false);
                            if (!AbstractC2396Xa2.p(charSequence8)) {
                                s17.put(str16, charSequence8);
                            }
                            return s17;
                        }
                        String str54 = str16;
                        str23 = str17;
                        str24 = str18;
                        VF0 vf010 = (VF0) list6.get(0);
                        String optString8 = jSONObject2.optString(str2);
                        bg09.getClass();
                        VF0 d3 = d(vf010, optString8);
                        if (TX2.b(d3, vf010)) {
                            JSONObject s18 = AbstractC8195vw.s(str24, str23, "Kya badalna hai? fields me 'field=value' do.", false);
                            if (!AbstractC2396Xa2.p(charSequence)) {
                                s18.put(str54, charSequence);
                            }
                            return s18;
                        }
                        C6029nG0 i12 = bg09.i();
                        c8028vG02.Q = bg09;
                        c8028vG02.R = c8683xt4;
                        c8028vG02.S = d3;
                        c8028vG02.T = null;
                        c8028vG02.U = currentTimeMillis;
                        c8028vG02.X = 4;
                        if (i12.i(d3, c8028vG02) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c8683xt3 = c8683xt4;
                        bg06 = bg09;
                        vf02 = d3;
                        j2 = currentTimeMillis;
                        return AbstractC8195vw.s(str24, str23, AbstractC3830eU.j(vf02.c, " update ho gaya. Score ab: ", AbstractC5607lZ2.d(AbstractC5607lZ2.f(vf02, c8683xt3, j2, bg06.j()))), true);
                    case 4:
                        j2 = c8028vG02.U;
                        vf02 = (VF0) c8028vG02.S;
                        c8683xt3 = (C8683xt) c8028vG02.R;
                        bg06 = (BG0) c8028vG02.Q;
                        LX2.c(obj3);
                        str24 = "success";
                        str23 = str31;
                        return AbstractC8195vw.s(str24, str23, AbstractC3830eU.j(vf02.c, " update ho gaya. Score ab: ", AbstractC5607lZ2.d(AbstractC5607lZ2.f(vf02, c8683xt3, j2, bg06.j()))), true);
                    case 5:
                        long j11 = c8028vG02.U;
                        String str55 = (String) c8028vG02.S;
                        JSONObject jSONObject4 = (JSONObject) c8028vG02.R;
                        BG0 bg010 = (BG0) c8028vG02.Q;
                        LX2.c(obj3);
                        c4 = obj3;
                        str = "success";
                        str19 = str30;
                        str20 = "_reason";
                        str21 = str31;
                        str22 = "";
                        optString4 = str55;
                        currentTimeMillis = j11;
                        jSONObject2 = jSONObject4;
                        bg04 = bg010;
                        charSequence = "needs_input";
                        List list42 = (List) c4;
                        size = list42.size();
                        if (size != 0) {
                        }
                        break;
                    case 6:
                        v = (ZF0) c8028vG02.S;
                        VF0 vf011 = (VF0) c8028vG02.R;
                        bg07 = (BG0) c8028vG02.Q;
                        LX2.c(obj3);
                        vf03 = vf011;
                        str22 = "";
                        str25 = "success";
                        str26 = str31;
                        AS as22 = AbstractC9072zR0.a;
                        context = bg07.b;
                        c8028vG02.Q = vf03;
                        c8028vG02.R = v;
                        c8028vG02.S = null;
                        c8028vG02.X = 7;
                        if (AbstractC9072zR0.c(context, c8028vG02) == enumC7579tT) {
                        }
                        return AbstractC8195vw.s(str25, str26, AbstractC3830eU.l(vf03.c, " ab ", v.O, " me hai.", v.a() ? " Iske follow-ups band kar diye." : str22), true);
                    case 7:
                        v = (ZF0) c8028vG02.R;
                        VF0 vf012 = (VF0) c8028vG02.Q;
                        LX2.c(obj3);
                        vf03 = vf012;
                        str22 = "";
                        str25 = "success";
                        str26 = str31;
                        return AbstractC8195vw.s(str25, str26, AbstractC3830eU.l(vf03.c, " ab ", v.O, " me hai.", v.a() ? " Iske follow-ups band kar diye." : str22), true);
                    case 8:
                        long j12 = c8028vG02.U;
                        String str56 = (String) c8028vG02.S;
                        JSONObject jSONObject5 = (JSONObject) c8028vG02.R;
                        bg02 = (BG0) c8028vG02.Q;
                        LX2.c(obj3);
                        c2 = obj3;
                        str = "success";
                        optString2 = str56;
                        currentTimeMillis = j12;
                        jSONObject2 = jSONObject5;
                        List list52 = (List) c2;
                        size2 = list52.size();
                        if (size2 != 0) {
                        }
                        break;
                    case 9:
                        vf04 = (VF0) c8028vG02.Q;
                        LX2.c(obj3);
                        str27 = str31;
                        return AbstractC8195vw.s(str32, str27, AbstractC5894mj.j(vf04.c, " pe note likh diya."), true);
                    case 10:
                        long j13 = c8028vG02.U;
                        String str57 = (String) c8028vG02.S;
                        C8683xt c8683xt7 = (C8683xt) c8028vG02.R;
                        bg03 = (BG0) c8028vG02.Q;
                        LX2.c(obj3);
                        c3 = obj3;
                        str = "success";
                        str10 = str30;
                        charSequence = "needs_input";
                        str11 = "_reason";
                        optString3 = str57;
                        currentTimeMillis = j13;
                        c8683xt4 = c8683xt7;
                        List list22 = (List) c3;
                        size3 = list22.size();
                        if (size3 != 0) {
                        }
                        break;
                    case 11:
                        LX2.c(obj3);
                    case 12:
                        LX2.c(obj3);
                    case TYPE_UINT32_VALUE:
                        String str58 = (String) c8028vG02.S;
                        JSONObject jSONObject6 = (JSONObject) c8028vG02.R;
                        BG0 bg011 = (BG0) c8028vG02.Q;
                        LX2.c(obj3);
                        obj = obj3;
                        bg0 = bg011;
                        str = "success";
                        charSequence2 = charSequence6;
                        str7 = str30;
                        charSequence = "needs_input";
                        str8 = "_reason";
                        optString = str58;
                        jSONObject2 = jSONObject6;
                        List list7 = (List) obj;
                        size4 = list7.size();
                        if (size4 != 0) {
                        }
                        break;
                    case TYPE_ENUM_VALUE:
                        vf05 = (VF0) c8028vG02.R;
                        BG0 bg012 = (BG0) c8028vG02.Q;
                        LX2.c(obj3);
                        bg0 = bg012;
                        str29 = "success";
                        str28 = str31;
                        obj2 = null;
                        AS as4 = AbstractC9072zR0.a;
                        context2 = bg0.b;
                        c8028vG02.Q = vf05;
                        c8028vG02.R = obj2;
                        c8028vG02.X = 15;
                        if (AbstractC9072zR0.c(context2, c8028vG02) == enumC7579tT) {
                        }
                        return AbstractC8195vw.s(str29, str28, AbstractC5894mj.j(vf05.c, " ka lead delete ho gaya."), true);
                    case 15:
                        vf05 = (VF0) c8028vG02.Q;
                        LX2.c(obj3);
                        str29 = "success";
                        str28 = str31;
                        return AbstractC8195vw.s(str29, str28, AbstractC5894mj.j(vf05.c, " ka lead delete ho gaya."), true);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c8028vG0 = new C8028vG0(this, cs);
        C8028vG0 c8028vG022 = c8028vG0;
        Object obj32 = c8028vG022.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8028vG022.X;
        C0619Fy0 c0619Fy02 = C0619Fy0.r0;
        CharSequence charSequence52 = "nothing_to_do";
        CharSequence charSequence62 = "ambiguous";
        String str302 = "Ek se zyada lead match hue - pucho kaun sa: ";
        String str312 = "message";
        String str322 = "success";
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(JSONObject jSONObject, CS cs) {
        C8278wG0 c8278wG0;
        int i;
        String str;
        int i2;
        boolean z;
        boolean z2;
        MX2 zk1;
        String str2;
        String str3;
        JSONObject s;
        boolean z3;
        C8072vR0 c8072vR0;
        C8072vR0 c8072vR02;
        if (cs instanceof C8278wG0) {
            c8278wG0 = (C8278wG0) cs;
            int i3 = c8278wG0.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c8278wG0.S = i3 - Integer.MIN_VALUE;
                Object obj = c8278wG0.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8278wG0.S;
                String str4 = "unreachable";
                if (i != 0) {
                    String h = AT0.h(obj, jSONObject, "review");
                    if (h.length() < 8) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", "Review ka text do - kya likha hai customer ne?", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s2.put("_reason", "needs_input");
                        }
                        return s2;
                    }
                    int l = BU2.l(jSONObject.optInt("rating", 0), 0, 5);
                    String k = AbstractC8195vw.k("mode", jSONObject);
                    Locale locale = Locale.ROOT;
                    boolean u = AbstractC2396Xa2.u(k.toLowerCase(locale), "theme", false);
                    C5843mW0 c5843mW0 = this.a;
                    if (u) {
                        C0469Em2 g2 = c5843mW0.g(new C6823qR0(14, "reviews", null, null, null, 0, null, h, 0L, 0, 0, null, null, 0, null, 32636), true);
                        if (g2 != null) {
                            JSONObject i4 = IB0.i("success", false);
                            i4.put("message", g2.a);
                            String str5 = g2.b;
                            if (str5 != null && !AbstractC2396Xa2.p(str5)) {
                                i4.put("_reason", str5);
                            }
                            return i4;
                        }
                        c8278wG0.S = 1;
                        C6323oR0 c6323oR0 = c5843mW0.a.M1;
                        obj = c6323oR0 != null ? c6323oR0.d(28000L, c8278wG0) : null;
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c8072vR0 = (C8072vR0) obj;
                        if (c8072vR0 != null) {
                        }
                    } else {
                        List list = AbstractC3045bL1.a;
                        String lowerCase = h.toLowerCase(locale);
                        ArrayList arrayList = new ArrayList(lowerCase.length());
                        int i5 = 0;
                        while (true) {
                            char c = ' ';
                            if (i5 >= lowerCase.length()) {
                                break;
                            }
                            char charAt = lowerCase.charAt(i5);
                            if (Character.isLetterOrDigit(charAt)) {
                                c = charAt;
                            }
                            arrayList.add(Character.valueOf(c));
                            i5++;
                        }
                        List d0 = AbstractC1564Pa2.d0(SK.R(arrayList, "", null, null, null, 62), new char[]{' '}, 0, 6);
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : d0) {
                            if (((String) obj2).length() > 0) {
                                arrayList2.add(obj2);
                            }
                        }
                        Set t0 = SK.t0(arrayList2);
                        String g3 = AbstractC1815Rl1.g(" ", SK.R(arrayList2, " ", null, null, null, 62), " ");
                        ArrayList arrayList3 = new ArrayList();
                        for (C1727Qp1 c1727Qp1 : AbstractC3045bL1.a) {
                            String str6 = (String) c1727Qp1.N;
                            List list2 = (List) c1727Qp1.O;
                            String str7 = str4;
                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                Iterator it = list2.iterator();
                                while (it.hasNext()) {
                                    String str8 = (String) it.next();
                                    Iterator it2 = it;
                                    if (AbstractC1564Pa2.y(str8, ' ') ? AbstractC1564Pa2.x(g3, " " + str8 + " ", false) : t0.contains(str8)) {
                                        z3 = true;
                                        break;
                                    }
                                    it = it2;
                                }
                            }
                            z3 = false;
                            if (z3) {
                                arrayList3.add(str6);
                            }
                            str4 = str7;
                        }
                        str = str4;
                        if (!arrayList3.isEmpty()) {
                            zk1 = new C2794aL1(arrayList3);
                        } else {
                            if (l >= 4) {
                                i2 = 1;
                            } else {
                                i2 = 3;
                                if (!(1 <= l && l < 3)) {
                                    if (l != 3) {
                                        Set set = t0;
                                        boolean z4 = set instanceof Collection;
                                        if (!z4 || !set.isEmpty()) {
                                            Iterator it3 = set.iterator();
                                            while (it3.hasNext()) {
                                                if (AbstractC3045bL1.b.contains((String) it3.next())) {
                                                    z = true;
                                                    break;
                                                }
                                            }
                                        }
                                        z = false;
                                        if (z) {
                                            i2 = 3;
                                        } else {
                                            if (!z4 || !set.isEmpty()) {
                                                Iterator it4 = set.iterator();
                                                while (it4.hasNext()) {
                                                    if (AbstractC3045bL1.c.contains((String) it4.next())) {
                                                        z2 = true;
                                                        break;
                                                    }
                                                }
                                            }
                                            z2 = false;
                                            if (z2) {
                                                i2 = 1;
                                            }
                                        }
                                    }
                                    i2 = 2;
                                }
                            }
                            zk1 = new ZK1(i2);
                        }
                        if (zk1 instanceof C2794aL1) {
                            s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("ESCALATE - is review ka jawab maine DRAFT NAHI kiya. Wajah: ", SK.R(((C2794aL1) zk1).a, ", ", null, null, null, 62), ". Ye marketing ka reply nahi, serious complaint hai - user ko saaf bolo ki ise khud padhein aur sambhal ke jawab dein (zaroorat ho to customer se pehle private me baat karein). Khud se koi reply mat banana."), false);
                            if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                                s.put("_reason", "blocked_by_policy");
                            }
                        } else {
                            if (!(zk1 instanceof ZK1)) {
                                throw new RuntimeException();
                            }
                            String k2 = AbstractC8195vw.k("reviewer", jSONObject);
                            int i6 = ((ZK1) zk1).a;
                            if (i6 == 1) {
                                str2 = null;
                                str3 = "POSITIVE";
                            } else if (i6 == 2) {
                                str2 = null;
                                str3 = "NEUTRAL";
                            } else {
                                if (i6 != 3) {
                                    throw null;
                                }
                                str3 = "NEGATIVE";
                                str2 = null;
                            }
                            C0469Em2 g4 = c5843mW0.g(new C6823qR0(13, k2, null, null, null, 0, null, h, 0L, 0, 0, null, null, l, str3.toLowerCase(Locale.ROOT), 8060), false);
                            if (g4 != null) {
                                JSONObject i7 = IB0.i("success", false);
                                i7.put("message", g4.a);
                                String str9 = g4.b;
                                if (str9 != null && !AbstractC2396Xa2.p(str9)) {
                                    i7.put("_reason", str9);
                                }
                                return i7;
                            }
                            c8278wG0.S = 2;
                            C6323oR0 c6323oR02 = c5843mW0.a.M1;
                            obj = c6323oR02 != null ? c6323oR02.d(28000L, c8278wG0) : str2;
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c8072vR02 = (C8072vR0) obj;
                            if (c8072vR02 != null) {
                            }
                        }
                    }
                } else {
                    if (i == 1) {
                        LX2.c(obj);
                        c8072vR0 = (C8072vR0) obj;
                        if (c8072vR0 != null) {
                            return AbstractC8195vw.s("success", "message", "Reviews padh rahi hoon - ho jaaye to bata dungi.", true);
                        }
                        boolean z5 = c8072vR0.b;
                        String str10 = z5 ? null : "unreachable";
                        JSONObject i8 = IB0.i("success", z5);
                        i8.put("message", c8072vR0.d);
                        if (str10 != null && !AbstractC2396Xa2.p(str10)) {
                            i8.put("_reason", str10);
                        }
                        return i8;
                    }
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                    str = "unreachable";
                    str2 = null;
                    c8072vR02 = (C8072vR0) obj;
                    if (c8072vR02 != null) {
                        return AbstractC8195vw.s("success", "message", "Reply likh rahi hoon - ho jaaye to bata dungi.", true);
                    }
                    boolean z6 = c8072vR02.b;
                    String str11 = z6 ? str2 : str;
                    s = IB0.i("success", z6);
                    s.put("message", c8072vR02.d);
                    if (str11 != null && !AbstractC2396Xa2.p(str11)) {
                        s.put("_reason", str11);
                    }
                }
                return s;
            }
        }
        c8278wG0 = new C8278wG0(this, cs);
        Object obj3 = c8278wG0.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8278wG0.S;
        String str42 = "unreachable";
        if (i != 0) {
        }
        return s;
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x0267, code lost:
    
        if (r1.length() > 15) goto L98;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(JSONObject jSONObject, C8683xt c8683xt, CS cs) {
        C8528xG0 c8528xG0;
        int i;
        String optString;
        BG0 bg0;
        int size;
        VF0 vf0;
        String k;
        BG0 bg02;
        Object obj;
        VF0 vf02;
        VF0 vf03;
        C8541xJ1 c8541xJ1;
        int length;
        int i2;
        String sb;
        int length2;
        int i3;
        String sb2;
        String k2;
        BG0 bg03;
        String str;
        Intent addFlags;
        Object rk1;
        boolean z;
        JSONObject jSONObject2 = jSONObject;
        C8683xt c8683xt2 = c8683xt;
        if (cs instanceof C8528xG0) {
            c8528xG0 = (C8528xG0) cs;
            int i4 = c8528xG0.W;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c8528xG0.W = i4 - Integer.MIN_VALUE;
                Object obj2 = c8528xG0.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8528xG0.W;
                if (i != 0) {
                    LX2.c(obj2);
                    long j = c8683xt2.a;
                    optString = jSONObject2.optString("lead");
                    C6029nG0 i5 = i();
                    c8528xG0.Q = this;
                    c8528xG0.R = jSONObject2;
                    c8528xG0.S = c8683xt2;
                    c8528xG0.T = optString;
                    c8528xG0.W = 1;
                    obj2 = i5.c(j, optString, c8528xG0);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    bg0 = this;
                } else if (i == 1) {
                    String str2 = c8528xG0.T;
                    c8683xt2 = (C8683xt) c8528xG0.S;
                    JSONObject jSONObject3 = (JSONObject) c8528xG0.R;
                    bg0 = c8528xG0.Q;
                    LX2.c(obj2);
                    optString = str2;
                    jSONObject2 = jSONObject3;
                } else if (i == 2) {
                    vf02 = (VF0) c8528xG0.R;
                    bg02 = c8528xG0.Q;
                    LX2.c(obj2);
                    obj = obj2;
                    c8541xJ1 = (C8541xJ1) obj;
                    if (c8541xJ1 != null) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Draft nahi ban paaya.", false);
                        if (!AbstractC2396Xa2.p("error")) {
                            s.put("_reason", "error");
                        }
                        return s;
                    }
                    if (!c8541xJ1.b.isEmpty()) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Message me ye fields khaali hain: ", SK.R(c8541xJ1.b, ", ", null, null, null, 62), " - pehle user se pucho."), false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s2.put("_reason", "needs_input");
                        }
                        return s2;
                    }
                    String str3 = c8541xJ1.a;
                    bg0 = bg02;
                    vf0 = vf02;
                    k = str3;
                    if (!(!AbstractC8791yJ1.e(k).isEmpty())) {
                        JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Message me abhi bhi khaali placeholder hai (", SK.R(AbstractC8791yJ1.e(k), ", ", null, null, null, 62), ") - bhar ke do."), false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s3.put("_reason", "needs_input");
                        }
                        return s3;
                    }
                    LV lv = AbstractC7349sY.b;
                    C9028zG0 c9028zG0 = new C9028zG0(bg0, null);
                    c8528xG0.Q = bg0;
                    c8528xG0.R = vf0;
                    c8528xG0.S = k;
                    c8528xG0.T = null;
                    c8528xG0.W = 3;
                    obj2 = KX2.h(lv, c9028zG0, c8528xG0);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    vf03 = vf0;
                    String str4 = (String) obj2;
                    String str5 = vf03.d;
                    StringBuilder sb3 = new StringBuilder();
                    length = str5.length();
                    i2 = 0;
                    while (i2 < length) {
                    }
                    sb = sb3.toString();
                    if (AbstractC2396Xa2.u(sb, "00", false)) {
                    }
                    if (sb.length() == 11) {
                        sb = AbstractC1564Pa2.A(1, sb);
                    }
                    StringBuilder sb4 = new StringBuilder();
                    length2 = str4.length();
                    i3 = 0;
                    while (i3 < length2) {
                    }
                    sb2 = sb4.toString();
                    if (sb2.length() == 0) {
                    }
                    if (sb.length() >= 8) {
                    }
                    sb = null;
                    if (sb == null) {
                    }
                    if (k2 == null) {
                    }
                } else {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        k2 = (String) c8528xG0.S;
                        vf03 = (VF0) c8528xG0.R;
                        bg03 = c8528xG0.Q;
                        LX2.c(obj2);
                        str = (String) obj2;
                        addFlags = new Intent("android.intent.action.VIEW", Uri.parse(k2)).addFlags(268435456);
                        if (str != null) {
                            addFlags.setPackage(str);
                        }
                        try {
                            bg03.b.startActivity(addFlags);
                            rk1 = C0589Fq2.a;
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        z = !(rk1 instanceof RK1);
                        if (!z && str != null) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("HANDED_OFF - ", vf03.c, " ki WhatsApp chat khol di, message likha hua hai. SEND USER KO DABANA HAI - maine bheja NAHI. Jab wo bol dein ki bhej diya, tab lead_followup action=done chalana."), true);
                        }
                        if (!z) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("HANDED_OFF - is phone pe WhatsApp app nahi mila, to ", vf03.c, " ka link browser me khola hai (WhatsApp Web). Message wahan likha hua aayega, send user khud dabayenge - maine bheja NAHI."), true);
                        }
                        JSONObject s4 = AbstractC8195vw.s("success", "message", "WhatsApp nahi khul paaya - phone me WhatsApp hai kya?", false);
                        if (AbstractC2396Xa2.p("error")) {
                            return s4;
                        }
                        s4.put("_reason", "error");
                        return s4;
                    }
                    k = (String) c8528xG0.S;
                    vf03 = (VF0) c8528xG0.R;
                    BG0 bg04 = c8528xG0.Q;
                    LX2.c(obj2);
                    bg0 = bg04;
                    String str42 = (String) obj2;
                    String str52 = vf03.d;
                    StringBuilder sb32 = new StringBuilder();
                    length = str52.length();
                    i2 = 0;
                    while (i2 < length) {
                        int i6 = length;
                        char charAt = str52.charAt(i2);
                        if (Character.isDigit(charAt)) {
                            sb32.append(charAt);
                        }
                        i2++;
                        length = i6;
                    }
                    sb = sb32.toString();
                    if (AbstractC2396Xa2.u(sb, "00", false)) {
                        sb = AbstractC1564Pa2.A(2, sb);
                    }
                    if (sb.length() == 11 && AbstractC2396Xa2.u(sb, "0", false)) {
                        sb = AbstractC1564Pa2.A(1, sb);
                    }
                    StringBuilder sb42 = new StringBuilder();
                    length2 = str42.length();
                    i3 = 0;
                    while (i3 < length2) {
                        int i7 = length2;
                        char charAt2 = str42.charAt(i3);
                        if (Character.isDigit(charAt2)) {
                            sb42.append(charAt2);
                        }
                        i3++;
                        length2 = i7;
                    }
                    sb2 = sb42.toString();
                    if (sb2.length() == 0) {
                        sb2 = "91";
                    }
                    if (sb.length() >= 8) {
                        if (sb.length() <= 10) {
                            sb = sb2.concat(sb);
                        }
                        k2 = sb == null ? null : AbstractC3830eU.k("https://wa.me/", sb, "?text=", AbstractC2396Xa2.s(URLEncoder.encode(k, "UTF-8"), "+", "%20", false));
                        if (k2 == null) {
                            JSONObject s5 = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(new StringBuilder("\""), vf03.d, "\" sahi phone number nahi lag raha - number theek karo."), false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s5.put("_reason", "needs_input");
                            }
                            return s5;
                        }
                        LV lv2 = AbstractC7349sY.b;
                        C8778yG0 c8778yG0 = new C8778yG0(bg0, null);
                        c8528xG0.Q = bg0;
                        c8528xG0.R = vf03;
                        c8528xG0.S = k2;
                        c8528xG0.W = 4;
                        obj2 = KX2.h(lv2, c8778yG0, c8528xG0);
                        if (obj2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        bg03 = bg0;
                        str = (String) obj2;
                        addFlags = new Intent("android.intent.action.VIEW", Uri.parse(k2)).addFlags(268435456);
                        if (str != null) {
                        }
                        bg03.b.startActivity(addFlags);
                        rk1 = C0589Fq2.a;
                        z = !(rk1 instanceof RK1);
                        if (!z) {
                        }
                        if (!z) {
                        }
                    }
                    sb = null;
                    if (sb == null) {
                    }
                    if (k2 == null) {
                    }
                }
                List list = (List) obj2;
                size = list.size();
                if (size != 0) {
                    String g2 = AbstractC2396Xa2.p(optString) ? "Kaun sa lead? Naam ya number batao." : AbstractC1815Rl1.g("\"", optString, "\" naam ka lead nahi mila.");
                    String str6 = AbstractC2396Xa2.p(optString) ? "needs_input" : "not_found";
                    JSONObject s6 = AbstractC8195vw.s("success", "message", g2, false);
                    if (!AbstractC2396Xa2.p(str6)) {
                        s6.put("_reason", str6);
                    }
                    return s6;
                }
                if (size != 1) {
                    JSONObject s7 = AbstractC8195vw.s("success", "message", "Ek se zyada lead match hue - pucho kaun sa: ".concat(SK.R(SK.l0(list, 6), "; ", null, null, C0619Fy0.r0, 30)), false);
                    if (!AbstractC2396Xa2.p("ambiguous")) {
                        s7.put("_reason", "ambiguous");
                    }
                    return s7;
                }
                vf0 = (VF0) list.get(0);
                if (AbstractC2396Xa2.p(vf0.d)) {
                    JSONObject s8 = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(new StringBuilder(), vf0.c, " ka phone number saved nahi hai - number pucho aur manage_leads update se daal do."), false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s8.put("_reason", "needs_input");
                    }
                    return s8;
                }
                k = AbstractC8195vw.k("text", jSONObject2);
                if (AbstractC2396Xa2.p(k)) {
                    c8528xG0.Q = bg0;
                    c8528xG0.R = vf0;
                    c8528xG0.S = null;
                    c8528xG0.T = null;
                    c8528xG0.W = 2;
                    Object f2 = bg0.f(vf0, c8683xt2, "", c8528xG0);
                    if (f2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    bg02 = bg0;
                    obj = f2;
                    vf02 = vf0;
                    c8541xJ1 = (C8541xJ1) obj;
                    if (c8541xJ1 != null) {
                    }
                }
                if (!(!AbstractC8791yJ1.e(k).isEmpty())) {
                }
            }
        }
        c8528xG0 = new C8528xG0(this, cs);
        Object obj22 = c8528xG0.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8528xG0.W;
        if (i != 0) {
        }
        List list2 = (List) obj22;
        size = list2.size();
        if (size != 0) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0157, code lost:
    
        if (r7.equals("save") == false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x02a9, code lost:
    
        r2 = defpackage.AbstractC8195vw.k("body", r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x02b3, code lost:
    
        if (r0.length() != 0) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x02bc, code lost:
    
        if (r2.length() >= 10) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x02d0, code lost:
    
        r21 = r1.i();
        r22 = defpackage.AbstractC1564Pa2.p0(40, r0);
        r23 = defpackage.AbstractC1564Pa2.p0(60, defpackage.AbstractC1564Pa2.s0(r8.optString("key")).toString());
        r24 = defpackage.AbstractC1564Pa2.p0(1500, r2);
        r3.Q = r2;
        r3.R = null;
        r3.S = null;
        r3.T = null;
        r3.W = 2;
        r21.getClass();
        r0 = defpackage.KX2.h(defpackage.AbstractC7349sY.b, new defpackage.C5279kG0(r21, r22, r23, r24, null), r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0312, code lost:
    
        if (r0 != r4) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0314, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0315, code lost:
    
        r1 = r2;
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x02be, code lost:
    
        r0 = defpackage.AbstractC8195vw.s("success", "message", "Template ka key aur poora text dono chahiye.", false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x02c9, code lost:
    
        if (defpackage.AbstractC2396Xa2.p("needs_input") == false) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x02cc, code lost:
    
        r0.put("_reason", "needs_input");
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02cf, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0161, code lost:
    
        if (r7.equals("list") == false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:?, code lost:
    
        return defpackage.AbstractC8195vw.s("success", "message", "Templates: ".concat(defpackage.SK.R(r2, "; ", null, null, defpackage.C0619Fy0.s0, 30)), true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x027e, code lost:
    
        if (r7.equals("") == false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02a5, code lost:
    
        if (r7.equals("update") == false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x035a, code lost:
    
        if (r7.equals("remove") == false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x037c, code lost:
    
        r1 = r1.i();
        r3.Q = r0;
        r3.R = null;
        r3.S = null;
        r3.T = null;
        r3.W = 3;
        r1.getClass();
        r1 = defpackage.KX2.h(defpackage.AbstractC7349sY.b, new defpackage.C4026fG0(r1, r0, null), r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x039a, code lost:
    
        if (r1 != r4) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x039c, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x039d, code lost:
    
        r1 = r0;
        r0 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0366, code lost:
    
        if (r7.equals("delete") == false) goto L131;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:95:0x00e5. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(JSONObject jSONObject, C8683xt c8683xt, CS cs) {
        AG0 ag0;
        int i;
        BG0 bg0;
        C8683xt c8683xt2;
        String str;
        JSONObject jSONObject2;
        String str2;
        String lowerCase;
        CharSequence charSequence;
        String str3;
        C8251w91 p;
        VF0 vf0;
        String str4;
        C8251w91 c8251w91;
        JSONObject jSONObject3;
        String str5;
        String g2;
        String str6;
        int size;
        if (cs instanceof AG0) {
            ag0 = (AG0) cs;
            int i2 = ag0.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ag0.W = i2 - Integer.MIN_VALUE;
                Object obj = ag0.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = ag0.W;
                if (i != 0) {
                    String replace = AT0.h(obj, jSONObject, "key").toLowerCase(Locale.ROOT).replace(' ', '_');
                    C6029nG0 i3 = i();
                    ag0.Q = this;
                    ag0.R = jSONObject;
                    ag0.S = c8683xt;
                    ag0.T = replace;
                    ag0.W = 1;
                    i3.getClass();
                    obj = KX2.h(AbstractC7349sY.b, new C3274cG0(i3, null), ag0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    bg0 = this;
                    c8683xt2 = c8683xt;
                    str = replace;
                    jSONObject2 = jSONObject;
                } else if (i == 1) {
                    String str7 = ag0.T;
                    c8683xt2 = (C8683xt) ag0.S;
                    jSONObject2 = (JSONObject) ag0.R;
                    bg0 = (BG0) ag0.Q;
                    LX2.c(obj);
                    str = str7;
                } else {
                    if (i == 2) {
                        String str8 = (String) ag0.Q;
                        LX2.c(obj);
                        str2 = "Template \"";
                        String str9 = ((C8251w91) obj).b;
                        String R = SK.R(AbstractC8791yJ1.e(str8), ", ", null, null, null, 62);
                        return AbstractC8195vw.s("success", "message", str2 + str9 + "\" save ho gaya. Placeholders: " + ((Object) (AbstractC2396Xa2.p(R) ? "koi nahi" : R)), true);
                    }
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str5 = ag0.T;
                        c8251w91 = (C8251w91) ag0.S;
                        c8683xt2 = (C8683xt) ag0.R;
                        jSONObject3 = (JSONObject) ag0.Q;
                        LX2.c(obj);
                        str4 = "not_found";
                        List list = (List) obj;
                        size = list.size();
                        if (size != 0) {
                            String g3 = AbstractC2396Xa2.p(str5) ? "Kaun sa lead? Naam ya number batao." : AbstractC1815Rl1.g("\"", str5, "\" naam ka lead nahi mila.");
                            String str10 = AbstractC2396Xa2.p(str5) ? "needs_input" : str4;
                            JSONObject s = AbstractC8195vw.s("success", "message", g3, false);
                            if (!AbstractC2396Xa2.p(str10)) {
                                s.put("_reason", str10);
                            }
                            return s;
                        }
                        if (size != 1) {
                            JSONObject s2 = AbstractC8195vw.s("success", "message", "Ek se zyada lead match hue - pucho kaun sa: ".concat(SK.R(SK.l0(list, 6), "; ", null, null, C0619Fy0.r0, 30)), false);
                            if (!AbstractC2396Xa2.p("ambiguous")) {
                                s2.put("_reason", "ambiguous");
                            }
                            return s2;
                        }
                        vf0 = (VF0) list.get(0);
                        jSONObject2 = jSONObject3;
                        p = c8251w91;
                        LinkedHashMap a = AbstractC8501x91.a(vf0, c8683xt2, CP0.l(PX2.d(jSONObject2.optString("values"))));
                        C6534pH1 c6534pH1 = AbstractC8791yJ1.a;
                        C8541xJ1 b = AbstractC8791yJ1.b(a, I30.N, p.d);
                        String g4 = !b.b.isEmpty() ? "Poora bhar gaya." : AbstractC1815Rl1.g("Ye khaali hain: ", SK.R(b.b, ", ", null, null, null, 62), " - user se pucho, aise mat bhejna.");
                        StringBuilder sb = new StringBuilder();
                        sb.append(p.c);
                        sb.append(":\n");
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.k(b.a, "\n", g4, sb), true);
                    }
                    String str11 = (String) ag0.Q;
                    LX2.c(obj);
                    Object obj2 = obj;
                    str3 = "Template \"";
                    charSequence = "not_found";
                    if (((Boolean) obj2).booleanValue()) {
                        List list2 = AbstractC8501x91.a;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                if (TX2.b(((C8251w91) it.next()).b, str11)) {
                                    str6 = " - ab built-in wala wapas chalega.";
                                    return AbstractC8195vw.s("success", "message", AbstractC3830eU.k(str3, str11, "\" hata diya", str6), true);
                                }
                            }
                        }
                        str6 = ".";
                        return AbstractC8195vw.s("success", "message", AbstractC3830eU.k(str3, str11, "\" hata diya", str6), true);
                    }
                    List list3 = AbstractC8501x91.a;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        Iterator it2 = list3.iterator();
                        while (it2.hasNext()) {
                            if (TX2.b(((C8251w91) it2.next()).b, str11)) {
                                g2 = AbstractC1815Rl1.g("\"", str11, "\" built-in hai, delete nahi hota - apna version save karke badal sakte ho.");
                                JSONObject s3 = AbstractC8195vw.s("success", "message", g2, false);
                                if (!AbstractC2396Xa2.p(charSequence)) {
                                    return s3;
                                }
                                s3.put("_reason", charSequence);
                                return s3;
                            }
                        }
                    }
                    g2 = AbstractC1815Rl1.g("\"", str11, "\" template nahi mila.");
                    JSONObject s32 = AbstractC8195vw.s("success", "message", g2, false);
                    if (!AbstractC2396Xa2.p(charSequence)) {
                    }
                }
                List list4 = (List) obj;
                str2 = "Template \"";
                lowerCase = AbstractC8195vw.k("action", jSONObject2).toLowerCase(Locale.ROOT);
                switch (lowerCase.hashCode()) {
                    case -1335458389:
                        charSequence = "not_found";
                        str3 = str2;
                        break;
                    case -934610812:
                        charSequence = "not_found";
                        str3 = str2;
                        break;
                    case -838846263:
                        break;
                    case 0:
                        break;
                    case 3143043:
                        if (lowerCase.equals("fill")) {
                            p = p(list4, str, jSONObject2);
                            if (p == null) {
                                JSONObject s4 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("\"", str, "\" template nahi mila."), false);
                                if (!AbstractC2396Xa2.p("not_found")) {
                                    s4.put("_reason", "not_found");
                                }
                                return s4;
                            }
                            String k = AbstractC8195vw.k("lead", jSONObject2);
                            if (k.length() <= 0) {
                                k = null;
                            }
                            if (k == null) {
                                vf0 = null;
                                LinkedHashMap a2 = AbstractC8501x91.a(vf0, c8683xt2, CP0.l(PX2.d(jSONObject2.optString("values"))));
                                C6534pH1 c6534pH12 = AbstractC8791yJ1.a;
                                C8541xJ1 b2 = AbstractC8791yJ1.b(a2, I30.N, p.d);
                                if (!b2.b.isEmpty()) {
                                }
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(p.c);
                                sb2.append(":\n");
                                return AbstractC8195vw.s("success", "message", AbstractC5894mj.k(b2.a, "\n", g4, sb2), true);
                            }
                            str4 = "not_found";
                            long j = c8683xt2.a;
                            C6029nG0 i4 = bg0.i();
                            ag0.Q = jSONObject2;
                            ag0.R = c8683xt2;
                            ag0.S = p;
                            ag0.T = k;
                            ag0.W = 4;
                            Object c = i4.c(j, k, ag0);
                            if (c == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c8251w91 = p;
                            jSONObject3 = jSONObject2;
                            obj = c;
                            str5 = k;
                            List list5 = (List) obj;
                            size = list5.size();
                            if (size != 0) {
                            }
                        }
                        JSONObject s5 = AbstractC8195vw.s("success", "message", "action samajh nahi aaya - list, show, save, delete ya fill.", false);
                        if (AbstractC2396Xa2.p("needs_input")) {
                            return s5;
                        }
                        s5.put("_reason", "needs_input");
                        return s5;
                    case 3322014:
                        break;
                    case 3522941:
                        break;
                    case 3529469:
                        if (lowerCase.equals("show")) {
                            C8251w91 p2 = p(list4, str, jSONObject2);
                            if (p2 == null) {
                                JSONObject s6 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("\"", str, "\" template nahi mila."), false);
                                if (!AbstractC2396Xa2.p("not_found")) {
                                    s6.put("_reason", "not_found");
                                }
                                return s6;
                            }
                            C6534pH1 c6534pH13 = AbstractC8791yJ1.a;
                            String str12 = p2.d;
                            String R2 = SK.R(AbstractC8791yJ1.e(str12), ", ", null, null, null, 62);
                            String str13 = AbstractC2396Xa2.p(R2) ? "koi nahi" : R2;
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(p2.c);
                            sb3.append(" [");
                            AbstractC3637di0.o(sb3, p2.b, "]:\n", str12, "\nPlaceholders: ");
                            sb3.append((Object) str13);
                            return AbstractC8195vw.s("success", "message", sb3.toString(), true);
                        }
                        JSONObject s52 = AbstractC8195vw.s("success", "message", "action samajh nahi aaya - list, show, save, delete ya fill.", false);
                        if (AbstractC2396Xa2.p("needs_input")) {
                        }
                        break;
                    default:
                        JSONObject s522 = AbstractC8195vw.s("success", "message", "action samajh nahi aaya - list, show, save, delete ya fill.", false);
                        if (AbstractC2396Xa2.p("needs_input")) {
                        }
                        break;
                }
            }
        }
        ag0 = new AG0(this, cs);
        Object obj3 = ag0.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = ag0.W;
        if (i != 0) {
        }
        List list42 = (List) obj3;
        str2 = "Template \"";
        lowerCase = AbstractC8195vw.k("action", jSONObject2).toLowerCase(Locale.ROOT);
        switch (lowerCase.hashCode()) {
            case -1335458389:
                break;
            case -934610812:
                break;
            case -838846263:
                break;
            case 0:
                break;
            case 3143043:
                break;
            case 3322014:
                break;
            case 3522941:
                break;
            case 3529469:
                break;
        }
    }
}
