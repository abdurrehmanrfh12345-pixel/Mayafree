package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import androidx.core.content.FileProvider;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONObject;

/* renamed from: nS0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6077nS0 implements InterfaceC6659pm2 {
    public static final Map g = CP0.f(new C1727Qp1(DR.Q, "com.instagram.android"), new C1727Qp1(DR.R, "com.facebook.katana"), new C1727Qp1(DR.S, "com.linkedin.android"), new C1727Qp1(DR.T, "com.twitter.android"), new C1727Qp1(DR.U, "com.whatsapp"), new C1727Qp1(DR.V, "com.google.android.youtube"));
    public final C5843mW0 a;
    public final Context b;
    public final C0021Ae2 c = new C0021Ae2(new C2821aS0(this, 0));
    public final C0021Ae2 d = new C0021Ae2(new C2821aS0(this, 1));
    public final C0021Ae2 e = new C0021Ae2(new C2821aS0(this, 2));
    public final List f = TK.m("business_profile", "marketing_plan", "create_content", "content_calendar", "publish_content", "marketing_status", "cancel_marketing");

    public C6077nS0(C5843mW0 c5843mW0, Context context) {
        this.a = c5843mW0;
        this.b = context;
    }

    public static JSONObject d(List list) {
        JSONObject s = AbstractC8195vw.s("success", "message", "Ek se zyada match hue - user se pucho kaun sa: ".concat(SK.R(list, "; ", null, null, ZR0.P, 30)), false);
        if (!AbstractC2396Xa2.p("ambiguous")) {
            s.put("_reason", "ambiguous");
        }
        return s;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x004c, code lost:
    
        if (r11.equals("hatao") == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0055, code lost:
    
        if (r11.equals("plus") == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0088, code lost:
    
        r11 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x005e, code lost:
    
        if (r11.equals("jodo") == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0067, code lost:
    
        if (r11.equals("add") == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0070, code lost:
    
        if (r11.equals("remove") == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0079, code lost:
    
        if (r11.equals("delete") == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0084, code lost:
    
        if (r11.equals("append") == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0043, code lost:
    
        if (r11.equals("minus") == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x007c, code lost:
    
        r11 = 3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C8683xt e(C8683xt c8683xt, JSONObject jSONObject, ArrayList arrayList) {
        int i;
        ArrayList arrayList2 = new ArrayList(PX2.d(jSONObject.optString("fields")));
        String k = AbstractC8195vw.k("field", jSONObject);
        if (k.length() > 0) {
            arrayList2.add(new C1727Qp1(k, jSONObject.optString("value")));
        }
        String lowerCase = AbstractC8195vw.k("mode", jSONObject).toLowerCase(Locale.ROOT);
        switch (lowerCase.hashCode()) {
            case -1411068134:
                break;
            case -1335458389:
                break;
            case -934610812:
                break;
            case 96417:
                break;
            case 3267728:
                break;
            case 3444122:
                break;
            case 99050505:
                break;
            case 103901296:
                break;
            default:
                i = 1;
                break;
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            C1727Qp1 c1727Qp1 = (C1727Qp1) it.next();
            OX2 b = PX2.b(c8683xt, (String) c1727Qp1.N, (String) c1727Qp1.O, i);
            if (b instanceof C7183rt) {
                c8683xt = ((C7183rt) b).a;
            } else if (b instanceof C7933ut) {
                C7933ut c7933ut = (C7933ut) b;
                arrayList.add(AbstractC5894mj.n(new StringBuilder("'"), c7933ut.a, "' koi field nahi hai (hain: ", SK.R(c7933ut.b, ", ", null, null, null, 62), ")."));
            } else if (b instanceof C7433st) {
                arrayList.add("'" + ((C7433st) b).a.N + "' ki value khaali thi, wo nahi badla.");
            } else if (b instanceof C7683tt) {
                C7683tt c7683tt = (C7683tt) b;
                arrayList.add(AbstractC5894mj.n(new StringBuilder("'"), c7683tt.b, "' ", c7683tt.a.N, " me tha hi nahi."));
            }
        }
        return c8683xt;
    }

    public static final void j(StringBuilder sb, String str, String str2) {
        if (!AbstractC2396Xa2.p(str2)) {
            sb.append(" | " + str + ": " + str2);
        }
    }

    public static AbstractC8716y03 p(String str, List list) {
        CR cr = CR.a;
        P03 d = CR.d(list, AbstractC1564Pa2.s0(str).toString(), System.currentTimeMillis(), TimeZone.getDefault());
        if (d instanceof C8571xR) {
            return new XR0(((C8571xR) d).b);
        }
        if (d instanceof C8071vR) {
            return new YR0(d(((C8071vR) d).b));
        }
        if (!d.equals(C8321wR.b)) {
            throw new RuntimeException();
        }
        String g2 = AbstractC2396Xa2.p(str) ? "Kaun sa item? Din, title ya number batao." : AbstractC1815Rl1.g("\"", str, "\" calendar me nahi mila.");
        String str2 = AbstractC2396Xa2.p(str) ? "needs_input" : "not_found";
        JSONObject s = AbstractC8195vw.s("success", "message", g2, false);
        if (!AbstractC2396Xa2.p(str2)) {
            s.put("_reason", str2);
        }
        return new YR0(s);
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.f;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("business_profile"), C0573Fm2.a("marketing_plan"), C0573Fm2.a("create_content"), C0573Fm2.a("content_calendar"), C0573Fm2.a("publish_content"), C0573Fm2.a("marketing_status"), C0573Fm2.a("cancel_marketing"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x0059. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0025. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Type inference failed for: r12v7, types: [vd2, Jf0] */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        C4074fS0 c4074fS0;
        int i;
        C6077nS0 c6077nS0;
        if (cs instanceof C4074fS0) {
            c4074fS0 = (C4074fS0) cs;
            int i2 = c4074fS0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4074fS0.T = i2 - Integer.MIN_VALUE;
                Object obj = c4074fS0.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4074fS0.T;
                C2366Wt0 c2366Wt0 = C7822uR0.i;
                switch (i) {
                    case 0:
                        LX2.c(obj);
                        switch (str.hashCode()) {
                            case -1813565398:
                                if (str.equals("business_profile")) {
                                    c4074fS0.T = 1;
                                    obj = f(jSONObject, c4074fS0);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case -818028126:
                                if (str.equals("marketing_plan")) {
                                    c4074fS0.T = 2;
                                    obj = o(jSONObject, c4074fS0);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case -626089311:
                                if (str.equals("cancel_marketing")) {
                                    C5843mW0 c5843mW0 = this.a;
                                    C6323oR0 c6323oR0 = c5843mW0.a.M1;
                                    if (c6323oR0 == null || !c6323oR0.j()) {
                                        JSONObject s = AbstractC8195vw.s("success", "message", "Abhi koi marketing ka kaam chal hi nahi raha.", false);
                                        if (AbstractC2396Xa2.p("nothing_to_do")) {
                                            return s;
                                        }
                                        s.put("_reason", "nothing_to_do");
                                        return s;
                                    }
                                    c6323oR0.f();
                                    KX2.d(c5843mW0.a.N, null, 0, new AbstractC8122vd2(2, null), 3);
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("success", true);
                                    jSONObject2.put("message", "Marketing ka kaam rok diya.");
                                    return jSONObject2;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case -413861559:
                                if (str.equals("publish_content")) {
                                    c4074fS0.T = 5;
                                    obj = q(jSONObject, c4074fS0);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case -127287242:
                                if (str.equals("create_content")) {
                                    c4074fS0.T = 3;
                                    obj = h(jSONObject, c4074fS0);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case -52728789:
                                if (str.equals("marketing_status")) {
                                    C7822uR0 k = c2366Wt0.k(this.b);
                                    c4074fS0.Q = this;
                                    c4074fS0.T = 6;
                                    Object h = KX2.h(AbstractC7349sY.b, new C7322sR0(k, null), c4074fS0);
                                    if (h != enumC7579tT) {
                                        h = C0589Fq2.a;
                                    }
                                    if (h == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    c6077nS0 = this;
                                    return AbstractC8195vw.s("success", "message", c2366Wt0.k(c6077nS0.a.a.getApplicationContext()).e(), true);
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 27127876:
                                if (str.equals("content_calendar")) {
                                    c4074fS0.T = 4;
                                    obj = g(jSONObject, c4074fS0);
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
                        LX2.c(obj);
                    case 5:
                        LX2.c(obj);
                    case 6:
                        c6077nS0 = c4074fS0.Q;
                        LX2.c(obj);
                        return AbstractC8195vw.s("success", "message", c2366Wt0.k(c6077nS0.a.a.getApplicationContext()).e(), true);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c4074fS0 = new C4074fS0(this, cs);
        Object obj2 = c4074fS0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4074fS0.T;
        C2366Wt0 c2366Wt02 = C7822uR0.i;
        switch (i) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x00e8, code lost:
    
        if (r5.equals("show") == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x01a1, code lost:
    
        if (r2.length() != 0) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x01a3, code lost:
    
        r1 = k();
        r3.Q = r24;
        r3.V = 1;
        r2 = r1.a(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x01b0, code lost:
    
        if (r2 != r4) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x01b2, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x01b3, code lost:
    
        r1 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x01b7, code lost:
    
        r1 = k();
        r3.Q = r24;
        r3.V = 2;
        r1.getClass();
        r2 = defpackage.KX2.h(defpackage.AbstractC7349sY.b, new defpackage.C0910It(r1, null, r2), r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x01ce, code lost:
    
        if (r2 != r4) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x01d0, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0169, code lost:
    
        if (r5.equals("edit") == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02bb, code lost:
    
        if (r2.length() != 0) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x02bd, code lost:
    
        r5 = k();
        r3.Q = r24;
        r3.R = r1;
        r3.S = r2;
        r3.V = 7;
        r5 = r5.a(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x02ce, code lost:
    
        if (r5 != r4) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02d0, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x02d1, code lost:
    
        r8 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02d5, code lost:
    
        r5 = k();
        r3.Q = r24;
        r3.R = r1;
        r3.S = r2;
        r3.V = 8;
        r5.getClass();
        r5 = defpackage.KX2.h(defpackage.AbstractC7349sY.b, new defpackage.C0910It(r5, null, r2), r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02f1, code lost:
    
        if (r5 != r4) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x02f3, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0173, code lost:
    
        if (r5.equals("use") == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x04fc, code lost:
    
        if (r2.length() != 0) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x04fe, code lost:
    
        r1 = defpackage.AbstractC8195vw.s("success", "message", "Kis business pe switch karna hai?", false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0508, code lost:
    
        if (defpackage.AbstractC2396Xa2.p("needs_input") == false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x050b, code lost:
    
        r1.put("_reason", "needs_input");
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x050e, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x050f, code lost:
    
        r1 = k();
        r3.Q = r24;
        r3.R = r2;
        r3.V = 10;
        r1.getClass();
        r1 = defpackage.KX2.h(defpackage.AbstractC7349sY.b, new defpackage.C0910It(r1, null, r2), r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0529, code lost:
    
        if (r1 != r4) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x052b, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x052c, code lost:
    
        r5 = r24;
        r2 = r1;
        r1 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x017d, code lost:
    
        if (r5.equals("set") == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0187, code lost:
    
        if (r5.equals("new") == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x03bd, code lost:
    
        if (r2.length() != 0) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x03bf, code lost:
    
        r1 = defpackage.AbstractC8195vw.s("success", "message", "Business ka naam kya hai?", false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x03c9, code lost:
    
        if (defpackage.AbstractC2396Xa2.p("needs_input") == false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x03cc, code lost:
    
        r1.put("_reason", "needs_input");
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x03cf, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x03d0, code lost:
    
        r5 = k();
        r3.Q = r24;
        r3.R = r1;
        r3.V = 5;
        r5.getClass();
        r2 = defpackage.KX2.h(defpackage.AbstractC7349sY.b, new defpackage.C0598Ft(r5, null, r2), r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x03e9, code lost:
    
        if (r2 != r4) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x03eb, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x03ec, code lost:
    
        r5 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0191, code lost:
    
        if (r5.equals("add") == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0199, code lost:
    
        if (r5.equals("") == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x02b3, code lost:
    
        if (r5.equals("update") == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x038b, code lost:
    
        if (r5.equals("switch") == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0395, code lost:
    
        if (r5.equals("remove") == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x03a3, code lost:
    
        r3.V = 13;
        r2 = i(r2, r1, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x03ab, code lost:
    
        if (r2 != r4) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x03ad, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x039f, code lost:
    
        if (r5.equals("delete") == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x03b5, code lost:
    
        if (r5.equals("create") == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x04e3, code lost:
    
        if (r5.equals("activate") == false) goto L188;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:122:0x00dd. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0034. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:200:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(JSONObject jSONObject, CS cs) {
        C3072bS0 c3072bS0;
        String h;
        String str;
        C6077nS0 c6077nS0;
        List list;
        List list2;
        C8683xt c8683xt;
        C6077nS0 c6077nS02;
        ArrayList arrayList;
        ArrayList arrayList2;
        C8683xt e;
        C8683xt c8683xt2;
        C0573Fm2 c0573Fm2;
        String R;
        JSONObject jSONObject2 = jSONObject;
        if (cs instanceof C3072bS0) {
            c3072bS0 = (C3072bS0) cs;
            int i = c3072bS0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3072bS0.V = i - Integer.MIN_VALUE;
                Object obj = c3072bS0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                switch (c3072bS0.V) {
                    case 0:
                        h = AT0.h(obj, jSONObject2, "name");
                        String lowerCase = AbstractC8195vw.k("action", jSONObject2).toLowerCase(Locale.ROOT);
                        switch (lowerCase.hashCode()) {
                            case -1655974669:
                                break;
                            case -1352294148:
                                break;
                            case -1335458389:
                                break;
                            case -934610812:
                                break;
                            case -889473228:
                                break;
                            case -838846263:
                                break;
                            case 0:
                                break;
                            case 96417:
                                break;
                            case 108960:
                                break;
                            case 113762:
                                break;
                            case 116103:
                                break;
                            case 3108362:
                                break;
                            case 3322014:
                                if (lowerCase.equals("list")) {
                                    C1221Lt k = k();
                                    c3072bS0.Q = this;
                                    c3072bS0.V = 3;
                                    k.getClass();
                                    obj = KX2.h(AbstractC7349sY.b, new C0390Dt(k, null), c3072bS0);
                                    if (obj == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    c6077nS0 = this;
                                    list = (List) obj;
                                    if (!list.isEmpty()) {
                                        JSONObject s = AbstractC8195vw.s("success", "message", "Abhi koi business profile saved nahi hai. User se business ka naam, kaam/type, sheher, target audience aur services pucho, phir business_profile(action='new', name=..., fields='type=...; location=...') chalao.", false);
                                        if (!AbstractC2396Xa2.p("needs_input")) {
                                            s.put("_reason", "needs_input");
                                        }
                                        return s;
                                    }
                                    C1221Lt k2 = c6077nS0.k();
                                    c3072bS0.Q = list;
                                    c3072bS0.V = 4;
                                    Object a = k2.a(c3072bS0);
                                    if (a == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    list2 = list;
                                    obj = a;
                                    C8683xt c8683xt3 = (C8683xt) obj;
                                    return AbstractC8195vw.s("success", "message", "Saved businesses: ".concat(SK.R(list2, "; ", null, null, new C2893ak0(c8683xt3 != null ? new Long(c8683xt3.a) : null, 17), 30)), true);
                                }
                                JSONObject s2 = AbstractC8195vw.s("success", "message", "action samajh nahi aaya - show, new, set, switch, list ya delete me se ek do.", false);
                                if (!AbstractC2396Xa2.p("needs_input")) {
                                    return s2;
                                }
                                s2.put("_reason", "needs_input");
                                return s2;
                            case 3529469:
                                break;
                            default:
                                JSONObject s22 = AbstractC8195vw.s("success", "message", "action samajh nahi aaya - show, new, set, switch, list ya delete me se ek do.", false);
                                if (!AbstractC2396Xa2.p("needs_input")) {
                                }
                                break;
                        }
                    case 1:
                    case 2:
                        C6077nS0 c6077nS03 = (C6077nS0) c3072bS0.Q;
                        LX2.c(obj);
                        C8683xt c8683xt4 = (C8683xt) obj;
                        if (c8683xt4 == null) {
                            JSONObject s3 = AbstractC8195vw.s("success", "message", "Abhi koi business profile saved nahi hai. User se business ka naam, kaam/type, sheher, target audience aur services pucho, phir business_profile(action='new', name=..., fields='type=...; location=...') chalao.", false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s3.put("_reason", "needs_input");
                            }
                            return s3;
                        }
                        c6077nS03.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append("Business: " + c8683xt4.b);
                        j(sb, "Type", c8683xt4.c);
                        j(sb, "Location", c8683xt4.d);
                        j(sb, "Audience", c8683xt4.e);
                        j(sb, "Services", SK.R(c8683xt4.f, ", ", null, null, null, 62));
                        j(sb, "USPs", SK.R(c8683xt4.g, ", ", null, null, null, 62));
                        j(sb, "Tone", c8683xt4.h);
                        j(sb, "Offers", SK.R(c8683xt4.i, ", ", null, null, null, 62));
                        j(sb, "FAQs", SK.R(c8683xt4.j, " / ", null, null, null, 62));
                        j(sb, "Handle", c8683xt4.k);
                        j(sb, "Platforms", SK.R(c8683xt4.d(), ", ", null, null, null, 62));
                        j(sb, "Pillars", SK.R(c8683xt4.c(), ", ", null, null, null, 62));
                        j(sb, "Language", c8683xt4.b());
                        j(sb, "Phone", c8683xt4.o);
                        j(sb, "Website", c8683xt4.p);
                        return AbstractC8195vw.s("success", "message", sb.toString(), true);
                    case 3:
                        c6077nS0 = (C6077nS0) c3072bS0.Q;
                        LX2.c(obj);
                        list = (List) obj;
                        if (!list.isEmpty()) {
                        }
                        break;
                    case 4:
                        List list3 = (List) c3072bS0.Q;
                        LX2.c(obj);
                        list2 = list3;
                        C8683xt c8683xt32 = (C8683xt) obj;
                        return AbstractC8195vw.s("success", "message", "Saved businesses: ".concat(SK.R(list2, "; ", null, null, new C2893ak0(c8683xt32 != null ? new Long(c8683xt32.a) : null, 17), 30)), true);
                    case 5:
                        jSONObject2 = (JSONObject) c3072bS0.R;
                        C6077nS0 c6077nS04 = (C6077nS0) c3072bS0.Q;
                        LX2.c(obj);
                        AbstractC0182Bt abstractC0182Bt = (AbstractC0182Bt) obj;
                        if (abstractC0182Bt instanceof C8933yt) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("\"", ((C8933yt) abstractC0182Bt).a.b, "\" pehle se saved hai - usi ko active kar diya. Kuch badalna ho to batao."), true);
                        }
                        if (TX2.b(abstractC0182Bt, C9183zt.a)) {
                            JSONObject s4 = AbstractC8195vw.s("success", "message", "25 businesses pehle se saved hain - naya banane ke liye pehle koi purana delete karo (business_profile action='delete'). Main chup-chaap sabse purane ko hata nahi sakti, uske content aur leads bhi usi ke saath jude hain.", false);
                            if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                                s4.put("_reason", "blocked_by_policy");
                            }
                            return s4;
                        }
                        if (!(abstractC0182Bt instanceof C0078At)) {
                            throw new RuntimeException();
                        }
                        C8683xt c8683xt5 = ((C0078At) abstractC0182Bt).a;
                        ArrayList arrayList3 = new ArrayList();
                        c6077nS04.getClass();
                        C8683xt e2 = e(c8683xt5, jSONObject2, arrayList3);
                        C1221Lt k3 = c6077nS04.k();
                        c3072bS0.Q = c6077nS04;
                        c3072bS0.R = e2;
                        c3072bS0.S = arrayList3;
                        c3072bS0.V = 6;
                        k3.getClass();
                        if (KX2.h(AbstractC7349sY.b, new C1118Kt(k3, e2, null), c3072bS0) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c8683xt = e2;
                        c6077nS02 = c6077nS04;
                        arrayList = arrayList3;
                        c6077nS02.getClass();
                        C5040jJ0 c5040jJ0 = new C5040jJ0();
                        if (AbstractC2396Xa2.p(c8683xt.c)) {
                            c5040jJ0.add("kaam/type");
                        }
                        if (AbstractC2396Xa2.p(c8683xt.d)) {
                            c5040jJ0.add("location");
                        }
                        if (AbstractC2396Xa2.p(c8683xt.e)) {
                            c5040jJ0.add("target audience");
                        }
                        if (c8683xt.f.isEmpty()) {
                            c5040jJ0.add("services");
                        }
                        C5040jJ0 e3 = AbstractC4716i03.e(c5040jJ0);
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.n(new StringBuilder("\""), c8683xt.b, "\" ka business profile ban gaya aur active hai.", SK.R(arrayList, "", null, null, ZR0.Q, 30), e3.isEmpty() ? "" : AbstractC1815Rl1.g(" Abhi ye nahi pata: ", SK.R(e3, ", ", null, null, null, 62), " - user se pucho, content utna hi achha banega.")), true);
                    case 6:
                        ArrayList arrayList4 = (ArrayList) c3072bS0.S;
                        c8683xt = (C8683xt) c3072bS0.R;
                        c6077nS02 = (C6077nS0) c3072bS0.Q;
                        LX2.c(obj);
                        arrayList = arrayList4;
                        c6077nS02.getClass();
                        C5040jJ0 c5040jJ02 = new C5040jJ0();
                        if (AbstractC2396Xa2.p(c8683xt.c)) {
                        }
                        if (AbstractC2396Xa2.p(c8683xt.d)) {
                        }
                        if (AbstractC2396Xa2.p(c8683xt.e)) {
                        }
                        if (c8683xt.f.isEmpty()) {
                        }
                        C5040jJ0 e32 = AbstractC4716i03.e(c5040jJ02);
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.n(new StringBuilder("\""), c8683xt.b, "\" ka business profile ban gaya aur active hai.", SK.R(arrayList, "", null, null, ZR0.Q, 30), e32.isEmpty() ? "" : AbstractC1815Rl1.g(" Abhi ye nahi pata: ", SK.R(e32, ", ", null, null, null, 62), " - user se pucho, content utna hi achha banega.")), true);
                    case 7:
                    case 8:
                        String str2 = (String) c3072bS0.S;
                        JSONObject jSONObject3 = (JSONObject) c3072bS0.R;
                        C6077nS0 c6077nS05 = (C6077nS0) c3072bS0.Q;
                        LX2.c(obj);
                        h = str2;
                        jSONObject2 = jSONObject3;
                        Object h2 = obj;
                        C8683xt c8683xt6 = (C8683xt) h2;
                        if (c8683xt6 == null) {
                            JSONObject s5 = AbstractC8195vw.s("success", "message", h.length() != 0 ? AbstractC1815Rl1.g("\"", h, "\" naam ka business nahi mila.") : "Abhi koi business profile saved nahi hai. User se business ka naam, kaam/type, sheher, target audience aur services pucho, phir business_profile(action='new', name=..., fields='type=...; location=...') chalao.", false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s5.put("_reason", "needs_input");
                            }
                            return s5;
                        }
                        arrayList2 = new ArrayList();
                        c6077nS05.getClass();
                        e = e(c8683xt6, jSONObject2, arrayList2);
                        if (TX2.b(e, c8683xt6)) {
                            String R2 = SK.R(arrayList2, " ", null, null, null, 62);
                            if (AbstractC2396Xa2.p(R2)) {
                                R2 = "Kya badalna hai? field aur value batao.";
                            }
                            JSONObject s6 = AbstractC8195vw.s("success", "message", R2, false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s6.put("_reason", "needs_input");
                            }
                            return s6;
                        }
                        C1221Lt k4 = c6077nS05.k();
                        c3072bS0.Q = arrayList2;
                        c3072bS0.R = e;
                        c3072bS0.S = null;
                        c3072bS0.V = 9;
                        k4.getClass();
                        if (KX2.h(AbstractC7349sY.b, new C1118Kt(k4, e, null), c3072bS0) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        return AbstractC8195vw.s("success", "message", AbstractC3830eU.k("\"", e.b, "\" update ho gaya.", SK.R(arrayList2, "", null, null, ZR0.R, 30)), true);
                    case 9:
                        e = (C8683xt) c3072bS0.R;
                        ArrayList arrayList5 = (ArrayList) c3072bS0.Q;
                        LX2.c(obj);
                        arrayList2 = arrayList5;
                        return AbstractC8195vw.s("success", "message", AbstractC3830eU.k("\"", e.b, "\" update ho gaya.", SK.R(arrayList2, "", null, null, ZR0.R, 30)), true);
                    case 10:
                        str = (String) c3072bS0.R;
                        C6077nS0 c6077nS06 = (C6077nS0) c3072bS0.Q;
                        LX2.c(obj);
                        C8683xt c8683xt7 = (C8683xt) obj;
                        if (c8683xt7 != null) {
                            C1221Lt k5 = c6077nS06.k();
                            c3072bS0.Q = c8683xt7;
                            c3072bS0.R = null;
                            c3072bS0.V = 12;
                            k5.getClass();
                            if (KX2.h(AbstractC7349sY.b, new C1014Jt(k5, c8683xt7.a, null), c3072bS0) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c8683xt2 = c8683xt7;
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Ab \"", c8683xt2.b, "\" active hai - content, calendar sab isi ka. Agle session se prompt me bhi yahi dikhega."), true);
                        }
                        C0573Fm2 c0573Fm22 = C0573Fm2.a;
                        C1221Lt k6 = c6077nS06.k();
                        c3072bS0.Q = c0573Fm22;
                        c3072bS0.R = str;
                        c3072bS0.V = 11;
                        k6.getClass();
                        Object h3 = KX2.h(AbstractC7349sY.b, new C0390Dt(k6, null), c3072bS0);
                        if (h3 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c0573Fm2 = c0573Fm22;
                        obj = h3;
                        R = SK.R((Iterable) obj, ", ", null, null, ZR0.S, 30);
                        if (AbstractC2396Xa2.p(R)) {
                            R = "koi nahi";
                        }
                        String str3 = "\"" + str + "\" saaf match nahi hua. Saved: " + ((Object) R) + ". Poora naam pucho.";
                        c0573Fm2.getClass();
                        return C0573Fm2.b(str3, "ambiguous", false);
                    case 11:
                        str = (String) c3072bS0.R;
                        c0573Fm2 = (C0573Fm2) c3072bS0.Q;
                        LX2.c(obj);
                        R = SK.R((Iterable) obj, ", ", null, null, ZR0.S, 30);
                        if (AbstractC2396Xa2.p(R)) {
                        }
                        String str32 = "\"" + str + "\" saaf match nahi hua. Saved: " + ((Object) R) + ". Poora naam pucho.";
                        c0573Fm2.getClass();
                        return C0573Fm2.b(str32, "ambiguous", false);
                    case 12:
                        c8683xt2 = (C8683xt) c3072bS0.Q;
                        LX2.c(obj);
                        return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Ab \"", c8683xt2.b, "\" active hai - content, calendar sab isi ka. Agle session se prompt me bhi yahi dikhega."), true);
                    case TYPE_UINT32_VALUE:
                        LX2.c(obj);
                        return obj;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c3072bS0 = new C3072bS0(this, cs);
        Object obj2 = c3072bS0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        switch (c3072bS0.V) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x02e5, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:?, code lost:
    
        return defpackage.AbstractC8195vw.s("success", r10, defpackage.AbstractC6454oy.g(defpackage.AbstractC8195vw.l("Content calendar (agle ", r2, " din):\n", r1, "\nKul: "), defpackage.SK.R(r13, ", ", null, null, null, 62), ". Bolte waqt sirf 3-4 important wale batao, poori list mat padho."), true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0108, code lost:
    
        if (r7.equals("plan") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x010b, code lost:
    
        r10 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x03d6, code lost:
    
        r0 = defpackage.BU2.l(r14.optInt("days", 7), 1, 31);
        r21 = defpackage.AbstractC8195vw.k("focus", r14);
        r3 = defpackage.DR.P;
        r2 = (java.lang.String) defpackage.SK.K(r2.d());
        r3.getClass();
        r2 = defpackage.C8356wZ2.H(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x03fa, code lost:
    
        if (r2 != null) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x03fc, code lost:
    
        r2 = defpackage.DR.Q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x03fe, code lost:
    
        r2 = r5.a.g(new defpackage.C6823qR0(6, r21, r2, null, null, r0, null, null, 0, 0, 0, null, null, 0, null, 32728), true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x042a, code lost:
    
        if (r2 == null) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x042c, code lost:
    
        r0 = defpackage.IB0.i("success", false);
        r0.put(r10, r2.a);
        r1 = r2.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0438, code lost:
    
        if (r1 == null) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x043e, code lost:
    
        if (defpackage.AbstractC2396Xa2.p(r1) == false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0441, code lost:
    
        r0.put("_reason", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0444, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0445, code lost:
    
        r3 = 0;
        r1 = defpackage.BU2.l(r0, 1, 31);
        r4 = new java.util.ArrayList();
        r5 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0451, code lost:
    
        if (r5 > r1) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0453, code lost:
    
        r7 = java.lang.Math.min(7, (r1 - r5) + 1);
        r4.add(new defpackage.C5438ku(r3, r5, r7));
        r5 = r5 + r7;
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0487, code lost:
    
        return defpackage.AbstractC8195vw.s("success", r10, r0 + " din ka content calendar bana rahi hoon (" + r4.size() + " hisson me) - ho jaaye to bata dungi.", true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0115, code lost:
    
        if (r7.equals("move") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0136, code lost:
    
        if (r7.equals("make") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x013f, code lost:
    
        if (r7.equals("list") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0146, code lost:
    
        if (r7.equals("") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0334, code lost:
    
        if (r7.equals("remove") == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0344, code lost:
    
        r0 = r14.optString("item");
        r5.getClass();
        r0 = p(r0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0353, code lost:
    
        if ((r0 instanceof defpackage.XR0) == false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0355, code lost:
    
        r1 = r5.l();
        r0 = ((defpackage.XR0) r0).a;
        r2 = java.util.Collections.singletonList(new java.lang.Long(r0.a));
        r3.Q = r5;
        r3.R = r0;
        r6 = null;
        r3.S = null;
        r3.V = 5;
        r1.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0380, code lost:
    
        if (defpackage.KX2.h(defpackage.AbstractC7349sY.b, new defpackage.WR(r1, r2, null), r3) != r4) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0382, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0383, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x03ab, code lost:
    
        if ((r0 instanceof defpackage.YR0) == false) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x03b1, code lost:
    
        return ((defpackage.YR0) r0).a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x03b7, code lost:
    
        throw new java.lang.RuntimeException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0340, code lost:
    
        if (r7.equals("delete") == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x03c0, code lost:
    
        if (r7.equals("create") == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00f6, code lost:
    
        if (r7.equals("reschedule") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0118, code lost:
    
        r2 = r14.put("status", "scheduled");
        r3.Q = null;
        r3.R = null;
        r3.S = null;
        r3.V = 4;
        r1 = r5.s(r1, r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x012c, code lost:
    
        if (r1 != r4) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x012e, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ff, code lost:
    
        if (r7.equals("show") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0149, code lost:
    
        r2 = defpackage.BU2.l(r14.optInt("days", 7), 1, 60);
        r5.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x015b, code lost:
    
        if (r1.isEmpty() == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x015d, code lost:
    
        r1 = defpackage.AbstractC8195vw.s("success", r17, "Calendar abhi khaali hai - bolo to 7 ya 30 din ka bana du.", false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x016c, code lost:
    
        if (defpackage.AbstractC2396Xa2.p("nothing_to_do") == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0170, code lost:
    
        r1.put("_reason", "nothing_to_do");
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0175, code lost:
    
        r10 = r17;
        r3 = java.lang.System.currentTimeMillis();
        r7 = 86400000;
        r5 = (r2 * 86400000) + r3;
        r9 = defpackage.CR.a;
        r9 = defpackage.CR.c(r1);
        r11 = new java.util.ArrayList();
        r13 = r9.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0194, code lost:
    
        if (r13.hasNext() == false) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0196, code lost:
    
        r14 = r13.next();
        r17 = r3 - r7;
        r7 = ((defpackage.C7571tR) r14).o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01a3, code lost:
    
        if (r17 > r7) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01a7, code lost:
    
        if (r7 > r5) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01a9, code lost:
    
        r11.add(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01ac, code lost:
    
        r7 = 86400000;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01b2, code lost:
    
        r0 = new java.util.ArrayList();
        r3 = r9.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01bb, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01c1, code lost:
    
        if (r3.hasNext() == false) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01c3, code lost:
    
        r4 = r3.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01ce, code lost:
    
        if (((defpackage.C7571tR) r4).o > 0) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01d0, code lost:
    
        r0.add(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01d4, code lost:
    
        r0 = defpackage.SK.l0(r0, 6);
        r3 = new java.text.SimpleDateFormat("EEE d MMM h:mm a", java.util.Locale.ENGLISH);
        r0 = defpackage.SK.l0(defpackage.SK.d0(r0, r11), 14);
        r4 = new java.util.ArrayList(defpackage.UK.t(r0, 10));
        r0 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0201, code lost:
    
        if (r0.hasNext() == false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0203, code lost:
    
        r7 = (defpackage.C7571tR) r0.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x020d, code lost:
    
        if (r7.o <= r5) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x020f, code lost:
    
        r11 = r3.format(new java.util.Date(r7.o));
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x021d, code lost:
    
        r13 = r9.indexOf(r7) + 1;
        r14 = r7.d.O;
        r5 = r7.c.O.toLowerCase(java.util.Locale.ROOT);
        r6 = r7.b();
        r17 = r0;
        r0 = r7.n.O;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x023f, code lost:
    
        if (r7.c() == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0241, code lost:
    
        r18 = r3;
        r7 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0249, code lost:
    
        r3 = new java.lang.StringBuilder();
        r3.append(r13);
        r3.append(". ");
        r3.append(r11);
        r3.append(" -");
        r3.append(r14);
        defpackage.AbstractC3637di0.o(r3, " ", r5, ": ", r6);
        r4.add(defpackage.AbstractC5894mj.n(r3, " [", r0, r7, "]"));
        r0 = r17;
        r3 = r18;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0245, code lost:
    
        r7 = ", sirf idea";
        r18 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x021b, code lost:
    
        r11 = "unplanned";
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x027c, code lost:
    
        if (r4.isEmpty() == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:?, code lost:
    
        return defpackage.AbstractC8195vw.s("success", r10, defpackage.AbstractC6454oy.e(r2, r1.size(), "Agle ", " din me kuch planned nahi hai. Kul ", " items hain."), true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0293, code lost:
    
        r0 = defpackage.VS2.n(new defpackage.C6354oZ(r1, 2));
        r1 = defpackage.SK.R(r4, "\n", null, null, null, 62);
        r3 = defpackage.UR.W;
        r13 = new java.util.ArrayList();
        r3 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x02bc, code lost:
    
        if (r3.hasNext() == false) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x02be, code lost:
    
        r4 = (defpackage.UR) r3.next();
        r5 = (java.lang.Integer) r0.get(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x02ca, code lost:
    
        if (r5 == null) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x02cc, code lost:
    
        r4 = r5.intValue() + " " + r4.O;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x02e6, code lost:
    
        if (r4 == null) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x02e8, code lost:
    
        r13.add(r4);
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:24:0x00e9. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x002e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(JSONObject jSONObject, CS cs) {
        C3322cS0 c3322cS0;
        JSONObject jSONObject2;
        C6077nS0 c6077nS0;
        C8683xt c8683xt;
        String str;
        C8683xt c8683xt2;
        JSONObject jSONObject3;
        C6077nS0 c6077nS02;
        String lowerCase;
        String str2;
        C7571tR c7571tR;
        if (cs instanceof C3322cS0) {
            c3322cS0 = (C3322cS0) cs;
            int i = c3322cS0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3322cS0.V = i - Integer.MIN_VALUE;
                Object obj = c3322cS0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                Object obj2 = null;
                switch (c3322cS0.V) {
                    case 0:
                        LX2.c(obj);
                        C1221Lt k = k();
                        c3322cS0.Q = this;
                        jSONObject2 = jSONObject;
                        c3322cS0.R = jSONObject2;
                        c3322cS0.V = 1;
                        obj = k.a(c3322cS0);
                        if (obj != enumC7579tT) {
                            c6077nS0 = this;
                            c8683xt = (C8683xt) obj;
                            if (c8683xt == null) {
                                C3572dS l = c6077nS0.l();
                                c3322cS0.Q = c6077nS0;
                                c3322cS0.R = jSONObject2;
                                c3322cS0.S = c8683xt;
                                c3322cS0.V = 2;
                                l.getClass();
                                str = "message";
                                Object h = KX2.h(AbstractC7349sY.b, new ZR(l, c8683xt.a, null), c3322cS0);
                                if (h != enumC7579tT) {
                                    c8683xt2 = c8683xt;
                                    obj = h;
                                    C6077nS0 c6077nS03 = c6077nS0;
                                    jSONObject3 = jSONObject2;
                                    c6077nS02 = c6077nS03;
                                    List list = (List) obj;
                                    lowerCase = AbstractC8195vw.k("action", jSONObject3).toLowerCase(Locale.ROOT);
                                    switch (lowerCase.hashCode()) {
                                        case -1352294148:
                                            str2 = str;
                                            break;
                                        case -1335458389:
                                            str2 = str;
                                            break;
                                        case -934610812:
                                            str2 = str;
                                            break;
                                        case -892481550:
                                            str2 = str;
                                            if (lowerCase.equals("status")) {
                                                c3322cS0.Q = null;
                                                c3322cS0.R = null;
                                                c3322cS0.S = null;
                                                c3322cS0.V = 3;
                                                obj = c6077nS02.s(list, jSONObject3, c3322cS0);
                                                return obj == enumC7579tT ? enumC7579tT : obj;
                                            }
                                            JSONObject s = AbstractC8195vw.s("success", str2, "action samajh nahi aaya - plan, show, status, move ya delete.", false);
                                            if (!AbstractC2396Xa2.p("needs_input")) {
                                                return s;
                                            }
                                            s.put("_reason", "needs_input");
                                            return s;
                                        case 0:
                                            break;
                                        case 3322014:
                                            break;
                                        case 3343854:
                                            break;
                                        case 3357649:
                                            break;
                                        case 3443497:
                                            break;
                                        case 3529469:
                                            break;
                                        case 505069002:
                                            break;
                                        default:
                                            str2 = str;
                                            JSONObject s2 = AbstractC8195vw.s("success", str2, "action samajh nahi aaya - plan, show, status, move ya delete.", false);
                                            if (!AbstractC2396Xa2.p("needs_input")) {
                                            }
                                            break;
                                    }
                                } else {
                                    return enumC7579tT;
                                }
                            } else {
                                JSONObject s3 = AbstractC8195vw.s("success", "message", "Abhi koi business profile saved nahi hai. User se business ka naam, kaam/type, sheher, target audience aur services pucho, phir business_profile(action='new', name=..., fields='type=...; location=...') chalao.", false);
                                if (!AbstractC2396Xa2.p("needs_input")) {
                                    s3.put("_reason", "needs_input");
                                }
                                return s3;
                            }
                        } else {
                            return enumC7579tT;
                        }
                    case 1:
                        jSONObject2 = (JSONObject) c3322cS0.R;
                        c6077nS0 = (C6077nS0) c3322cS0.Q;
                        LX2.c(obj);
                        c8683xt = (C8683xt) obj;
                        if (c8683xt == null) {
                        }
                        break;
                    case 2:
                        C8683xt c8683xt3 = c3322cS0.S;
                        jSONObject3 = (JSONObject) c3322cS0.R;
                        C6077nS0 c6077nS04 = (C6077nS0) c3322cS0.Q;
                        LX2.c(obj);
                        c8683xt2 = c8683xt3;
                        str = "message";
                        c6077nS02 = c6077nS04;
                        List list2 = (List) obj;
                        lowerCase = AbstractC8195vw.k("action", jSONObject3).toLowerCase(Locale.ROOT);
                        switch (lowerCase.hashCode()) {
                            case -1352294148:
                                break;
                            case -1335458389:
                                break;
                            case -934610812:
                                break;
                            case -892481550:
                                break;
                            case 0:
                                break;
                            case 3322014:
                                break;
                            case 3343854:
                                break;
                            case 3357649:
                                break;
                            case 3443497:
                                break;
                            case 3529469:
                                break;
                            case 505069002:
                                break;
                        }
                    case 3:
                        LX2.c(obj);
                    case 4:
                        LX2.c(obj);
                        return obj;
                    case 5:
                        c7571tR = (C7571tR) c3322cS0.R;
                        c6077nS02 = (C6077nS0) c3322cS0.Q;
                        LX2.c(obj);
                        str2 = "message";
                        AS as = AbstractC9072zR0.a;
                        Context context = c6077nS02.b;
                        c3322cS0.Q = c7571tR;
                        c3322cS0.R = obj2;
                        c3322cS0.V = 6;
                        if (AbstractC9072zR0.c(context, c3322cS0) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        return AbstractC8195vw.s("success", str2, AbstractC1815Rl1.g("\"", c7571tR.b(), "\" calendar se hata diya."), true);
                    case 6:
                        c7571tR = (C7571tR) c3322cS0.Q;
                        LX2.c(obj);
                        str2 = "message";
                        return AbstractC8195vw.s("success", str2, AbstractC1815Rl1.g("\"", c7571tR.b(), "\" calendar se hata diya."), true);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c3322cS0 = new C3322cS0(this, cs);
        Object obj3 = c3322cS0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        Object obj22 = null;
        switch (c3322cS0.V) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0142  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(JSONObject jSONObject, CS cs) {
        C3573dS0 c3573dS0;
        int i;
        JSONObject jSONObject2;
        C6077nS0 c6077nS0;
        C8683xt c8683xt;
        String k;
        CR cr;
        String str;
        DR dr;
        String str2;
        int i2;
        JSONObject jSONObject3;
        boolean p;
        C7571tR c7571tR;
        Object c8821yR;
        if (cs instanceof C3573dS0) {
            c3573dS0 = (C3573dS0) cs;
            int i3 = c3573dS0.a0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c3573dS0.a0 = i3 - Integer.MIN_VALUE;
                Object obj = c3573dS0.Y;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3573dS0.a0;
                if (i != 0) {
                    LX2.c(obj);
                    C1221Lt k2 = k();
                    c3573dS0.Q = this;
                    jSONObject2 = jSONObject;
                    c3573dS0.R = jSONObject2;
                    c3573dS0.a0 = 1;
                    obj = k2.a(c3573dS0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6077nS0 = this;
                } else if (i == 1) {
                    jSONObject2 = c3573dS0.R;
                    C6077nS0 c6077nS02 = c3573dS0.Q;
                    LX2.c(obj);
                    c6077nS0 = c6077nS02;
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            LX2.c(obj);
                        }
                        if (i == 4) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = c3573dS0.X;
                    cr = c3573dS0.W;
                    str = c3573dS0.V;
                    k = c3573dS0.U;
                    DR dr2 = c3573dS0.T;
                    str2 = c3573dS0.S;
                    jSONObject3 = c3573dS0.R;
                    c6077nS0 = c3573dS0.Q;
                    LX2.c(obj);
                    dr = dr2;
                    String str3 = k;
                    List list = (List) obj;
                    EnumC7821uR.P.getClass();
                    EnumC7821uR H = C3841eW2.H(str2);
                    CR cr2 = CR.a;
                    int i4 = i2;
                    long currentTimeMillis = System.currentTimeMillis();
                    TimeZone timeZone = TimeZone.getDefault();
                    cr.getClass();
                    p = AbstractC2396Xa2.p(str);
                    C9071zR c9071zR = C9071zR.a;
                    if (!p) {
                        P03 d = CR.d(list, str, currentTimeMillis, timeZone);
                        if (AbstractC2396Xa2.p(str3)) {
                            c8821yR = d instanceof C8571xR ? new C8821yR(((C8571xR) d).b) : new AR(d);
                        } else {
                            C8571xR c8571xR = d instanceof C8571xR ? (C8571xR) d : null;
                            if (c8571xR != null && (c7571tR = c8571xR.b) != null && !c7571tR.c() && (H == null || H == c7571tR.c)) {
                                c8821yR = new C8821yR(c7571tR);
                            }
                        }
                        if (c8821yR instanceof C8821yR) {
                            C7571tR c7571tR2 = ((C8821yR) c8821yR).a;
                            C6823qR0 c6823qR0 = new C6823qR0(7, c7571tR2.b(), c7571tR2.d, c7571tR2.c, c7571tR2.m, 0, null, null, c7571tR2.a, 0, 0, null, null, 0, null, 32480);
                            c3573dS0.Q = null;
                            c3573dS0.R = null;
                            c3573dS0.S = null;
                            c3573dS0.T = null;
                            c3573dS0.U = null;
                            c3573dS0.V = null;
                            c3573dS0.W = null;
                            c3573dS0.a0 = 3;
                            obj = c6077nS0.r(c6823qR0, c3573dS0);
                            return obj == enumC7579tT ? enumC7579tT : obj;
                        }
                        if (c8821yR instanceof AR) {
                            P03 p03 = ((AR) c8821yR).a;
                            if (p03 instanceof C8071vR) {
                                List list2 = ((C8071vR) p03).b;
                                c6077nS0.getClass();
                                return d(list2);
                            }
                            JSONObject s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("\"", str, "\" calendar me nahi mila - 'calendar dikhao' se dekh lo, ya topic batao to naya likh du."), false);
                            if (AbstractC2396Xa2.p("not_found")) {
                                return s;
                            }
                            s.put("_reason", "not_found");
                            return s;
                        }
                        c8821yR.equals(c9071zR);
                        if (str2.equals("repurpose")) {
                            String k3 = AbstractC8195vw.k("source", jSONObject3);
                            if (k3.length() < 200) {
                                JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC5894mj.i("Repurpose ke liye poora blog/transcript text chahiye (abhi ", k3.length(), " characters mile). User se bolo Chat me paste kare, phir text_arg='source' ke saath bhejo."), false);
                                if (!AbstractC2396Xa2.p("needs_input")) {
                                    s2.put("_reason", "needs_input");
                                }
                                return s2;
                            }
                            if (AbstractC2396Xa2.p(str3)) {
                                str3 = AbstractC1564Pa2.p0(40, k3);
                            }
                            C0469Em2 g2 = c6077nS0.a.g(new C6823qR0(5, str3, dr, null, null, 0, null, k3, 0L, 0, 0, null, null, 0, null, 32632), true);
                            if (g2 == null) {
                                return AbstractC8195vw.s("success", "message", "Repurpose shuru - 5 posts, 3 reels aur 1 carousel bana rahi hoon, ek-do minute me bata dungi.", true);
                            }
                            JSONObject i5 = IB0.i("success", false);
                            i5.put("message", g2.a);
                            String str4 = g2.b;
                            if (str4 != null && !AbstractC2396Xa2.p(str4)) {
                                i5.put("_reason", str4);
                            }
                            return i5;
                        }
                        EnumC7821uR H2 = C3841eW2.H(str2);
                        if (H2 == null) {
                            JSONObject s3 = AbstractC8195vw.s("success", "message", "Kya banana hai - post, reel_script, carousel, story, blog_brief ya repurpose?", false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s3.put("_reason", "needs_input");
                            }
                            return s3;
                        }
                        if (str3.length() == 0) {
                            JSONObject s4 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Kis topic pe ", H2.O.toLowerCase(Locale.ROOT), " chahiye?"), false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s4.put("_reason", "needs_input");
                            }
                            return s4;
                        }
                        int ordinal = H2.ordinal();
                        C6823qR0 c6823qR02 = new C6823qR0(ordinal != 1 ? ordinal != 2 ? ordinal != 4 ? 2 : 8 : 4 : 3, str3, dr, H2, null, 0, null, null, 0L, (H2 != EnumC7821uR.R || i4 <= 0) ? 30 : i4, (H2 != EnumC7821uR.S || i4 <= 0) ? 6 : i4, null, null, 0, null, 31216);
                        c3573dS0.Q = null;
                        c3573dS0.R = null;
                        c3573dS0.S = null;
                        c3573dS0.T = null;
                        c3573dS0.U = null;
                        c3573dS0.V = null;
                        c3573dS0.W = null;
                        c3573dS0.a0 = 4;
                        obj = c6077nS0.r(c6823qR02, c3573dS0);
                        return obj == enumC7579tT ? enumC7579tT : obj;
                    }
                    c8821yR = c9071zR;
                    if (c8821yR instanceof C8821yR) {
                    }
                }
                c8683xt = (C8683xt) obj;
                if (c8683xt != null) {
                    JSONObject s5 = AbstractC8195vw.s("success", "message", "Abhi koi business profile saved nahi hai. User se business ka naam, kaam/type, sheher, target audience aur services pucho, phir business_profile(action='new', name=..., fields='type=...; location=...') chalao.", false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s5.put("_reason", "needs_input");
                    }
                    return s5;
                }
                String lowerCase = AbstractC8195vw.k("kind", jSONObject2).toLowerCase(Locale.ROOT);
                C8356wZ2 c8356wZ2 = DR.P;
                String optString = jSONObject2.optString("platform");
                c8356wZ2.getClass();
                DR H3 = C8356wZ2.H(optString);
                if (H3 == null && (H3 = C8356wZ2.H((String) SK.K(c8683xt.d()))) == null) {
                    H3 = DR.Q;
                }
                k = AbstractC8195vw.k("topic", jSONObject2);
                int optInt = jSONObject2.optInt("length", 0);
                String k4 = AbstractC8195vw.k("item", jSONObject2);
                cr = CR.a;
                C3572dS l = c6077nS0.l();
                c3573dS0.Q = c6077nS0;
                c3573dS0.R = jSONObject2;
                c3573dS0.S = lowerCase;
                c3573dS0.T = H3;
                c3573dS0.U = k;
                c3573dS0.V = k4;
                c3573dS0.W = cr;
                c3573dS0.X = optInt;
                JSONObject jSONObject4 = jSONObject2;
                c3573dS0.a0 = 2;
                l.getClass();
                DR dr3 = H3;
                obj = KX2.h(AbstractC7349sY.b, new ZR(l, c8683xt.a, null), c3573dS0);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                str = k4;
                dr = dr3;
                str2 = lowerCase;
                i2 = optInt;
                jSONObject3 = jSONObject4;
                String str32 = k;
                List list3 = (List) obj;
                EnumC7821uR.P.getClass();
                EnumC7821uR H4 = C3841eW2.H(str2);
                CR cr22 = CR.a;
                int i42 = i2;
                long currentTimeMillis2 = System.currentTimeMillis();
                TimeZone timeZone2 = TimeZone.getDefault();
                cr.getClass();
                p = AbstractC2396Xa2.p(str);
                C9071zR c9071zR2 = C9071zR.a;
                if (!p) {
                }
                c8821yR = c9071zR2;
                if (c8821yR instanceof C8821yR) {
                }
            }
        }
        c3573dS0 = new C3573dS0(this, cs);
        Object obj2 = c3573dS0.Y;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3573dS0.a0;
        if (i != 0) {
        }
        c8683xt = (C8683xt) obj2;
        if (c8683xt != null) {
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0033. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0283 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x026e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0244 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x021f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01f8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0183 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(String str, JSONObject jSONObject, CS cs) {
        C3823eS0 c3823eS0;
        int i;
        JSONObject jSONObject2;
        C6077nS0 c6077nS0;
        C8683xt c8683xt;
        C0589Fq2 c0589Fq2;
        C6077nS0 c6077nS02;
        JSONObject jSONObject3;
        C8683xt c8683xt2;
        int size;
        CharSequence charSequence;
        C6077nS0 c6077nS03;
        JSONObject jSONObject4;
        String e;
        boolean has;
        String str2;
        C6077nS0 c6077nS04;
        int i2;
        C3572dS l;
        long j;
        Object h;
        Object h2;
        C6077nS0 c6077nS05;
        Object obj;
        Object h3;
        Context context;
        C8683xt c8683xt3;
        String str3 = str;
        if (cs instanceof C3823eS0) {
            c3823eS0 = (C3823eS0) cs;
            int i3 = c3823eS0.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c3823eS0.W = i3 - Integer.MIN_VALUE;
                Object obj2 = c3823eS0.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3823eS0.W;
                C1310Mp0 c1310Mp0 = C6029nG0.i;
                C0589Fq2 c0589Fq22 = C0589Fq2.a;
                switch (i) {
                    case 0:
                        LX2.c(obj2);
                        if (str.length() == 0) {
                            JSONObject s = AbstractC8195vw.s("success", "message", "Kaun sa business delete karna hai? Naam batao.", false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s.put("_reason", "needs_input");
                            }
                            return s;
                        }
                        C1221Lt k = k();
                        c3823eS0.Q = this;
                        c3823eS0.R = str3;
                        jSONObject2 = jSONObject;
                        c3823eS0.S = jSONObject2;
                        c3823eS0.W = 1;
                        k.getClass();
                        obj2 = KX2.h(AbstractC7349sY.b, new C0910It(k, null, str3), c3823eS0);
                        if (obj2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c6077nS0 = this;
                        c8683xt = (C8683xt) obj2;
                        if (c8683xt != null) {
                            JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("\"", str3, "\" naam ka business nahi mila."), false);
                            if (!AbstractC2396Xa2.p("not_found")) {
                                s2.put("_reason", "not_found");
                            }
                            return s2;
                        }
                        C3572dS l2 = c6077nS0.l();
                        c3823eS0.Q = c6077nS0;
                        c3823eS0.R = jSONObject2;
                        c3823eS0.S = c8683xt;
                        c3823eS0.W = 2;
                        l2.getClass();
                        c0589Fq2 = c0589Fq22;
                        C6077nS0 c6077nS06 = c6077nS0;
                        Object h4 = KX2.h(AbstractC7349sY.b, new ZR(l2, c8683xt.a, null), c3823eS0);
                        if (h4 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c6077nS02 = c6077nS06;
                        obj2 = h4;
                        jSONObject3 = jSONObject2;
                        c8683xt2 = c8683xt;
                        size = ((List) obj2).size();
                        C6029nG0 u = c1310Mp0.u(c6077nS02.b);
                        charSequence = "needs_input";
                        long j2 = c8683xt2.a;
                        c3823eS0.Q = c6077nS02;
                        c3823eS0.R = jSONObject3;
                        c3823eS0.S = c8683xt2;
                        c3823eS0.T = size;
                        c3823eS0.W = 3;
                        obj2 = u.d(j2, c3823eS0);
                        if (obj2 != enumC7579tT) {
                            return enumC7579tT;
                        }
                        c6077nS03 = c6077nS02;
                        jSONObject4 = jSONObject3;
                        int size2 = ((List) obj2).size() + size;
                        e = AT0.e(c8683xt2.a, "delete_business:");
                        has = jSONObject4.has("confirmed");
                        str2 = c8683xt2.b;
                        if (has && jSONObject4.optBoolean("confirmed", false)) {
                            JT1 jt1 = JT1.a;
                            if (JT1.b(e, str2)) {
                                C1221Lt k2 = c6077nS03.k();
                                c3823eS0.Q = c6077nS03;
                                c3823eS0.R = c8683xt2;
                                c3823eS0.S = null;
                                c3823eS0.T = size2;
                                c3823eS0.W = 4;
                                k2.getClass();
                                C6077nS0 c6077nS07 = c6077nS03;
                                if (KX2.h(AbstractC7349sY.b, new C0702Gt(k2, c8683xt2.a, null), c3823eS0) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c6077nS04 = c6077nS07;
                                i2 = size2;
                                l = c6077nS04.l();
                                j = c8683xt2.a;
                                c3823eS0.Q = c6077nS04;
                                c3823eS0.R = c8683xt2;
                                c3823eS0.T = i2;
                                c3823eS0.W = 5;
                                l.getClass();
                                if (KX2.h(AbstractC7349sY.b, new XR(l, j, null), c3823eS0) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                C5671lp2 y = C5671lp2.g.y(c6077nS04.b);
                                long j3 = c8683xt2.a;
                                c3823eS0.Q = c6077nS04;
                                c3823eS0.R = c8683xt2;
                                c3823eS0.T = i2;
                                c3823eS0.W = 6;
                                h = KX2.h(AbstractC7349sY.b, new C4920ip2(y, j3, null), c3823eS0);
                                if (h != enumC7579tT) {
                                    h = c0589Fq2;
                                }
                                if (h == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                C6029nG0 u2 = c1310Mp0.u(c6077nS04.b);
                                long j4 = c8683xt2.a;
                                c3823eS0.Q = c6077nS04;
                                c3823eS0.R = c8683xt2;
                                c3823eS0.T = i2;
                                c3823eS0.W = 7;
                                h2 = KX2.h(AbstractC7349sY.b, new C3775eG0(u2, j4, null), c3823eS0);
                                if (h2 != enumC7579tT) {
                                    h2 = c0589Fq2;
                                }
                                if (h2 != enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c6077nS05 = c6077nS04;
                                C4265gD0 l3 = C4265gD0.i.l(c6077nS05.b);
                                long j5 = c8683xt2.a;
                                c3823eS0.Q = c6077nS05;
                                c3823eS0.R = c8683xt2;
                                c3823eS0.T = i2;
                                c3823eS0.W = 8;
                                obj = null;
                                h3 = KX2.h(AbstractC7349sY.b, new C3012bD0(l3, j5, null), c3823eS0);
                                if ((h3 != enumC7579tT ? h3 : c0589Fq2) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                AS as = AbstractC9072zR0.a;
                                context = c6077nS05.b;
                                c3823eS0.Q = c8683xt2;
                                c3823eS0.R = obj;
                                c3823eS0.T = i2;
                                c3823eS0.W = 9;
                                if (AbstractC9072zR0.c(context, c3823eS0) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c8683xt3 = c8683xt2;
                                return AbstractC8195vw.s("success", "message", AbstractC8195vw.j("\"", c8683xt3.b, "\" aur uske ", i2, " items delete ho gaye."), true);
                            }
                        }
                        JT1.e(JT1.a, e, str2);
                        JSONObject s3 = AbstractC8195vw.s("success", "message", "CONFIRM_REQUIRED - \"" + str2 + "\" delete karne se uske " + size2 + " content items aur leads bhi hamesha ke liye chale jayenge. User se saaf pucho; haan bole tabhi confirmed=true ke saath dobara call karo.", false);
                        if (!AbstractC2396Xa2.p(charSequence)) {
                            s3.put("_reason", charSequence);
                        }
                        return s3;
                    case 1:
                        JSONObject jSONObject5 = (JSONObject) c3823eS0.S;
                        String str4 = (String) c3823eS0.R;
                        c6077nS0 = (C6077nS0) c3823eS0.Q;
                        LX2.c(obj2);
                        jSONObject2 = jSONObject5;
                        str3 = str4;
                        c8683xt = (C8683xt) obj2;
                        if (c8683xt != null) {
                        }
                        break;
                    case 2:
                        C8683xt c8683xt4 = (C8683xt) c3823eS0.S;
                        JSONObject jSONObject6 = (JSONObject) c3823eS0.R;
                        c6077nS02 = (C6077nS0) c3823eS0.Q;
                        LX2.c(obj2);
                        jSONObject3 = jSONObject6;
                        c0589Fq2 = c0589Fq22;
                        c8683xt2 = c8683xt4;
                        size = ((List) obj2).size();
                        C6029nG0 u3 = c1310Mp0.u(c6077nS02.b);
                        charSequence = "needs_input";
                        long j22 = c8683xt2.a;
                        c3823eS0.Q = c6077nS02;
                        c3823eS0.R = jSONObject3;
                        c3823eS0.S = c8683xt2;
                        c3823eS0.T = size;
                        c3823eS0.W = 3;
                        obj2 = u3.d(j22, c3823eS0);
                        if (obj2 != enumC7579tT) {
                        }
                        break;
                    case 3:
                        size = c3823eS0.T;
                        c8683xt2 = (C8683xt) c3823eS0.S;
                        jSONObject4 = (JSONObject) c3823eS0.R;
                        C6077nS0 c6077nS08 = (C6077nS0) c3823eS0.Q;
                        LX2.c(obj2);
                        c0589Fq2 = c0589Fq22;
                        charSequence = "needs_input";
                        c6077nS03 = c6077nS08;
                        int size22 = ((List) obj2).size() + size;
                        e = AT0.e(c8683xt2.a, "delete_business:");
                        has = jSONObject4.has("confirmed");
                        str2 = c8683xt2.b;
                        if (has) {
                            JT1 jt12 = JT1.a;
                            if (JT1.b(e, str2)) {
                            }
                            break;
                        }
                        JT1.e(JT1.a, e, str2);
                        JSONObject s32 = AbstractC8195vw.s("success", "message", "CONFIRM_REQUIRED - \"" + str2 + "\" delete karne se uske " + size22 + " content items aur leads bhi hamesha ke liye chale jayenge. User se saaf pucho; haan bole tabhi confirmed=true ke saath dobara call karo.", false);
                        if (!AbstractC2396Xa2.p(charSequence)) {
                        }
                        return s32;
                    case 4:
                        i2 = c3823eS0.T;
                        c8683xt2 = (C8683xt) c3823eS0.R;
                        c6077nS04 = (C6077nS0) c3823eS0.Q;
                        LX2.c(obj2);
                        c0589Fq2 = c0589Fq22;
                        l = c6077nS04.l();
                        j = c8683xt2.a;
                        c3823eS0.Q = c6077nS04;
                        c3823eS0.R = c8683xt2;
                        c3823eS0.T = i2;
                        c3823eS0.W = 5;
                        l.getClass();
                        if (KX2.h(AbstractC7349sY.b, new XR(l, j, null), c3823eS0) == enumC7579tT) {
                        }
                        C5671lp2 y2 = C5671lp2.g.y(c6077nS04.b);
                        long j32 = c8683xt2.a;
                        c3823eS0.Q = c6077nS04;
                        c3823eS0.R = c8683xt2;
                        c3823eS0.T = i2;
                        c3823eS0.W = 6;
                        h = KX2.h(AbstractC7349sY.b, new C4920ip2(y2, j32, null), c3823eS0);
                        if (h != enumC7579tT) {
                        }
                        if (h == enumC7579tT) {
                        }
                        C6029nG0 u22 = c1310Mp0.u(c6077nS04.b);
                        long j42 = c8683xt2.a;
                        c3823eS0.Q = c6077nS04;
                        c3823eS0.R = c8683xt2;
                        c3823eS0.T = i2;
                        c3823eS0.W = 7;
                        h2 = KX2.h(AbstractC7349sY.b, new C3775eG0(u22, j42, null), c3823eS0);
                        if (h2 != enumC7579tT) {
                        }
                        if (h2 != enumC7579tT) {
                        }
                        break;
                    case 5:
                        i2 = c3823eS0.T;
                        c8683xt2 = (C8683xt) c3823eS0.R;
                        c6077nS04 = (C6077nS0) c3823eS0.Q;
                        LX2.c(obj2);
                        c0589Fq2 = c0589Fq22;
                        C5671lp2 y22 = C5671lp2.g.y(c6077nS04.b);
                        long j322 = c8683xt2.a;
                        c3823eS0.Q = c6077nS04;
                        c3823eS0.R = c8683xt2;
                        c3823eS0.T = i2;
                        c3823eS0.W = 6;
                        h = KX2.h(AbstractC7349sY.b, new C4920ip2(y22, j322, null), c3823eS0);
                        if (h != enumC7579tT) {
                        }
                        if (h == enumC7579tT) {
                        }
                        C6029nG0 u222 = c1310Mp0.u(c6077nS04.b);
                        long j422 = c8683xt2.a;
                        c3823eS0.Q = c6077nS04;
                        c3823eS0.R = c8683xt2;
                        c3823eS0.T = i2;
                        c3823eS0.W = 7;
                        h2 = KX2.h(AbstractC7349sY.b, new C3775eG0(u222, j422, null), c3823eS0);
                        if (h2 != enumC7579tT) {
                        }
                        if (h2 != enumC7579tT) {
                        }
                        break;
                    case 6:
                        i2 = c3823eS0.T;
                        c8683xt2 = (C8683xt) c3823eS0.R;
                        c6077nS04 = (C6077nS0) c3823eS0.Q;
                        LX2.c(obj2);
                        c0589Fq2 = c0589Fq22;
                        C6029nG0 u2222 = c1310Mp0.u(c6077nS04.b);
                        long j4222 = c8683xt2.a;
                        c3823eS0.Q = c6077nS04;
                        c3823eS0.R = c8683xt2;
                        c3823eS0.T = i2;
                        c3823eS0.W = 7;
                        h2 = KX2.h(AbstractC7349sY.b, new C3775eG0(u2222, j4222, null), c3823eS0);
                        if (h2 != enumC7579tT) {
                        }
                        if (h2 != enumC7579tT) {
                        }
                        break;
                    case 7:
                        i2 = c3823eS0.T;
                        c8683xt2 = (C8683xt) c3823eS0.R;
                        c6077nS05 = (C6077nS0) c3823eS0.Q;
                        LX2.c(obj2);
                        c0589Fq2 = c0589Fq22;
                        C4265gD0 l32 = C4265gD0.i.l(c6077nS05.b);
                        long j52 = c8683xt2.a;
                        c3823eS0.Q = c6077nS05;
                        c3823eS0.R = c8683xt2;
                        c3823eS0.T = i2;
                        c3823eS0.W = 8;
                        obj = null;
                        h3 = KX2.h(AbstractC7349sY.b, new C3012bD0(l32, j52, null), c3823eS0);
                        if ((h3 != enumC7579tT ? h3 : c0589Fq2) == enumC7579tT) {
                        }
                        AS as2 = AbstractC9072zR0.a;
                        context = c6077nS05.b;
                        c3823eS0.Q = c8683xt2;
                        c3823eS0.R = obj;
                        c3823eS0.T = i2;
                        c3823eS0.W = 9;
                        if (AbstractC9072zR0.c(context, c3823eS0) == enumC7579tT) {
                        }
                        break;
                    case 8:
                        i2 = c3823eS0.T;
                        c8683xt2 = (C8683xt) c3823eS0.R;
                        c6077nS05 = (C6077nS0) c3823eS0.Q;
                        LX2.c(obj2);
                        obj = null;
                        AS as22 = AbstractC9072zR0.a;
                        context = c6077nS05.b;
                        c3823eS0.Q = c8683xt2;
                        c3823eS0.R = obj;
                        c3823eS0.T = i2;
                        c3823eS0.W = 9;
                        if (AbstractC9072zR0.c(context, c3823eS0) == enumC7579tT) {
                        }
                        break;
                    case 9:
                        i2 = c3823eS0.T;
                        c8683xt3 = (C8683xt) c3823eS0.Q;
                        LX2.c(obj2);
                        return AbstractC8195vw.s("success", "message", AbstractC8195vw.j("\"", c8683xt3.b, "\" aur uske ", i2, " items delete ho gaye."), true);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c3823eS0 = new C3823eS0(this, cs);
        Object obj22 = c3823eS0.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3823eS0.W;
        C1310Mp0 c1310Mp02 = C6029nG0.i;
        C0589Fq2 c0589Fq222 = C0589Fq2.a;
        switch (i) {
        }
    }

    public final C1221Lt k() {
        return (C1221Lt) this.c.getValue();
    }

    public final C3572dS l() {
        return (C3572dS) this.d.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01e9 A[Catch: all -> 0x01f0, TryCatch #0 {all -> 0x01f0, blocks: (B:20:0x01e3, B:22:0x01e9, B:23:0x01f2), top: B:19:0x01e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
    /* JADX WARN: Type inference failed for: r0v33, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(C7571tR c7571tR, String str, CS cs) {
        C4325gS0 c4325gS0;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i;
        List list;
        C7571tR c7571tR2;
        C6077nS0 c6077nS0;
        String str2;
        IR ir;
        Object a;
        C6077nS0 c6077nS02;
        String str3;
        List list2;
        ArrayList arrayList;
        C6077nS0 c6077nS03;
        C7571tR c7571tR3;
        String str4;
        Intent intent;
        Object rk1;
        C7571tR c7571tR4 = c7571tR;
        String str5 = str;
        Context context = this.b;
        if (cs instanceof C4325gS0) {
            c4325gS0 = (C4325gS0) cs;
            int i2 = c4325gS0.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4325gS0.Y = i2 - Integer.MIN_VALUE;
                obj = c4325gS0.W;
                enumC7579tT = EnumC7579tT.N;
                i = c4325gS0.Y;
                if (i != 0) {
                    LX2.c(obj);
                    try {
                        ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Maya content", str5));
                    } catch (Throwable unused) {
                    }
                    list = c7571tR4.t;
                    if (c7571tR4.c == EnumC7821uR.S && list.isEmpty()) {
                        ir = IR.a;
                        C1221Lt k = k();
                        c4325gS0.Q = this;
                        c4325gS0.R = c7571tR4;
                        c4325gS0.S = str5;
                        c4325gS0.T = ir;
                        c4325gS0.U = context;
                        c4325gS0.V = c7571tR4;
                        c4325gS0.Y = 1;
                        a = k.a(c4325gS0);
                        if (a == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c7571tR2 = c7571tR4;
                        c6077nS02 = this;
                    } else {
                        c7571tR2 = c7571tR4;
                        c6077nS0 = this;
                        str2 = str5;
                        if (c7571tR2.c != EnumC7821uR.R) {
                        }
                    }
                } else if (i == 1) {
                    c7571tR4 = c4325gS0.V;
                    context = c4325gS0.U;
                    IR ir2 = (IR) c4325gS0.T;
                    String str6 = c4325gS0.S;
                    c7571tR2 = c4325gS0.R;
                    c6077nS02 = c4325gS0.Q;
                    LX2.c(obj);
                    ir = ir2;
                    str5 = str6;
                    a = obj;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ?? r0 = (List) c4325gS0.T;
                            String str7 = c4325gS0.S;
                            c7571tR3 = c4325gS0.R;
                            c6077nS03 = c4325gS0.Q;
                            LX2.c(obj);
                            arrayList = r0;
                            str2 = str7;
                            str4 = (String) obj;
                            if (arrayList.size() <= 1) {
                                intent = new Intent("android.intent.action.SEND_MULTIPLE");
                                intent.setType("image/*");
                                intent.putParcelableArrayListExtra("android.intent.extra.STREAM", new ArrayList<>(arrayList));
                            } else if (arrayList.size() == 1) {
                                intent = new Intent("android.intent.action.SEND");
                                intent.setType("image/*");
                                intent.putExtra("android.intent.extra.STREAM", (Parcelable) arrayList.get(0));
                            } else {
                                intent = new Intent("android.intent.action.SEND");
                                intent.setType("text/plain");
                            }
                            intent.putExtra("android.intent.extra.TEXT", str2);
                            intent.addFlags(1);
                            if (str4 != null) {
                                intent.setPackage(str4);
                            }
                            try {
                                if (intent.getPackage() == null) {
                                    intent = Intent.createChooser(intent, "Share");
                                }
                                c6077nS03.b.startActivity(intent.addFlags(268435456));
                                rk1 = C0589Fq2.a;
                            } catch (Throwable th) {
                                rk1 = new RK1(th);
                            }
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("HANDED_OFF - ", !((rk1 instanceof RK1) ^ true) ? AbstractC2628Zg2.l(c7571tR3.d.O, " ka share screen khol diya, ", arrayList.size() <= 1 ? AbstractC8195vw.f(arrayList.size(), " slides aur caption") : "text", " ke saath") : "share screen nahi khul payi", ", aur caption clipboard me copy hai. Post ka button USER ko dabana hai - maine post NAHI kiya. Jab ho jaaye to bolo 'ye post ho gaya', tab Published mark karungi."), true);
                        }
                        List list3 = (List) c4325gS0.T;
                        String str8 = c4325gS0.S;
                        C7571tR c7571tR5 = c4325gS0.R;
                        c6077nS0 = c4325gS0.Q;
                        LX2.c(obj);
                        c7571tR2 = c7571tR5;
                        list2 = list3;
                        str2 = str8;
                        list = list2;
                        if (c7571tR2.c != EnumC7821uR.R) {
                            return AbstractC8195vw.s("success", "message", "HANDED_OFF - ye reel ka SCRIPT hai, video nahi. Caption aur hashtags clipboard me copy kar diye. Reel shoot karke 'post_to_social' se daal sakte ho. Maine kuch post NAHI kiya; ho jaaye to bolo 'ye post ho gaya'.", true);
                        }
                        arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            Uri t = c6077nS0.t((String) it.next());
                            if (t != null) {
                                arrayList.add(t);
                            }
                        }
                        LV lv = AbstractC7349sY.b;
                        C4576hS0 c4576hS0 = new C4576hS0(c7571tR2, c6077nS0, null);
                        c4325gS0.Q = c6077nS0;
                        c4325gS0.R = c7571tR2;
                        c4325gS0.S = str2;
                        c4325gS0.T = arrayList;
                        c4325gS0.Y = 4;
                        obj = KX2.h(lv, c4576hS0, c4325gS0);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c6077nS03 = c6077nS0;
                        c7571tR3 = c7571tR2;
                        str4 = (String) obj;
                        if (arrayList.size() <= 1) {
                        }
                        intent.putExtra("android.intent.extra.TEXT", str2);
                        intent.addFlags(1);
                        if (str4 != null) {
                        }
                        if (intent.getPackage() == null) {
                        }
                        c6077nS03.b.startActivity(intent.addFlags(268435456));
                        rk1 = C0589Fq2.a;
                        return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("HANDED_OFF - ", !((rk1 instanceof RK1) ^ true) ? AbstractC2628Zg2.l(c7571tR3.d.O, " ka share screen khol diya, ", arrayList.size() <= 1 ? AbstractC8195vw.f(arrayList.size(), " slides aur caption") : "text", " ke saath") : "share screen nahi khul payi", ", aur caption clipboard me copy hai. Post ka button USER ko dabana hai - maine post NAHI kiya. Jab ho jaaye to bolo 'ye post ho gaya', tab Published mark karungi."), true);
                    }
                    str2 = c4325gS0.S;
                    C7571tR c7571tR6 = c4325gS0.R;
                    C6077nS0 c6077nS04 = c4325gS0.Q;
                    LX2.c(obj);
                    c7571tR2 = c7571tR6;
                    c6077nS0 = c6077nS04;
                    list2 = ((C7571tR) obj).t;
                    if (!list2.isEmpty()) {
                        C3572dS l = c6077nS0.l();
                        C7571tR a2 = C7571tR.a(c7571tR2, 0L, null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0L, list2, 524287);
                        c4325gS0.Q = c6077nS0;
                        c4325gS0.R = c7571tR2;
                        c4325gS0.S = str2;
                        c4325gS0.T = list2;
                        c4325gS0.Y = 3;
                        if (l.h(a2, c4325gS0) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                    list = list2;
                    if (c7571tR2.c != EnumC7821uR.R) {
                    }
                }
                C8683xt c8683xt = (C8683xt) a;
                str3 = c8683xt == null ? c8683xt.k : null;
                if (str3 == null) {
                    str3 = "";
                }
                c4325gS0.Q = c6077nS02;
                c4325gS0.R = c7571tR2;
                c4325gS0.S = str5;
                c4325gS0.T = null;
                c4325gS0.U = null;
                c4325gS0.V = null;
                c4325gS0.Y = 2;
                ir.getClass();
                obj = KX2.h(AbstractC7349sY.a, new HR(c7571tR4, context, str3, null), c4325gS0);
                if (obj != enumC7579tT) {
                    return enumC7579tT;
                }
                str2 = str5;
                c6077nS0 = c6077nS02;
                list2 = ((C7571tR) obj).t;
                if (!list2.isEmpty()) {
                }
                list = list2;
                if (c7571tR2.c != EnumC7821uR.R) {
                }
            }
        }
        c4325gS0 = new C4325gS0(this, cs);
        obj = c4325gS0.W;
        enumC7579tT = EnumC7579tT.N;
        i = c4325gS0.Y;
        if (i != 0) {
        }
        C8683xt c8683xt2 = (C8683xt) a;
        if (c8683xt2 == null) {
        }
        if (str3 == null) {
        }
        c4325gS0.Q = c6077nS02;
        c4325gS0.R = c7571tR2;
        c4325gS0.S = str5;
        c4325gS0.T = null;
        c4325gS0.U = null;
        c4325gS0.V = null;
        c4325gS0.Y = 2;
        ir.getClass();
        obj = KX2.h(AbstractC7349sY.a, new HR(c7571tR4, context, str3, null), c4325gS0);
        if (obj != enumC7579tT) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Comparable n(C7571tR c7571tR, String str, C8683xt c8683xt, CS cs) {
        C4827iS0 c4827iS0;
        int i;
        C6077nS0 c6077nS0;
        Uri t;
        String str2;
        C7571tR c7571tR2;
        String str3;
        if (cs instanceof C4827iS0) {
            c4827iS0 = (C4827iS0) cs;
            int i2 = c4827iS0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4827iS0.U = i2 - Integer.MIN_VALUE;
                Object obj = c4827iS0.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4827iS0.U;
                if (i != 0) {
                    LX2.c(obj);
                    if (AbstractC2396Xa2.o(str, "last")) {
                        C1746Qu0 a = C1850Ru0.a.a();
                        if (a == null || (str2 = a.a) == null) {
                            return null;
                        }
                        return t(str2);
                    }
                    String str4 = (String) SK.M(c7571tR.t);
                    if (str4 != null && (t = t(str4)) != null) {
                        return t;
                    }
                    String str5 = c8683xt.k;
                    c4827iS0.Q = this;
                    c4827iS0.U = 1;
                    obj = KX2.h(AbstractC7349sY.a, new HR(c7571tR, this.b, str5, null), c4827iS0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6077nS0 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c7571tR2 = c4827iS0.R;
                        c6077nS0 = c4827iS0.Q;
                        LX2.c(obj);
                        str3 = (String) SK.M(c7571tR2.t);
                        if (str3 != null) {
                            return c6077nS0.t(str3);
                        }
                        return null;
                    }
                    C6077nS0 c6077nS02 = c4827iS0.Q;
                    LX2.c(obj);
                    c6077nS0 = c6077nS02;
                }
                c7571tR2 = (C7571tR) obj;
                if (!c7571tR2.t.isEmpty()) {
                    C3572dS l = c6077nS0.l();
                    c4827iS0.Q = c6077nS0;
                    c4827iS0.R = c7571tR2;
                    c4827iS0.U = 2;
                    if (l.h(c7571tR2, c4827iS0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                str3 = (String) SK.M(c7571tR2.t);
                if (str3 != null) {
                }
            }
        }
        c4827iS0 = new C4827iS0(this, cs);
        Object obj2 = c4827iS0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4827iS0.U;
        if (i != 0) {
        }
        c7571tR2 = (C7571tR) obj2;
        if (!c7571tR2.t.isEmpty()) {
        }
        str3 = (String) SK.M(c7571tR2.t);
        if (str3 != null) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00b0, code lost:
    
        if (r2.equals("website") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0107, code lost:
    
        r2 = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b9, code lost:
    
        if (r2.equals("paid") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00fa, code lost:
    
        r2 = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c2, code lost:
    
        if (r2.equals("page") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00cb, code lost:
    
        if (r2.equals("ads") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d4, code lost:
    
        if (r2.equals("ad") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00dd, code lost:
    
        if (r2.equals("landing") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e6, code lost:
    
        if (r2.equals("meta_ads") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ef, code lost:
    
        if (r2.equals("ads_plan") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f8, code lost:
    
        if (r2.equals("google_ads") != false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0103, code lost:
    
        if (r2.equals("landing_page") == false) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(JSONObject jSONObject, CS cs) {
        C5076jS0 c5076jS0;
        Object obj;
        int i;
        String str;
        C6077nS0 c6077nS0;
        int i2;
        JSONObject jSONObject2 = jSONObject;
        if (cs instanceof C5076jS0) {
            c5076jS0 = (C5076jS0) cs;
            int i3 = c5076jS0.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c5076jS0.V = i3 - Integer.MIN_VALUE;
                obj = c5076jS0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5076jS0.V;
                if (i != 0) {
                    String h = AT0.h(obj, jSONObject2, "goal");
                    if (h.length() == 0) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Plan kis goal ke liye chahiye - leads, sales, followers? Wo batao.", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    C1221Lt k = k();
                    c5076jS0.Q = this;
                    c5076jS0.R = jSONObject2;
                    c5076jS0.S = h;
                    c5076jS0.V = 1;
                    Object a = k.a(c5076jS0);
                    if (a == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str = h;
                    obj = a;
                    c6077nS0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String str2 = c5076jS0.S;
                    JSONObject jSONObject3 = c5076jS0.R;
                    c6077nS0 = c5076jS0.Q;
                    LX2.c(obj);
                    str = str2;
                    jSONObject2 = jSONObject3;
                }
                if (((C8683xt) obj) != null) {
                    JSONObject s2 = AbstractC8195vw.s("success", "message", "Abhi koi business profile saved nahi hai. User se business ka naam, kaam/type, sheher, target audience aur services pucho, phir business_profile(action='new', name=..., fields='type=...; location=...') chalao.", false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s2.put("_reason", "needs_input");
                    }
                    return s2;
                }
                String replace = AbstractC8195vw.k("kind", jSONObject2).toLowerCase(Locale.ROOT).replace(' ', '_');
                switch (replace.hashCode()) {
                    case -1755408457:
                        break;
                    case -1534836310:
                        break;
                    case -806504104:
                        break;
                    case -450153610:
                        break;
                    case -52151785:
                        break;
                    case 3107:
                        break;
                    case 96432:
                        break;
                    case 3433103:
                        break;
                    case 3433164:
                        break;
                    case 1224335515:
                        break;
                    default:
                        i2 = 1;
                        break;
                }
                C0469Em2 g2 = c6077nS0.a.g(new C6823qR0(i2, str, null, null, null, BU2.l(jSONObject2.optInt("duration_days", i2 == 1 ? 30 : 0), 0, 365), AbstractC8195vw.k("budget", jSONObject2), null, 0L, 0, 0, null, null, 0, null, 32668), jSONObject2.optBoolean("show_on_board", true));
                if (g2 == null) {
                    return AbstractC8195vw.s("success", "message", AbstractC3637di0.e(i2).concat(" pe kaam shuru - ek-do minute lagenge, ban jaaye to bata dungi. Tab tak baat karte raho."), true);
                }
                JSONObject i4 = IB0.i("success", false);
                i4.put("message", g2.a);
                String str3 = g2.b;
                if (str3 != null && !AbstractC2396Xa2.p(str3)) {
                    i4.put("_reason", str3);
                }
                return i4;
            }
        }
        c5076jS0 = new C5076jS0(this, cs);
        obj = c5076jS0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5076jS0.V;
        if (i != 0) {
        }
        if (((C8683xt) obj) != null) {
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x002e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01da A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0286 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(JSONObject jSONObject, CS cs) {
        C5327kS0 c5327kS0;
        JSONObject jSONObject2;
        C6077nS0 c6077nS0;
        C8683xt c8683xt;
        C6077nS0 c6077nS02;
        JSONObject jSONObject3;
        C8683xt c8683xt2;
        String k;
        C7571tR c7571tR;
        UR ur;
        String a;
        DR dr;
        EnumC7821uR enumC7821uR;
        EnumC7821uR enumC7821uR2;
        Comparable n;
        String str;
        C7571tR c7571tR2;
        Iterator it;
        Uri uri;
        C7571tR c7571tR3;
        AbstractC7990v62 abstractC7990v62;
        boolean z;
        String sb;
        AbstractC7990v62 abstractC7990v622;
        C6077nS0 c6077nS03;
        Context context;
        AbstractC7990v62 abstractC7990v623;
        if (cs instanceof C5327kS0) {
            c5327kS0 = (C5327kS0) cs;
            int i = c5327kS0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5327kS0.V = i - Integer.MIN_VALUE;
                Object obj = c5327kS0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                switch (c5327kS0.V) {
                    case 0:
                        LX2.c(obj);
                        C1221Lt k2 = k();
                        c5327kS0.Q = this;
                        jSONObject2 = jSONObject;
                        c5327kS0.R = jSONObject2;
                        c5327kS0.V = 1;
                        obj = k2.a(c5327kS0);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c6077nS0 = this;
                        c8683xt = (C8683xt) obj;
                        if (c8683xt != null) {
                            JSONObject s = AbstractC8195vw.s("success", "message", "Abhi koi business profile saved nahi hai. User se business ka naam, kaam/type, sheher, target audience aur services pucho, phir business_profile(action='new', name=..., fields='type=...; location=...') chalao.", false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s.put("_reason", "needs_input");
                            }
                            return s;
                        }
                        C3572dS l = c6077nS0.l();
                        c5327kS0.Q = c6077nS0;
                        c5327kS0.R = jSONObject2;
                        c5327kS0.S = c8683xt;
                        c5327kS0.V = 2;
                        l.getClass();
                        C6077nS0 c6077nS04 = c6077nS0;
                        Object h = KX2.h(AbstractC7349sY.b, new ZR(l, c8683xt.a, null), c5327kS0);
                        if (h == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c6077nS02 = c6077nS04;
                        jSONObject3 = jSONObject2;
                        c8683xt2 = c8683xt;
                        obj = h;
                        List list = (List) obj;
                        k = AbstractC8195vw.k("item", jSONObject3);
                        if (k.length() != 0) {
                            long currentTimeMillis = System.currentTimeMillis();
                            ArrayList arrayList = new ArrayList();
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                Object next = it2.next();
                                C7571tR c7571tR4 = (C7571tR) next;
                                if (c7571tR4.n == UR.T) {
                                    it = it2;
                                    long j = c7571tR4.o;
                                    if (1 <= j && j <= currentTimeMillis) {
                                        arrayList.add(next);
                                    }
                                } else {
                                    it = it2;
                                }
                                it2 = it;
                            }
                            int size = arrayList.size();
                            if (size == 0) {
                                JSONObject s2 = AbstractC8195vw.s("success", "message", "Abhi koi scheduled item due nahi hai - kaun sa publish karna hai?", false);
                                if (!AbstractC2396Xa2.p("needs_input")) {
                                    s2.put("_reason", "needs_input");
                                }
                                return s2;
                            }
                            if (size != 1) {
                                c6077nS02.getClass();
                                return d(arrayList);
                            }
                            c7571tR = (C7571tR) arrayList.get(0);
                        } else {
                            c6077nS02.getClass();
                            AbstractC8716y03 p = p(k, list);
                            if (!(p instanceof XR0)) {
                                if (p instanceof YR0) {
                                    return ((YR0) p).a;
                                }
                                throw new RuntimeException();
                            }
                            c7571tR = ((XR0) p).a;
                        }
                        ur = c7571tR.n;
                        if (ur == UR.S && ur != UR.T) {
                            JSONObject s3 = AbstractC8195vw.s("success", "message", AT0.i("\"", c7571tR.b(), "\" abhi ", c7571tR.n.O, " hai. Publish sirf approved content hota hai - pehle user ko padh ke sunao aur approve karwao."), false);
                            if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                                s3.put("_reason", "blocked_by_policy");
                            }
                            return s3;
                        }
                        a = T03.a(c7571tR);
                        dr = c7571tR.d;
                        dr.getClass();
                        if (dr != DR.Q || dr == DR.R) {
                            enumC7821uR = EnumC7821uR.Q;
                            enumC7821uR2 = c7571tR.c;
                            if (enumC7821uR2 != enumC7821uR || enumC7821uR2 == EnumC7821uR.T) {
                                String k3 = AbstractC8195vw.k("image", jSONObject3);
                                c5327kS0.Q = c6077nS02;
                                c5327kS0.R = c7571tR;
                                c5327kS0.S = a;
                                c5327kS0.V = 4;
                                n = c6077nS02.n(c7571tR, k3, c8683xt2, c5327kS0);
                                if (n != enumC7579tT) {
                                    return enumC7579tT;
                                }
                                str = a;
                                c7571tR2 = c7571tR;
                                obj = n;
                                uri = (Uri) obj;
                                if (uri != null) {
                                    JSONObject s4 = AbstractC8195vw.s("success", "message", "Is post ki image nahi ban payi/mili - generate_quote_image se bana lo, phir image='last' ke saath bolo.", false);
                                    if (!AbstractC2396Xa2.p("error")) {
                                        s4.put("_reason", "error");
                                    }
                                    return s4;
                                }
                                EnumC7197rw1 enumC7197rw1 = c7571tR2.d == DR.R ? EnumC7197rw1.R : EnumC7197rw1.Q;
                                int i2 = c7571tR2.c == EnumC7821uR.T ? 1 : 2;
                                E62 e62 = (E62) c6077nS02.e.getValue();
                                List list2 = C5491l62.j;
                                C5491l62 j2 = CP0.j(enumC7197rw1, i2);
                                c5327kS0.Q = c6077nS02;
                                c5327kS0.R = c7571tR2;
                                c5327kS0.S = null;
                                c5327kS0.V = 5;
                                obj = E62.e(e62, uri, j2, str, c5327kS0, 8);
                                if (obj == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c7571tR3 = c7571tR2;
                                abstractC7990v62 = (AbstractC7990v62) obj;
                                abstractC7990v62.getClass();
                                z = abstractC7990v62 instanceof C7490t62;
                                if (z) {
                                    boolean z2 = abstractC7990v62 instanceof C7240s62;
                                    c6077nS02.getClass();
                                    C5491l62 c5491l62 = abstractC7990v62.a;
                                    if (z) {
                                        sb = AbstractC5894mj.j(c5491l62.a(), " pe daal diya.");
                                    } else if (z2) {
                                        sb = AbstractC6454oy.g(AbstractC1815Rl1.i(c5491l62.a(), ": "), ((C7240s62) abstractC7990v62).b, " (maine post NAHI kiya).");
                                    } else if (abstractC7990v62 instanceof C6491p62) {
                                        sb = AbstractC5894mj.j(c5491l62.a.O, " phone me hai hi nahi.");
                                    } else if (abstractC7990v62 instanceof C6990r62) {
                                        sb = AbstractC5894mj.j(c5491l62.a(), ": app khuli hi nahi - dobara bolo.");
                                    } else if (abstractC7990v62 instanceof C7740u62) {
                                        sb = AbstractC5894mj.j(c5491l62.a(), ": share daba diya par confirm nahi hua - app me khud dekh lo, main dobara nahi dabaungi warna do baar post ho jayega.");
                                    } else {
                                        if (!(abstractC7990v62 instanceof C6741q62)) {
                                            throw new RuntimeException();
                                        }
                                        StringBuilder i3 = AbstractC1815Rl1.i(c5491l62.a(), ": ");
                                        i3.append(((C6741q62) abstractC7990v62).b);
                                        sb = i3.toString();
                                    }
                                    return AbstractC8195vw.s("success", "message", AbstractC5894mj.j(sb, " Calendar me status nahi badla."), z2);
                                }
                                C1779Rc1 c1779Rc1 = UR.P;
                                UR ur2 = UR.U;
                                long currentTimeMillis2 = System.currentTimeMillis();
                                long j3 = c7571tR3.o;
                                c1779Rc1.getClass();
                                S03 l2 = C1779Rc1.l(c7571tR3, ur2, currentTimeMillis2, j3);
                                SR sr = l2 instanceof SR ? (SR) l2 : null;
                                if (sr != null) {
                                    C3572dS l3 = c6077nS02.l();
                                    c5327kS0.Q = c6077nS02;
                                    c5327kS0.R = abstractC7990v62;
                                    c5327kS0.V = 6;
                                    obj = l3.h(sr.a, c5327kS0);
                                    if (obj == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    abstractC7990v622 = abstractC7990v62;
                                    c6077nS03 = c6077nS02;
                                    ((Boolean) obj).getClass();
                                    abstractC7990v62 = abstractC7990v622;
                                    c6077nS02 = c6077nS03;
                                }
                                AS as = AbstractC9072zR0.a;
                                context = c6077nS02.b;
                                c5327kS0.Q = abstractC7990v62;
                                c5327kS0.R = null;
                                c5327kS0.V = 7;
                                if (AbstractC9072zR0.c(context, c5327kS0) != enumC7579tT) {
                                    return enumC7579tT;
                                }
                                abstractC7990v623 = abstractC7990v62;
                                return AbstractC8195vw.s("success", "message", AbstractC5894mj.j(abstractC7990v623.a.a(), " pe post ho gaya, aur calendar me Published mark kar diya."), true);
                            }
                        }
                        c5327kS0.Q = null;
                        c5327kS0.R = null;
                        c5327kS0.S = null;
                        c5327kS0.V = 3;
                        obj = c6077nS02.m(c7571tR, a, c5327kS0);
                        return obj == enumC7579tT ? enumC7579tT : obj;
                    case 1:
                        jSONObject2 = (JSONObject) c5327kS0.R;
                        c6077nS0 = (C6077nS0) c5327kS0.Q;
                        LX2.c(obj);
                        c8683xt = (C8683xt) obj;
                        if (c8683xt != null) {
                        }
                        break;
                    case 2:
                        c8683xt2 = (C8683xt) c5327kS0.S;
                        jSONObject3 = (JSONObject) c5327kS0.R;
                        c6077nS02 = (C6077nS0) c5327kS0.Q;
                        LX2.c(obj);
                        List list3 = (List) obj;
                        k = AbstractC8195vw.k("item", jSONObject3);
                        if (k.length() != 0) {
                        }
                        ur = c7571tR.n;
                        if (ur == UR.S) {
                            break;
                        }
                        a = T03.a(c7571tR);
                        dr = c7571tR.d;
                        dr.getClass();
                        if (dr != DR.Q) {
                            break;
                        }
                        enumC7821uR = EnumC7821uR.Q;
                        enumC7821uR2 = c7571tR.c;
                        if (enumC7821uR2 != enumC7821uR) {
                            break;
                        }
                        String k32 = AbstractC8195vw.k("image", jSONObject3);
                        c5327kS0.Q = c6077nS02;
                        c5327kS0.R = c7571tR;
                        c5327kS0.S = a;
                        c5327kS0.V = 4;
                        n = c6077nS02.n(c7571tR, k32, c8683xt2, c5327kS0);
                        if (n != enumC7579tT) {
                        }
                        break;
                    case 3:
                        LX2.c(obj);
                    case 4:
                        String str2 = (String) c5327kS0.S;
                        C7571tR c7571tR5 = (C7571tR) c5327kS0.R;
                        C6077nS0 c6077nS05 = (C6077nS0) c5327kS0.Q;
                        LX2.c(obj);
                        str = str2;
                        c7571tR2 = c7571tR5;
                        c6077nS02 = c6077nS05;
                        uri = (Uri) obj;
                        if (uri != null) {
                        }
                        break;
                    case 5:
                        c7571tR3 = (C7571tR) c5327kS0.R;
                        C6077nS0 c6077nS06 = (C6077nS0) c5327kS0.Q;
                        LX2.c(obj);
                        c6077nS02 = c6077nS06;
                        abstractC7990v62 = (AbstractC7990v62) obj;
                        abstractC7990v62.getClass();
                        z = abstractC7990v62 instanceof C7490t62;
                        if (z) {
                        }
                        break;
                    case 6:
                        abstractC7990v622 = (AbstractC7990v62) c5327kS0.R;
                        c6077nS03 = (C6077nS0) c5327kS0.Q;
                        LX2.c(obj);
                        ((Boolean) obj).getClass();
                        abstractC7990v62 = abstractC7990v622;
                        c6077nS02 = c6077nS03;
                        AS as2 = AbstractC9072zR0.a;
                        context = c6077nS02.b;
                        c5327kS0.Q = abstractC7990v62;
                        c5327kS0.R = null;
                        c5327kS0.V = 7;
                        if (AbstractC9072zR0.c(context, c5327kS0) != enumC7579tT) {
                        }
                        break;
                    case 7:
                        abstractC7990v623 = (AbstractC7990v62) c5327kS0.Q;
                        LX2.c(obj);
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.j(abstractC7990v623.a.a(), " pe post ho gaya, aur calendar me Published mark kar diya."), true);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c5327kS0 = new C5327kS0(this, cs);
        Object obj2 = c5327kS0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        switch (c5327kS0.V) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(C6823qR0 c6823qR0, CS cs) {
        C5577lS0 c5577lS0;
        int i;
        C6077nS0 c6077nS0;
        C8072vR0 c8072vR0;
        if (cs instanceof C5577lS0) {
            c5577lS0 = (C5577lS0) cs;
            int i2 = c5577lS0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5577lS0.U = i2 - Integer.MIN_VALUE;
                Object obj = c5577lS0.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5577lS0.U;
                if (i != 0) {
                    LX2.c(obj);
                    C5843mW0 c5843mW0 = this.a;
                    C0469Em2 g2 = c5843mW0.g(c6823qR0, true);
                    if (g2 != null) {
                        JSONObject i3 = IB0.i("success", false);
                        i3.put("message", g2.a);
                        String str = g2.b;
                        if (str != null && !AbstractC2396Xa2.p(str)) {
                            i3.put("_reason", str);
                        }
                        return i3;
                    }
                    c5577lS0.Q = this;
                    c5577lS0.R = c6823qR0;
                    c5577lS0.U = 1;
                    C6323oR0 c6323oR0 = c5843mW0.a.M1;
                    obj = c6323oR0 != null ? c6323oR0.d(28000L, c5577lS0) : null;
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6077nS0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c6823qR0 = c5577lS0.R;
                    c6077nS0 = c5577lS0.Q;
                    LX2.c(obj);
                }
                c8072vR0 = (C8072vR0) obj;
                if (c8072vR0 == null) {
                    String str2 = c8072vR0.d;
                    if (c8072vR0.b) {
                        return AbstractC8195vw.s("success", "message", str2, true);
                    }
                    JSONObject s = AbstractC8195vw.s("success", "message", str2, false);
                    if (AbstractC2396Xa2.p("unreachable")) {
                        return s;
                    }
                    s.put("_reason", "unreachable");
                    return s;
                }
                C7822uR0 k = C7822uR0.i.k(c6077nS0.b);
                if (k.e.N.getValue() == null) {
                    C8322wR0 c8322wR0 = (C8322wR0) SK.M((List) k.g.N.getValue());
                    if (TX2.b(c8322wR0 != null ? c8322wR0.d : null, "cancelled")) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Wo kaam tumne cancel kar diya tha, to ", AbstractC3637di0.e(c6823qR0.a).toLowerCase(Locale.ROOT), " nahi bana. Dobara bolo to likh deti hoon."), false);
                        if (AbstractC2396Xa2.p("nothing_to_do")) {
                            return s2;
                        }
                        s2.put("_reason", "nothing_to_do");
                        return s2;
                    }
                }
                return AbstractC8195vw.s("success", "message", AbstractC3637di0.e(c6823qR0.a).concat(" likh rahi hoon, thoda time lag raha hai - ban jaaye to khud bata dungi."), true);
            }
        }
        c5577lS0 = new C5577lS0(this, cs);
        Object obj2 = c5577lS0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5577lS0.U;
        if (i != 0) {
        }
        c8072vR0 = (C8072vR0) obj2;
        if (c8072vR0 == null) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x016e, code lost:
    
        if (r5.equals("in review") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0177, code lost:
    
        if (r5.equals("schedule") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0183, code lost:
    
        if (r5.equals("approve") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x018f, code lost:
    
        if (r5.equals("kachcha") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0198, code lost:
    
        if (r5.equals("posted") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01a4, code lost:
    
        if (r5.equals("drafts") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01b0, code lost:
    
        if (r5.equals("dekhna hai") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e4, code lost:
    
        if (r5.equals("ho gaya") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x019b, code lost:
    
        r12 = defpackage.UR.U;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00ee, code lost:
    
        if (r5.equals("post ho gaya") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00f8, code lost:
    
        if (r5.equals("final") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0186, code lost:
    
        r12 = defpackage.UR.S;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0102, code lost:
    
        if (r5.equals("check") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b4, code lost:
    
        r12 = defpackage.UR.R;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x010c, code lost:
    
        if (r5.equals("pass") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0116, code lost:
    
        if (r5.equals("okay") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0120, code lost:
    
        if (r5.equals("live") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x012a, code lost:
    
        if (r5.equals("done") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0134, code lost:
    
        if (r5.equals("wapas draft") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01a7, code lost:
    
        r12 = defpackage.UR.Q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x013e, code lost:
    
        if (r5.equals("ok") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0148, code lost:
    
        if (r5.equals("theek hai") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0152, code lost:
    
        if (r5.equals("publish") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x015c, code lost:
    
        if (r5.equals("planned") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x017a, code lost:
    
        r12 = defpackage.UR.T;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0165, code lost:
    
        if (r5.equals("in_review") == false) goto L100;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x033d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0329 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x030d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(List list, JSONObject jSONObject, CS cs) {
        C5827mS0 c5827mS0;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i;
        Object obj2;
        UR ur;
        String str;
        long longValue;
        C7571tR c7571tR;
        C6077nS0 c6077nS0;
        IR ir;
        Context context;
        C6077nS0 c6077nS02;
        String str2;
        UR ur2;
        C3572dS l;
        Context context2;
        C6077nS0 c6077nS03;
        UR ur3;
        int ordinal;
        boolean z;
        String l2;
        if (cs instanceof C5827mS0) {
            c5827mS0 = (C5827mS0) cs;
            int i2 = c5827mS0.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5827mS0.X = i2 - Integer.MIN_VALUE;
                obj = c5827mS0.V;
                enumC7579tT = EnumC7579tT.N;
                i = c5827mS0.X;
                if (i != 0) {
                    LX2.c(obj);
                    AbstractC8716y03 p = p(jSONObject.optString("item"), list);
                    if (!(p instanceof XR0)) {
                        if (p instanceof YR0) {
                            return ((YR0) p).a;
                        }
                        throw new RuntimeException();
                    }
                    XR0 xr0 = (XR0) p;
                    C1779Rc1 c1779Rc1 = UR.P;
                    String optString = jSONObject.optString("status");
                    c1779Rc1.getClass();
                    String lowerCase = AbstractC1564Pa2.s0(optString).toString().toLowerCase(Locale.ROOT);
                    Iterator it = UR.W.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it.next();
                        if (TX2.b(((UR) obj2).N, lowerCase)) {
                            break;
                        }
                    }
                    ur = (UR) obj2;
                    if (ur == null) {
                        switch (lowerCase.hashCode()) {
                            case -1787696703:
                                break;
                            case -1323779342:
                                break;
                            case -982450881:
                                break;
                            case -949700991:
                                break;
                            case -793050291:
                                break;
                            case -697920873:
                                break;
                            case -672584013:
                                break;
                            case -594426958:
                                break;
                            case -493887036:
                                break;
                            case -235365105:
                                break;
                            case -207663161:
                                break;
                            case 3548:
                                break;
                            case 2339097:
                                break;
                            case 3089282:
                                break;
                            case 3322092:
                                break;
                            case 3412756:
                                break;
                            case 3433489:
                                break;
                            case 94627080:
                                break;
                            case 97436022:
                                break;
                            case 300732763:
                                break;
                            case 1021656283:
                                break;
                            default:
                                ur = null;
                                break;
                        }
                    }
                    if (ur == null) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Status kya karna hai - draft, review, approved, scheduled ya published?", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    String k = AbstractC8195vw.k("when", jSONObject);
                    int length = k.length();
                    C7571tR c7571tR2 = xr0.a;
                    if (length == 0) {
                        str = "";
                        longValue = c7571tR2.o;
                    } else {
                        str = "";
                        Long e = C4239g62.e(currentTimeMillis, 4, k);
                        if (e == null) {
                            JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("\"", k, "\" se time samajh nahi aaya - jaise 'kal subah 9 baje'."), false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s2.put("_reason", "needs_input");
                            }
                            return s2;
                        }
                        longValue = e.longValue();
                    }
                    long j = longValue;
                    UR.P.getClass();
                    S03 l3 = C1779Rc1.l(c7571tR2, ur, currentTimeMillis, j);
                    if (l3 instanceof TR) {
                        String g2 = AbstractC1815Rl1.g("\"", c7571tR2.b(), "\"");
                        int C = AbstractC8195vw.C(((TR) l3).a);
                        if (C == 0) {
                            JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(AbstractC1815Rl1.i(g2, " pehle se "), ur.O, " hai."), false);
                            if (AbstractC2396Xa2.p("nothing_to_do")) {
                                return s3;
                            }
                            s3.put("_reason", "nothing_to_do");
                            return s3;
                        }
                        if (C == 1) {
                            JSONObject s4 = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(g2, " abhi sirf idea hai, content likha nahi gaya. Pehle create_content me item dekar poora likhwao, phir approve hoga."), false);
                            if (AbstractC2396Xa2.p("needs_input")) {
                                return s4;
                            }
                            s4.put("_reason", "needs_input");
                            return s4;
                        }
                        if (C == 2) {
                            JSONObject s5 = AbstractC8195vw.s("success", "message", AbstractC2628Zg2.l(g2, " abhi ", c7571tR2.n.O, " hai - schedule sirf approved content hota hai. User se pucho approve karna hai kya."), false);
                            if (AbstractC2396Xa2.p("needs_input")) {
                                return s5;
                            }
                            s5.put("_reason", "needs_input");
                            return s5;
                        }
                        if (C == 3) {
                            JSONObject s6 = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(g2, " kab schedule karna hai? Din aur time pucho."), false);
                            if (AbstractC2396Xa2.p("needs_input")) {
                                return s6;
                            }
                            s6.put("_reason", "needs_input");
                            return s6;
                        }
                        if (C != 4) {
                            throw new RuntimeException();
                        }
                        JSONObject s7 = AbstractC8195vw.s("success", "message", "Wo time nikal chuka hai - aage ka time pucho.", false);
                        if (AbstractC2396Xa2.p("needs_input")) {
                            return s7;
                        }
                        s7.put("_reason", "needs_input");
                        return s7;
                    }
                    if (!(l3 instanceof SR)) {
                        throw new RuntimeException();
                    }
                    UR ur4 = UR.S;
                    c7571tR = ((SR) l3).a;
                    if (ur == ur4 && c7571tR.t.isEmpty()) {
                        IR ir2 = IR.a;
                        C1221Lt k2 = k();
                        c5827mS0.Q = this;
                        c5827mS0.R = ur;
                        c5827mS0.S = ir2;
                        Context context3 = this.b;
                        c5827mS0.T = context3;
                        c5827mS0.U = c7571tR;
                        c5827mS0.X = 1;
                        Object a = k2.a(c5827mS0);
                        if (a == enumC7579tT) {
                            return enumC7579tT;
                        }
                        ir = ir2;
                        obj = a;
                        context = context3;
                        c6077nS02 = this;
                    } else {
                        c6077nS0 = this;
                        l = c6077nS0.l();
                        c5827mS0.Q = c6077nS0;
                        c5827mS0.R = ur;
                        c5827mS0.S = c7571tR;
                        c5827mS0.X = 3;
                        if (l.h(c7571tR, c5827mS0) == enumC7579tT) {
                        }
                        AS as = AbstractC9072zR0.a;
                        context2 = c6077nS0.b;
                        c5827mS0.Q = c6077nS0;
                        c5827mS0.R = ur;
                        c5827mS0.S = c7571tR;
                        c5827mS0.X = 4;
                        if (AbstractC9072zR0.c(context2, c5827mS0) != enumC7579tT) {
                        }
                    }
                } else if (i == 1) {
                    c7571tR = c5827mS0.U;
                    context = c5827mS0.T;
                    IR ir3 = (IR) c5827mS0.S;
                    UR ur5 = c5827mS0.R;
                    C6077nS0 c6077nS04 = c5827mS0.Q;
                    LX2.c(obj);
                    str = "";
                    ir = ir3;
                    ur = ur5;
                    c6077nS02 = c6077nS04;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c7571tR = (C7571tR) c5827mS0.S;
                            ur3 = c5827mS0.R;
                            c6077nS03 = c5827mS0.Q;
                            LX2.c(obj);
                            str = "";
                            c6077nS03.getClass();
                            String g3 = AbstractC1815Rl1.g("\"", c7571tR.b(), "\"");
                            ordinal = ur3.ordinal();
                            if (ordinal == 2) {
                                l2 = ordinal != 3 ? ordinal != 4 ? AbstractC6454oy.g(AbstractC1815Rl1.i(g3, " ab "), ur3.O, " me hai.") : AbstractC5894mj.j(g3, " published mark kar diya.") : AbstractC2628Zg2.l(g3, " ", new SimpleDateFormat("EEE d MMM, h:mm a", Locale.ENGLISH).format(new Date(c7571tR.o)), " pe schedule hai. Us time main sirf YAAD dilaungi - post tumhare saamne hi hoga, khud nahi.");
                                z = true;
                            } else {
                                List list2 = c7571tR.t;
                                z = true;
                                l2 = AbstractC2628Zg2.l(g3, " approve ho gaya.", list2.isEmpty() ^ true ? AbstractC5894mj.i(" ", list2.size(), " image gallery me ban gayi.") : str, " Schedule karna ho to time batao, ya bolo 'publish karo'.");
                            }
                            return AbstractC8195vw.s("success", "message", l2, z);
                        }
                        c7571tR = (C7571tR) c5827mS0.S;
                        UR ur6 = c5827mS0.R;
                        C6077nS0 c6077nS05 = c5827mS0.Q;
                        LX2.c(obj);
                        ur = ur6;
                        c6077nS0 = c6077nS05;
                        str = "";
                        AS as2 = AbstractC9072zR0.a;
                        context2 = c6077nS0.b;
                        c5827mS0.Q = c6077nS0;
                        c5827mS0.R = ur;
                        c5827mS0.S = c7571tR;
                        c5827mS0.X = 4;
                        if (AbstractC9072zR0.c(context2, c5827mS0) != enumC7579tT) {
                            return enumC7579tT;
                        }
                        c6077nS03 = c6077nS0;
                        ur3 = ur;
                        c6077nS03.getClass();
                        String g32 = AbstractC1815Rl1.g("\"", c7571tR.b(), "\"");
                        ordinal = ur3.ordinal();
                        if (ordinal == 2) {
                        }
                        return AbstractC8195vw.s("success", "message", l2, z);
                    }
                    ur2 = c5827mS0.R;
                    c6077nS0 = c5827mS0.Q;
                    LX2.c(obj);
                    str = "";
                    ur = ur2;
                    c7571tR = (C7571tR) obj;
                    l = c6077nS0.l();
                    c5827mS0.Q = c6077nS0;
                    c5827mS0.R = ur;
                    c5827mS0.S = c7571tR;
                    c5827mS0.X = 3;
                    if (l.h(c7571tR, c5827mS0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    AS as22 = AbstractC9072zR0.a;
                    context2 = c6077nS0.b;
                    c5827mS0.Q = c6077nS0;
                    c5827mS0.R = ur;
                    c5827mS0.S = c7571tR;
                    c5827mS0.X = 4;
                    if (AbstractC9072zR0.c(context2, c5827mS0) != enumC7579tT) {
                    }
                }
                C8683xt c8683xt = (C8683xt) obj;
                str2 = c8683xt == null ? c8683xt.k : null;
                if (str2 == null) {
                    str2 = str;
                }
                c5827mS0.Q = c6077nS02;
                c5827mS0.R = ur;
                c5827mS0.S = null;
                c5827mS0.T = null;
                c5827mS0.U = null;
                c5827mS0.X = 2;
                ir.getClass();
                obj = KX2.h(AbstractC7349sY.a, new HR(c7571tR, context, str2, null), c5827mS0);
                if (obj != enumC7579tT) {
                    return enumC7579tT;
                }
                c6077nS0 = c6077nS02;
                ur2 = ur;
                ur = ur2;
                c7571tR = (C7571tR) obj;
                l = c6077nS0.l();
                c5827mS0.Q = c6077nS0;
                c5827mS0.R = ur;
                c5827mS0.S = c7571tR;
                c5827mS0.X = 3;
                if (l.h(c7571tR, c5827mS0) == enumC7579tT) {
                }
                AS as222 = AbstractC9072zR0.a;
                context2 = c6077nS0.b;
                c5827mS0.Q = c6077nS0;
                c5827mS0.R = ur;
                c5827mS0.S = c7571tR;
                c5827mS0.X = 4;
                if (AbstractC9072zR0.c(context2, c5827mS0) != enumC7579tT) {
                }
            }
        }
        c5827mS0 = new C5827mS0(this, cs);
        obj = c5827mS0.V;
        enumC7579tT = EnumC7579tT.N;
        i = c5827mS0.X;
        if (i != 0) {
        }
        C8683xt c8683xt2 = (C8683xt) obj;
        if (c8683xt2 == null) {
        }
        if (str2 == null) {
        }
        c5827mS0.Q = c6077nS02;
        c5827mS0.R = ur;
        c5827mS0.S = null;
        c5827mS0.T = null;
        c5827mS0.U = null;
        c5827mS0.X = 2;
        ir.getClass();
        obj = KX2.h(AbstractC7349sY.a, new HR(c7571tR, context, str2, null), c5827mS0);
        if (obj != enumC7579tT) {
        }
    }

    public final Uri t(String str) {
        Uri uri = null;
        try {
            if (AbstractC2396Xa2.u(str, "content://", false)) {
                uri = Uri.parse(str);
            } else if (new File(str).exists()) {
                Context context = this.b;
                uri = FileProvider.d(context, context.getPackageName() + ".fileprovider", new File(str));
            }
        } catch (Exception unused) {
        }
        return uri;
    }
}
