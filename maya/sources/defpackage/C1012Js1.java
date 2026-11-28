package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* renamed from: Js1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1012Js1 {
    public static final C1012Js1 a = new Object();

    public static String a(C3677ds1 c3677ds1, long j) {
        long f = BU2.f((j - c3677ds1.f) / 60000, 0L);
        String R = SK.R(SK.m0(2, SK.E(c3677ds1.e)), ", ", null, null, null, 62);
        String g = AbstractC2396Xa2.p(R) ^ true ? AbstractC1815Rl1.g(", abhi ", R, " pe") : "";
        StringBuilder sb = new StringBuilder();
        sb.append(c3677ds1.d);
        sb.append(" step ho chuke, ");
        sb.append(f);
        return AbstractC6454oy.g(sb, " minute se", g);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Context context, JSONObject jSONObject, CS cs) {
        C0596Fs1 c0596Fs1;
        int i;
        String k;
        C1631Pr1 p;
        C1012Js1 c1012Js1;
        AbstractC0492Es1 abstractC0492Es1;
        C1012Js1 c1012Js12;
        C1012Js1 c1012Js13;
        C4175fr1 c4175fr1;
        String str;
        String concat;
        JSONObject s;
        if (cs instanceof C0596Fs1) {
            c0596Fs1 = (C0596Fs1) cs;
            int i2 = c0596Fs1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0596Fs1.V = i2 - Integer.MIN_VALUE;
                Object obj = c0596Fs1.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0596Fs1.V;
                if (i != 0) {
                    String h = AT0.h(obj, jSONObject, "query");
                    String lowerCase = AbstractC8195vw.k("type", jSONObject).toLowerCase(Locale.ROOT);
                    k = AbstractC8195vw.k("note", jSONObject);
                    p = C1631Pr1.s.p(context);
                    LV lv = AbstractC7349sY.b;
                    C0700Gs1 c0700Gs1 = new C0700Gs1(context, p, h, lowerCase, null);
                    c0596Fs1.Q = this;
                    c0596Fs1.R = k;
                    c0596Fs1.S = p;
                    c0596Fs1.V = 1;
                    obj = KX2.h(lv, c0700Gs1, c0596Fs1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1012Js1 = this;
                } else if (i == 1) {
                    p = c0596Fs1.S;
                    k = (String) c0596Fs1.R;
                    c1012Js1 = c0596Fs1.Q;
                    LX2.c(obj);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c1012Js13 = c0596Fs1.Q;
                        LX2.c(obj);
                        c4175fr1 = (C4175fr1) obj;
                        if (c4175fr1 != null) {
                            JSONObject s2 = AbstractC8195vw.s("success", "message", "File bhejna shuru nahi ho paya.", false);
                            if (!AbstractC2396Xa2.p("error")) {
                                s2.put("_reason", "error");
                            }
                            return s2;
                        }
                        c1012Js13.getClass();
                        C6432os1 c6432os1 = c4175fr1.a;
                        long j = c6432os1.d;
                        String n = AbstractC5894mj.n(new StringBuilder("'"), c6432os1.c, "' (", j >= 1048576 ? String.format(Locale.US, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(j / 1048576.0d)}, 1)) : AbstractC5894mj.g(Math.max(1L, j / 1024), " KB"), ")");
                        int C = AbstractC8195vw.C(c6432os1.h);
                        if (C == 0 || C == 1) {
                            JSONObject s3 = AbstractC8195vw.s("success", "message", IB0.g(c6432os1.b(), n, " bhejna chal raha hai (", "%). Poori pahunchne par main khud Boss ko bata dungi; dobara mat chalao. Rokna ho to PC hub me Cancel."), true);
                            if (AbstractC2396Xa2.p("unverified")) {
                                return s3;
                            }
                            s3.put("_reason", "unverified");
                            return s3;
                        }
                        if (C == 2) {
                            JSONObject s4 = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(n, " server pe hai, par PC ko khabar bhejne wala relay abhi band hai; relay judte hi khabar chali jayegi aur PC lete hi main bata dungi. Dobara mat bhejna."), true);
                            if (AbstractC2396Xa2.p("unverified")) {
                                return s4;
                            }
                            s4.put("_reason", "unverified");
                            return s4;
                        }
                        if (C == 3) {
                            JSONObject s5 = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(n, " server pe chadh gayi aur PC ko khabar chali gayi, par PC ne abhi tak li NAHI (PC band ya offline ho sakta hai; file 24 ghante rakhi rahegi). PC lete hi main Boss ko bata dungi. Abhi 'pahunch gayi' mat bolna, aur dobara mat bhejna."), true);
                            if (AbstractC2396Xa2.p("unverified")) {
                                return s5;
                            }
                            s5.put("_reason", "unverified");
                            return s5;
                        }
                        if (C == 4) {
                            String str2 = c6432os1.m;
                            String str3 = ".";
                            if (!AbstractC2396Xa2.p(str2)) {
                                str3 = AbstractC1815Rl1.g(": PC pe yahan rakhi hai: ", str2, ".");
                            } else {
                                String str4 = c6432os1.l;
                                if (!AbstractC2396Xa2.p(str4)) {
                                    str3 = AbstractC1815Rl1.g(": PC pe '", str4, "', Downloads/Maya Phone folder me.");
                                }
                            }
                            return AbstractC8195vw.s("success", "message", AbstractC3830eU.j(n, " PC pe pahunch gayi", str3), true);
                        }
                        EnumC6109na0 enumC6109na0 = EnumC6109na0.h0;
                        EnumC6109na0 enumC6109na02 = c6432os1.j;
                        if (enumC6109na02 == enumC6109na0) {
                            String str5 = c6432os1.k;
                            if (!AbstractC2396Xa2.p(str5)) {
                                str = " PC ne kaha: ".concat(str5);
                                String l = AbstractC2628Zg2.l(n, " PC tak NAHI gayi: ", C0493Es2.h(enumC6109na02), str);
                                if (enumC6109na02 != null || (r2 = enumC6109na02.N) == null) {
                                    String str6 = "failed";
                                }
                                concat = "file_".concat(str6);
                                s = AbstractC8195vw.s("success", "message", l, false);
                                if (concat == null && !AbstractC2396Xa2.p(concat)) {
                                    s.put("_reason", concat);
                                    return s;
                                }
                            }
                        }
                        str = "";
                        String l2 = AbstractC2628Zg2.l(n, " PC tak NAHI gayi: ", C0493Es2.h(enumC6109na02), str);
                        if (enumC6109na02 != null) {
                        }
                        String str62 = "failed";
                        concat = "file_".concat(str62);
                        s = AbstractC8195vw.s("success", "message", l2, false);
                        return concat == null ? s : s;
                    }
                    p = (C1631Pr1) c0596Fs1.R;
                    c1012Js12 = c0596Fs1.Q;
                    LX2.c(obj);
                    c0596Fs1.Q = c1012Js12;
                    c0596Fs1.R = null;
                    c0596Fs1.V = 3;
                    obj = p.f((String) obj, 25000L, c0596Fs1);
                    if (obj != enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1012Js13 = c1012Js12;
                    c4175fr1 = (C4175fr1) obj;
                    if (c4175fr1 != null) {
                    }
                }
                abstractC0492Es1 = (AbstractC0492Es1) obj;
                if (!(abstractC0492Es1 instanceof C0388Ds1)) {
                    return ((C0388Ds1) abstractC0492Es1).a;
                }
                if (!(abstractC0492Es1 instanceof C0284Cs1)) {
                    throw new RuntimeException();
                }
                C3673dr1 c3673dr1 = ((C0284Cs1) abstractC0492Es1).a;
                c0596Fs1.Q = c1012Js1;
                c0596Fs1.R = p;
                c0596Fs1.S = null;
                c0596Fs1.V = 2;
                obj = p.C(c3673dr1, k, c0596Fs1);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                c1012Js12 = c1012Js1;
                c0596Fs1.Q = c1012Js12;
                c0596Fs1.R = null;
                c0596Fs1.V = 3;
                obj = p.f((String) obj, 25000L, c0596Fs1);
                if (obj != enumC7579tT) {
                }
            }
        }
        c0596Fs1 = new C0596Fs1(this, cs);
        Object obj2 = c0596Fs1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0596Fs1.V;
        if (i != 0) {
        }
        abstractC0492Es1 = (AbstractC0492Es1) obj2;
        if (!(abstractC0492Es1 instanceof C0388Ds1)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x011f A[EDGE_INSN: B:41:0x011f->B:42:0x011f BREAK  A[LOOP:1: B:22:0x00a3->B:37:0x00f4], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0201  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Context context, CS cs) {
        C0804Hs1 c0804Hs1;
        int i;
        boolean z;
        C5682ls1 m;
        C1012Js1 c1012Js1;
        List list;
        ArrayList arrayList;
        Iterator it;
        String str;
        Iterator it2;
        String k;
        Context context2 = context;
        if (cs instanceof C0804Hs1) {
            c0804Hs1 = (C0804Hs1) cs;
            int i2 = c0804Hs1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0804Hs1.V = i2 - Integer.MIN_VALUE;
                Object obj = c0804Hs1.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0804Hs1.V;
                z = true;
                if (i != 0) {
                    LX2.c(obj);
                    m = C5682ls1.i.m(context2);
                    c0804Hs1.Q = this;
                    c0804Hs1.R = context2;
                    c0804Hs1.S = m;
                    c0804Hs1.V = 1;
                    Object b = m.b(MF0.b0, c0804Hs1);
                    if (b != enumC7579tT) {
                        b = C0589Fq2.a;
                    }
                    if (b == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1012Js1 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C5682ls1 c5682ls1 = c0804Hs1.S;
                    Context context3 = c0804Hs1.R;
                    c1012Js1 = c0804Hs1.Q;
                    LX2.c(obj);
                    m = c5682ls1;
                    context2 = context3;
                }
                long currentTimeMillis = System.currentTimeMillis();
                List list2 = (List) m.g.getValue();
                list = (List) C1631Pr1.s.p(context2).i.getValue();
                c1012Js1.getClass();
                arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (((C3677ds1) obj2).c.O) {
                        arrayList2.add(obj2);
                    }
                }
                it = arrayList2.iterator();
                while (true) {
                    str = ".";
                    if (it.hasNext()) {
                        break;
                    }
                    C3677ds1 c3677ds1 = (C3677ds1) it.next();
                    boolean z2 = currentTimeMillis - c3677ds1.g > 300000 ? z : false;
                    String str2 = c3677ds1.b;
                    String str3 = AbstractC2396Xa2.p(str2) ? "PC pe ek kaam" : str2;
                    String a2 = a(c3677ds1, currentTimeMillis);
                    String str4 = "";
                    String str5 = c3677ds1.c == EnumC5932ms1.Q ? "; rokne ka kaha gaya hai, PC ke jawab ka intezaar" : "";
                    List list3 = list;
                    if (z2) {
                        str4 = AbstractC1815Rl1.f((currentTimeMillis - c3677ds1.g) / 60000, "; PC se ", " minute se koi khabar nahi aayi");
                    }
                    arrayList.add("Chal raha hai: '" + ((Object) str3) + "' (" + a2 + ")" + str5 + str4 + ".");
                    list = list3;
                    z = true;
                }
                List list4 = list;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : list2) {
                    C3677ds1 c3677ds12 = (C3677ds1) obj3;
                    String str6 = str;
                    if (!c3677ds12.c.O && currentTimeMillis - c3677ds12.h < 86400000) {
                        arrayList3.add(obj3);
                    }
                    str = str6;
                }
                String str7 = str;
                for (C3677ds1 c3677ds13 : SK.l0(arrayList3, 3)) {
                    int ordinal = c3677ds13.c.ordinal();
                    String str8 = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? ordinal != 5 ? "list se hataya gaya" : "PC pe ab nahi chal raha (khatam kab hua, pata nahi)" : "rok diya gaya" : "poora nahi ho paya" : "poora hua";
                    String str9 = c3677ds13.b;
                    if (AbstractC2396Xa2.p(str9)) {
                        str9 = "PC pe ek kaam";
                    }
                    String str10 = c3677ds13.i;
                    arrayList.add("Khatam: '" + ((Object) str9) + "' " + str8 + (AbstractC2396Xa2.p(str10) ^ true ? ". PC ne kaha: ".concat(AbstractC1564Pa2.p0(200, str10)) : str7));
                }
                ArrayList arrayList4 = new ArrayList();
                it2 = list4.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    C6432os1 c6432os1 = (C6432os1) next;
                    Iterator it3 = it2;
                    if (AbstractC2628Zg2.b(c6432os1.h) || currentTimeMillis - c6432os1.s < 86400000) {
                        arrayList4.add(next);
                    }
                    it2 = it3;
                }
                for (C6432os1 c6432os12 : SK.l0(arrayList4, 5)) {
                    String str11 = c6432os12.l;
                    if (AbstractC2396Xa2.p(str11)) {
                        str11 = c6432os12.c;
                    }
                    long j = c6432os12.d;
                    String str12 = "'" + ((Object) str11) + "' (" + (j >= 1048576 ? String.format(Locale.US, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(j / 1048576.0d)}, 1)) : AbstractC5894mj.g(Math.max(1L, j / 1024), " KB")) + ")";
                    int i3 = c6432os12.b;
                    EnumC6109na0 enumC6109na0 = c6432os12.j;
                    int i4 = c6432os12.h;
                    String str13 = c6432os12.m;
                    if (i3 == 1) {
                        int C = AbstractC8195vw.C(i4);
                        if (C == 0 || C == 1) {
                            k = AbstractC8195vw.j("File PC ko: ", str12, ", ", c6432os12.b(), "% gayi.");
                        } else if (C == 2) {
                            k = AbstractC1815Rl1.g("File PC ko: ", str12, " server pe hai, relay judte hi PC ko khabar jayegi.");
                        } else if (C == 3) {
                            k = AbstractC1815Rl1.g("File PC ko: ", str12, " server pe hai, PC ne abhi li nahi.");
                        } else if (C != 4) {
                            k = AbstractC3830eU.k("File PC ko: ", str12, " nahi gayi: ", C0493Es2.h(enumC6109na0));
                        } else {
                            k = AbstractC3830eU.k("File PC ko: ", str12, " pahunch gayi", AbstractC2396Xa2.p(str13) ^ true ? AbstractC1815Rl1.g(", PC pe ", str13, str7) : str7);
                        }
                    } else {
                        int C2 = AbstractC8195vw.C(i4);
                        k = C2 != 5 ? C2 != 6 ? C2 != 7 ? AbstractC3830eU.k("File PC se: ", str12, " nahi aa payi: ", C0493Es2.h(enumC6109na0)) : AT0.i("File PC se: ", str12, " aa gayi, ", str13, " me.") : AbstractC8195vw.j("File PC se: ", str12, " aa rahi hai, ", c6432os12.b(), "%.") : AbstractC1815Rl1.g("File PC se: ", str12, ", Data Saver on hai, Wi-Fi ka intezaar (PC hub me 'Abhi le lo').");
                    }
                    arrayList.add(k);
                }
                if (arrayList.isEmpty()) {
                    return AbstractC8195vw.s("success", "message", SK.R(arrayList, "\n", null, null, null, 62).concat("\n(Ye phone pe rakha haal hai. PC se taaza haal chahiye to ask_my_pc se 'kaam ka kya hua' poochho: wo usi chalte kaam me jayega, naya kaam shuru nahi karega.)"), true);
                }
                JSONObject s = AbstractC8195vw.s("success", "message", "Abhi PC pe mera diya koi kaam nahi chal raha, aur koi file aa-ja nahi rahi.", false);
                if (AbstractC2396Xa2.p("nothing_to_do")) {
                    return s;
                }
                s.put("_reason", "nothing_to_do");
                return s;
            }
        }
        c0804Hs1 = new C0804Hs1(this, cs);
        Object obj4 = c0804Hs1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0804Hs1.V;
        z = true;
        if (i != 0) {
        }
        long currentTimeMillis2 = System.currentTimeMillis();
        List list22 = (List) m.g.getValue();
        list = (List) C1631Pr1.s.p(context2).i.getValue();
        c1012Js1.getClass();
        arrayList = new ArrayList();
        ArrayList arrayList22 = new ArrayList();
        while (r8.hasNext()) {
        }
        it = arrayList22.iterator();
        while (true) {
            str = ".";
            if (it.hasNext()) {
            }
            arrayList.add("Chal raha hai: '" + ((Object) str3) + "' (" + a2 + ")" + str5 + str4 + ".");
            list = list3;
            z = true;
        }
        List list42 = list;
        ArrayList arrayList32 = new ArrayList();
        while (r1.hasNext()) {
        }
        String str72 = str;
        while (r0.hasNext()) {
        }
        ArrayList arrayList42 = new ArrayList();
        it2 = list42.iterator();
        while (it2.hasNext()) {
        }
        while (r0.hasNext()) {
        }
        if (arrayList.isEmpty()) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x009a, code lost:
    
        if (r11 != null) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0077 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Context context, C3534dI1 c3534dI1, CS cs) {
        C0908Is1 c0908Is1;
        EnumC7579tT enumC7579tT;
        int i;
        C1012Js1 c1012Js1;
        Object h;
        C3677ds1 c3677ds1;
        AbstractC3173br1 abstractC3173br1;
        String str;
        String str2;
        String str3;
        if (cs instanceof C0908Is1) {
            c0908Is1 = (C0908Is1) cs;
            int i2 = c0908Is1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0908Is1.U = i2 - Integer.MIN_VALUE;
                Object obj = c0908Is1.S;
                enumC7579tT = EnumC7579tT.N;
                i = c0908Is1.U;
                if (i != 0) {
                    LX2.c(obj);
                    C5682ls1 m = C5682ls1.i.m(context);
                    c0908Is1.Q = this;
                    c0908Is1.R = c3534dI1;
                    c0908Is1.U = 1;
                    obj = m.b(MF0.c0, c0908Is1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1012Js1 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c1012Js1 = (C1012Js1) c0908Is1.R;
                        c3677ds1 = (C3677ds1) c0908Is1.Q;
                        LX2.c(obj);
                        abstractC3173br1 = (AbstractC3173br1) obj;
                        c1012Js1.getClass();
                        if (c3677ds1 != null && (str2 = c3677ds1.b) != null) {
                            str3 = AbstractC2396Xa2.p(str2) ^ true ? str2 : null;
                            if (str3 != null) {
                                str = AbstractC1815Rl1.g(" ('", str3, "')");
                            }
                        }
                        str = "";
                        if (!(abstractC3173br1 instanceof C2563Yq1)) {
                            StringBuilder g = AbstractC8232w42.g("PC pe kaam", str, " rok diya. PC ne kaha: ");
                            g.append(((C2563Yq1) abstractC3173br1).a);
                            return AbstractC8195vw.s("success", "message", g.toString(), true);
                        }
                        if (abstractC3173br1 instanceof C2667Zq1) {
                            JSONObject s = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(AbstractC8232w42.g("Stop PC tak pahunch gaya, PC kaam", str, " rok raha hai: jo tool us pal chal raha hai wo apna kaam poora karke rukega. PC ne kaha: "), ((C2667Zq1) abstractC3173br1).a, ". Ruk jaane ki khabar khud aayegi."), true);
                            if (AbstractC2396Xa2.p("unverified")) {
                                return s;
                            }
                            s.put("_reason", "unverified");
                            return s;
                        }
                        if (abstractC3173br1 instanceof C2459Xq1) {
                            String str4 = ((C2459Xq1) abstractC3173br1).a;
                            JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("PC pe is phone ka diya koi kaam chal hi nahi raha tha", AbstractC2396Xa2.p(str4) ^ true ? AbstractC1815Rl1.g(" (PC ne kaha: ", str4, ")") : "", "."), false);
                            if (AbstractC2396Xa2.p("nothing_to_do")) {
                                return s2;
                            }
                            s2.put("_reason", "nothing_to_do");
                            return s2;
                        }
                        if (abstractC3173br1.equals(C2922ar1.b)) {
                            JSONObject s3 = AbstractC8195vw.s("success", "message", "Stop PC tak nahi pahuncha: relay se connection nahi hai. Net theek hote hi PC hub me Stop dabana ya Boss phir bole. Kaam shayad abhi bhi chal raha hai.", false);
                            if (AbstractC2396Xa2.p("unreachable")) {
                                return s3;
                            }
                            s3.put("_reason", "unreachable");
                            return s3;
                        }
                        if (!abstractC3173br1.equals(C2922ar1.a)) {
                            throw new RuntimeException();
                        }
                        JSONObject s4 = AbstractC8195vw.s("success", "message", "Stop bhej diya par PC ne 20 second me jawab nahi diya, to pata nahi kaam ruka ya nahi. PC hub me haal dikhega; ruka to khabar khud aayegi.", false);
                        if (AbstractC2396Xa2.p("pc_timeout")) {
                            return s4;
                        }
                        s4.put("_reason", "pc_timeout");
                        return s4;
                    }
                    c3534dI1 = (C3534dI1) c0908Is1.R;
                    c1012Js1 = (C1012Js1) c0908Is1.Q;
                    LX2.c(obj);
                }
                C3677ds1 c3677ds12 = (C3677ds1) obj;
                String str5 = c3677ds12 == null ? c3677ds12.a : null;
                c0908Is1.Q = c3677ds12;
                c0908Is1.R = c1012Js1;
                c0908Is1.U = 2;
                h = c3534dI1.h(str5, 20000L, c0908Is1);
                if (h != enumC7579tT) {
                    return enumC7579tT;
                }
                obj = h;
                c3677ds1 = c3677ds12;
                abstractC3173br1 = (AbstractC3173br1) obj;
                c1012Js1.getClass();
                if (c3677ds1 != null) {
                    if (AbstractC2396Xa2.p(str2) ^ true) {
                    }
                    if (str3 != null) {
                    }
                }
                str = "";
                if (!(abstractC3173br1 instanceof C2563Yq1)) {
                }
            }
        }
        c0908Is1 = new C0908Is1(this, cs);
        Object obj2 = c0908Is1.S;
        enumC7579tT = EnumC7579tT.N;
        i = c0908Is1.U;
        if (i != 0) {
        }
        C3677ds1 c3677ds122 = (C3677ds1) obj2;
        if (c3677ds122 == null) {
        }
        c0908Is1.Q = c3677ds122;
        c0908Is1.R = c1012Js1;
        c0908Is1.U = 2;
        h = c3534dI1.h(str5, 20000L, c0908Is1);
        if (h != enumC7579tT) {
        }
    }
}
