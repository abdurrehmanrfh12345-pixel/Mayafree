package defpackage;

import android.content.Context;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: pk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6649pk0 implements InterfaceC6659pm2 {
    public static final List g = TK.m("password", "passwd", "\"otp\"", "api_key", "apikey", "secret", "\"pin\"", "cvv", "token");
    public final C5843mW0 a;
    public final Context b;
    public final C0021Ae2 c = new C0021Ae2(new C4397gk0(this, 0));
    public final C0021Ae2 d = new C0021Ae2(new C4397gk0(this, 1));
    public final ArrayList e;
    public final C0021Ae2 f;

    public C6649pk0(C5843mW0 c5843mW0, Context context) {
        this.a = c5843mW0;
        this.b = context;
        List m = TK.m(C0573Fm2.a("kpi_log"), C0573Fm2.a("generate_n8n_workflow"), C0573Fm2.a("send_webhook"));
        ArrayList arrayList = new ArrayList(UK.t(m, 10));
        Iterator it = m.iterator();
        while (it.hasNext()) {
            arrayList.add(((JSONObject) it.next()).getString("name"));
        }
        this.e = arrayList;
        this.f = new C0021Ae2(C1378Ng0.Z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x005d, code lost:
    
        if (r3 == null) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String h(VC0 vc0, List list, C1727Qp1 c1727Qp1) {
        String str;
        String str2;
        List list2 = RC0.a;
        String a = RC0.a(((Number) c1727Qp1.N).longValue(), ((Number) c1727Qp1.O).longValue());
        XC0 xc0 = XC0.V;
        Map map = vc0.c;
        String e = WC0.e((Double) map.get(xc0));
        String d = WC0.d((Double) map.get(XC0.X));
        String d2 = WC0.d(vc0.d);
        Double d3 = vc0.f;
        if (d3 != null) {
            str = String.format(Locale.ENGLISH, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d3.doubleValue() * 100)}, 1)).concat("%");
        }
        str = "data nahi";
        String R = SK.R(vc0.h, ", ", null, null, null, 62);
        if (AbstractC2396Xa2.p(R)) {
            R = "-";
        }
        String h = WC0.h(vc0);
        if (h == null || (str2 = h.concat(" ")) == null) {
            str2 = "";
        }
        String concat = list.isEmpty() ? "Koi alert nahi." : "Alerts: ".concat(SK.R(list, " ", null, null, C0551Fh0.b0, 30));
        StringBuilder h2 = AbstractC8232w42.h(a, ": leads ", e, ", spend ", d);
        AbstractC3637di0.o(h2, ", cost per lead ", d2, ", conversion rate ", str);
        h2.append(". Source: ");
        h2.append((Object) R);
        h2.append(". ");
        h2.append(str2);
        return AbstractC6454oy.g(h2, concat, " 'data nahi' ka matlab wo number bataya hi nahi gaya - 0 mat samajhna.");
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.e;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("kpi_log"), C0573Fm2.a("generate_n8n_workflow"), C0573Fm2.a("send_webhook"));
    }

    @Override // defpackage.InterfaceC6659pm2
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        int hashCode = str.hashCode();
        if (hashCode != -514981847) {
            if (hashCode != -355048256) {
                if (hashCode == -83204092 && str.equals("generate_n8n_workflow")) {
                    return g(jSONObject, cs);
                }
            } else if (str.equals("send_webhook")) {
                return j(jSONObject, cs);
            }
        } else if (str.equals("kpi_log")) {
            return f(jSONObject, cs);
        }
        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
    }

    public final C4265gD0 d() {
        return (C4265gD0) this.d.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0274, code lost:
    
        r9 = r44;
        r6 = r36;
        r44 = r11;
        r12 = r33;
        r15 = r39;
        r4 = r40;
        r7 = r47;
        r11 = r45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00ad  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0245 -> B:11:0x0251). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(JSONObject jSONObject, C8683xt c8683xt, long j, CS cs) {
        C4648hk0 c4648hk0;
        int i;
        C1727Qp1 c;
        String str;
        C8683xt c8683xt2;
        Object h;
        C6649pk0 c6649pk0;
        MC0 mc0;
        String str2;
        Object obj;
        Iterator it;
        LinkedHashSet linkedHashSet;
        String str3;
        int i2;
        String str4;
        String str5;
        String str6;
        String g2;
        JSONObject jSONObject2 = jSONObject;
        long j2 = j;
        if (cs instanceof C4648hk0) {
            c4648hk0 = (C4648hk0) cs;
            int i3 = c4648hk0.d0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c4648hk0.d0 = i3 - Integer.MIN_VALUE;
                Object obj2 = c4648hk0.b0;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4648hk0.d0;
                String str7 = "_reason";
                String str8 = "needs_input";
                String str9 = "message";
                String str10 = "success";
                if (i != 0) {
                    String h2 = AT0.h(obj2, jSONObject2, "csv");
                    if (h2.length() < 10) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "CSV ka text nahi mila. Export ka text bhejo - run_tool me text_arg='csv' aur text ke saath (multi-line isi tareeke se aata hai).", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    List list = RC0.a;
                    c = RC0.c(j2, jSONObject2.optString("period"));
                    RV rv = AbstractC7349sY.a;
                    str = "";
                    C4898ik0 c4898ik0 = new C4898ik0(h2, c, null);
                    c4648hk0.Q = this;
                    c4648hk0.R = jSONObject2;
                    c8683xt2 = c8683xt;
                    c4648hk0.S = c8683xt2;
                    c4648hk0.T = c;
                    c4648hk0.Z = j2;
                    c4648hk0.d0 = 1;
                    h = KX2.h(rv, c4898ik0, c4648hk0);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6649pk0 = this;
                } else if (i == 1) {
                    long j3 = c4648hk0.Z;
                    C1727Qp1 c1727Qp1 = (C1727Qp1) c4648hk0.T;
                    C8683xt c8683xt3 = (C8683xt) c4648hk0.S;
                    JSONObject jSONObject3 = (JSONObject) c4648hk0.R;
                    c6649pk0 = c4648hk0.Q;
                    LX2.c(obj2);
                    str = "";
                    c = c1727Qp1;
                    j2 = j3;
                    jSONObject2 = jSONObject3;
                    h = obj2;
                    c8683xt2 = c8683xt3;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i4 = c4648hk0.a0;
                    long j4 = c4648hk0.Z;
                    NC0 nc0 = c4648hk0.Y;
                    Iterator it2 = c4648hk0.X;
                    LinkedHashSet linkedHashSet2 = c4648hk0.W;
                    SG1 sg1 = c4648hk0.V;
                    String str11 = c4648hk0.U;
                    String str12 = (String) c4648hk0.T;
                    MC0 mc02 = (MC0) c4648hk0.S;
                    C8683xt c8683xt4 = (C8683xt) c4648hk0.R;
                    C6649pk0 c6649pk02 = c4648hk0.Q;
                    LX2.c(obj2);
                    str5 = str11;
                    String str13 = "_reason";
                    String str14 = "needs_input";
                    String str15 = "message";
                    String str16 = "success";
                    c8683xt2 = c8683xt4;
                    int i5 = 1;
                    long j5 = j4;
                    NC0 nc02 = nc0;
                    str3 = ".";
                    SG1 sg12 = sg1;
                    String str17 = str12;
                    EnumC7579tT enumC7579tT2 = enumC7579tT;
                    LinkedHashSet linkedHashSet3 = linkedHashSet2;
                    mc0 = mc02;
                    C6649pk0 c6649pk03 = c6649pk02;
                    str = "";
                    int i6 = i4;
                    Iterator it3 = it2;
                    int i7 = i6 + i5;
                    List list2 = RC0.a;
                    LinkedHashSet linkedHashSet4 = linkedHashSet3;
                    linkedHashSet4.add(RC0.a(nc02.c, nc02.d));
                    str5 = str5;
                    i2 = i7;
                    c6649pk0 = c6649pk03;
                    enumC7579tT = enumC7579tT2;
                    it = it3;
                    str7 = str13;
                    str10 = str16;
                    linkedHashSet = linkedHashSet4;
                    str4 = str17;
                    obj = sg12;
                    j2 = j5;
                    str8 = str14;
                    str9 = str15;
                    if (!it.hasNext()) {
                        str13 = str7;
                        nc02 = (NC0) it.next();
                        List list3 = RC0.a;
                        str14 = str8;
                        str15 = str9;
                        int i8 = i2;
                        LinkedHashSet linkedHashSet5 = linkedHashSet;
                        EnumC7579tT enumC7579tT3 = enumC7579tT;
                        SG1 sg13 = obj;
                        AbstractC7602tY2 e = RC0.e(nc02.a, new Double(nc02.b), str4, nc02.c, nc02.d, j2);
                        if (e.equals(PC0.a)) {
                            C4265gD0 d = c6649pk0.d();
                            str16 = str10;
                            C8683xt c8683xt5 = c8683xt2;
                            SC0 sc0 = new SC0(c8683xt2.a, nc02.a, nc02.b, str5, nc02.c, nc02.d, str4);
                            c4648hk0 = c4648hk0;
                            c4648hk0.Q = c6649pk0;
                            c4648hk0.R = c8683xt5;
                            c4648hk0.S = mc0;
                            c4648hk0.T = str4;
                            c4648hk0.U = str5;
                            c4648hk0.V = sg13;
                            c4648hk0.W = linkedHashSet5;
                            it3 = it;
                            c4648hk0.X = it3;
                            c4648hk0.Y = nc02;
                            j5 = j2;
                            c4648hk0.Z = j5;
                            c4648hk0.a0 = i8;
                            c4648hk0.d0 = 2;
                            d.getClass();
                            C6649pk0 c6649pk04 = c6649pk0;
                            Object h3 = KX2.h(AbstractC7349sY.b, new ZC0(d, sc0, null), c4648hk0);
                            enumC7579tT2 = enumC7579tT3;
                            if (h3 == enumC7579tT2) {
                                return enumC7579tT2;
                            }
                            c6649pk03 = c6649pk04;
                            c8683xt2 = c8683xt5;
                            i5 = 1;
                            str17 = str4;
                            i6 = i8;
                            linkedHashSet3 = linkedHashSet5;
                            sg12 = sg13;
                            int i72 = i6 + i5;
                            List list22 = RC0.a;
                            LinkedHashSet linkedHashSet42 = linkedHashSet3;
                            linkedHashSet42.add(RC0.a(nc02.c, nc02.d));
                            str5 = str5;
                            i2 = i72;
                            c6649pk0 = c6649pk03;
                            enumC7579tT = enumC7579tT2;
                            it = it3;
                            str7 = str13;
                            str10 = str16;
                            linkedHashSet = linkedHashSet42;
                            str4 = str17;
                            obj = sg12;
                            j2 = j5;
                            str8 = str14;
                            str9 = str15;
                            if (!it.hasNext()) {
                                SG1 sg14 = obj;
                                LinkedHashSet linkedHashSet6 = linkedHashSet;
                                String str18 = str7;
                                String str19 = str8;
                                String str20 = str9;
                                String str21 = str10;
                                if (i2 == 0) {
                                    JSONObject s2 = AbstractC8195vw.s(str21, str20, AbstractC5894mj.i("Columns pehchan liye par ek bhi entry record nahi hui (", sg14.N, " rows refuse hui - aage ki date ya galat value). Kuch bhi save nahi kiya."), false);
                                    if (!AbstractC2396Xa2.p(str19)) {
                                        s2.put(str18, str19);
                                    }
                                    return s2;
                                }
                                StringBuilder sb = new StringBuilder();
                                int i9 = sg14.N;
                                if (i9 > 0) {
                                    AbstractC8232w42.m(" ", i9, " rows refuse kar di (aage ki date ya galat value).", sb);
                                }
                                int i10 = mc0.d;
                                if (i10 > 0) {
                                    AbstractC8232w42.m(" ", i10, " lines padhi nahi ja saki.", sb);
                                }
                                int i11 = mc0.e;
                                if (i11 > 0) {
                                    AbstractC8232w42.m(" ", i11, " cells number nahi the - unhe chhod diya, andaaza nahi lagaya.", sb);
                                }
                                if (mc0.g) {
                                    sb.append(" File badi thi - pehli 400 lines tak hi padha.");
                                }
                                String sb2 = sb.toString();
                                String R = SK.R(SK.l0(linkedHashSet6, 3), ", ", null, null, null, 62);
                                String str22 = linkedHashSet6.size() > 3 ? " aur baaki" : str;
                                String R2 = SK.R(mc0.b, "; ", null, null, null, 62);
                                List list4 = mc0.c;
                                if (list4.isEmpty()) {
                                    g2 = str;
                                    str6 = str3;
                                } else {
                                    str6 = str3;
                                    g2 = AbstractC1815Rl1.g(" Chhode: ", SK.R(SK.l0(list4, 5), ", ", null, null, null, 62), str6);
                                }
                                StringBuilder l = AbstractC8195vw.l("CSV se ", i2, " entries record ho gayi (source: ", str4, ", channel: ");
                                AbstractC3637di0.o(l, str5, ", period: ", R, str22);
                                AbstractC3637di0.o(l, "). Columns padhe: ", R2, str6, g2);
                                return AbstractC8195vw.s(str21, str20, AbstractC6454oy.g(l, sb2, " 'Marketing ka hisaab dikhao' bolo to dashboard dekh lo."), true);
                            }
                        } else {
                            Iterator it4 = it;
                            i2 = i8;
                            j5 = j2;
                            C8683xt c8683xt6 = c8683xt2;
                            C6649pk0 c6649pk05 = c6649pk0;
                            String str23 = str10;
                            if (e instanceof QC0) {
                                sg13.N++;
                            }
                            c6649pk0 = c6649pk05;
                            enumC7579tT = enumC7579tT3;
                            it = it4;
                            str7 = str13;
                            str10 = str23;
                            c8683xt2 = c8683xt6;
                            obj = sg13;
                            linkedHashSet = linkedHashSet5;
                            j2 = j5;
                            str8 = str14;
                            str9 = str15;
                            if (!it.hasNext()) {
                            }
                        }
                    }
                }
                mc0 = (MC0) h;
                if (mc0.h.length() == 0) {
                    List list5 = mc0.a;
                    if (!list5.isEmpty()) {
                        if (!list5.isEmpty()) {
                            Iterator it5 = list5.iterator();
                            while (true) {
                                if (!it5.hasNext()) {
                                    break;
                                }
                                if (!((NC0) it5.next()).e) {
                                    if (c == null) {
                                        JSONObject s3 = AbstractC8195vw.s("success", "message", "File me date column nahi mila (ya format 2026-09-18 jaisa nahi tha), to ye numbers kis period ke hain? period bata ke dobara bhejo - 'pichhle hafte', 'is mahine'.", false);
                                        if (!AbstractC2396Xa2.p("needs_input")) {
                                            s3.put("_reason", "needs_input");
                                        }
                                        return s3;
                                    }
                                }
                            }
                        }
                        Map map = OC0.a;
                        String p0 = AbstractC1564Pa2.p0(60, "CSV import: " + mc0.f);
                        String p02 = AbstractC1564Pa2.p0(30, PX2.c(jSONObject2.optString("channel")).toLowerCase(Locale.ROOT));
                        if (p02.length() == 0) {
                            p02 = "other";
                        }
                        obj = new Object();
                        LinkedHashSet linkedHashSet7 = new LinkedHashSet();
                        it = list5.iterator();
                        linkedHashSet = linkedHashSet7;
                        str3 = ".";
                        i2 = 0;
                        String str24 = p02;
                        str4 = p0;
                        str5 = str24;
                        if (!it.hasNext()) {
                        }
                    }
                }
                str2 = mc0.h;
                if (AbstractC2396Xa2.p(str2)) {
                    str2 = "CSV se koi number nahi padha ja saka.";
                }
                List list6 = mc0.c;
                JSONObject s4 = AbstractC8195vw.s("success", "message", ((Object) str2) + (!list6.isEmpty() ? str : AbstractC1815Rl1.g(" File me ye columns the: ", SK.R(SK.l0(list6, 8), ", ", null, null, null, 62), ".")), false);
                if (!AbstractC2396Xa2.p("needs_input")) {
                    s4.put("_reason", "needs_input");
                }
                return s4;
            }
        }
        c4648hk0 = new C4648hk0(this, cs);
        Object obj22 = c4648hk0.b0;
        EnumC7579tT enumC7579tT4 = EnumC7579tT.N;
        i = c4648hk0.d0;
        String str72 = "_reason";
        String str82 = "needs_input";
        String str92 = "message";
        String str102 = "success";
        if (i != 0) {
        }
        mc0 = (MC0) h;
        if (mc0.h.length() == 0) {
        }
        str2 = mc0.h;
        if (AbstractC2396Xa2.p(str2)) {
        }
        List list62 = mc0.c;
        if (!list62.isEmpty()) {
        }
        JSONObject s42 = AbstractC8195vw.s("success", "message", ((Object) str2) + (!list62.isEmpty() ? str : AbstractC1815Rl1.g(" File me ye columns the: ", SK.R(SK.l0(list62, 8), ", ", null, null, null, 62), ".")), false);
        if (!AbstractC2396Xa2.p("needs_input")) {
        }
        return s42;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0166, code lost:
    
        if (r1.equals("csv_import") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0169, code lost:
    
        r8 = r1;
        r10 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0727, code lost:
    
        r10.Q = null;
        r10.R = null;
        r10.e0 = 3;
        r1 = r24.e(r15, r8, r3, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0739, code lost:
    
        if (r1 != r2) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x073b, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0187, code lost:
    
        if (r1.equals("show") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x018a, code lost:
    
        r0 = r1;
        r12 = r3;
        r10 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x074f, code lost:
    
        r1 = r15.optString("period");
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0757, code lost:
    
        if (defpackage.AbstractC2396Xa2.p(r1) == false) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0759, code lost:
    
        r1 = "is mahine";
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x075b, code lost:
    
        r10.Q = null;
        r10.R = null;
        r10.e0 = 4;
        r1 = r24.i(r0, r1, r12, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x076d, code lost:
    
        if (r1 != r2) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x076f, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0197, code lost:
    
        if (r1.equals("goal") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x01df, code lost:
    
        r0 = defpackage.PX2.d(r15.optString("numbers"));
        r1 = new java.util.ArrayList();
        r15 = r0.iterator();
        r8 = r8;
        r3 = r24;
        r0 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x01a2, code lost:
    
        if (r1.equals("log") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x033f, code lost:
    
        r0 = defpackage.PX2.d(r15.optString("numbers"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x034b, code lost:
    
        if (r0.isEmpty() == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x034d, code lost:
    
        r0 = defpackage.AbstractC8195vw.s("success", "message", "Kaun se numbers? Jaise 'spend=3000; leads=12'.", false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0358, code lost:
    
        if (defpackage.AbstractC2396Xa2.p("needs_input") == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x035b, code lost:
    
        r0.put("_reason", "needs_input");
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x035e, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x035f, code lost:
    
        r5 = defpackage.RC0.a;
        r5 = defpackage.RC0.c(r3, r15.optString("period"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0369, code lost:
    
        if (r5 != null) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x036b, code lost:
    
        r0 = defpackage.AbstractC8195vw.s("success", "message", "Ye numbers kis period ke hain - is hafte, pichhle hafte, is mahine? Pucho, andaaze se mat maano.", false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0376, code lost:
    
        if (defpackage.AbstractC2396Xa2.p("needs_input") == false) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0379, code lost:
    
        r0.put("_reason", "needs_input");
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x037c, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x037d, code lost:
    
        r1 = defpackage.AbstractC1564Pa2.p0(60, defpackage.PX2.c(r15.optString("source")));
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0391, code lost:
    
        if (r1.length() != 0) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0393, code lost:
    
        r0 = defpackage.AbstractC8195vw.s("success", "message", "Ye numbers kahan se dekhe - Meta Ads Manager, Google Analytics, ya khud gine? Source ke bina main record nahi karti.", false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x039e, code lost:
    
        if (defpackage.AbstractC2396Xa2.p("needs_input") == false) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x03a1, code lost:
    
        r0.put("_reason", "needs_input");
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x03a4, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x03a5, code lost:
    
        r8 = defpackage.AbstractC1564Pa2.p0(30, defpackage.PX2.c(r15.optString("channel")).toLowerCase(r21));
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x03bf, code lost:
    
        if (r8.length() != 0) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x03c1, code lost:
    
        r8 = "other";
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x03c3, code lost:
    
        r15 = new java.util.ArrayList();
        r31 = r3;
        r33 = "";
        r34 = "_reason";
        r6 = new java.util.ArrayList();
        r14 = r8;
        r4 = r1;
        r3 = r0.iterator();
        r0 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x01ab, code lost:
    
        if (r1.equals("csv") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x01b6, code lost:
    
        if (r1.equals("add") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x01bd, code lost:
    
        if (r1.equals("") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x01db, code lost:
    
        if (r1.equals("target") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x033b, code lost:
    
        if (r1.equals("record") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x05ea, code lost:
    
        if (r1.equals("dashboard") == false) goto L226;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x05fb, code lost:
    
        if (r1.equals("delete_last") == false) goto L226;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x0723, code lost:
    
        if (r1.equals("import") == false) goto L226;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x074c, code lost:
    
        if (r1.equals("summary") == false) goto L226;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:134:0x0157. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0036. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:119:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x078b  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x07ca  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x07ce  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0638  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0039  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x02df -> B:55:0x02d9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x0270 -> B:49:0x0275). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:93:0x0495 -> B:82:0x049e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(JSONObject jSONObject, CS cs) {
        C5148jk0 c5148jk0;
        int i;
        JSONObject jSONObject2;
        C6649pk0 c6649pk0;
        C8683xt c8683xt;
        C0589Fq2 c0589Fq2;
        String str;
        String str2;
        CharSequence charSequence;
        String str3;
        Object obj;
        String str4;
        String str5;
        String str6;
        String str7;
        Locale locale;
        C5148jk0 c5148jk02;
        C6649pk0 c6649pk02;
        String str8;
        String str9;
        String format;
        Double a;
        Iterator it;
        Object next;
        C5148jk0 c5148jk03;
        SC0 sc0;
        SC0 sc02;
        if (cs instanceof C5148jk0) {
            c5148jk0 = (C5148jk0) cs;
            int i2 = c5148jk0.e0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5148jk0.e0 = i2 - Integer.MIN_VALUE;
                C5148jk0 c5148jk04 = c5148jk0;
                Object obj2 = c5148jk04.c0;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5148jk04.e0;
                C0589Fq2 c0589Fq22 = C0589Fq2.a;
                String str10 = " ";
                String str11 = "%,.1f";
                String str12 = "%,d";
                String str13 = "needs_input";
                String str14 = "_reason";
                String str15 = "message";
                String str16 = "success";
                switch (i) {
                    case 0:
                        LX2.c(obj2);
                        C1221Lt c1221Lt = (C1221Lt) this.c.getValue();
                        c5148jk04.Q = this;
                        jSONObject2 = jSONObject;
                        c5148jk04.R = jSONObject2;
                        c5148jk04.e0 = 1;
                        obj2 = c1221Lt.a(c5148jk04);
                        if (obj2 != enumC7579tT) {
                            c6649pk0 = this;
                            JSONObject jSONObject3 = jSONObject2;
                            c8683xt = (C8683xt) obj2;
                            if (c8683xt == null) {
                                c0589Fq2 = c0589Fq22;
                                long currentTimeMillis = System.currentTimeMillis();
                                String k = AbstractC8195vw.k("action", jSONObject3);
                                Locale locale2 = Locale.ROOT;
                                String lowerCase = k.toLowerCase(locale2);
                                C6649pk0 c6649pk03 = c6649pk0;
                                switch (lowerCase.hashCode()) {
                                    case -2093181347:
                                        str = "message";
                                        str2 = "success";
                                        charSequence = "needs_input";
                                        str3 = "_reason";
                                        obj = "weekly_on";
                                        if (lowerCase.equals(obj)) {
                                            str4 = "action";
                                            boolean equals = AbstractC1564Pa2.s0(jSONObject3.optString(str4)).toString().toLowerCase(locale2).equals(obj);
                                            c6649pk03.b.getApplicationContext().getSharedPreferences("maya_marketing", 0).edit().putBoolean("weekly_summary", equals).apply();
                                            AS as = AbstractC9072zR0.a;
                                            AbstractC9072zR0.a(c6649pk03.b);
                                            return AbstractC8195vw.s(str2, str, !equals ? "Theek hai - har Monday subah 9 baje pichhle hafte ke numbers ka notification bhejungi (jo tumne bataye honge unhi se)." : "Weekly numbers ka notification band kar diya.", true);
                                        }
                                        JSONObject s = AbstractC8195vw.s(str2, str, "action samajh nahi aaya - add, show, goal ya delete_last.", false);
                                        if (!AbstractC2396Xa2.p(charSequence)) {
                                            return s;
                                        }
                                        s.put(str3, charSequence);
                                        return s;
                                    case -1857640538:
                                        C8683xt c8683xt2 = c8683xt;
                                        str = "message";
                                        str2 = "success";
                                        charSequence = "needs_input";
                                        str3 = "_reason";
                                        C5148jk0 c5148jk05 = c5148jk04;
                                        long j = currentTimeMillis;
                                        break;
                                    case -1184795739:
                                        C8683xt c8683xt3 = c8683xt;
                                        str = "message";
                                        str2 = "success";
                                        charSequence = "needs_input";
                                        str3 = "_reason";
                                        C5148jk0 c5148jk06 = c5148jk04;
                                        break;
                                    case -1122068310:
                                        str5 = " ";
                                        str = "message";
                                        charSequence = "needs_input";
                                        str3 = "_reason";
                                        str6 = "%,.1f";
                                        str2 = "success";
                                        str7 = "%,d";
                                        break;
                                    case -1047860588:
                                        str = "message";
                                        str2 = "success";
                                        charSequence = "needs_input";
                                        str3 = "_reason";
                                        break;
                                    case -934908847:
                                        locale = locale2;
                                        break;
                                    case -880905839:
                                        break;
                                    case -464112463:
                                        if (lowerCase.equals("weekly_off")) {
                                            str = "message";
                                            str2 = "success";
                                            str4 = "action";
                                            locale2 = locale2;
                                            obj = "weekly_on";
                                            boolean equals2 = AbstractC1564Pa2.s0(jSONObject3.optString(str4)).toString().toLowerCase(locale2).equals(obj);
                                            c6649pk03.b.getApplicationContext().getSharedPreferences("maya_marketing", 0).edit().putBoolean("weekly_summary", equals2).apply();
                                            AS as2 = AbstractC9072zR0.a;
                                            AbstractC9072zR0.a(c6649pk03.b);
                                            return AbstractC8195vw.s(str2, str, !equals2 ? "Theek hai - har Monday subah 9 baje pichhle hafte ke numbers ka notification bhejungi (jo tumne bataye honge unhi se)." : "Weekly numbers ka notification band kar diya.", true);
                                        }
                                        str = "message";
                                        str2 = "success";
                                        charSequence = "needs_input";
                                        str3 = "_reason";
                                        JSONObject s2 = AbstractC8195vw.s(str2, str, "action samajh nahi aaya - add, show, goal ya delete_last.", false);
                                        if (!AbstractC2396Xa2.p(charSequence)) {
                                        }
                                        break;
                                    case 0:
                                        break;
                                    case 96417:
                                        locale = locale2;
                                        break;
                                    case 98822:
                                        break;
                                    case 107332:
                                        locale = locale2;
                                        break;
                                    case 3178259:
                                        break;
                                    case 3529469:
                                        break;
                                    case 3594468:
                                        if (lowerCase.equals("undo")) {
                                            str5 = " ";
                                            str6 = "%,.1f";
                                            str = "message";
                                            str2 = "success";
                                            str3 = "_reason";
                                            str7 = "%,d";
                                            C4265gD0 d = c6649pk03.d();
                                            c5148jk02 = c5148jk04;
                                            c5148jk02.Q = c6649pk03;
                                            c5148jk02.R = null;
                                            c5148jk02.e0 = 6;
                                            d.getClass();
                                            obj2 = KX2.h(AbstractC7349sY.b, new C3513dD0(d, c8683xt.a, null), c5148jk02);
                                            if (obj2 == enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                            c6649pk02 = c6649pk03;
                                            it = ((Iterable) obj2).iterator();
                                            if (it.hasNext()) {
                                                c5148jk03 = c5148jk02;
                                                next = null;
                                            } else {
                                                next = it.next();
                                                if (it.hasNext()) {
                                                    long j2 = ((SC0) next).a;
                                                    while (true) {
                                                        Object next2 = it.next();
                                                        c5148jk03 = c5148jk02;
                                                        long j3 = ((SC0) next2).a;
                                                        if (j2 < j3) {
                                                            next = next2;
                                                            j2 = j3;
                                                        }
                                                        if (it.hasNext()) {
                                                            c5148jk02 = c5148jk03;
                                                        }
                                                    }
                                                } else {
                                                    c5148jk03 = c5148jk02;
                                                }
                                            }
                                            sc0 = (SC0) next;
                                            if (sc0 != null) {
                                                JSONObject s3 = AbstractC8195vw.s(str2, str, "Koi entry hai hi nahi.", false);
                                                if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                                    s3.put(str3, "nothing_to_do");
                                                }
                                                return s3;
                                            }
                                            C4265gD0 d2 = c6649pk02.d();
                                            C5148jk0 c5148jk07 = c5148jk03;
                                            c5148jk07.Q = sc0;
                                            c5148jk07.e0 = 7;
                                            d2.getClass();
                                            Object h = KX2.h(AbstractC7349sY.b, new C2761aD0(d2, sc0.a, null), c5148jk07);
                                            if ((h == enumC7579tT ? h : c0589Fq2) == enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                            sc02 = sc0;
                                            String str17 = sc02.c.O;
                                            Double d3 = new Double(sc02.d);
                                            String format2 = (TX2.a(d3, Math.floor(d3.doubleValue())) || d3.doubleValue() >= 1.0E12d) ? String.format(Locale.ENGLISH, str6, Arrays.copyOf(new Object[]{d3}, 1)) : String.format(Locale.ENGLISH, str7, Arrays.copyOf(new Object[]{Long.valueOf((long) d3.doubleValue())}, 1));
                                            List list = RC0.a;
                                            return AbstractC8195vw.s(str2, str, AbstractC6454oy.g(AbstractC8195vw.o("Aakhri entry hata di: ", str17, str5, format2, " ("), RC0.a(sc02.f, sc02.g), ")."), true);
                                        }
                                        str = "message";
                                        str2 = "success";
                                        charSequence = "needs_input";
                                        str3 = "_reason";
                                        JSONObject s22 = AbstractC8195vw.s(str2, str, "action samajh nahi aaya - add, show, goal ya delete_last.", false);
                                        if (!AbstractC2396Xa2.p(charSequence)) {
                                        }
                                        break;
                                    case 1338031102:
                                        break;
                                    default:
                                        str = "message";
                                        str2 = "success";
                                        charSequence = "needs_input";
                                        str3 = "_reason";
                                        JSONObject s222 = AbstractC8195vw.s(str2, str, "action samajh nahi aaya - add, show, goal ya delete_last.", false);
                                        if (!AbstractC2396Xa2.p(charSequence)) {
                                        }
                                        break;
                                }
                            } else {
                                JSONObject s4 = AbstractC8195vw.s("success", "message", "Abhi koi business profile saved nahi hai - pehle business_profile(action='new') se banao; numbers usi business ke saath jude rehte hain.", false);
                                if (!AbstractC2396Xa2.p("needs_input")) {
                                    s4.put("_reason", "needs_input");
                                }
                                return s4;
                            }
                        } else {
                            return enumC7579tT;
                        }
                    case 1:
                        jSONObject2 = (JSONObject) c5148jk04.R;
                        c6649pk0 = (C6649pk0) c5148jk04.Q;
                        LX2.c(obj2);
                        JSONObject jSONObject32 = jSONObject2;
                        c8683xt = (C8683xt) obj2;
                        if (c8683xt == null) {
                        }
                        break;
                    case 2:
                        long j4 = c5148jk04.a0;
                        Double d4 = c5148jk04.Z;
                        XC0 xc0 = c5148jk04.Y;
                        Iterator it2 = c5148jk04.X;
                        ArrayList arrayList = c5148jk04.W;
                        ArrayList arrayList2 = c5148jk04.V;
                        String str18 = (String) c5148jk04.U;
                        String str19 = (String) c5148jk04.T;
                        C1727Qp1 c1727Qp1 = (C1727Qp1) c5148jk04.S;
                        C8683xt c8683xt4 = (C8683xt) c5148jk04.R;
                        C6649pk0 c6649pk04 = (C6649pk0) c5148jk04.Q;
                        LX2.c(obj2);
                        C6649pk0 c6649pk05 = c6649pk04;
                        String str20 = "";
                        String str21 = " ";
                        String str22 = "%,.1f";
                        String str23 = "%,d";
                        String str24 = "message";
                        String str25 = "success";
                        String str26 = "needs_input";
                        String str27 = "_reason";
                        XC0 p = xc0;
                        Iterator it3 = it2;
                        long j5 = j4;
                        String p0 = str19;
                        ArrayList arrayList3 = arrayList2;
                        ArrayList arrayList4 = arrayList;
                        C5148jk0 c5148jk08 = c5148jk04;
                        String p02 = str18;
                        C8683xt c8683xt5 = c8683xt4;
                        String str28 = p.O;
                        if (d4 == null) {
                            format = "data nahi";
                            str9 = str22;
                            str8 = str23;
                        } else if (!TX2.a(d4, Math.floor(d4.doubleValue())) || d4.doubleValue() >= 1.0E12d) {
                            str8 = str23;
                            str9 = str22;
                            format = String.format(Locale.ENGLISH, str9, Arrays.copyOf(new Object[]{d4}, 1));
                        } else {
                            str8 = str23;
                            format = String.format(Locale.ENGLISH, str8, Arrays.copyOf(new Object[]{Long.valueOf((long) d4.doubleValue())}, 1));
                            str9 = str22;
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append(str28);
                        str10 = str21;
                        sb.append(str10);
                        sb.append(format);
                        arrayList3.add(sb.toString());
                        str12 = str8;
                        str11 = str9;
                        C1727Qp1 c = c1727Qp1;
                        str13 = str26;
                        str15 = str24;
                        str16 = str25;
                        while (it3.hasNext()) {
                            str26 = str13;
                            C1727Qp1 c1727Qp12 = (C1727Qp1) it3.next();
                            str24 = str15;
                            String str29 = (String) c1727Qp12.N;
                            String str30 = (String) c1727Qp12.O;
                            XC0.Q.getClass();
                            str25 = str16;
                            p = C2366Wt0.p(str29);
                            Double a2 = YC0.a(str30);
                            List list2 = RC0.a;
                            long longValue = ((Number) c.N).longValue();
                            Number number = (Number) c.O;
                            str21 = str10;
                            AbstractC7602tY2 e = RC0.e(p, a2, p0, longValue, number.longValue(), j5);
                            str22 = str11;
                            if (e.equals(PC0.a)) {
                                C4265gD0 d5 = c6649pk05.d();
                                Iterator it4 = it3;
                                str23 = str12;
                                SC0 sc03 = new SC0(c8683xt5.a, p, a2.doubleValue(), p02, ((Number) c.N).longValue(), number.longValue(), p0);
                                c5148jk08.Q = c6649pk05;
                                c5148jk08.R = c8683xt5;
                                c5148jk08.S = c;
                                c5148jk08.T = p0;
                                c5148jk08.U = p02;
                                c5148jk08.V = arrayList3;
                                c5148jk08.W = arrayList4;
                                c5148jk08.X = it4;
                                c5148jk08.Y = p;
                                c5148jk08.Z = a2;
                                long j6 = j5;
                                c5148jk08.a0 = j6;
                                c5148jk08.e0 = 2;
                                d5.getClass();
                                C6649pk0 c6649pk06 = c6649pk05;
                                enumC7579tT = enumC7579tT;
                                if (KX2.h(AbstractC7349sY.b, new ZC0(d5, sc03, null), c5148jk08) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c1727Qp1 = c;
                                j5 = j6;
                                d4 = a2;
                                c6649pk05 = c6649pk06;
                                it3 = it4;
                                String str282 = p.O;
                                if (d4 == null) {
                                }
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(str282);
                                str10 = str21;
                                sb2.append(str10);
                                sb2.append(format);
                                arrayList3.add(sb2.toString());
                                str12 = str8;
                                str11 = str9;
                                C1727Qp1 c2 = c1727Qp1;
                                str13 = str26;
                                str15 = str24;
                                str16 = str25;
                                while (it3.hasNext()) {
                                }
                            } else {
                                C6649pk0 c6649pk07 = c6649pk05;
                                Iterator it5 = it3;
                                String str31 = str12;
                                long j7 = j5;
                                if (e instanceof QC0) {
                                    arrayList4.add(str29);
                                }
                                str10 = str21;
                                j5 = j7;
                                str12 = str31;
                                str11 = str22;
                                c6649pk05 = c6649pk07;
                                str13 = str26;
                                str15 = str24;
                                str16 = str25;
                                it3 = it5;
                            }
                        }
                        String str32 = str15;
                        String str33 = str16;
                        String str34 = str13;
                        if (arrayList3.isEmpty()) {
                            JSONObject s5 = AbstractC8195vw.s(str33, str32, AbstractC1815Rl1.g("Koi number samajh nahi aaya (", SK.R(arrayList4, ", ", null, null, null, 62), "). Ek saaf number bolo - 3000, 3k, 1.5 lakh; range (10-12) ya percent main record nahi karti. Metrics: reach, impressions, engagement, sessions, leads, conversions, spend, revenue."), false);
                            if (!AbstractC2396Xa2.p(str34)) {
                                s5.put(str27, str34);
                            }
                            return s5;
                        }
                        List list3 = RC0.a;
                        String a3 = RC0.a(((Number) c2.N).longValue(), ((Number) c2.O).longValue());
                        String R = SK.R(arrayList3, ", ", null, null, null, 62);
                        String g2 = arrayList4.isEmpty() ? str20 : AbstractC1815Rl1.g(" Ye samajh nahi aaye, chhod diye: ", SK.R(arrayList4, ", ", null, null, null, 62), ".");
                        StringBuilder o = AbstractC8195vw.o("Record ho gaya (", p02, ", ", a3, ", source: ");
                        AbstractC3637di0.o(o, p0, "): ", R, ".");
                        o.append(g2);
                        return AbstractC8195vw.s(str33, str32, o.toString(), true);
                    case 3:
                        LX2.c(obj2);
                        return obj2;
                    case 4:
                        LX2.c(obj2);
                        return obj2;
                    case 5:
                        double d6 = c5148jk04.b0;
                        XC0 xc02 = (XC0) c5148jk04.U;
                        Iterator it6 = (Iterator) c5148jk04.T;
                        ArrayList arrayList5 = (ArrayList) c5148jk04.S;
                        C8683xt c8683xt6 = (C8683xt) c5148jk04.R;
                        C6649pk0 c6649pk08 = (C6649pk0) c5148jk04.Q;
                        LX2.c(obj2);
                        ArrayList arrayList6 = arrayList5;
                        String str35 = "message";
                        String str36 = "success";
                        String str37 = "needs_input";
                        String str38 = "_reason";
                        C8683xt c8683xt7 = c8683xt6;
                        c0589Fq2 = c0589Fq22;
                        C6649pk0 c6649pk09 = c6649pk08;
                        XC0 xc03 = xc02;
                        String str39 = xc03.O;
                        Double d7 = new Double(d6);
                        arrayList6.add(str39 + " " + ((TX2.a(d7, Math.floor(d7.doubleValue())) || d7.doubleValue() >= 1.0E12d) ? String.format(Locale.ENGLISH, "%,.1f", Arrays.copyOf(new Object[]{d7}, 1)) : String.format(Locale.ENGLISH, "%,d", Arrays.copyOf(new Object[]{Long.valueOf((long) d7.doubleValue())}, 1))));
                        C6649pk0 c6649pk010 = c6649pk09;
                        str14 = str38;
                        str13 = str37;
                        str15 = str35;
                        str16 = str36;
                        if (it6.hasNext()) {
                            C1727Qp1 c1727Qp13 = (C1727Qp1) it6.next();
                            String str40 = (String) c1727Qp13.N;
                            String str41 = (String) c1727Qp13.O;
                            XC0.Q.getClass();
                            XC0 p2 = C2366Wt0.p(str40);
                            if (p2 == null || (a = YC0.a(str41)) == null) {
                                str35 = str15;
                                str36 = str16;
                                str14 = str14;
                                str13 = str13;
                                c8683xt7 = c8683xt7;
                                str15 = str35;
                                str16 = str36;
                                if (it6.hasNext()) {
                                }
                            } else {
                                str37 = str13;
                                str38 = str14;
                                double doubleValue = a.doubleValue();
                                C4265gD0 d8 = c6649pk010.d();
                                str35 = str15;
                                str36 = str16;
                                long j8 = c8683xt7.a;
                                Double d9 = new Double(doubleValue);
                                c5148jk04.Q = c6649pk010;
                                c5148jk04.R = c8683xt7;
                                c5148jk04.S = arrayList6;
                                c5148jk04.T = it6;
                                c5148jk04.U = p2;
                                c5148jk04.b0 = doubleValue;
                                c5148jk04.e0 = 5;
                                d8.getClass();
                                C8683xt c8683xt8 = c8683xt7;
                                Object h2 = KX2.h(AbstractC7349sY.b, new C4014fD0(d8, j8, d9, p2, null), c5148jk04);
                                if (h2 != enumC7579tT) {
                                    h2 = c0589Fq2;
                                }
                                if (h2 == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c6649pk09 = c6649pk010;
                                xc03 = p2;
                                d6 = doubleValue;
                                c8683xt7 = c8683xt8;
                                String str392 = xc03.O;
                                Double d72 = new Double(d6);
                                if (TX2.a(d72, Math.floor(d72.doubleValue()))) {
                                }
                                arrayList6.add(str392 + " " + ((TX2.a(d72, Math.floor(d72.doubleValue())) || d72.doubleValue() >= 1.0E12d) ? String.format(Locale.ENGLISH, "%,.1f", Arrays.copyOf(new Object[]{d72}, 1)) : String.format(Locale.ENGLISH, "%,d", Arrays.copyOf(new Object[]{Long.valueOf((long) d72.doubleValue())}, 1))));
                                C6649pk0 c6649pk0102 = c6649pk09;
                                str14 = str38;
                                str13 = str37;
                                str15 = str35;
                                str16 = str36;
                                if (it6.hasNext()) {
                                    String str42 = str15;
                                    String str43 = str16;
                                    String str44 = str13;
                                    String str45 = str14;
                                    if (!arrayList6.isEmpty()) {
                                        return AbstractC8195vw.s(str43, str42, AbstractC1815Rl1.g("Monthly target set: ", SK.R(arrayList6, ", ", null, null, null, 62), ". 'Marketing ka hisaab dikhao' pe progress dikhega."), true);
                                    }
                                    JSONObject s6 = AbstractC8195vw.s(str43, str42, "Kis cheez ka monthly target? Jaise 'leads=50'.", false);
                                    if (AbstractC2396Xa2.p(str44)) {
                                        return s6;
                                    }
                                    s6.put(str45, str44);
                                    return s6;
                                }
                            }
                        }
                        break;
                    case 6:
                        C6649pk0 c6649pk011 = (C6649pk0) c5148jk04.Q;
                        LX2.c(obj2);
                        c0589Fq2 = c0589Fq22;
                        str5 = " ";
                        str6 = "%,.1f";
                        str = "message";
                        str2 = "success";
                        str3 = "_reason";
                        c6649pk02 = c6649pk011;
                        c5148jk02 = c5148jk04;
                        str7 = "%,d";
                        it = ((Iterable) obj2).iterator();
                        if (it.hasNext()) {
                        }
                        sc0 = (SC0) next;
                        if (sc0 != null) {
                        }
                        break;
                    case 7:
                        sc02 = (SC0) c5148jk04.Q;
                        LX2.c(obj2);
                        str5 = " ";
                        str6 = "%,.1f";
                        str = "message";
                        str2 = "success";
                        str7 = "%,d";
                        String str172 = sc02.c.O;
                        Double d32 = new Double(sc02.d);
                        if (TX2.a(d32, Math.floor(d32.doubleValue()))) {
                            break;
                        }
                        List list4 = RC0.a;
                        return AbstractC8195vw.s(str2, str, AbstractC6454oy.g(AbstractC8195vw.o("Aakhri entry hata di: ", str172, str5, format2, " ("), RC0.a(sc02.f, sc02.g), ")."), true);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c5148jk0 = new C5148jk0(this, cs);
        C5148jk0 c5148jk042 = c5148jk0;
        Object obj22 = c5148jk042.c0;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5148jk042.e0;
        C0589Fq2 c0589Fq222 = C0589Fq2.a;
        String str102 = " ";
        String str112 = "%,.1f";
        String str122 = "%,d";
        String str132 = "needs_input";
        String str142 = "_reason";
        String str152 = "message";
        String str162 = "success";
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(JSONObject jSONObject, CS cs) {
        C5399kk0 c5399kk0;
        int i;
        C6649pk0 c6649pk0;
        JSONObject jSONObject2;
        C8683xt c8683xt;
        String str;
        String k;
        C0469Em2 g2;
        if (cs instanceof C5399kk0) {
            c5399kk0 = (C5399kk0) cs;
            int i2 = c5399kk0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5399kk0.U = i2 - Integer.MIN_VALUE;
                Object obj = c5399kk0.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5399kk0.U;
                if (i != 0) {
                    LX2.c(obj);
                    C1221Lt c1221Lt = (C1221Lt) this.c.getValue();
                    c5399kk0.Q = this;
                    c5399kk0.R = jSONObject;
                    c5399kk0.U = 1;
                    obj = c1221Lt.a(c5399kk0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6649pk0 = this;
                    jSONObject2 = jSONObject;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    jSONObject2 = c5399kk0.R;
                    c6649pk0 = c5399kk0.Q;
                    LX2.c(obj);
                }
                c8683xt = (C8683xt) obj;
                String replace = AbstractC8195vw.k("template", jSONObject2).toLowerCase(Locale.ROOT).replace(' ', '_');
                str = (String) AbstractC0020Ae1.a().get(replace);
                k = AbstractC8195vw.k("description", jSONObject2);
                if (k.length() != 0 && str == null) {
                    JSONObject s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Workflow kya kare? Batao, ya template chuno: ", SK.R(AbstractC0020Ae1.a().keySet(), ", ", null, null, null, 62), "."), false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s.put("_reason", "needs_input");
                    }
                    return s;
                }
                String str2 = null;
                String concat = str == null ? "STARTING TEMPLATE: ".concat(str) : null;
                String str3 = k.length() <= 0 ? k : null;
                String concat2 = str3 == null ? "WHAT THE USER ASKED FOR (this wins over the template): ".concat(str3) : null;
                if (c8683xt != null) {
                    String str4 = c8683xt.c;
                    str2 = AbstractC6454oy.g(new StringBuilder("BUSINESS: "), c8683xt.b, AbstractC2396Xa2.p(str4) ? "" : ", ".concat(str4));
                }
                String R = SK.R(AbstractC6140ni.v(new String[]{concat, concat2, str2}), "\n", null, null, null, 62);
                if (AbstractC2396Xa2.p(k)) {
                    k = replace.replace('_', ' ');
                }
                g2 = c6649pk0.a.g(new C6823qR0(17, AbstractC1564Pa2.p0(60, k), null, null, null, 0, null, R, 0L, 0, 0, null, null, 0, null, 32636), true);
                if (g2 != null) {
                    return AbstractC8195vw.s("success", "message", "n8n workflow bana rahi hoon - ek minute me JSON file ke saath aati hoon.", true);
                }
                JSONObject i3 = IB0.i("success", false);
                i3.put("message", g2.a);
                String str5 = g2.b;
                if (str5 != null && !AbstractC2396Xa2.p(str5)) {
                    i3.put("_reason", str5);
                }
                return i3;
            }
        }
        c5399kk0 = new C5399kk0(this, cs);
        Object obj2 = c5399kk0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5399kk0.U;
        if (i != 0) {
        }
        c8683xt = (C8683xt) obj2;
        String replace2 = AbstractC8195vw.k("template", jSONObject2).toLowerCase(Locale.ROOT).replace(' ', '_');
        str = (String) AbstractC0020Ae1.a().get(replace2);
        k = AbstractC8195vw.k("description", jSONObject2);
        if (k.length() != 0) {
        }
        String str22 = null;
        if (str == null) {
        }
        if (k.length() <= 0) {
        }
        if (str3 == null) {
        }
        if (c8683xt != null) {
        }
        String R2 = SK.R(AbstractC6140ni.v(new String[]{concat, concat2, str22}), "\n", null, null, null, 62);
        if (AbstractC2396Xa2.p(k)) {
        }
        g2 = c6649pk0.a.g(new C6823qR0(17, AbstractC1564Pa2.p0(60, k), null, null, null, 0, null, R2, 0L, 0, 0, null, null, 0, null, 32636), true);
        if (g2 != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x041c, code lost:
    
        if (r0 == null) goto L123;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02a0 A[LOOP:6: B:149:0x029a->B:151:0x02a0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02fa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x03db A[EDGE_INSN: B:42:0x03db->B:43:0x03db BREAK  A[LOOP:0: B:16:0x033b->B:23:0x033b], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0606  */
    /* JADX WARN: Type inference failed for: r1v58, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v62, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v27, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(C8683xt c8683xt, String str, long j, CS cs) {
        C5649lk0 c5649lk0;
        int i;
        C1727Qp1 c;
        Object h;
        C6649pk0 c6649pk0;
        List list;
        CharSequence charSequence;
        String str2;
        C8683xt c8683xt2;
        C1727Qp1 c1727Qp1;
        C6649pk0 c6649pk02;
        ArrayList arrayList;
        VC0 vc0;
        VC0 vc02;
        Iterable<VF0> iterable;
        int i2;
        String str3;
        Iterator it;
        String str4;
        Iterator it2;
        Integer num;
        C1727Qp1 c1727Qp12;
        ArrayList arrayList2;
        int i3;
        VC0 vc03;
        String str5;
        VC0 vc04;
        ArrayList arrayList3;
        C6649pk0 c6649pk03;
        LinkedHashMap linkedHashMap;
        WC0 wc0;
        Map map;
        Map map2;
        C2957b0 j2;
        ArrayList arrayList4;
        String h2;
        VC0 vc05;
        Double d;
        ArrayList<TC0> arrayList5;
        String str6;
        String R;
        String str7;
        C8683xt c8683xt3 = c8683xt;
        if (cs instanceof C5649lk0) {
            c5649lk0 = (C5649lk0) cs;
            int i4 = c5649lk0.e0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c5649lk0.e0 = i4 - Integer.MIN_VALUE;
                Object obj = c5649lk0.c0;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5649lk0.e0;
                WC0 wc02 = WC0.a;
                String str8 = "message";
                String str9 = "success";
                if (i != 0) {
                    LX2.c(obj);
                    c = RC0.c(j, str);
                    if (c == null) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Kis period ka hisaab - is hafte, is mahine, pichhle mahine?", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    C4265gD0 d2 = d();
                    long j3 = c8683xt3.a;
                    c5649lk0.Q = this;
                    c5649lk0.R = c8683xt3;
                    c5649lk0.S = c;
                    c5649lk0.e0 = 1;
                    d2.getClass();
                    h = KX2.h(AbstractC7349sY.b, new C3513dD0(d2, j3, null), c5649lk0);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6649pk0 = this;
                } else if (i == 1) {
                    C1727Qp1 c1727Qp13 = (C1727Qp1) c5649lk0.S;
                    C8683xt c8683xt4 = (C8683xt) c5649lk0.R;
                    c6649pk0 = c5649lk0.Q;
                    LX2.c(obj);
                    c = c1727Qp13;
                    c8683xt3 = c8683xt4;
                    h = obj;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i5 = c5649lk0.b0;
                        num = c5649lk0.a0;
                        ?? r6 = c5649lk0.Z;
                        linkedHashMap = c5649lk0.Y;
                        VC0 vc06 = c5649lk0.X;
                        vc0 = (VC0) c5649lk0.W;
                        str5 = (String) c5649lk0.V;
                        wc0 = (WC0) c5649lk0.U;
                        ?? r1 = c5649lk0.T;
                        VC0 vc07 = (VC0) c5649lk0.S;
                        C1727Qp1 c1727Qp14 = (C1727Qp1) c5649lk0.R;
                        c6649pk03 = c5649lk0.Q;
                        LX2.c(obj);
                        arrayList3 = r6;
                        charSequence = "nothing_to_do";
                        str2 = "_reason";
                        str3 = "message";
                        str4 = "success";
                        i3 = i5;
                        arrayList2 = r1;
                        c1727Qp12 = c1727Qp14;
                        vc03 = vc06;
                        vc04 = vc07;
                        map = (Map) obj;
                        wc0.getClass();
                        StringBuilder sb = new StringBuilder();
                        List list2 = RC0.a;
                        VC0 vc08 = vc03;
                        int i6 = i3;
                        String a = RC0.a(vc0.a, vc0.b);
                        sb.append(AT0.i("# ", str5, "\n## Numbers (", a, ") - measured\n"));
                        map2 = vc0.c;
                        if (map2.isEmpty()) {
                            sb.append("- Is period ka koi data entered nahi hai.\n");
                        }
                        C2980b50 c2980b50 = XC0.a0;
                        j2 = AbstractC3637di0.j(c2980b50, c2980b50);
                        while (true) {
                            arrayList4 = arrayList2;
                            if (j2.hasNext()) {
                                break;
                            }
                            XC0 xc0 = (XC0) j2.next();
                            C2957b0 c2957b0 = j2;
                            Double d3 = (Double) map2.get(xc0);
                            if (d3 != null) {
                                C6649pk0 c6649pk04 = c6649pk03;
                                C1727Qp1 c1727Qp15 = c1727Qp12;
                                Double c2 = vc08 != null ? WC0.c(d3, (Double) vc08.c.get(xc0)) : null;
                                sb.append("- " + xc0.O + ": " + (xc0.P ? WC0.d(d3) : WC0.e(d3)));
                                if (c2 != null) {
                                    String str10 = c2.doubleValue() >= 0.0d ? "+" : "";
                                    sb.append(" (" + str10 + WC0.f(0, c2.doubleValue()) + "% pichhle period se)");
                                }
                                sb.append('\n');
                                j2 = c2957b0;
                                arrayList2 = arrayList4;
                                c6649pk03 = c6649pk04;
                                c1727Qp12 = c1727Qp15;
                            } else {
                                j2 = c2957b0;
                                arrayList2 = arrayList4;
                            }
                        }
                        C6649pk0 c6649pk05 = c6649pk03;
                        C1727Qp1 c1727Qp16 = c1727Qp12;
                        h2 = WC0.h(vc0);
                        if (h2 != null) {
                            AbstractC1815Rl1.k("- ", h2, "\n", sb);
                        }
                        vc05 = vc04;
                        sb.append(AT0.i("- Cost per lead: ", WC0.d(vc0.d), "\n- Cost per conversion: ", WC0.d(vc0.e), "\n"));
                        d = vc0.f;
                        if (d == null) {
                            arrayList5 = arrayList3;
                            str6 = WC0.f(1, d.doubleValue() * 100).concat("%");
                        } else {
                            arrayList5 = arrayList3;
                        }
                        str6 = "data nahi";
                        AbstractC1815Rl1.k("- Conversion rate: ", str6, "\n", sb);
                        R = SK.R(vc0.h, ", ", null, null, null, 62);
                        if (AbstractC2396Xa2.p(R)) {
                            R = "-";
                        }
                        sb.append("- Source: " + ((Object) R) + " (jaisa tumne bataya)\n");
                        if (num != null) {
                            sb.append("- Maya ki lead list me is period me " + num + " leads add hue (source: Maya, khud gine)\n");
                        }
                        if (linkedHashMap.size() > 1) {
                            sb.append("## Channel comparison (" + a + ")\n");
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                String str11 = (String) entry.getKey();
                                VC0 vc09 = (VC0) entry.getValue();
                                sb.append(AbstractC5894mj.n(AbstractC8195vw.o("- ", str11, ": leads ", WC0.e((Double) vc09.c.get(XC0.V)), ", spend "), WC0.d((Double) vc09.c.get(XC0.X)), ", CPL ", WC0.d(vc09.d), "\n"));
                            }
                        }
                        if (!map.isEmpty()) {
                            sb.append("## Goals (monthly target vs " + a + ")\n");
                            for (Map.Entry entry2 : map.entrySet()) {
                                XC0 xc02 = (XC0) entry2.getKey();
                                String g2 = wc02.g((Double) map2.get(xc02), Double.valueOf(((Number) entry2.getValue()).doubleValue()));
                                if (g2 != null) {
                                    sb.append(AT0.i("- ", xc02.O, ": ", g2, "\n"));
                                }
                            }
                        }
                        sb.append("## Alerts (rules - koi change apne aap nahi hota)\n");
                        if (arrayList5.isEmpty()) {
                            for (TC0 tc0 : arrayList5) {
                                StringBuilder g3 = AbstractC8232w42.g("- ", tc0.a, ": ");
                                g3.append(tc0.b);
                                g3.append("\n");
                                sb.append(g3.toString());
                            }
                        } else {
                            sb.append("- Koi alert nahi.\n");
                        }
                        String sb2 = sb.toString();
                        if (vc05.c.isEmpty()) {
                            String str12 = str3;
                            String str13 = str4;
                            C5843mW0 c5843mW0 = c6649pk05.a;
                            List list3 = RC0.a;
                            C0469Em2 g4 = c5843mW0.g(new C6823qR0(18, RC0.a(((Number) c1727Qp16.N).longValue(), ((Number) c1727Qp16.O).longValue()), null, null, null, 0, null, sb2, 0L, 0, 0, null, null, 0, null, 32636), true);
                            return g4 != null ? AbstractC8195vw.s(str13, str12, AbstractC2628Zg2.l(h(vc05, arrayList4, c1727Qp16), " (AI reading abhi nahi ho payi: ", AbstractC1564Pa2.p0(80, g4.a), ")"), true) : AbstractC8195vw.s(str13, str12, AbstractC5894mj.j(h(vc05, arrayList4, c1727Qp16), " Board pe poora dashboard aa raha hai, neeche AI reading ke saath."), true);
                        }
                        List list4 = vc05.i;
                        if (list4.isEmpty()) {
                            str7 = null;
                        } else {
                            str7 = list4.size() + " entry is period me poori nahi aati, isliye gini nahi gayi: " + SK.R(SK.l0(list4, 4), "; ", null, null, C0619Fy0.e0, 30) + (list4.size() > 4 ? " aur baaki." : ".");
                        }
                        List list5 = RC0.a;
                        JSONObject s2 = AbstractC8195vw.s(str4, str3, AbstractC3637di0.l(RC0.a(((Number) c1727Qp16.N).longValue(), ((Number) c1727Qp16.O).longValue()), i6, " ka koi data entered nahi hai (Maya ki list me ", " leads hain). ", str7 == null ? "Pehle numbers batao." : str7.concat(" Us period ka hisaab poochho, ya usi hafte/mahine ke hisaab se entry karo.")), false);
                        if (!AbstractC2396Xa2.p(charSequence)) {
                            s2.put(str2, charSequence);
                        }
                        return s2;
                    }
                    ?? r12 = (List) c5649lk0.W;
                    vc02 = (VC0) c5649lk0.V;
                    VC0 vc010 = (VC0) c5649lk0.U;
                    list = c5649lk0.T;
                    C1727Qp1 c1727Qp17 = (C1727Qp1) c5649lk0.S;
                    c8683xt2 = (C8683xt) c5649lk0.R;
                    c6649pk02 = c5649lk0.Q;
                    LX2.c(obj);
                    charSequence = "nothing_to_do";
                    str2 = "_reason";
                    arrayList = r12;
                    c1727Qp1 = c1727Qp17;
                    vc0 = vc010;
                    iterable = (Iterable) obj;
                    if ((iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                        i2 = 0;
                        for (VF0 vf0 : iterable) {
                            long longValue = ((Number) c1727Qp1.N).longValue();
                            long longValue2 = ((Number) c1727Qp1.O).longValue();
                            String str14 = str8;
                            long j4 = vf0.m;
                            if (longValue <= j4 && j4 <= longValue2 && (i2 = i2 + 1) < 0) {
                                TK.r();
                                throw null;
                            }
                            str8 = str14;
                        }
                        str3 = str8;
                    } else {
                        str3 = "message";
                        i2 = 0;
                    }
                    String s3 = AbstractC5894mj.s("Marketing numbers: ", c8683xt2.b);
                    if (!(!vc02.c.isEmpty())) {
                        vc02 = null;
                    }
                    long longValue3 = ((Number) c1727Qp1.N).longValue();
                    ArrayList arrayList6 = arrayList;
                    long longValue4 = ((Number) c1727Qp1.O).longValue();
                    ArrayList arrayList7 = new ArrayList();
                    it = list.iterator();
                    while (it.hasNext()) {
                        String str15 = str9;
                        Object next = it.next();
                        Iterator it3 = it;
                        SC0 sc0 = (SC0) next;
                        String str16 = s3;
                        C1727Qp1 c1727Qp18 = c1727Qp1;
                        if (sc0.f >= longValue3 && sc0.g <= longValue4) {
                            arrayList7.add(next);
                        }
                        it = it3;
                        s3 = str16;
                        str9 = str15;
                        c1727Qp1 = c1727Qp18;
                    }
                    String str17 = s3;
                    C1727Qp1 c1727Qp19 = c1727Qp1;
                    str4 = str9;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    it2 = arrayList7.iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        String lowerCase = AbstractC1564Pa2.s0(((SC0) next2).e).toString().toLowerCase(Locale.ROOT);
                        if (lowerCase.length() == 0) {
                            lowerCase = "other";
                        }
                        Object obj2 = linkedHashMap2.get(lowerCase);
                        if (obj2 == null) {
                            obj2 = new ArrayList();
                            linkedHashMap2.put(lowerCase, obj2);
                        }
                        ((List) obj2).add(next2);
                    }
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap(CP0.e(linkedHashMap2.size()));
                    for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                        linkedHashMap3.put(entry3.getKey(), WC0.i((List) entry3.getValue(), longValue3, longValue4));
                    }
                    num = new Integer(i2);
                    C4265gD0 d4 = c6649pk02.d();
                    c5649lk0.Q = c6649pk02;
                    c1727Qp12 = c1727Qp19;
                    c5649lk0.R = c1727Qp12;
                    c5649lk0.S = vc0;
                    arrayList2 = arrayList6;
                    c5649lk0.T = arrayList2;
                    c5649lk0.U = wc02;
                    c5649lk0.V = str17;
                    c5649lk0.W = vc0;
                    c5649lk0.X = vc02;
                    c5649lk0.Y = linkedHashMap3;
                    c5649lk0.Z = arrayList2;
                    c5649lk0.a0 = num;
                    c5649lk0.b0 = i2;
                    c5649lk0.e0 = 3;
                    d4.getClass();
                    i3 = i2;
                    obj = KX2.h(AbstractC7349sY.b, new C3763eD0(d4, c8683xt2.a, null), c5649lk0);
                    if (obj != enumC7579tT) {
                        return enumC7579tT;
                    }
                    vc03 = vc02;
                    str5 = str17;
                    vc04 = vc0;
                    arrayList3 = arrayList2;
                    c6649pk03 = c6649pk02;
                    linkedHashMap = linkedHashMap3;
                    wc0 = wc02;
                    map = (Map) obj;
                    wc0.getClass();
                    StringBuilder sb3 = new StringBuilder();
                    List list22 = RC0.a;
                    VC0 vc082 = vc03;
                    int i62 = i3;
                    String a2 = RC0.a(vc0.a, vc0.b);
                    sb3.append(AT0.i("# ", str5, "\n## Numbers (", a2, ") - measured\n"));
                    map2 = vc0.c;
                    if (map2.isEmpty()) {
                    }
                    C2980b50 c2980b502 = XC0.a0;
                    j2 = AbstractC3637di0.j(c2980b502, c2980b502);
                    while (true) {
                        arrayList4 = arrayList2;
                        if (j2.hasNext()) {
                        }
                    }
                    C6649pk0 c6649pk052 = c6649pk03;
                    C1727Qp1 c1727Qp162 = c1727Qp12;
                    h2 = WC0.h(vc0);
                    if (h2 != null) {
                    }
                    vc05 = vc04;
                    sb3.append(AT0.i("- Cost per lead: ", WC0.d(vc0.d), "\n- Cost per conversion: ", WC0.d(vc0.e), "\n"));
                    d = vc0.f;
                    if (d == null) {
                    }
                    str6 = "data nahi";
                    AbstractC1815Rl1.k("- Conversion rate: ", str6, "\n", sb3);
                    R = SK.R(vc0.h, ", ", null, null, null, 62);
                    if (AbstractC2396Xa2.p(R)) {
                    }
                    sb3.append("- Source: " + ((Object) R) + " (jaisa tumne bataya)\n");
                    if (num != null) {
                    }
                    if (linkedHashMap.size() > 1) {
                    }
                    if (!map.isEmpty()) {
                    }
                    sb3.append("## Alerts (rules - koi change apne aap nahi hota)\n");
                    if (arrayList5.isEmpty()) {
                    }
                    String sb22 = sb3.toString();
                    if (vc05.c.isEmpty()) {
                    }
                }
                list = (List) h;
                if (!list.isEmpty()) {
                    JSONObject s4 = AbstractC8195vw.s("success", "message", "Abhi koi number record nahi hai. Dashboard se dekh ke bolo, jaise: 'is hafte Meta ads pe 3000 kharch hue, 12 leads aaye'.", false);
                    if (!AbstractC2396Xa2.p("nothing_to_do")) {
                        s4.put("_reason", "nothing_to_do");
                    }
                    return s4;
                }
                List list6 = RC0.a;
                long longValue5 = ((Number) c.N).longValue();
                Number number = (Number) c.O;
                charSequence = "nothing_to_do";
                C1727Qp1 d5 = RC0.d(longValue5, number.longValue());
                str2 = "_reason";
                VC0 i7 = WC0.i(list, ((Number) c.N).longValue(), number.longValue());
                VC0 i8 = WC0.i(list, ((Number) d5.N).longValue(), ((Number) d5.O).longValue());
                C6327oS0 c6327oS0 = AbstractC6577pS0.a;
                ArrayList a3 = WC0.a(i7, i8, AbstractC6577pS0.a(c6649pk0.b));
                C6029nG0 u = C6029nG0.i.u(c6649pk0.b);
                long j5 = c8683xt3.a;
                c5649lk0.Q = c6649pk0;
                c5649lk0.R = c8683xt3;
                c5649lk0.S = c;
                c5649lk0.T = list;
                c5649lk0.U = i7;
                c5649lk0.V = i8;
                c5649lk0.W = a3;
                c5649lk0.e0 = 2;
                Object d6 = u.d(j5, c5649lk0);
                if (d6 == enumC7579tT) {
                    return enumC7579tT;
                }
                c8683xt2 = c8683xt3;
                c1727Qp1 = c;
                c6649pk02 = c6649pk0;
                arrayList = a3;
                obj = d6;
                vc0 = i7;
                vc02 = i8;
                iterable = (Iterable) obj;
                if (iterable instanceof Collection) {
                }
                i2 = 0;
                while (r0.hasNext()) {
                }
                str3 = str8;
                String s32 = AbstractC5894mj.s("Marketing numbers: ", c8683xt2.b);
                if (!(!vc02.c.isEmpty())) {
                }
                long longValue32 = ((Number) c1727Qp1.N).longValue();
                ArrayList arrayList62 = arrayList;
                long longValue42 = ((Number) c1727Qp1.O).longValue();
                ArrayList arrayList72 = new ArrayList();
                it = list.iterator();
                while (it.hasNext()) {
                }
                String str172 = s32;
                C1727Qp1 c1727Qp192 = c1727Qp1;
                str4 = str9;
                LinkedHashMap linkedHashMap22 = new LinkedHashMap();
                it2 = arrayList72.iterator();
                while (it2.hasNext()) {
                }
                LinkedHashMap linkedHashMap32 = new LinkedHashMap(CP0.e(linkedHashMap22.size()));
                while (r0.hasNext()) {
                }
                num = new Integer(i2);
                C4265gD0 d42 = c6649pk02.d();
                c5649lk0.Q = c6649pk02;
                c1727Qp12 = c1727Qp192;
                c5649lk0.R = c1727Qp12;
                c5649lk0.S = vc0;
                arrayList2 = arrayList62;
                c5649lk0.T = arrayList2;
                c5649lk0.U = wc02;
                c5649lk0.V = str172;
                c5649lk0.W = vc0;
                c5649lk0.X = vc02;
                c5649lk0.Y = linkedHashMap32;
                c5649lk0.Z = arrayList2;
                c5649lk0.a0 = num;
                c5649lk0.b0 = i2;
                c5649lk0.e0 = 3;
                d42.getClass();
                i3 = i2;
                obj = KX2.h(AbstractC7349sY.b, new C3763eD0(d42, c8683xt2.a, null), c5649lk0);
                if (obj != enumC7579tT) {
                }
            }
        }
        c5649lk0 = new C5649lk0(this, cs);
        Object obj3 = c5649lk0.c0;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5649lk0.e0;
        WC0 wc022 = WC0.a;
        String str82 = "message";
        String str92 = "success";
        if (i != 0) {
        }
        list = (List) h;
        if (!list.isEmpty()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(JSONObject jSONObject, CS cs) {
        C5899mk0 c5899mk0;
        int i;
        Object rk1;
        C6649pk0 c6649pk0;
        String str;
        String str2;
        AbstractC1930So0 abstractC1930So0;
        JSONObject jSONObject2 = jSONObject;
        if (cs instanceof C5899mk0) {
            c5899mk0 = (C5899mk0) cs;
            int i2 = c5899mk0.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5899mk0.W = i2 - Integer.MIN_VALUE;
                Object obj = c5899mk0.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5899mk0.W;
                if (i != 0) {
                    String h = AT0.h(obj, jSONObject2, "url");
                    try {
                        rk1 = new URI(h).getHost();
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (rk1 instanceof RK1) {
                        rk1 = null;
                    }
                    String str3 = (String) rk1;
                    if (!AbstractC2396Xa2.u(h, "https://", false) || str3 == null || AbstractC2396Xa2.p(str3)) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Sirf https:// webhook URL chalega - poora address do.", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    LV lv = AbstractC7349sY.b;
                    C6399ok0 c6399ok0 = new C6399ok0(h, null);
                    c5899mk0.Q = this;
                    c5899mk0.R = jSONObject2;
                    c5899mk0.S = h;
                    c5899mk0.T = str3;
                    c5899mk0.W = 1;
                    Object h2 = KX2.h(lv, c6399ok0, c5899mk0);
                    if (h2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6649pk0 = this;
                    str = h;
                    str2 = str3;
                    obj = h2;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String str4 = c5899mk0.T;
                    String str5 = c5899mk0.S;
                    JSONObject jSONObject3 = c5899mk0.R;
                    C6649pk0 c6649pk02 = c5899mk0.Q;
                    LX2.c(obj);
                    str = str5;
                    c6649pk0 = c6649pk02;
                    str2 = str4;
                    jSONObject2 = jSONObject3;
                }
                abstractC1930So0 = (AbstractC1930So0) obj;
                if (!(abstractC1930So0 instanceof C1618Po0)) {
                    JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Local/private address pe webhook nahi bhejti (", ((C1618Po0) abstractC1930So0).a, ")."), false);
                    if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                        s2.put("_reason", "blocked_by_policy");
                    }
                    return s2;
                }
                if (abstractC1930So0 instanceof C1410No0) {
                    JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Ye URL samajh nahi aaya (", ((C1410No0) abstractC1930So0).a, ") - poora https:// address do."), false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s3.put("_reason", "needs_input");
                    }
                    return s3;
                }
                if (abstractC1930So0 instanceof C1826Ro0) {
                    JSONObject s4 = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(str2, " ka address nahi mila - spelling aur internet check karo."), false);
                    if (!AbstractC2396Xa2.p("unreachable")) {
                        s4.put("_reason", "unreachable");
                    }
                    return s4;
                }
                String k = AbstractC8195vw.k("json", jSONObject2);
                try {
                    String jSONArray = AbstractC2396Xa2.u(k, "[", false) ? new JSONArray(k).toString() : new JSONObject(k).toString();
                    if (jSONArray.length() > 8000) {
                        JSONObject s5 = AbstractC8195vw.s("success", "message", AbstractC5894mj.i("Payload bahut bada hai (", jSONArray.length(), " chars)."), false);
                        if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                            s5.put("_reason", "blocked_by_policy");
                        }
                        return s5;
                    }
                    List list = g;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (AbstractC1564Pa2.x(jSONArray.toLowerCase(Locale.ROOT), (String) it.next(), false)) {
                                JSONObject s6 = AbstractC8195vw.s("success", "message", "Isme password / OTP / key jaisa kuch lag raha hai - wo webhook pe nahi bhejti.", false);
                                if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                                    s6.put("_reason", "blocked_by_policy");
                                }
                                return s6;
                            }
                        }
                    }
                    if (!jSONObject2.has("confirmed") || !jSONObject2.optBoolean("confirmed", false) || !JT1.b(str, jSONArray)) {
                        JT1.e(JT1.a, str, jSONArray);
                        JSONObject s7 = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(AbstractC8195vw.o("CONFIRM_REQUIRED - abhi kuch nahi bheja. Ye jayega:\nURL: ", str, "\nData: ", AbstractC1564Pa2.p0(600, jSONArray), "\nUser ko host ("), str2, ") aur data padh ke sunao; saaf 'haan' mile tabhi confirmed=true ke saath dobara call karo - bilkul isi URL aur data ke saath."), false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s7.put("_reason", "needs_input");
                        }
                        return s7;
                    }
                    LV lv2 = AbstractC7349sY.b;
                    C6149nk0 c6149nk0 = new C6149nk0(str, jSONArray, c6649pk0, str2, null);
                    c5899mk0.Q = null;
                    c5899mk0.R = null;
                    c5899mk0.S = null;
                    c5899mk0.T = null;
                    c5899mk0.W = 2;
                    obj = KX2.h(lv2, c6149nk0, c5899mk0);
                    return obj == enumC7579tT ? enumC7579tT : obj;
                } catch (Exception e) {
                    String message = e.getMessage();
                    JSONObject s8 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Ye valid JSON nahi hai (", message != null ? AbstractC1564Pa2.p0(60, message) : null, ")."), false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s8.put("_reason", "needs_input");
                    }
                    return s8;
                }
            }
        }
        c5899mk0 = new C5899mk0(this, cs);
        Object obj2 = c5899mk0.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5899mk0.W;
        if (i != 0) {
        }
        abstractC1930So0 = (AbstractC1930So0) obj2;
        if (!(abstractC1930So0 instanceof C1618Po0)) {
        }
    }
}
