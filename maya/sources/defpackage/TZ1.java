package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class TZ1 {
    public static final TZ1 a = new Object();
    public static final M92 b = AbstractC8066vP2.b(MZ1.a);
    public static final AS c = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x010b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v12, types: [H30] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v2, types: [CS, QZ1] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(FI fi, CS cs, Context context, String str) {
        CS cs2;
        int i;
        Object h;
        JK jk;
        KZ1 kz1;
        String str2;
        D51 d51;
        Iterator it;
        Object obj;
        String str3;
        String str4;
        boolean z;
        String str5;
        KZ1 kz12;
        FI fi2;
        D51 d512;
        String str6;
        JK jk2;
        FI fi3;
        String str7;
        String str8;
        KZ1 kz13;
        JK jk3;
        Object a2;
        String str9;
        FI fi4;
        JK jk4;
        HZ1 hz1;
        ?? r0;
        T51 l51;
        HZ1 hz12;
        T51 t51;
        FI fi5;
        KZ1 kz14;
        Object h2;
        D51 d513;
        C7605tZ1 c7605tZ1;
        FI fi6;
        boolean booleanValue;
        List c2;
        FI fi7 = fi;
        if (cs instanceof QZ1) {
            QZ1 qz1 = (QZ1) cs;
            int i2 = qz1.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qz1.X = i2 - Integer.MIN_VALUE;
                cs2 = qz1;
                Object obj2 = cs2.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = cs2.X;
                if (i != 0) {
                    LX2.c(obj2);
                    JK jk5 = new JK(context);
                    KZ1 kz15 = new KZ1(context);
                    LV lv = AbstractC7349sY.b;
                    SZ1 sz1 = new SZ1(jk5, fi7, null);
                    cs2.Q = fi7;
                    cs2.R = str;
                    cs2.S = jk5;
                    cs2.T = kz15;
                    cs2.X = 1;
                    h = KX2.h(lv, sz1, cs2);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    jk = jk5;
                    kz1 = kz15;
                    str2 = str;
                } else if (i == 1) {
                    KZ1 kz16 = (KZ1) cs2.T;
                    JK jk6 = (JK) cs2.S;
                    String str10 = (String) cs2.R;
                    FI fi8 = cs2.Q;
                    LX2.c(obj2);
                    kz1 = kz16;
                    fi7 = fi8;
                    jk = jk6;
                    h = obj2;
                    str2 = str10;
                } else if (i == 2) {
                    str8 = cs2.V;
                    d51 = cs2.U;
                    kz13 = (KZ1) cs2.T;
                    jk3 = (JK) cs2.S;
                    str7 = (String) cs2.R;
                    fi3 = cs2.Q;
                    LX2.c(obj2);
                    z = true;
                    hz1 = (HZ1) obj2;
                    if (hz1 instanceof EZ1) {
                        return c(fi3, str7, hz1, false);
                    }
                    JSONObject jSONObject = ((EZ1) hz1).a;
                    if (!jSONObject.optBoolean("success", false)) {
                        return b(fi3, str7, W51.d(jSONObject));
                    }
                    U51 c3 = AbstractC3717e13.c(jSONObject.optJSONObject("plan"));
                    if (c3 == null || !TX2.b(c3.a, "active")) {
                        return b(fi3, str7, new N51(c3, TX2.b(c3 != null ? c3.a : null, "expired")));
                    }
                    if (!jSONObject.optBoolean("available", false)) {
                        String optString = jSONObject.optString("why");
                        if (TX2.b(optString, "taken") || AbstractC2396Xa2.p(optString)) {
                            JSONArray optJSONArray = jSONObject.optJSONArray("suggestions");
                            if (optJSONArray != null) {
                                C9204zy0 v = BU2.v(0, optJSONArray.length());
                                ArrayList arrayList = new ArrayList(UK.t(v, 10));
                                C8954yy0 it2 = v.iterator();
                                while (it2.P) {
                                    arrayList.add(optJSONArray.optString(it2.a()));
                                }
                                r0 = new ArrayList();
                                Iterator it3 = arrayList.iterator();
                                while (it3.hasNext()) {
                                    Object next = it3.next();
                                    if (AbstractC2396Xa2.p((String) next) ^ z) {
                                        r0.add(next);
                                    }
                                }
                            } else {
                                r0 = H30.N;
                            }
                            l51 = new L51(str7, r0);
                        } else {
                            l51 = new F51(str7, optString, jSONObject.optString("detail"));
                        }
                        return b(fi3, str7, l51);
                    }
                    kz12 = kz13;
                    jk2 = jk3;
                    fi2 = fi3;
                    str5 = str8;
                    d512 = d51;
                    str6 = str7;
                    Map map = d512.a;
                    cs2.Q = fi2;
                    cs2.R = str6;
                    cs2.S = jk2;
                    cs2.T = kz12;
                    cs2.U = d512;
                    cs2.V = null;
                    cs2.X = 3;
                    kz12.getClass();
                    a2 = kz12.a("deploy", 85000L, new C8036vI0(str6, str5, (LinkedHashMap) map, 28), cs2);
                    if (a2 != enumC7579tT) {
                        return enumC7579tT;
                    }
                    str9 = str6;
                    fi4 = fi2;
                    jk4 = jk2;
                    obj2 = a2;
                    hz12 = (HZ1) obj2;
                    if (hz12 instanceof EZ1) {
                    }
                } else {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c7605tZ1 = (C7605tZ1) cs2.T;
                            t51 = (T51) cs2.S;
                            d513 = (D51) cs2.R;
                            fi6 = cs2.Q;
                            LX2.c(obj2);
                            z = true;
                            booleanValue = ((Boolean) obj2).booleanValue();
                            Set set = W51.a;
                            c2 = W51.c((LinkedHashMap) d513.a);
                            StringBuilder sb = new StringBuilder();
                            if (!booleanValue) {
                                sb.append(" It was published, but this phone could not open it yet; a new address can take a minute.");
                            }
                            if (c2.isEmpty() ^ z) {
                                sb.append(AbstractC5894mj.n(AbstractC8195vw.l(" The page links to ", c2.size(), " file", c2.size() != z ? "s" : "", " that "), c2.size() == z ? "is" : "are", " not in the project: ", SK.R(SK.l0(c2, 3), ", ", null, null, null, 62), "."));
                            }
                            K51 k51 = (K51) t51;
                            return new LZ1(fi6.b, k51.a, new C7605tZ1(c7605tZ1.d, c7605tZ1.b, AbstractC5894mj.j(c7605tZ1.c, sb.toString()), c7605tZ1.a), k51.b);
                        }
                        T51 t512 = (T51) cs2.T;
                        D51 d514 = (D51) cs2.S;
                        kz14 = (KZ1) cs2.R;
                        fi5 = cs2.Q;
                        LX2.c(obj2);
                        z = true;
                        t51 = t512;
                        d512 = d514;
                        C6534pH1 c6534pH1 = CZ1.a;
                        C7605tZ1 d = CZ1.d(t51);
                        cs2.Q = fi5;
                        cs2.R = d512;
                        cs2.S = t51;
                        cs2.T = d;
                        cs2.X = 5;
                        kz14.getClass();
                        h2 = KX2.h(AbstractC7349sY.b, new JZ1(((K51) t51).b, null), cs2);
                        if (h2 != enumC7579tT) {
                            return enumC7579tT;
                        }
                        d513 = d512;
                        c7605tZ1 = d;
                        obj2 = h2;
                        fi6 = fi5;
                        booleanValue = ((Boolean) obj2).booleanValue();
                        Set set2 = W51.a;
                        c2 = W51.c((LinkedHashMap) d513.a);
                        StringBuilder sb2 = new StringBuilder();
                        if (!booleanValue) {
                        }
                        if (c2.isEmpty() ^ z) {
                        }
                        K51 k512 = (K51) t51;
                        return new LZ1(fi6.b, k512.a, new C7605tZ1(c7605tZ1.d, c7605tZ1.b, AbstractC5894mj.j(c7605tZ1.c, sb2.toString()), c7605tZ1.a), k512.b);
                    }
                    d512 = cs2.U;
                    KZ1 kz17 = (KZ1) cs2.T;
                    jk4 = (JK) cs2.S;
                    str9 = (String) cs2.R;
                    fi4 = cs2.Q;
                    LX2.c(obj2);
                    kz12 = kz17;
                    z = true;
                    hz12 = (HZ1) obj2;
                    if (hz12 instanceof EZ1) {
                        return c(fi4, str9, hz12, z);
                    }
                    T51 d2 = W51.d(((EZ1) hz12).a);
                    if (!(d2 instanceof K51)) {
                        return b(fi4, str9, d2);
                    }
                    LV lv2 = AbstractC7349sY.b;
                    RZ1 rz1 = new RZ1(jk4, d2, fi4, null);
                    cs2.Q = fi4;
                    cs2.R = kz12;
                    cs2.S = d512;
                    cs2.T = d2;
                    cs2.U = null;
                    cs2.X = 4;
                    if (KX2.h(lv2, rz1, cs2) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    t51 = d2;
                    fi5 = fi4;
                    kz14 = kz12;
                    C6534pH1 c6534pH12 = CZ1.a;
                    C7605tZ1 d3 = CZ1.d(t51);
                    cs2.Q = fi5;
                    cs2.R = d512;
                    cs2.S = t51;
                    cs2.T = d3;
                    cs2.X = 5;
                    kz14.getClass();
                    h2 = KX2.h(AbstractC7349sY.b, new JZ1(((K51) t51).b, null), cs2);
                    if (h2 != enumC7579tT) {
                    }
                }
                d51 = (D51) h;
                it = d51.a.keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = it.next();
                        String str11 = (String) obj;
                        if (TX2.b(str11, fi7.e) && BI.b(str11)) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                str3 = (String) obj;
                if (str3 != null) {
                    Set set3 = BI.a;
                    String e = BI.e(SK.q0(d51.a.keySet()));
                    if (e == null || !BI.b(e)) {
                        e = null;
                    }
                    if (e == null) {
                        return b(fi7, str2, new G51("empty", ""));
                    }
                    str4 = e;
                } else {
                    str4 = str3;
                }
                if (TX2.b(fi7.j, str2)) {
                    cs2.Q = fi7;
                    cs2.R = str2;
                    cs2.S = jk;
                    cs2.T = kz1;
                    cs2.U = d51;
                    cs2.V = str4;
                    cs2.X = 2;
                    kz1.getClass();
                    JK jk7 = jk;
                    KZ1 kz18 = kz1;
                    z = true;
                    Object a3 = kz1.a("check", 25000L, new C3334cV0(str2, 25), cs2);
                    if (a3 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    fi3 = fi7;
                    str7 = str2;
                    obj2 = a3;
                    str8 = str4;
                    kz13 = kz18;
                    jk3 = jk7;
                    hz1 = (HZ1) obj2;
                    if (hz1 instanceof EZ1) {
                    }
                } else {
                    z = true;
                    str5 = str4;
                    kz12 = kz1;
                    fi2 = fi7;
                    d512 = d51;
                    str6 = str2;
                    jk2 = jk;
                    Map map2 = d512.a;
                    cs2.Q = fi2;
                    cs2.R = str6;
                    cs2.S = jk2;
                    cs2.T = kz12;
                    cs2.U = d512;
                    cs2.V = null;
                    cs2.X = 3;
                    kz12.getClass();
                    a2 = kz12.a("deploy", 85000L, new C8036vI0(str6, str5, (LinkedHashMap) map2, 28), cs2);
                    if (a2 != enumC7579tT) {
                    }
                }
            }
        }
        cs2 = new DS(cs);
        Object obj22 = cs2.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = cs2.X;
        if (i != 0) {
        }
        d51 = (D51) h;
        it = d51.a.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
            }
        }
        str3 = (String) obj;
        if (str3 != null) {
        }
        if (TX2.b(fi7.j, str2)) {
        }
    }

    public static final LZ1 b(FI fi, String str, T51 t51) {
        String str2 = fi.b;
        C6534pH1 c6534pH1 = CZ1.a;
        return new LZ1(str2, str, CZ1.d(t51));
    }

    public static final LZ1 c(FI fi, String str, HZ1 hz1, boolean z) {
        String str2;
        String str3 = fi.b;
        if (hz1 instanceof FZ1) {
            C6534pH1 c6534pH1 = CZ1.a;
            str2 = CZ1.a(AbstractC4244g8.s(((FZ1) hz1).a), z);
        } else if (hz1 instanceof GZ1) {
            C6534pH1 c6534pH12 = CZ1.a;
            str2 = ((GZ1) hz1).a ? "The answer could not be trusted because this phone's date or time is wrong. Set the time to automatic and try again." : "Something answered that could not prove it was Maya's server. Try another network.";
        } else if (TX2.b(hz1, DZ1.a)) {
            str2 = "There is no licence key on this phone.";
        } else {
            if (!(hz1 instanceof EZ1)) {
                throw new RuntimeException();
            }
            str2 = "The server answered with nothing usable.";
        }
        return new LZ1(str3, str, new C7605tZ1(3, "No answer", str2, false));
    }
}
