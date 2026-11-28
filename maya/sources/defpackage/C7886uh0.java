package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: uh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7886uh0 {
    public static final C0021Ae2 n = new C0021Ae2(C1378Ng0.T);
    public static final List o = TK.m("gemini-3.8-flash", "gemini-3.7-flash", "gemini-3.6-flash", "gemini-3.5-flash", "gemini-3.5-flash-lite", "gemini-3.1-flash-lite", "gemini-2.5-flash-lite", "gemini-flash-latest");
    public static final List p = TK.m("gemini-3.5-flash-lite", "gemini-3.6-flash", "gemini-3.5-flash", "gemini-3.1-flash-lite", "gemini-2.5-flash-lite", "gemini-flash-lite-latest", "gemini-flash-latest");
    public final String a;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final List e;
    public final long f;
    public final long g;
    public volatile String h;
    public volatile EnumC3257cC i;
    public volatile Long j;
    public volatile Long k;
    public volatile String l;
    public final C0868Ii1 m;

    public C7886uh0(String str, List list, int i, boolean z, boolean z2, int i2) {
        int i3 = i2 & 2;
        List list2 = o;
        list = i3 != 0 ? list2 : list;
        i = (i2 & 4) != 0 ? 2048 : i;
        boolean z3 = false;
        z = (i2 & 8) != 0 ? false : z;
        z2 = (i2 & 16) != 0 ? true : z2;
        this.a = str;
        this.b = i;
        this.c = z;
        this.d = z2;
        list2 = list.isEmpty() ? list2 : list;
        this.e = list2;
        List list3 = p;
        if (list2.equals(list3) || (list2.size() == list3.size() + 1 && TX2.b(list2.subList(1, list2.size()), list3))) {
            z3 = true;
        }
        long j = z3 ? 15000L : (z || i > 8192) ? 150000L : 45000L;
        this.f = j;
        this.g = z3 ? 28000L : j >= 150000 ? 300000L : Math.max(100000L, 2 * j);
        C0764Hi1 a = ((C0868Ii1) n.getValue()).a();
        this.m = AbstractC8195vw.d(a, j + 5000, TimeUnit.MILLISECONDS, a);
    }

    public static void d(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        try {
            File file = W5.a;
            W5.c("GEMINI pace/skip ".concat(AbstractC1564Pa2.p0(300, SK.R(arrayList, " ", null, null, null, 62))));
        } catch (Throwable unused) {
        }
    }

    public final String a(String str, String str2, List list, boolean z) {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(new JSONObject().put("text", str2));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(new JSONObject().put("inline_data", AbstractC8195vw.A("mime_type", "image/jpeg", "data", (String) it.next())));
        }
        JSONObject jSONObject = new JSONObject();
        if (!AbstractC2396Xa2.p(str)) {
            jSONObject.put("system_instruction", new JSONObject().put("parts", new JSONArray().put(new JSONObject().put("text", str))));
        }
        jSONObject.put("contents", new JSONArray().put(new JSONObject().put("role", "user").put("parts", jSONArray)));
        JSONObject put = new JSONObject().put("temperature", 0.3d).put("maxOutputTokens", this.b);
        if (z) {
            put.put("thinkingConfig", new JSONObject().put("thinkingBudget", -1));
        }
        jSONObject.put("generationConfig", put);
        return jSONObject.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:173:0x00a0, code lost:
    
        r6 = r4;
        r32 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0438, code lost:
    
        r0 = defpackage.EnumC3257cC.N;
        r0 = defpackage.AbstractC5106jZ2.m(r13);
        r33.i = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0444, code lost:
    
        if (r0.a() == false) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0446, code lost:
    
        r33.k = defpackage.C1898Sg0.c(r12, r6, r32);
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0452, code lost:
    
        if (r0.b() == false) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0454, code lost:
    
        if (r18 != null) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0456, code lost:
    
        r3 = r33.k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0458, code lost:
    
        if (r3 == null) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x045a, code lost:
    
        r18 = java.lang.Long.valueOf(defpackage.BU2.f(r3.longValue() - java.lang.System.currentTimeMillis(), 0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x046e, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x046f, code lost:
    
        r33.j = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x046b, code lost:
    
        r3 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0473, code lost:
    
        if (r33.h == null) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x047d, code lost:
    
        if (r13.size() != r14.size()) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x04bd, code lost:
    
        d(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0481, code lost:
    
        if (r0 != defpackage.EnumC3257cC.O) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0483, code lost:
    
        r0 = "gemini: rate limit, every model is out of today's quota";
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x04bb, code lost:
    
        r33.h = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x048c, code lost:
    
        if (r0.a() == false) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x048e, code lost:
    
        r0 = defpackage.AbstractC1815Rl1.g("gemini: rate limit, every model is pacing (", defpackage.AbstractC1564Pa2.p0(160, defpackage.SK.R(r14, ",", null, null, null, 62)), ")");
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x04a5, code lost:
    
        r0 = defpackage.AbstractC1815Rl1.g("gemini: no model available (", defpackage.AbstractC1564Pa2.p0(160, defpackage.SK.R(r14, ",", null, null, null, 62)), ")");
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String b(String str, int i, String str2) {
        String a;
        long j;
        String str3;
        String str4;
        ArrayList arrayList;
        String str5;
        C8886yh0 c8886yh0;
        String str6;
        AbstractC5387kh0 abstractC5387kh0;
        boolean z;
        String str7;
        JSONObject jSONObject;
        String optString;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = null;
        if (!(!AbstractC2396Xa2.p(this.a))) {
            C5744m71 c5744m71 = C2586Yw0.a;
            if (!C2586Yw0.a()) {
                this.h = "no key";
                this.i = EnumC3257cC.V;
                return null;
            }
        }
        C9136zh0 c9136zh0 = C9136zh0.a;
        String str8 = this.a;
        if (C2586Yw0.a()) {
            a = "relay";
        } else {
            C1898Sg0 c1898Sg0 = C1898Sg0.d;
            a = YR2.a(str8);
        }
        C2210Vg0 c2210Vg0 = C6887qh0.a;
        ArrayList g = C6887qh0.g(this.a, this.e);
        C1898Sg0 c1898Sg02 = C1898Sg0.d;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        long currentTimeMillis = System.currentTimeMillis();
        Iterator it = g.iterator();
        Long l = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str9 = (String) it.next();
            long currentTimeMillis2 = System.currentTimeMillis();
            long j2 = this.g - (currentTimeMillis2 - currentTimeMillis);
            if (j2 < 5000) {
                arrayList2.add(EnumC3257cC.T);
                this.h = "walk deadline (" + (this.g / 1000) + "s) used up before " + str9;
                break;
            }
            if (this.d) {
                str3 = ")";
                j = j2;
                AbstractC4327gS2 a2 = c1898Sg02.a(i, currentTimeMillis2, a, str9);
                if (a2 instanceof C1690Qg0) {
                    C1690Qg0 c1690Qg0 = (C1690Qg0) a2;
                    arrayList2.add(c1690Qg0.b);
                    if (c1690Qg0.b.b()) {
                        l = Long.valueOf(Math.min(l != null ? l.longValue() : Long.MAX_VALUE, c1690Qg0.a));
                    }
                    arrayList3.add(str9 + ":pace" + (c1690Qg0.a / 1000) + "s");
                } else {
                    str4 = str9;
                    if (a2 instanceof C1794Rg0) {
                        C1794Rg0 c1794Rg0 = (C1794Rg0) a2;
                        arrayList2.add(c1794Rg0.a);
                        if (c1794Rg0.a.b()) {
                            str5 = a;
                            arrayList = g;
                            l = Long.valueOf(Math.min(l != null ? l.longValue() : Long.MAX_VALUE, BU2.f(c1794Rg0.b - currentTimeMillis2, 0L)));
                        } else {
                            str5 = a;
                            arrayList = g;
                        }
                        arrayList3.add(str4 + ":" + c1794Rg0.a.name());
                        a = str5;
                        g = arrayList;
                    } else {
                        str5 = a;
                        arrayList = g;
                        a2.equals(C1586Pg0.a);
                    }
                }
            } else {
                j = j2;
                str3 = ")";
                str4 = str9;
                arrayList = g;
                str5 = a;
            }
            C9136zh0 c9136zh02 = C9136zh0.a;
            C8136vh0 a3 = C9136zh0.a(str4, str, this.a, this.m, this.d, Math.min(this.f, j));
            AbstractC6829qS2 abstractC6829qS2 = a3.a;
            if (abstractC6829qS2 instanceof C8386wh0) {
                C8386wh0 c8386wh0 = (C8386wh0) abstractC6829qS2;
                if (!TX2.b(c8386wh0.a, "upstream")) {
                    this.h = AbstractC5894mj.s("relay ", c8386wh0.a);
                    this.i = EnumC3257cC.Z;
                    d(arrayList3);
                    return null;
                }
                this.h = str4.concat(": relay upstream");
                arrayList2.add(EnumC3257cC.Y);
            } else if (abstractC6829qS2 instanceof C8636xh0) {
                AbstractC5387kh0 abstractC5387kh02 = a3.b;
                if (abstractC5387kh02 == null) {
                    abstractC5387kh02 = new C3633dh0("no response");
                }
                this.h = abstractC5387kh02 instanceof C4636hh0 ? str4 + ": too slow (" + (((C4636hh0) abstractC5387kh02).g / 1000) + "s timeout)" : str4.concat(": no response");
                arrayList2.add(abstractC5387kh02.a);
            } else if (abstractC6829qS2 instanceof C8886yh0) {
                c8886yh0 = (C8886yh0) abstractC6829qS2;
                str6 = c8886yh0.b;
                int i2 = c8886yh0.a;
                if (200 <= i2 && i2 < 300) {
                    AbstractC5387kh0 abstractC5387kh03 = a3.b;
                    if (abstractC5387kh03 instanceof C4385gh0) {
                        this.h = AbstractC5894mj.s("blocked: ", ((C4385gh0) abstractC5387kh03).f);
                        this.i = EnumC3257cC.X;
                        d(arrayList3);
                        return null;
                    }
                    try {
                        jSONObject = new JSONObject(str6);
                        JSONObject optJSONObject = jSONObject.optJSONObject("promptFeedback");
                        optString = optJSONObject != null ? optJSONObject.optString("blockReason") : null;
                    } catch (Exception e) {
                        String message = e.getMessage();
                        if (message == null) {
                            message = e.getClass().getSimpleName();
                        }
                        this.h = "parse failed: ".concat(message);
                    }
                    if (optString != null && !AbstractC2396Xa2.p(optString)) {
                        this.h = "blocked: " + optString;
                        str7 = null;
                        if (str7 != null) {
                            this.l = str4;
                        } else {
                            this.i = EnumC3257cC.a0;
                        }
                        d(arrayList3);
                        return str7;
                    }
                    JSONArray jSONArray = jSONObject.getJSONArray("candidates").getJSONObject(0).getJSONObject("content").getJSONArray("parts");
                    StringBuilder sb = new StringBuilder();
                    int length = jSONArray.length();
                    for (int i3 = 0; i3 < length; i3++) {
                        sb.append(jSONArray.getJSONObject(i3).optString("text"));
                    }
                    String obj = AbstractC1564Pa2.s0(sb.toString()).toString();
                    if (!AbstractC2396Xa2.p(obj)) {
                        str7 = obj;
                        if (str7 != null) {
                        }
                        d(arrayList3);
                        return str7;
                    }
                    this.h = str4 + ": empty content";
                    str7 = null;
                    if (str7 != null) {
                    }
                    d(arrayList3);
                    return str7;
                }
                if (i2 == 400 && str2 != null && AbstractC1564Pa2.x(str6, "thinking", true)) {
                    return b(str2, i, null);
                }
                abstractC5387kh0 = a3.b;
                if (abstractC5387kh0 == null) {
                    List list = AbstractC5387kh0.b;
                    abstractC5387kh0 = AbstractC5078jS2.c(c8886yh0.a, str6);
                    if (abstractC5387kh0 == null) {
                        abstractC5387kh0 = new C3883eh0(c8886yh0.a, "");
                    }
                }
                if (!(abstractC5387kh0 instanceof C3382ch0)) {
                    String str10 = str3;
                    if (abstractC5387kh0 instanceof C2881ah0) {
                        this.h = AbstractC3637di0.l(str4, c8886yh0.a, " HTTP ", ": key refused ", AbstractC1564Pa2.p0(100, str6));
                        this.i = EnumC3257cC.U;
                        d(arrayList3);
                        return null;
                    }
                    boolean z2 = abstractC5387kh0 instanceof C3132bh0;
                    if (z2 ? true : abstractC5387kh0 instanceof C4886ih0 ? true : abstractC5387kh0 instanceof C5136jh0) {
                        Long l2 = z2 ? ((C3132bh0) abstractC5387kh0).f : abstractC5387kh0 instanceof C4886ih0 ? ((C4886ih0) abstractC5387kh0).f : abstractC5387kh0 instanceof C5136jh0 ? ((C5136jh0) abstractC5387kh0).f : null;
                        l = Long.valueOf(Math.min(l != null ? l.longValue() : Long.MAX_VALUE, l2 != null ? l2.longValue() : 30000L));
                        this.h = AbstractC2628Zg2.l(str4, " busy (429 rate limit, ", abstractC5387kh0.a.name().toLowerCase(Locale.ROOT), str10);
                        arrayList2.add(abstractC5387kh0.a);
                        Objects.toString(abstractC5387kh0.a);
                        a = str5;
                        g = arrayList;
                    } else if (abstractC5387kh0 instanceof C2626Zg0) {
                        this.h = str4.concat(" busy (429 rate limit, day quota)");
                        arrayList2.add(EnumC3257cC.O);
                    } else if (!(abstractC5387kh0 instanceof C4134fh0 ? true : abstractC5387kh0 instanceof C4636hh0)) {
                        if (c8886yh0.a != 400) {
                            break;
                        }
                        z = true;
                        if (!AbstractC1564Pa2.x(str6, "model", true)) {
                            break;
                        }
                        this.h = str4.concat(" unavailable (400)");
                        arrayList2.add(EnumC3257cC.a0);
                        a = str5;
                        g = arrayList;
                    } else {
                        this.h = IB0.g(c8886yh0.a, str4, " busy (", str10);
                        arrayList2.add(abstractC5387kh0.a);
                    }
                } else {
                    this.h = AbstractC3637di0.l(str4, c8886yh0.a, " unavailable (", ((C3382ch0) abstractC5387kh0).g ? ", not on this key's tier" : "", str3);
                    arrayList2.add(EnumC3257cC.W);
                    C2210Vg0 c2210Vg02 = C6887qh0.a;
                    C6887qh0.f(this.a);
                }
            }
            z = true;
            a = str5;
            g = arrayList;
        }
        this.h = AbstractC3637di0.l(str4, c8886yh0.a, " HTTP ", ": ", AbstractC1564Pa2.p0(120, str6));
        this.i = abstractC5387kh0.a;
        AbstractC1564Pa2.p0(200, str6);
        d(arrayList3);
        return null;
    }

    public final String c(String str, String str2) {
        H30 h30 = H30.N;
        boolean z = this.c;
        return b(a(str, str2, h30, z), AbstractC6329oS2.a(str, 0, str2), z ? a(str, str2, h30, false) : null);
    }
}
