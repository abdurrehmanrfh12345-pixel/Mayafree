package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Fu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0602Fu {
    public static final C0602Fu a = new Object();
    public static final List b = TK.m("gemini-3.5-flash-lite", "gemini-3.1-flash-lite", "gemini-2.5-flash-lite", "gemini-flash-latest");
    public static final AS c = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
    public static final C0021Ae2 d = new C0021Ae2(C8429ws.T);

    public static final C0186Bu a(String str, String str2) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        JSONArray optJSONArray;
        JSONObject optJSONObject3;
        String optString;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("contents", new JSONArray().put(AbstractC8195vw.q("role", "user").put("parts", new JSONArray().put(new JSONObject().put("text", str2)))));
        jSONObject.put("generationConfig", new JSONObject().put("maxOutputTokens", 16).put("temperature", 0));
        String jSONObject2 = jSONObject.toString();
        Iterator it = b.iterator();
        String str3 = "no model answered";
        while (true) {
            String str4 = null;
            if (!it.hasNext()) {
                return new C0186Bu(null, "", str3);
            }
            String str5 = (String) it.next();
            AbstractC6829qS2 b2 = C9136zh0.a.b(str5, jSONObject2, str, (C0868Ii1) d.getValue());
            if (b2 instanceof C8386wh0) {
                return new C0186Bu(null, str5, AbstractC5894mj.s("relay ", ((C8386wh0) b2).a));
            }
            if (b2 instanceof C8636xh0) {
                str3 = str5.concat(" no response");
            } else if (b2 instanceof C8886yh0) {
                C8886yh0 c8886yh0 = (C8886yh0) b2;
                int i = c8886yh0.a;
                if (200 <= i && i < 300) {
                    try {
                        JSONArray optJSONArray2 = new JSONObject(c8886yh0.b).optJSONArray("candidates");
                        if (optJSONArray2 != null && (optJSONObject = optJSONArray2.optJSONObject(0)) != null && (optJSONObject2 = optJSONObject.optJSONObject("content")) != null && (optJSONArray = optJSONObject2.optJSONArray("parts")) != null && (optJSONObject3 = optJSONArray.optJSONObject(0)) != null && (optString = optJSONObject3.optString("text")) != null) {
                            if (!AbstractC2396Xa2.p(optString)) {
                                str4 = optString;
                            }
                        }
                    } catch (Exception unused) {
                    }
                    return new C0186Bu(str4, str5, str4 == null ? str5.concat(" empty reply") : "");
                }
                str3 = AbstractC4244g8.k(str5, i, " http ");
                int i2 = c8886yh0.a;
                if (i2 != 404 && i2 != 400 && i2 != 429 && i2 != 500 && i2 != 502 && i2 != 503) {
                    return new C0186Bu(null, str5, str3);
                }
            } else {
                continue;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum b(String str, String str2, String str3, CS cs) {
        C0290Cu c0290Cu;
        int i;
        String str4;
        String str5;
        C0602Fu c0602Fu;
        String str6;
        EnumC6938qu enumC6938qu;
        String str7;
        String obj;
        String t0;
        List m;
        if (cs instanceof C0290Cu) {
            c0290Cu = (C0290Cu) cs;
            int i2 = c0290Cu.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0290Cu.U = i2 - Integer.MIN_VALUE;
                Object obj2 = c0290Cu.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0290Cu.U;
                EnumC6938qu enumC6938qu2 = EnumC6938qu.P;
                if (i != 0) {
                    LX2.c(obj2);
                    String obj3 = AbstractC1564Pa2.s0(str3).toString();
                    if (obj3.length() == 0) {
                        return enumC6938qu2;
                    }
                    EnumC6938qu enumC6938qu3 = AbstractC2161Uu.c(obj3).a;
                    if (enumC6938qu3 != null) {
                        File file = W5.a;
                        W5.c("CALL brain not asked — list=" + enumC6938qu3 + " heard=\"" + AbstractC1564Pa2.p0(60, obj3) + "\"");
                        return enumC6938qu3;
                    }
                    if (str.length() == 0) {
                        C5744m71 c5744m71 = C2586Yw0.a;
                        if (!C2586Yw0.a()) {
                            File file2 = W5.a;
                            AbstractC8195vw.v("CALL brain unavailable (no key, no relay) — list=none heard=\"", AbstractC1564Pa2.p0(60, obj3), "\"");
                            return enumC6938qu2;
                        }
                    }
                    C0498Eu c0498Eu = new C0498Eu(KX2.b(c, null, new C0394Du(str, str2, obj3, null), 3), null);
                    c0290Cu.Q = this;
                    c0290Cu.R = obj3;
                    c0290Cu.U = 1;
                    str4 = " heard=\"";
                    Object e = AbstractC6067nP2.e(3000L, c0498Eu, c0290Cu);
                    if (e == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str5 = obj3;
                    obj2 = e;
                    c0602Fu = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str5 = c0290Cu.R;
                    c0602Fu = c0290Cu.Q;
                    LX2.c(obj2);
                    str4 = " heard=\"";
                }
                C0186Bu c0186Bu = (C0186Bu) obj2;
                str6 = c0186Bu == null ? c0186Bu.a : null;
                c0602Fu.getClass();
                if (str6 != null && (obj = AbstractC1564Pa2.s0(str6).toString()) != null && (t0 = AbstractC1564Pa2.t0(obj.toLowerCase(Locale.ROOT), '\"', '\'', '.', '!', ' ', '\n')) != null) {
                    m = XT1.m(new C0893Io2(C6534pH1.c(new C6534pH1("[a-z_]+"), t0), C2908ao.a0));
                    if (!m.contains("accept")) {
                        enumC6938qu = EnumC6938qu.N;
                    } else if (m.contains("reject")) {
                        enumC6938qu = EnumC6938qu.O;
                    } else if (m.contains("none") || m.contains("ignore")) {
                        enumC6938qu = enumC6938qu2;
                    }
                    if (enumC6938qu != null) {
                        Set set = AbstractC1541Ov.a;
                        if (enumC6938qu != enumC6938qu2) {
                            List d0 = AbstractC1564Pa2.d0(AbstractC5749m82.h(AbstractC5749m82.e(str5)), new char[]{' '}, 0, 6);
                            ArrayList arrayList = new ArrayList();
                            for (Object obj4 : d0) {
                                if (((String) obj4).length() > 0) {
                                    arrayList.add(obj4);
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                C1727Qp1 c1727Qp1 = AbstractC1437Nv.a[enumC6938qu.ordinal()] == 1 ? new C1727Qp1(AbstractC1541Ov.a, AbstractC1541Ov.b) : new C1727Qp1(AbstractC1541Ov.c, AbstractC1541Ov.d);
                                Set set2 = (Set) c1727Qp1.N;
                                List list = (List) c1727Qp1.O;
                                if (!arrayList.isEmpty()) {
                                    Iterator it = arrayList.iterator();
                                    loop1: while (it.hasNext()) {
                                        String str8 = (String) it.next();
                                        if (set2.contains(str8)) {
                                            break;
                                        }
                                        if (!(list instanceof Collection) || !list.isEmpty()) {
                                            Iterator it2 = list.iterator();
                                            while (it2.hasNext()) {
                                                if (AbstractC2396Xa2.u(str8, (String) it2.next(), false)) {
                                                    break loop1;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            File file3 = W5.a;
                            String str9 = c0186Bu != null ? c0186Bu.b : null;
                            String p0 = AbstractC1564Pa2.p0(60, str5);
                            StringBuilder sb = new StringBuilder("CALL brain=");
                            sb.append(enumC6938qu);
                            sb.append(" REFUSED — no word in it is about a call, model=");
                            sb.append(str9);
                            sb.append(str4);
                            AbstractC8195vw.z(sb, p0, "\"");
                            enumC6938qu = enumC6938qu2;
                        }
                    }
                    if (enumC6938qu == null) {
                        File file4 = W5.a;
                        String str10 = c0186Bu != null ? c0186Bu.b : null;
                        String p02 = AbstractC1564Pa2.p0(60, str5);
                        StringBuilder sb2 = new StringBuilder("CALL brain=");
                        sb2.append(enumC6938qu);
                        sb2.append(" list=none model=");
                        sb2.append(str10);
                        sb2.append(str4);
                        AbstractC8195vw.z(sb2, p02, "\"");
                        return enumC6938qu;
                    }
                    File file5 = W5.a;
                    if (c0186Bu == null || (str7 = c0186Bu.c) == null) {
                        str7 = "no reply in 3000ms";
                    }
                    W5.c("CALL brain unavailable (" + str7 + ") — list=none heard=\"" + AbstractC1564Pa2.p0(60, str5) + "\"");
                    return enumC6938qu2;
                }
                enumC6938qu = null;
                if (enumC6938qu != null) {
                }
                if (enumC6938qu == null) {
                }
            }
        }
        c0290Cu = new C0290Cu(this, cs);
        Object obj22 = c0290Cu.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0290Cu.U;
        EnumC6938qu enumC6938qu22 = EnumC6938qu.P;
        if (i != 0) {
        }
        C0186Bu c0186Bu2 = (C0186Bu) obj22;
        if (c0186Bu2 == null) {
        }
        c0602Fu.getClass();
        if (str6 != null) {
            m = XT1.m(new C0893Io2(C6534pH1.c(new C6534pH1("[a-z_]+"), t0), C2908ao.a0));
            if (!m.contains("accept")) {
            }
            if (enumC6938qu != null) {
            }
            if (enumC6938qu == null) {
            }
        }
        enumC6938qu = null;
        if (enumC6938qu != null) {
        }
        if (enumC6938qu == null) {
        }
    }
}
