package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class OP1 {
    public final InterfaceC7329sT a;
    public final C9114zb2 b;
    public final YQ1 c;
    public final InterfaceC0959Jf0 d;
    public final InterfaceC0439Ef0 e;
    public final InterfaceC1063Kf0 f;
    public final InterfaceC0543Ff0 g;
    public final InterfaceC0543Ff0 h;
    public final InterfaceC1063Kf0 i;
    public F82 j;

    public OP1(AS as, C9114zb2 c9114zb2, YQ1 yq1, C3219c21 c3219c21, LW0 lw0, C3362cc0 c3362cc0, C6343oW0 c6343oW0, C6343oW0 c6343oW02, I11 i11) {
        this.a = as;
        this.b = c9114zb2;
        this.c = yq1;
        this.d = c3219c21;
        this.e = lw0;
        this.f = c3362cc0;
        this.g = c6343oW0;
        this.h = c6343oW02;
        this.i = i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x02cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x026a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(OP1 op1, DP1 dp1, CS cs) {
        LP1 lp1;
        int i;
        String str;
        OP1 op12;
        String str2;
        DP1 dp12;
        EP1 ep1;
        String str3;
        DP1 dp13;
        String str4;
        EP1 ep12;
        Object d;
        String str5;
        OP1 op13;
        String str6;
        Iterator it;
        String str7;
        OP1 op14;
        OP1 op15 = op1;
        DP1 dp14 = dp1;
        op1.getClass();
        if (cs instanceof LP1) {
            lp1 = (LP1) cs;
            int i2 = lp1.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lp1.W = i2 - Integer.MIN_VALUE;
                Object obj = lp1.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = lp1.W;
                if (i != 0) {
                    LX2.c(obj);
                    File file = W5.a;
                    AbstractC8195vw.z(AbstractC5894mj.q("==== SCRIPT: ", dp14.c, dp14.a, " (", " min, "), dp14.b, ")");
                    op15.g.l("Script ka plan bana rahi hoon…");
                    lp1.Q = op15;
                    lp1.R = dp14;
                    lp1.W = 1;
                    obj = op15.f(dp14, lp1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else if (i == 1) {
                    DP1 dp15 = (DP1) lp1.R;
                    OP1 op16 = lp1.Q;
                    LX2.c(obj);
                    dp14 = dp15;
                    op15 = op16;
                } else if (i == 2) {
                    str2 = (String) lp1.T;
                    ep1 = (EP1) lp1.S;
                    dp12 = (DP1) lp1.R;
                    op12 = lp1.Q;
                    LX2.c(obj);
                    List list = (List) obj;
                    File file2 = W5.a;
                    W5.c("SCRIPT research: " + list.size() + "/" + ep1.c.size() + " answered");
                    str3 = SK.R(list, "\n\n", null, null, C8307wN1.l0, 30);
                    dp13 = dp12;
                    ep12 = ep1;
                    str4 = str2;
                    op15 = op12;
                    if (!AbstractC5815mP0.d(op15.a)) {
                        return C0589Fq2.a;
                    }
                    op15.g.l("Script likh rahi hoon…");
                    List list2 = ep12.b;
                    lp1.Q = op15;
                    lp1.R = dp13;
                    lp1.S = str4;
                    lp1.T = null;
                    lp1.W = 3;
                    d = op15.d(dp13, str4, list2, str3, lp1);
                    if (d == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str5 = (String) d;
                    if (str5 != null) {
                    }
                    synchronized (C7562tO2.W) {
                    }
                } else if (i == 3) {
                    String str8 = (String) lp1.S;
                    DP1 dp16 = (DP1) lp1.R;
                    OP1 op17 = lp1.Q;
                    LX2.c(obj);
                    str4 = str8;
                    op15 = op17;
                    d = obj;
                    dp13 = dp16;
                    str5 = (String) d;
                    if (str5 != null || AbstractC2396Xa2.p(str5)) {
                        synchronized (C7562tO2.W) {
                            C7562tO2.c0 = "Script draft nahi ban paaya — sub-agent brain ne jawab nahi diya.";
                            C7562tO2.X = "failed";
                        }
                        op15.i.i(Boolean.FALSE, str4, null);
                        return C0589Fq2.a;
                    }
                    op15.g.l("Bolne layak bana rahi hoon…");
                    lp1.Q = op15;
                    lp1.R = str4;
                    lp1.S = str5;
                    lp1.T = op15;
                    lp1.W = 4;
                    obj = op15.g(dp13, str5, lp1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    op13 = op15;
                    str6 = (String) obj;
                    if (str6 != null) {
                    }
                    op15.getClass();
                    StringBuilder sb = new StringBuilder(str5.length());
                    it = AbstractC1564Pa2.d0(str5, new char[]{'\n'}, 0, 6).iterator();
                    while (it.hasNext()) {
                    }
                    String obj2 = AbstractC1564Pa2.s0(Pattern.compile("\n{3,}").matcher(sb.toString()).replaceAll("\n\n")).toString();
                    synchronized (C7562tO2.W) {
                    }
                } else {
                    if (i != 4) {
                        if (i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str7 = (String) lp1.R;
                        op14 = lp1.Q;
                        LX2.c(obj);
                        C2315Wg1 c2315Wg1 = (C2315Wg1) obj;
                        synchronized (C7562tO2.W) {
                            C7562tO2.b0 = c2315Wg1;
                            C7562tO2.c0 = "";
                            C7562tO2.X = "done";
                        }
                        op14.i.i(Boolean.valueOf(c2315Wg1.a), str7, c2315Wg1);
                        return C0589Fq2.a;
                    }
                    op15 = (OP1) lp1.T;
                    String str9 = (String) lp1.S;
                    String str10 = (String) lp1.R;
                    op13 = lp1.Q;
                    LX2.c(obj);
                    str5 = str9;
                    str4 = str10;
                    str6 = (String) obj;
                    if (str6 != null) {
                        str5 = str6;
                    }
                    op15.getClass();
                    StringBuilder sb2 = new StringBuilder(str5.length());
                    it = AbstractC1564Pa2.d0(str5, new char[]{'\n'}, 0, 6).iterator();
                    while (it.hasNext()) {
                        String obj3 = AbstractC1564Pa2.u0((String) it.next()).toString();
                        if (!AbstractC2396Xa2.u(AbstractC1564Pa2.s0(obj3).toString(), "```", false)) {
                            sb2.append(Pattern.compile("^\\s*[*+]\\s+").matcher(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC1815Rl1.l("^\\s*#{1,6}\\s*", obj3, ""), "**", "", false), "__", "", false), "`", "", false)).replaceAll(""));
                            sb2.append('\n');
                        }
                    }
                    String obj22 = AbstractC1564Pa2.s0(Pattern.compile("\n{3,}").matcher(sb2.toString()).replaceAll("\n\n")).toString();
                    synchronized (C7562tO2.W) {
                        C7562tO2.a0 = obj22;
                    }
                    File file3 = W5.a;
                    W5.c("SCRIPT ready: " + obj22.length() + " chars / ~" + new C6534pH1("\\s+").h(0, obj22).size() + " words");
                    op13.g.l("Notes app me likh rahi hoon…");
                    YK1.e("Script ready hai — \"", str4, "\". Ab main notes app me likh rahi hoon, screen pe dekhte raho. Ek line me bata do ki likhna shuru kar diya.", op13.h);
                    InterfaceC1063Kf0 interfaceC1063Kf0 = op13.f;
                    lp1.Q = op13;
                    lp1.R = str4;
                    lp1.S = null;
                    lp1.T = null;
                    lp1.W = 5;
                    obj = interfaceC1063Kf0.i(str4, obj22, lp1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str7 = str4;
                    op14 = op13;
                    C2315Wg1 c2315Wg12 = (C2315Wg1) obj;
                    synchronized (C7562tO2.W) {
                    }
                }
                EP1 ep13 = (EP1) obj;
                str = ep13.a;
                if (AbstractC2396Xa2.p(str)) {
                    str = AbstractC1564Pa2.p0(70, dp14.a);
                }
                synchronized (C7562tO2.W) {
                    if (!AbstractC2396Xa2.p(str)) {
                        C7562tO2.Z = str;
                    }
                }
                if (ep13.c.isEmpty()) {
                    str3 = "";
                    dp13 = dp14;
                    str4 = str;
                    ep12 = ep13;
                    if (!AbstractC5815mP0.d(op15.a)) {
                    }
                } else {
                    op15.g.l(ep13.c.size() + " cheezein research kar rahi hoon…");
                    List list3 = ep13.c;
                    lp1.Q = op15;
                    lp1.R = dp14;
                    lp1.S = ep13;
                    lp1.T = str;
                    lp1.W = 2;
                    Object d2 = AbstractC5565lP0.d(new IP1(list3, op15, null), lp1);
                    if (d2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    op12 = op15;
                    str2 = str;
                    dp12 = dp14;
                    ep1 = ep13;
                    obj = d2;
                    List list4 = (List) obj;
                    File file22 = W5.a;
                    W5.c("SCRIPT research: " + list4.size() + "/" + ep1.c.size() + " answered");
                    str3 = SK.R(list4, "\n\n", null, null, C8307wN1.l0, 30);
                    dp13 = dp12;
                    ep12 = ep1;
                    str4 = str2;
                    op15 = op12;
                    if (!AbstractC5815mP0.d(op15.a)) {
                    }
                }
            }
        }
        lp1 = new LP1(op15, cs);
        Object obj4 = lp1.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = lp1.W;
        if (i != 0) {
        }
        EP1 ep132 = (EP1) obj4;
        str = ep132.a;
        if (AbstractC2396Xa2.p(str)) {
        }
        synchronized (C7562tO2.W) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x01a6, code lost:
    
        if (r9 == null) goto L71;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00de -> B:30:0x00e6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(OP1 op1, String str, CS cs) {
        NP1 np1;
        int i;
        List list;
        List arrayList;
        OP1 op12;
        String str2;
        List list2;
        NP1 np12;
        StringBuilder sb;
        Iterator it;
        Object rk1;
        String str3;
        List list3;
        String obj;
        String p0;
        OP1 op13 = op1;
        String str4 = str;
        op1.getClass();
        if (cs instanceof NP1) {
            np1 = (NP1) cs;
            int i2 = np1.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                np1.Z = i2 - Integer.MIN_VALUE;
                Object obj2 = np1.X;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = np1.Z;
                int i3 = 2;
                if (i != 0) {
                    LX2.c(obj2);
                    np1.Q = op13;
                    np1.R = str4;
                    np1.Z = 1;
                    obj2 = op13.c.a(str4, 4, np1);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else if (i == 1) {
                    String str5 = (String) np1.R;
                    OP1 op14 = (OP1) np1.Q;
                    LX2.c(obj2);
                    str4 = str5;
                    op13 = op14;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        list3 = np1.S;
                        list2 = (List) np1.R;
                        String str6 = (String) np1.Q;
                        LX2.c(obj2);
                        str3 = str6;
                        String str7 = (String) obj2;
                        obj = str7 == null ? AbstractC1564Pa2.s0(str7).toString() : null;
                        if (obj != null) {
                            p0 = AbstractC2396Xa2.p(obj) ? null : obj;
                        }
                        p0 = AbstractC1564Pa2.p0(500, SK.R(list2, " ", null, null, C8307wN1.m0, 30));
                        return new C3609db0(str3, p0, list3);
                    }
                    VQ1 vq1 = np1.W;
                    it = np1.V;
                    arrayList = np1.U;
                    sb = np1.T;
                    List list4 = np1.S;
                    String str8 = (String) np1.R;
                    op12 = (OP1) np1.Q;
                    try {
                        LX2.c(obj2);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    rk1 = (String) obj2;
                    if (rk1 instanceof RK1) {
                        rk1 = null;
                    }
                    String str9 = (String) rk1;
                    if (str9 == null && !AbstractC2396Xa2.p(str9)) {
                        AbstractC1815Rl1.k("SOURCE ", vq1.b, "\n", sb);
                        sb.append(AbstractC1564Pa2.p0(3500, str9));
                        sb.append("\n\n");
                        arrayList.add(vq1.b);
                    } else if (!AbstractC2396Xa2.p(vq1.c)) {
                        StringBuilder sb2 = new StringBuilder("SOURCE ");
                        String str10 = vq1.b;
                        sb2.append(str10);
                        sb2.append("\n");
                        sb2.append(vq1.c);
                        sb2.append("\n\n");
                        sb.append(sb2.toString());
                        arrayList.add(str10);
                    }
                    np12 = np1;
                    list2 = list4;
                    str2 = str8;
                    i3 = 2;
                    if (it.hasNext()) {
                        VQ1 vq12 = (VQ1) it.next();
                        try {
                        } catch (Throwable th2) {
                            str8 = str2;
                            np1 = np12;
                            list4 = list2;
                            vq1 = vq12;
                            rk1 = new RK1(th2);
                        }
                        InterfaceC0959Jf0 interfaceC0959Jf0 = op12.d;
                        String str11 = vq12.b;
                        np12.Q = op12;
                        np12.R = str2;
                        np12.S = list2;
                        np12.T = sb;
                        np12.U = arrayList;
                        np12.V = it;
                        np12.W = vq12;
                        np12.Z = i3;
                        Object j = interfaceC0959Jf0.j(str11, np12);
                        if (j == enumC7579tT) {
                            return enumC7579tT;
                        }
                        str8 = str2;
                        np1 = np12;
                        obj2 = j;
                        list4 = list2;
                        vq1 = vq12;
                        rk1 = (String) obj2;
                        if (rk1 instanceof RK1) {
                        }
                        String str92 = (String) rk1;
                        if (str92 == null) {
                        }
                        if (!AbstractC2396Xa2.p(vq1.c)) {
                        }
                        np12 = np1;
                        list2 = list4;
                        str2 = str8;
                        i3 = 2;
                        if (it.hasNext()) {
                            if (!arrayList.isEmpty()) {
                                np12.Q = str2;
                                np12.R = list2;
                                np12.S = arrayList;
                                np12.T = null;
                                np12.U = null;
                                np12.V = null;
                                np12.W = null;
                                np12.Z = 3;
                                obj2 = C9114zb2.q(op12.b, "You are a research worker for a video script. Answer ONE question using ONLY the sources given. 3-6 sentences, dense with specifics — numbers, dates, names, prices. If the sources disagree, say so. If they do not answer the question, say that plainly instead of padding. Never invent a fact. Write in English.", "QUESTION: " + str2 + "\n\nSOURCES:\n" + ((Object) sb), np12);
                                if (obj2 == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                str3 = str2;
                                list3 = arrayList;
                                String str72 = (String) obj2;
                                if (str72 == null) {
                                }
                                if (obj != null) {
                                }
                                p0 = AbstractC1564Pa2.p0(500, SK.R(list2, " ", null, null, C8307wN1.m0, 30));
                                return new C3609db0(str3, p0, list3);
                            }
                            return null;
                        }
                    }
                }
                list = (List) obj2;
                if (!list.isEmpty()) {
                    StringBuilder sb3 = new StringBuilder();
                    arrayList = new ArrayList();
                    Iterator it2 = SK.l0(list, 2).iterator();
                    op12 = op13;
                    NP1 np13 = np1;
                    str2 = str4;
                    list2 = list;
                    np12 = np13;
                    sb = sb3;
                    it = it2;
                    if (it.hasNext()) {
                    }
                }
                return null;
            }
        }
        np1 = new NP1(op13, cs);
        Object obj22 = np1.X;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = np1.Z;
        int i32 = 2;
        if (i != 0) {
        }
        list = (List) obj22;
        if (!list.isEmpty()) {
        }
        return null;
    }

    public final void c() {
        F82 f82 = this.j;
        if (f82 != null) {
            f82.g(null);
        }
        this.j = null;
        synchronized (C7562tO2.W) {
            try {
                if (C7562tO2.X.equals("running")) {
                    C7562tO2.X = "cancelled";
                }
                C7562tO2.c0 = "";
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0047, code lost:
    
        if (r11 == null) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(DP1 dp1, String str, List list, String str2, CS cs) {
        FP1 fp1;
        int i;
        String str3;
        String obj;
        if (cs instanceof FP1) {
            fp1 = (FP1) cs;
            int i2 = fp1.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fp1.S = i2 - Integer.MIN_VALUE;
                Object obj2 = fp1.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = fp1.S;
                if (i != 0) {
                    LX2.c(obj2);
                    String str4 = (String) this.e.a();
                    if (str4 != null) {
                        if (!(!AbstractC2396Xa2.p(str4))) {
                            str4 = null;
                        }
                    }
                    str4 = "Structure: [HOOK] (first line is the payoff or the conflict, never a greeting), [PROMISE] with an open loop, 3-5 body sections each with a claim, a proof and a takeaway plus a re-hook every 60-90 seconds, [PAYOFF], one [CTA] after the first real value, [OUTRO] in two lines. Short sentences, one idea per line, spoken language, no markdown, no emoji. Visual cues as [B-ROLL: …] on their own line.";
                    StringBuilder g = AbstractC8232w42.g("PLAYBOOK — follow this exactly:\n", str4, "\n\n");
                    g.append(dp1.a());
                    g.append("WORKING TITLE: ");
                    g.append(str);
                    g.append('\n');
                    if (!list.isEmpty()) {
                        g.append("\nOUTLINE to follow:\n");
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            String str5 = (String) it.next();
                            g.append("- ");
                            g.append(str5);
                            g.append('\n');
                        }
                    }
                    if (!AbstractC2396Xa2.p(str2)) {
                        g.append("\nRESEARCHED FACTS — use ONLY these for any number, date, price or claim, and do not invent others:\n");
                        g.append(str2);
                        g.append('\n');
                    }
                    g.append("\nWrite the full script now. Output ONLY the script text.");
                    String sb = g.toString();
                    fp1.S = 1;
                    obj2 = C9114zb2.q(this.b, "You write YouTube scripts that a creator reads out loud to camera. Follow the PLAYBOOK you are given exactly — it is the house style and it wins over your own habits. Hit the word target within 15%. Write in the requested language (Hinglish means Roman-script Hindi mixed with English, the way people actually talk — keep technical terms in English). Output ONLY the script itself: no preamble, no explanation, no markdown formatting, no emoji. Section cues in square brackets on their own line.", sb, fp1);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj2);
                }
                str3 = (String) obj2;
                if (str3 != null || (obj = AbstractC1564Pa2.s0(str3).toString()) == null || AbstractC2396Xa2.p(obj)) {
                    return null;
                }
                return obj;
            }
        }
        fp1 = new FP1(this, cs);
        Object obj22 = fp1.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = fp1.S;
        if (i != 0) {
        }
        str3 = (String) obj22;
        return str3 != null ? null : null;
    }

    public final boolean e() {
        F82 f82 = this.j;
        return f82 != null && f82.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fb A[LOOP:2: B:46:0x00f7->B:48:0x00fb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(DP1 dp1, CS cs) {
        JP1 jp1;
        int i;
        String str;
        JSONObject jSONObject;
        List list;
        List list2;
        String optString;
        JSONArray optJSONArray;
        C8954yy0 it;
        Iterator it2;
        JSONArray optJSONArray2;
        String c;
        int K;
        int P;
        if (cs instanceof JP1) {
            jp1 = (JP1) cs;
            int i2 = jp1.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jp1.S = i2 - Integer.MIN_VALUE;
                Object obj = jp1.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = jp1.S;
                if (i != 0) {
                    LX2.c(obj);
                    String concat = dp1.a().concat("\nPlan this video. Reply with ONLY the JSON object.");
                    jp1.S = 1;
                    obj = C9114zb2.q(this.b, "You plan YouTube videos. Given a brief, return a JSON object with EXACTLY these keys:\n  \"title\": a working title under 60 characters\n  \"research\": true ONLY if the video needs facts the writer cannot know — current prices, specs, dates, news, statistics, product comparisons. false for opinion, personal stories, routines, tutorials about well-known things.\n  \"queries\": up to 3 short INDEPENDENT English web searches (empty array when research is false)\n  \"outline\": 4-7 sections in order, each 'LABEL — what it covers'. Start with HOOK and end with OUTRO.\nReply with ONLY the JSON object, no prose, no markdown.", concat, jp1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                str = (String) obj;
                if (str != null && (c = OZ2.c(str)) != null) {
                    K = AbstractC1564Pa2.K(c, '{', 0, false, 6);
                    P = AbstractC1564Pa2.P(c, '}', 0, 6);
                    if (K >= 0 && P > K) {
                        try {
                            jSONObject = new JSONObject(c.substring(K, P + 1));
                        } catch (Exception unused) {
                        }
                        list = H30.N;
                        if (jSONObject != null || (optJSONArray2 = jSONObject.optJSONArray("outline")) == null) {
                            list2 = list;
                        } else {
                            C9204zy0 v = BU2.v(0, optJSONArray2.length());
                            ArrayList arrayList = new ArrayList(UK.t(v, 10));
                            C8954yy0 it3 = v.iterator();
                            while (it3.P) {
                                arrayList.add(optJSONArray2.optString(it3.a()));
                            }
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it4 = arrayList.iterator();
                            while (it4.hasNext()) {
                                Object next = it4.next();
                                if (!AbstractC2396Xa2.p((String) next)) {
                                    arrayList2.add(next);
                                }
                            }
                            list2 = SK.l0(arrayList2, 8);
                        }
                        if (jSONObject != null && jSONObject.optBoolean("research", false) && (optJSONArray = jSONObject.optJSONArray("queries")) != null) {
                            C9204zy0 v2 = BU2.v(0, optJSONArray.length());
                            ArrayList arrayList3 = new ArrayList(UK.t(v2, 10));
                            it = v2.iterator();
                            while (it.P) {
                                arrayList3.add(AbstractC1564Pa2.s0(optJSONArray.optString(it.a())).toString());
                            }
                            ArrayList arrayList4 = new ArrayList();
                            it2 = arrayList3.iterator();
                            while (it2.hasNext()) {
                                Object next2 = it2.next();
                                if (((String) next2).length() > 4) {
                                    arrayList4.add(next2);
                                }
                            }
                            list = SK.l0(arrayList4, 3);
                        }
                        optString = jSONObject != null ? jSONObject.optString("title") : null;
                        if (optString == null) {
                            optString = "";
                        }
                        return new EP1(AbstractC1564Pa2.s0(optString).toString(), list2, list);
                    }
                }
                jSONObject = null;
                list = H30.N;
                if (jSONObject != null) {
                }
                list2 = list;
                if (jSONObject != null) {
                    C9204zy0 v22 = BU2.v(0, optJSONArray.length());
                    ArrayList arrayList32 = new ArrayList(UK.t(v22, 10));
                    it = v22.iterator();
                    while (it.P) {
                    }
                    ArrayList arrayList42 = new ArrayList();
                    it2 = arrayList32.iterator();
                    while (it2.hasNext()) {
                    }
                    list = SK.l0(arrayList42, 3);
                }
                if (jSONObject != null) {
                }
                if (optString == null) {
                }
                return new EP1(AbstractC1564Pa2.s0(optString).toString(), list2, list);
            }
        }
        jp1 = new JP1(this, cs);
        Object obj2 = jp1.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = jp1.S;
        if (i != 0) {
        }
        str = (String) obj2;
        if (str != null) {
            K = AbstractC1564Pa2.K(c, '{', 0, false, 6);
            P = AbstractC1564Pa2.P(c, '}', 0, 6);
            if (K >= 0) {
                jSONObject = new JSONObject(c.substring(K, P + 1));
                list = H30.N;
                if (jSONObject != null) {
                }
                list2 = list;
                if (jSONObject != null) {
                }
                if (jSONObject != null) {
                }
                if (optString == null) {
                }
                return new EP1(AbstractC1564Pa2.s0(optString).toString(), list2, list);
            }
        }
        jSONObject = null;
        list = H30.N;
        if (jSONObject != null) {
        }
        list2 = list;
        if (jSONObject != null) {
        }
        if (jSONObject != null) {
        }
        if (optString == null) {
        }
        return new EP1(AbstractC1564Pa2.s0(optString).toString(), list2, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(DP1 dp1, String str, CS cs) {
        KP1 kp1;
        int i;
        String str2;
        String obj;
        if (cs instanceof KP1) {
            kp1 = (KP1) cs;
            int i2 = kp1.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kp1.S = i2 - Integer.MIN_VALUE;
                Object obj2 = kp1.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = kp1.S;
                if (i != 0) {
                    LX2.c(obj2);
                    String g = AbstractC6454oy.g(AbstractC5894mj.q("LANGUAGE: ", BU2.l(dp1.c, 1, 30) * 140, dp1.e, "\nTARGET: ~", " spoken words\n\nSCRIPT:\n"), str, "\n\nReturn ONLY the cleaned script.");
                    kp1.S = 1;
                    obj2 = C9114zb2.q(this.b, "You are a script editor preparing text to be READ ALOUD on camera. Do not add, remove or change any fact, claim or number. Do not change the language. Only: (1) split any sentence longer than about 20 words, (2) make sure the very first line is the hook and grabs attention in five seconds — no 'hello guys welcome back', (3) strip every markdown marker, emoji and bullet character, (4) write numbers the way they are spoken, (5) keep the square-bracket cues ([HOOK], [PAUSE], [B-ROLL: …]) on their own lines, (6) keep one idea per line. Output ONLY the cleaned script.", g, kp1);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj2);
                }
                str2 = (String) obj2;
                if (str2 != null || (obj = AbstractC1564Pa2.s0(str2).toString()) == null || AbstractC2396Xa2.p(obj)) {
                    return null;
                }
                return obj;
            }
        }
        kp1 = new KP1(this, cs);
        Object obj22 = kp1.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = kp1.S;
        if (i != 0) {
        }
        str2 = (String) obj22;
        return str2 != null ? null : null;
    }
}
