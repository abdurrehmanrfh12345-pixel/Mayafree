package defpackage;

import android.content.Context;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class MJ1 implements InterfaceC6659pm2 {
    public final CJ1 a;
    public final C9014zC2 b;
    public final List c = TK.m("send_report", "list_report_formats", "save_report_format", "delete_report_format");

    public MJ1(Context context) {
        this.a = CJ1.f.p(context);
        this.b = new C9014zC2(context);
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.c;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("send_report"), C0573Fm2.a("list_report_formats"), C0573Fm2.a("save_report_format"), C0573Fm2.a("delete_report_format"));
    }

    @Override // defpackage.InterfaceC6659pm2
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        switch (str.hashCode()) {
            case -1734431282:
                if (str.equals("delete_report_format")) {
                    return KX2.h(AbstractC7349sY.b, new GJ1(this, jSONObject, null), cs);
                }
                break;
            case -643313120:
                if (str.equals("save_report_format")) {
                    return KX2.h(AbstractC7349sY.b, new FJ1(this, jSONObject, null), cs);
                }
                break;
            case -154175029:
                if (str.equals("send_report")) {
                    return d(AbstractC8195vw.k("name", jSONObject), jSONObject.optString("values"), jSONObject.optBoolean("confirmed", false), cs);
                }
                break;
            case 633814290:
                if (str.equals("list_report_formats")) {
                    return KX2.h(AbstractC7349sY.b, new EJ1(this, null), cs);
                }
                break;
        }
        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x02e6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x033a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, String str2, boolean z, CS cs) {
        HJ1 hj1;
        int i;
        boolean z2;
        MJ1 mj1;
        String str3;
        String str4;
        List list;
        List list2;
        String str5;
        DJ1 dj1;
        MJ1 mj12;
        boolean z3;
        List list3;
        Map map;
        int i2;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        DJ1 dj12;
        MJ1 mj13;
        int i3;
        Map map2;
        String str11;
        Object Q;
        String str12;
        Map map3;
        MJ1 mj14;
        String str13;
        int i4;
        DJ1 dj13;
        PB2 pb2;
        DJ1 dj14;
        String str14;
        if (cs instanceof HJ1) {
            hj1 = (HJ1) cs;
            int i5 = hj1.Z;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                hj1.Z = i5 - Integer.MIN_VALUE;
                Object obj = hj1.X;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = hj1.Z;
                if (i != 0) {
                    LX2.c(obj);
                    LV lv = AbstractC7349sY.b;
                    LJ1 lj1 = new LJ1(this, null);
                    hj1.Q = this;
                    hj1.R = str;
                    hj1.S = str2;
                    z2 = z;
                    hj1.V = z2;
                    hj1.Z = 1;
                    obj = KX2.h(lv, lj1, hj1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    mj1 = this;
                    str3 = str;
                    str4 = str2;
                } else if (i == 1) {
                    boolean z4 = hj1.V;
                    str4 = (String) hj1.S;
                    str3 = (String) hj1.R;
                    MJ1 mj15 = (MJ1) hj1.Q;
                    LX2.c(obj);
                    z2 = z4;
                    mj1 = mj15;
                } else if (i == 2) {
                    z3 = hj1.V;
                    list3 = (List) hj1.T;
                    str4 = (String) hj1.S;
                    str3 = (String) hj1.R;
                    mj12 = (MJ1) hj1.Q;
                    LX2.c(obj);
                    list2 = list3;
                    String str15 = str4;
                    dj1 = (DJ1) obj;
                    str5 = str15;
                    if (dj1 == null) {
                        if (str3.length() == 0) {
                            str3 = "—";
                        }
                        return AbstractC8195vw.s("success", "message", "'" + ((Object) str3) + "' se koi report format match nahi hua. Ye saved hain: " + SK.R(list2, ", ", null, null, XD1.c0, 30) + ". User se poochho kaunsi bhejni hai.", false);
                    }
                    C6534pH1 c6534pH1 = AbstractC8791yJ1.a;
                    if (AbstractC2396Xa2.p(str5)) {
                        map = I30.N;
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Iterator it = AbstractC1564Pa2.S(str5).iterator();
                        while (it.hasNext()) {
                            String obj2 = AbstractC1564Pa2.s0(AbstractC1564Pa2.X("-", AbstractC1564Pa2.s0((String) it.next()).toString())).toString();
                            if (obj2.length() != 0) {
                                int length = obj2.length();
                                int i6 = 0;
                                while (i6 < length) {
                                    char charAt = obj2.charAt(i6);
                                    if (charAt == '=' || charAt == ':') {
                                        i2 = 1;
                                        break;
                                    }
                                    i6++;
                                }
                                i2 = 1;
                                i6 = -1;
                                if (i6 > 0) {
                                    String d = AbstractC8791yJ1.d(obj2.substring(0, i6));
                                    String obj3 = AbstractC1564Pa2.s0(obj2.substring(i6 + i2)).toString();
                                    if (d.length() > 0 && obj3.length() > 0) {
                                        linkedHashMap.put(d, obj3);
                                    }
                                }
                            }
                        }
                        map = linkedHashMap;
                    }
                    C6534pH1 c6534pH12 = AbstractC8791yJ1.a;
                    String str16 = dj1.e;
                    DateTimeFormatter dateTimeFormatter = AbstractC8041vJ1.a;
                    LocalDateTime now = LocalDateTime.now();
                    str6 = "";
                    C8541xJ1 b = AbstractC8791yJ1.b(map, CP0.f(new C1727Qp1(EnumC8291wJ1.N, now.format(AbstractC8041vJ1.a)), new C1727Qp1(EnumC8291wJ1.O, now.format(AbstractC8041vJ1.b)), new C1727Qp1(EnumC8291wJ1.P, now.format(AbstractC8041vJ1.c)), new C1727Qp1(EnumC8291wJ1.Q, now.format(AbstractC8041vJ1.d))), str16);
                    if (!b.b.isEmpty()) {
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.k(SK.R(b.b, ", ", null, null, null, 62), ".\nUser se ek-ek karke natural tarike se poochho (list mat padho), phir `send_report` dobara call karo values me `key=value` har line pe. Date/time apne aap bhar jaata hai.", dj1.f.isEmpty() ? str6 : AbstractC1815Rl1.g("\nLast time ye bheja tha: ", SK.R(dj1.f.entrySet(), ", ", null, null, XD1.b0, 30), " (user 'kal jaisa hi' bole to yahi value dobara bhej dena — apne se maan ke mat bharna)."), AbstractC8195vw.o("NEED_VALUES — '", dj1.b, "' (", dj1.c, ") ke liye ye value chahiye: ")), true);
                    }
                    str7 = b.a;
                    str8 = dj1.c;
                    if (dj1.d) {
                        str9 = null;
                        str10 = str8;
                        dj12 = dj1;
                        mj13 = mj12;
                        i3 = 1;
                        map2 = map;
                        str11 = str7;
                        if (i3 == 0) {
                        }
                        mj13.b.b = false;
                        C9014zC2 c9014zC2 = mj13.b;
                        boolean z5 = dj12.d;
                        hj1.Q = mj13;
                        hj1.R = dj12;
                        hj1.S = map2;
                        hj1.T = str11;
                        hj1.U = str10;
                        hj1.W = i3;
                        hj1.Z = 4;
                        MJ1 mj16 = mj13;
                        DJ1 dj15 = dj12;
                        Q = c9014zC2.Q(str10, str11, z5, false, hj1);
                        if (Q != enumC7579tT) {
                        }
                    } else {
                        LV lv2 = AbstractC7349sY.b;
                        str9 = null;
                        JJ1 jj1 = new JJ1(mj12, str8, null);
                        hj1.Q = mj12;
                        hj1.R = dj1;
                        hj1.S = map;
                        hj1.T = str7;
                        hj1.U = str8;
                        hj1.V = z3;
                        hj1.Z = 3;
                        obj = KX2.h(lv2, jj1, hj1);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        if (!((Boolean) obj).booleanValue()) {
                        }
                        str10 = str8;
                        dj12 = dj1;
                        mj13 = mj12;
                        i3 = 1;
                        map2 = map;
                        str11 = str7;
                        if (i3 == 0) {
                        }
                        mj13.b.b = false;
                        C9014zC2 c9014zC22 = mj13.b;
                        boolean z52 = dj12.d;
                        hj1.Q = mj13;
                        hj1.R = dj12;
                        hj1.S = map2;
                        hj1.T = str11;
                        hj1.U = str10;
                        hj1.W = i3;
                        hj1.Z = 4;
                        MJ1 mj162 = mj13;
                        DJ1 dj152 = dj12;
                        Q = c9014zC22.Q(str10, str11, z52, false, hj1);
                        if (Q != enumC7579tT) {
                        }
                    }
                } else {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            str14 = (String) hj1.R;
                            dj14 = (DJ1) hj1.Q;
                            LX2.c(obj);
                            return AbstractC8195vw.s("success", "message", AT0.i("'", dj14.b, "' report '", str14, "' pe bhej di ✅ (values yaad rakh li hain — agli baar bata dungi kal kya bheja tha)."), true);
                        }
                        i4 = hj1.W;
                        String str17 = hj1.U;
                        String str18 = (String) hj1.T;
                        map3 = (Map) hj1.S;
                        DJ1 dj16 = (DJ1) hj1.R;
                        MJ1 mj17 = (MJ1) hj1.Q;
                        LX2.c(obj);
                        dj13 = dj16;
                        str9 = null;
                        str12 = str18;
                        str13 = str17;
                        mj14 = mj17;
                        pb2 = (PB2) obj;
                        if (pb2 instanceof OB2) {
                            if (!(pb2 instanceof NB2)) {
                                throw new RuntimeException();
                            }
                            if (i4 != 0) {
                                JT1.e(JT1.a, str13, str12);
                            }
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Report nahi bhej payi: ", ((NB2) pb2).a, " — message ready hai, dobara try karun?"), false);
                        }
                        LV lv3 = AbstractC7349sY.b;
                        IJ1 ij1 = new IJ1(mj14, dj13, map3, str12, null);
                        hj1.Q = dj13;
                        hj1.R = str13;
                        hj1.S = str9;
                        hj1.T = str9;
                        hj1.U = str9;
                        hj1.Z = 5;
                        if (KX2.h(lv3, ij1, hj1) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        dj14 = dj13;
                        str14 = str13;
                        return AbstractC8195vw.s("success", "message", AT0.i("'", dj14.b, "' report '", str14, "' pe bhej di ✅ (values yaad rakh li hain — agli baar bata dungi kal kya bheja tha)."), true);
                    }
                    z3 = hj1.V;
                    str8 = hj1.U;
                    str7 = (String) hj1.T;
                    map = (Map) hj1.S;
                    dj1 = (DJ1) hj1.R;
                    mj12 = (MJ1) hj1.Q;
                    LX2.c(obj);
                    str6 = "";
                    str9 = null;
                    if (!((Boolean) obj).booleanValue()) {
                        str10 = str8;
                        dj12 = dj1;
                        mj13 = mj12;
                        i3 = 0;
                        map2 = map;
                        str11 = str7;
                        if (i3 == 0 && (!z3 || !JT1.b(str10, str11))) {
                            JT1.e(JT1.a, str10, str11);
                            String str19 = z3 ? "(Pehli hi call me confirmed=true tha, isliye rok diya — group me bina poochhe message nahi ja sakta.)" : str6;
                            StringBuilder o = AbstractC8195vw.o("CONFIRM_REQUIRED — abhi bheja NAHI hai. '", str10, "' pe ye message jayega:\n\n", str11, "\n\nYe user ko sunao aur poochho bhej dun? Saaf 'haan' ke baad `send_report` dobara call karo — same values ke saath aur confirmed=true. ");
                            o.append(str19);
                            return AbstractC8195vw.s("success", "message", o.toString(), true);
                        }
                        mj13.b.b = false;
                        C9014zC2 c9014zC222 = mj13.b;
                        boolean z522 = dj12.d;
                        hj1.Q = mj13;
                        hj1.R = dj12;
                        hj1.S = map2;
                        hj1.T = str11;
                        hj1.U = str10;
                        hj1.W = i3;
                        hj1.Z = 4;
                        MJ1 mj1622 = mj13;
                        DJ1 dj1522 = dj12;
                        Q = c9014zC222.Q(str10, str11, z522, false, hj1);
                        if (Q != enumC7579tT) {
                            return enumC7579tT;
                        }
                        str12 = str11;
                        map3 = map2;
                        mj14 = mj1622;
                        str13 = str10;
                        obj = Q;
                        i4 = i3;
                        dj13 = dj1522;
                        pb2 = (PB2) obj;
                        if (pb2 instanceof OB2) {
                        }
                    }
                    str10 = str8;
                    dj12 = dj1;
                    mj13 = mj12;
                    i3 = 1;
                    map2 = map;
                    str11 = str7;
                    if (i3 == 0) {
                    }
                    mj13.b.b = false;
                    C9014zC2 c9014zC2222 = mj13.b;
                    boolean z5222 = dj12.d;
                    hj1.Q = mj13;
                    hj1.R = dj12;
                    hj1.S = map2;
                    hj1.T = str11;
                    hj1.U = str10;
                    hj1.W = i3;
                    hj1.Z = 4;
                    MJ1 mj16222 = mj13;
                    DJ1 dj15222 = dj12;
                    Q = c9014zC2222.Q(str10, str11, z5222, false, hj1);
                    if (Q != enumC7579tT) {
                    }
                }
                list = (List) obj;
                if (!list.isEmpty()) {
                    return AbstractC8195vw.s("success", "message", "Abhi koi report format save nahi hai. User se format poochh ke `save_report_format` se save kar lo, ya wo khud Settings → WhatsApp groups & reports me add kar sakte hain.", false);
                }
                if (str3.length() > 0) {
                    LV lv4 = AbstractC7349sY.b;
                    KJ1 kj1 = new KJ1(mj1, str3, null);
                    hj1.Q = mj1;
                    hj1.R = str3;
                    hj1.S = str4;
                    hj1.T = list;
                    hj1.V = z2;
                    hj1.Z = 2;
                    Object h = KX2.h(lv4, kj1, hj1);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    list3 = list;
                    obj = h;
                    boolean z6 = z2;
                    mj12 = mj1;
                    z3 = z6;
                    list2 = list3;
                    String str152 = str4;
                    dj1 = (DJ1) obj;
                    str5 = str152;
                    if (dj1 == null) {
                    }
                } else {
                    if (list.size() == 1) {
                        DJ1 dj17 = (DJ1) SK.K(list);
                        list2 = list;
                        str5 = str4;
                        dj1 = dj17;
                    } else {
                        list2 = list;
                        str5 = str4;
                        dj1 = null;
                    }
                    boolean z7 = z2;
                    mj12 = mj1;
                    z3 = z7;
                    if (dj1 == null) {
                    }
                }
            }
        }
        hj1 = new HJ1(this, cs);
        Object obj4 = hj1.X;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = hj1.Z;
        if (i != 0) {
        }
        list = (List) obj4;
        if (!list.isEmpty()) {
        }
    }
}
