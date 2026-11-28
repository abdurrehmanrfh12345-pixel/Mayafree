package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: e32, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3725e32 implements InterfaceC6659pm2 {
    public static final Set c = AbstractC7835uU1.h("smart_home_control", "smart_home_query", "smart_home_list");
    public final C2723a32 a;
    public final List b = TK.m("smart_home_control", "smart_home_query", "smart_home_list");

    public C3725e32(Context context) {
        this.a = C2723a32.I.n(context);
    }

    public static String e(long j) {
        String str;
        if (j < 90) {
            str = " second";
        } else {
            if (j >= 5400) {
                return String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(j / 3600.0d)}, 1)).concat(" ghante");
            }
            j = (j + 30) / 60;
            str = " minute";
        }
        return AbstractC5894mj.g(j, str);
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("smart_home_control"), C0573Fm2.a("smart_home_query"), C0573Fm2.a("smart_home_list"));
    }

    @Override // defpackage.InterfaceC6659pm2
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        int hashCode = str.hashCode();
        if (hashCode != -220180216) {
            if (hashCode != -204081997) {
                if (hashCode == 1769309598 && str.equals("smart_home_query")) {
                    return g(jSONObject.optString("target"), cs);
                }
            } else if (str.equals("smart_home_control")) {
                String optString = jSONObject.optString("target");
                String optString2 = jSONObject.optString("action", "toggle");
                Double d = new Double(jSONObject.optDouble("interval_sec", 0.0d));
                if (!(!Double.isNaN(d.doubleValue()))) {
                    d = null;
                }
                double doubleValue = d != null ? d.doubleValue() : 0.0d;
                Double d2 = new Double(jSONObject.optDouble("delay_sec", 0.0d));
                Double d3 = Double.isNaN(d2.doubleValue()) ^ true ? d2 : null;
                return d(optString, optString2, doubleValue, d3 != null ? d3.doubleValue() : 0.0d, jSONObject.optInt("times", 3), cs);
            }
        } else if (str.equals("smart_home_list")) {
            return f(cs);
        }
        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:13:0x07cc  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0760  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x080f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x07e5  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x007b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x07bb -> B:11:0x07c6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, String str2, double d, double d2, int i, CS cs) {
        C2974b32 c2974b32;
        int i2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        Object c0471En0;
        Iterator it;
        boolean z;
        int i3;
        C5040jJ0 c5040jJ0;
        ArrayList arrayList;
        ListIterator listIterator;
        ArrayList arrayList2;
        ListIterator listIterator2;
        Set set;
        double d3;
        double d4;
        String str10;
        Object obj;
        String str11;
        String str12;
        String str13;
        String str14;
        int i4;
        Object obj2;
        String str15;
        String str16;
        double d5;
        String str17;
        String l;
        HashSet hashSet;
        String str18;
        ArrayList arrayList3;
        C2974b32 c2974b322;
        C3725e32 c3725e32;
        Iterator it2;
        ArrayList arrayList4;
        String str19;
        boolean c2;
        String str20;
        Iterator it3;
        String str21;
        if (cs instanceof C2974b32) {
            c2974b32 = (C2974b32) cs;
            int i5 = c2974b32.a0;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c2974b32.a0 = i5 - Integer.MIN_VALUE;
                Object obj3 = c2974b32.Y;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c2974b32.a0;
                String str22 = "switch";
                String str23 = "toggle";
                String str24 = "on";
                String str25 = "off";
                EnumC7579tT enumC7579tT2 = enumC7579tT;
                String str26 = "success";
                if (i2 != 0) {
                    LX2.c(obj3);
                    String g = AbstractC1815Rl1.g(" ", SK.R(AbstractC0679Gn0.d(str2), " ", null, null, null, 62), " ");
                    List list = AbstractC0679Gn0.j;
                    C2974b32 c2974b323 = c2974b32;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it4 = list.iterator();
                        while (it4.hasNext()) {
                            if (AbstractC1564Pa2.x(g, " " + ((String) it4.next()) + " ", false)) {
                                str3 = "stop";
                                break;
                            }
                        }
                    }
                    List list2 = AbstractC0679Gn0.h;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator it5 = list2.iterator();
                        while (it5.hasNext()) {
                            if (AbstractC1564Pa2.x(g, " " + ((String) it5.next()) + " ", false)) {
                                str3 = "blink";
                                break;
                            }
                        }
                    }
                    List list3 = AbstractC0679Gn0.i;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        Iterator it6 = list3.iterator();
                        while (it6.hasNext()) {
                            if (AbstractC1564Pa2.x(g, " " + ((String) it6.next()) + " ", false)) {
                                str3 = "chase";
                                break;
                            }
                        }
                    }
                    List list4 = AbstractC0679Gn0.f;
                    if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                        Iterator it7 = list4.iterator();
                        while (it7.hasNext()) {
                            if (AbstractC1564Pa2.x(g, " " + ((String) it7.next()) + " ", false)) {
                                str3 = "off";
                                break;
                            }
                        }
                    }
                    List list5 = AbstractC0679Gn0.e;
                    if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                        Iterator it8 = list5.iterator();
                        while (it8.hasNext()) {
                            if (AbstractC1564Pa2.x(g, " " + ((String) it8.next()) + " ", false)) {
                                str3 = "on";
                                break;
                            }
                        }
                    }
                    List list6 = AbstractC0679Gn0.g;
                    if (!(list6 instanceof Collection) || !list6.isEmpty()) {
                        Iterator it9 = list6.iterator();
                        while (it9.hasNext()) {
                            if (AbstractC1564Pa2.x(g, " " + ((String) it9.next()) + " ", false)) {
                                str3 = "toggle";
                                break;
                            }
                        }
                    }
                    str3 = null;
                    String str27 = "needs_input";
                    if (str3 == null) {
                        String lowerCase = AbstractC1564Pa2.s0(str2).toString().toLowerCase(Locale.ROOT);
                        str4 = " ";
                        str3 = (AbstractC7835uU1.h("on", "chalu", "start", "open").contains(lowerCase) || AbstractC1564Pa2.x(lowerCase, "on", false)) ? "on" : (AbstractC7835uU1.h("off", "band", "stop", "close").contains(lowerCase) || AbstractC1564Pa2.x(lowerCase, "off", false) || AbstractC1564Pa2.x(lowerCase, "band", false)) ? "off" : (AbstractC7835uU1.h("toggle", "switch").contains(lowerCase) || AbstractC1564Pa2.x(lowerCase, "toggle", false)) ? "toggle" : null;
                        if (str3 == null) {
                            JSONObject s = AbstractC8195vw.s("success", "message", "Action samajh nahi aaya — on, off, toggle, blink ya chase bolo.", false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s.put("_reason", "needs_input");
                            }
                            return s;
                        }
                    } else {
                        str4 = " ";
                    }
                    if (str3.equals("stop")) {
                        C2723a32 c2723a32 = this.a;
                        String str28 = c2723a32.G;
                        F82 f82 = c2723a32.E;
                        if (f82 == null || !f82.c()) {
                            str28 = null;
                        }
                        C2723a32 c2723a322 = this.a;
                        F82 f822 = c2723a322.E;
                        if (f822 == null) {
                            c2 = false;
                        } else {
                            c2723a322.E = null;
                            c2 = f822.c();
                            f822.g(null);
                        }
                        if (c2) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Rok diya — '", str28, "' ab nahi chalega. Jo light jis haal me thi, wahi hai."), true);
                        }
                        JSONObject s2 = AbstractC8195vw.s("success", "message", "Koi pattern ya timer chal hi nahi raha tha.", true);
                        if (AbstractC2396Xa2.p("nothing_to_do")) {
                            return s2;
                        }
                        s2.put("_reason", "nothing_to_do");
                        return s2;
                    }
                    if (((List) this.a.j.N.getValue()).isEmpty()) {
                        return RZ2.a();
                    }
                    if (AbstractC2396Xa2.p(str)) {
                        JSONObject s3 = AbstractC8195vw.s("success", "message", "Kaunsa device control karna hai bata do.", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s3.put("_reason", "needs_input");
                        }
                        return s3;
                    }
                    Set set2 = AbstractC0679Gn0.a;
                    C5040jJ0 S = this.a.S();
                    ArrayList arrayList5 = new ArrayList();
                    StringBuilder sb = new StringBuilder();
                    Iterator it10 = AbstractC0679Gn0.b(str).iterator();
                    while (it10.hasNext()) {
                        String str29 = str22;
                        String str30 = (String) it10.next();
                        Iterator it11 = it10;
                        if (AbstractC0679Gn0.a.contains(str30)) {
                            if (!AbstractC2396Xa2.p(sb)) {
                                arrayList5.add(AbstractC1564Pa2.s0(sb.toString()).toString());
                            }
                            sb.setLength(0);
                        } else {
                            if (sb.length() > 0) {
                                sb.append(' ');
                            }
                            sb.append(str30);
                        }
                        it10 = it11;
                        str22 = str29;
                    }
                    str5 = str22;
                    if (!AbstractC2396Xa2.p(sb)) {
                        arrayList5.add(AbstractC1564Pa2.s0(sb.toString()).toString());
                    }
                    if (!arrayList5.isEmpty()) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        Iterator it12 = arrayList5.iterator();
                        while (true) {
                            if (!it12.hasNext()) {
                                str6 = str27;
                                str7 = str25;
                                str8 = str23;
                                str9 = str24;
                                c0471En0 = new C0471En0(SK.q0(linkedHashSet));
                                break;
                            }
                            String str31 = (String) it12.next();
                            ArrayList d6 = AbstractC0679Gn0.d(str31);
                            boolean isEmpty = d6.isEmpty();
                            Set set3 = AbstractC0679Gn0.b;
                            if (!isEmpty) {
                                Iterator it13 = d6.iterator();
                                while (it13.hasNext()) {
                                    it = it12;
                                    if (set3.contains((String) it13.next())) {
                                        str6 = str27;
                                        break;
                                    }
                                    it12 = it;
                                }
                            }
                            it = it12;
                            if (!d6.isEmpty()) {
                                Iterator it14 = d6.iterator();
                                while (it14.hasNext()) {
                                    Iterator it15 = it14;
                                    str6 = str27;
                                    if (AbstractC0679Gn0.c.contains((String) it14.next())) {
                                        z = true;
                                    } else {
                                        str27 = str6;
                                        it14 = it15;
                                    }
                                }
                            }
                            str6 = str27;
                            z = false;
                            ArrayList arrayList6 = new ArrayList();
                            Iterator it16 = d6.iterator();
                            while (it16.hasNext()) {
                                String str32 = str25;
                                Object next = it16.next();
                                String str33 = str24;
                                String str34 = (String) next;
                                if (set3.contains(str34)) {
                                    set = set3;
                                } else {
                                    set = set3;
                                    if (!AbstractC0679Gn0.d.contains(str34)) {
                                        arrayList6.add(next);
                                    }
                                }
                                set3 = set;
                                str25 = str32;
                                str24 = str33;
                            }
                            str7 = str25;
                            str9 = str24;
                            if (!arrayList6.isEmpty()) {
                                String R = SK.R(arrayList6, "", null, null, null, 62);
                                ArrayList arrayList7 = new ArrayList();
                                ListIterator listIterator3 = S.listIterator(0);
                                while (true) {
                                    C7910un0 c7910un0 = (C7910un0) listIterator3;
                                    boolean hasNext = c7910un0.hasNext();
                                    Set set4 = AbstractC0679Gn0.a;
                                    if (!hasNext) {
                                        break;
                                    }
                                    Object next2 = c7910un0.next();
                                    String str35 = str23;
                                    if (SK.R(AbstractC0679Gn0.d(((C9160zn0) next2).b), "", null, null, null, 62).equals(R)) {
                                        arrayList7.add(next2);
                                    }
                                    str23 = str35;
                                }
                                str8 = str23;
                                if (!(!arrayList7.isEmpty()) || z) {
                                    ArrayList arrayList8 = new ArrayList(UK.t(S, 10));
                                    ListIterator listIterator4 = S.listIterator(0);
                                    while (true) {
                                        C7910un0 c7910un02 = (C7910un0) listIterator4;
                                        if (c7910un02.hasNext()) {
                                            C9160zn0 c9160zn0 = (C9160zn0) c7910un02.next();
                                            ArrayList d7 = AbstractC0679Gn0.d(c9160zn0.c);
                                            if (arrayList6.isEmpty()) {
                                                c5040jJ0 = S;
                                                arrayList = arrayList6;
                                                listIterator = listIterator4;
                                                i3 = 0;
                                            } else {
                                                Iterator it17 = arrayList6.iterator();
                                                i3 = 0;
                                                while (it17.hasNext()) {
                                                    C5040jJ0 c5040jJ02 = S;
                                                    String str36 = (String) it17.next();
                                                    if (!d7.isEmpty()) {
                                                        Iterator it18 = d7.iterator();
                                                        while (it18.hasNext()) {
                                                            arrayList2 = arrayList6;
                                                            String str37 = (String) it18.next();
                                                            if (TX2.b(str37, str36)) {
                                                                listIterator2 = listIterator4;
                                                            } else {
                                                                listIterator2 = listIterator4;
                                                                if (!AbstractC1564Pa2.x(str37, str36, false) && !AbstractC1564Pa2.x(str36, str37, false)) {
                                                                    listIterator4 = listIterator2;
                                                                    arrayList6 = arrayList2;
                                                                }
                                                            }
                                                            i3++;
                                                            if (i3 < 0) {
                                                                TK.r();
                                                                throw null;
                                                            }
                                                            S = c5040jJ02;
                                                            listIterator4 = listIterator2;
                                                            arrayList6 = arrayList2;
                                                        }
                                                    }
                                                    arrayList2 = arrayList6;
                                                    listIterator2 = listIterator4;
                                                    S = c5040jJ02;
                                                    listIterator4 = listIterator2;
                                                    arrayList6 = arrayList2;
                                                }
                                                c5040jJ0 = S;
                                                arrayList = arrayList6;
                                                listIterator = listIterator4;
                                            }
                                            arrayList8.add(new C1727Qp1(c9160zn0, Integer.valueOf(i3)));
                                            S = c5040jJ0;
                                            listIterator4 = listIterator;
                                            arrayList6 = arrayList;
                                        } else {
                                            C5040jJ0 c5040jJ03 = S;
                                            ArrayList arrayList9 = new ArrayList();
                                            Iterator it19 = arrayList8.iterator();
                                            while (it19.hasNext()) {
                                                Object next3 = it19.next();
                                                if (((Number) ((C1727Qp1) next3).O).intValue() > 0) {
                                                    arrayList9.add(next3);
                                                }
                                            }
                                            if (arrayList9.isEmpty()) {
                                                c0471En0 = new C0575Fn0(str31);
                                                break;
                                            }
                                            Iterator it20 = arrayList9.iterator();
                                            if (!it20.hasNext()) {
                                                throw new NoSuchElementException();
                                            }
                                            int intValue = ((Number) ((C1727Qp1) it20.next()).O).intValue();
                                            while (it20.hasNext()) {
                                                int intValue2 = ((Number) ((C1727Qp1) it20.next()).O).intValue();
                                                if (intValue < intValue2) {
                                                    intValue = intValue2;
                                                }
                                            }
                                            ArrayList arrayList10 = new ArrayList();
                                            Iterator it21 = arrayList9.iterator();
                                            while (it21.hasNext()) {
                                                Object next4 = it21.next();
                                                if (((Number) ((C1727Qp1) next4).O).intValue() == intValue) {
                                                    arrayList10.add(next4);
                                                }
                                            }
                                            ArrayList arrayList11 = new ArrayList(UK.t(arrayList10, 10));
                                            Iterator it22 = arrayList10.iterator();
                                            while (it22.hasNext()) {
                                                arrayList11.add((C9160zn0) ((C1727Qp1) it22.next()).N);
                                            }
                                            if (arrayList11.size() <= 1 || z) {
                                                Iterator it23 = arrayList11.iterator();
                                                while (it23.hasNext()) {
                                                    linkedHashSet.add(((C9160zn0) it23.next()).a);
                                                }
                                                it12 = it;
                                                str27 = str6;
                                                str23 = str8;
                                                S = c5040jJ03;
                                            } else {
                                                ArrayList arrayList12 = new ArrayList(UK.t(arrayList11, 10));
                                                Iterator it24 = arrayList11.iterator();
                                                while (it24.hasNext()) {
                                                    arrayList12.add(((C9160zn0) it24.next()).b);
                                                }
                                                c0471En0 = new C0367Dn0(str31, arrayList12);
                                            }
                                        }
                                    }
                                } else {
                                    Iterator it25 = arrayList7.iterator();
                                    while (it25.hasNext()) {
                                        linkedHashSet.add(((C9160zn0) it25.next()).a);
                                    }
                                    it12 = it;
                                    str27 = str6;
                                    str23 = str8;
                                }
                                str25 = str7;
                                str24 = str9;
                            } else {
                                if (!z) {
                                    c0471En0 = new C0575Fn0(str31);
                                    str8 = str23;
                                    break;
                                }
                                ListIterator listIterator5 = S.listIterator(0);
                                while (true) {
                                    C7910un0 c7910un03 = (C7910un0) listIterator5;
                                    if (!c7910un03.hasNext()) {
                                        break;
                                    }
                                    linkedHashSet.add(((C9160zn0) c7910un03.next()).a);
                                }
                                it12 = it;
                                str27 = str6;
                                str25 = str7;
                                str24 = str9;
                            }
                            if (!it2.hasNext()) {
                            }
                        }
                    } else {
                        c0471En0 = new C0575Fn0(str);
                        str6 = "needs_input";
                        str7 = "off";
                        str8 = "toggle";
                        str9 = "on";
                    }
                    if (c0471En0 instanceof C0575Fn0) {
                        JSONObject s4 = AbstractC8195vw.s("success", "message", AT0.i("'", ((C0575Fn0) c0471En0).a, "' naam ka koi device nahi mila. Saved devices: ", SK.R(this.a.S(), ", ", null, null, RU1.Y, 30), "."), false);
                        if (!AbstractC2396Xa2.p("not_found")) {
                            s4.put("_reason", "not_found");
                        }
                        return s4;
                    }
                    if (c0471En0 instanceof C0367Dn0) {
                        C0367Dn0 c0367Dn0 = (C0367Dn0) c0471En0;
                        JSONObject s5 = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(AbstractC8195vw.o("'", c0367Dn0.a, "' se ye sab match hote hain: ", SK.R(c0367Dn0.b, ", ", null, null, null, 62), ". User ne 'saari' / 'sab' bola ho to target 'saari "), c0367Dn0.a, "' bhejo; warna poochho kaunsa."), false);
                        if (!AbstractC2396Xa2.p("ambiguous")) {
                            s5.put("_reason", "ambiguous");
                        }
                        return s5;
                    }
                    if (!(c0471En0 instanceof C0471En0)) {
                        throw new RuntimeException();
                    }
                    List list7 = ((C0471En0) c0471En0).a;
                    Set set5 = AbstractC0679Gn0.a;
                    if (str3.equals("blink") || str3.equals("chase")) {
                        d3 = d;
                        d4 = d2;
                    } else {
                        d3 = d;
                        d4 = d2;
                        if (d3 <= 0.0d && d4 <= 0.0d) {
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = new ArrayList();
                            hashSet = new HashSet();
                            str18 = str3;
                            arrayList3 = arrayList14;
                            c2974b322 = c2974b323;
                            c3725e32 = this;
                            it2 = list7.iterator();
                            arrayList4 = arrayList13;
                            str19 = str18;
                            if (!it2.hasNext()) {
                            }
                        }
                    }
                    String str38 = str8;
                    String str39 = str9;
                    if (list7.isEmpty()) {
                        i4 = i;
                        obj = "blink";
                        str13 = "message";
                        str10 = str38;
                        str11 = "_reason";
                        str12 = "success";
                        str14 = str7;
                        obj2 = new C0055An0(H30.N);
                    } else {
                        str10 = str38;
                        long f = AbstractC4078fT0.f(BU2.d(d4, 0.0d) * 1000);
                        if (f > 7200000) {
                            obj = "blink";
                            str11 = "_reason";
                            str12 = "success";
                            str13 = "message";
                            str14 = str7;
                            i4 = i;
                            obj2 = new C0159Bn0("120 minute se zyada ka timer");
                        } else {
                            ArrayList arrayList15 = new ArrayList();
                            if (str3.equals("blink")) {
                                long a = AbstractC0679Gn0.a(d3, 1.0d);
                                obj = "blink";
                                str11 = "_reason";
                                str13 = "message";
                                i4 = i;
                                int l2 = BU2.l(i4, 1, 50);
                                int i6 = 0;
                                while (i6 < l2) {
                                    Iterator it26 = list7.iterator();
                                    while (it26.hasNext()) {
                                        arrayList15.add(new C0263Cn0(f, (String) it26.next(), str39));
                                        it26 = it26;
                                        l2 = l2;
                                    }
                                    int i7 = l2;
                                    long j = f + a;
                                    Iterator it27 = list7.iterator();
                                    while (it27.hasNext()) {
                                        arrayList15.add(new C0263Cn0(j, (String) it27.next(), str7));
                                        it27 = it27;
                                        str26 = str26;
                                    }
                                    f = j + a;
                                    i6++;
                                    l2 = i7;
                                    str26 = str26;
                                }
                                str12 = str26;
                                str14 = str7;
                            } else {
                                obj = "blink";
                                str11 = "_reason";
                                str12 = "success";
                                str13 = "message";
                                str14 = str7;
                                i4 = i;
                                if (str3.equals("chase")) {
                                    long a2 = AbstractC0679Gn0.a(d3, 1.0d);
                                    int l3 = BU2.l(i4, 1, 50);
                                    for (int i8 = 0; i8 < l3; i8++) {
                                        Iterator it28 = list7.iterator();
                                        while (it28.hasNext()) {
                                            Iterator it29 = it28;
                                            String str40 = (String) it28.next();
                                            arrayList15.add(new C0263Cn0(f, str40, str39));
                                            f += a2;
                                            arrayList15.add(new C0263Cn0(f, str40, str14));
                                            l3 = l3;
                                            it28 = it29;
                                        }
                                    }
                                } else {
                                    long a3 = AbstractC0679Gn0.a(d3, 0.0d);
                                    int i9 = 0;
                                    for (Object obj4 : list7) {
                                        int i10 = i9 + 1;
                                        if (i9 < 0) {
                                            TK.s();
                                            throw null;
                                        }
                                        arrayList15.add(new C0263Cn0((i9 * a3) + f, (String) obj4, str3));
                                        i9 = i10;
                                    }
                                }
                            }
                            if (arrayList15.size() > 400) {
                                obj2 = new C0159Bn0("400 se zyada switch");
                            } else {
                                C0055An0 c0055An0 = new C0055An0(arrayList15);
                                long a4 = c0055An0.a();
                                obj2 = c0055An0;
                                if (a4 > 9000000) {
                                    obj2 = new C0159Bn0("150 minute se lamba pattern");
                                }
                            }
                        }
                    }
                    if (obj2 instanceof C0159Bn0) {
                        JSONObject s6 = AbstractC8195vw.s(str12, str13, AbstractC1815Rl1.g("Itna lamba nahi chala sakti (", ((C0159Bn0) obj2).a, "). Chhota karke bolo, ya lambe timer ke liye reminder lagao."), false);
                        if (!AbstractC2396Xa2.p(str6)) {
                            s6.put(str11, str6);
                        }
                        return s6;
                    }
                    String str41 = str13;
                    String str42 = str12;
                    C0055An0 c0055An02 = (C0055An0) obj2;
                    List list8 = c0055An02.a;
                    ArrayList arrayList16 = new ArrayList(UK.t(list7, 10));
                    Iterator it30 = list7.iterator();
                    while (it30.hasNext()) {
                        arrayList16.add(this.a.A((String) it30.next()));
                    }
                    String R2 = SK.R(arrayList16, ", ", null, null, null, 62);
                    if (d3 > 0.0d) {
                        long j2 = (long) d3;
                        str15 = str41;
                        str16 = str42;
                        str17 = AbstractC5894mj.j(d3 == ((double) j2) ? String.valueOf(j2) : String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)), " second ke gap pe ");
                        d5 = d2;
                    } else {
                        str15 = str41;
                        str16 = str42;
                        d5 = d2;
                        str17 = "";
                    }
                    String j3 = d5 > 0.0d ? AbstractC5894mj.j(e((long) d5), " baad ") : "";
                    switch (str3.hashCode()) {
                        case -868304044:
                            if (str3.equals(str10)) {
                                l = AbstractC2628Zg2.l(j3, str17, R2, " switch");
                                break;
                            }
                            l = AbstractC2628Zg2.l(j3, str17, R2, " on");
                            break;
                        case 109935:
                            if (str3.equals(str14)) {
                                l = AbstractC2628Zg2.l(j3, str17, R2, " off");
                                break;
                            }
                            l = AbstractC2628Zg2.l(j3, str17, R2, " on");
                            break;
                        case 93826908:
                            if (str3.equals(obj)) {
                                int l4 = BU2.l(i4, 1, 50);
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(j3);
                                sb2.append(R2);
                                sb2.append(" ko ");
                                sb2.append(l4);
                                sb2.append(" baar blink (");
                                l = AbstractC2396Xa2.s(AbstractC6454oy.g(sb2, str17, ")"), " ()", "", false);
                                break;
                            }
                            l = AbstractC2628Zg2.l(j3, str17, R2, " on");
                            break;
                        case 94623726:
                            if (str3.equals("chase")) {
                                l = j3 + R2 + " ek-ek karke party pattern, " + BU2.l(i4, 1, 50) + " round";
                                break;
                            }
                            l = AbstractC2628Zg2.l(j3, str17, R2, " on");
                            break;
                        default:
                            l = AbstractC2628Zg2.l(j3, str17, R2, " on");
                            break;
                    }
                    String obj5 = AbstractC1564Pa2.s0(l).toString();
                    long a5 = (c0055An02.a() + 999) / 1000;
                    if (c0055An02.a() > 12000) {
                        String str43 = str16;
                        this.a.O(obj5, list8, true);
                        return AbstractC8195vw.s(str43, str15, AbstractC2628Zg2.l(obj5, " — shuru kar diya, apne aap chalega (kul ~", e(a5), "). Abhi 'ho gaya' mat bolna; khatam hone pe main bataungi. Rokna ho to smart_home_control action='cancel'."), true);
                    }
                    this.a.O(obj5, list8, false);
                    return AbstractC8195vw.s(str16, str15, obj5 + " — abhi chal raha hai, ~" + a5 + "s me poora ho jayega. User ko ek chhoti line me bata do ki ho raha hai; koi device fail hua to main alag se bataungi.", true);
                }
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str44 = c2974b32.X;
                Iterator it31 = c2974b32.W;
                HashSet hashSet2 = c2974b32.V;
                String str45 = c2974b32.U;
                ArrayList arrayList17 = c2974b32.T;
                ArrayList arrayList18 = c2974b32.S;
                String str46 = c2974b32.R;
                C3725e32 c3725e322 = c2974b32.Q;
                LX2.c(obj3);
                str7 = "off";
                str5 = "switch";
                str8 = "toggle";
                str4 = " ";
                str9 = "on";
                String str47 = str45;
                Object h = obj3;
                C2974b32 c2974b324 = c2974b32;
                ArrayList arrayList19 = arrayList17;
                EnumC7579tT enumC7579tT3 = enumC7579tT2;
                ArrayList arrayList20 = arrayList18;
                Iterator it32 = it31;
                HashSet hashSet3 = hashSet2;
                String str48 = str46;
                C3725e32 c3725e323 = c3725e322;
                String str49 = str44;
                T12 t12 = (T12) h;
                if (t12 instanceof S12) {
                    arrayList20.add(c3725e323.a.A(str49));
                    enumC7579tT2 = enumC7579tT3;
                    it2 = it32;
                    arrayList3 = arrayList19;
                    str18 = ((S12) t12).c;
                    str19 = str48;
                    c3725e32 = c3725e323;
                    arrayList4 = arrayList20;
                    hashSet = hashSet3;
                    c2974b322 = c2974b324;
                } else {
                    if (t12 instanceof R12) {
                        arrayList19.add(c3725e323.a.A(str49));
                        hashSet3.add(((R12) t12).b);
                    } else {
                        arrayList19.add(c3725e323.a.A(str49));
                    }
                    str19 = str48;
                    c3725e32 = c3725e323;
                    enumC7579tT2 = enumC7579tT3;
                    arrayList4 = arrayList20;
                    it2 = it32;
                    hashSet = hashSet3;
                    str18 = str47;
                    c2974b322 = c2974b324;
                    arrayList3 = arrayList19;
                }
                if (!it2.hasNext()) {
                    String str50 = (String) it2.next();
                    C2723a32 c2723a323 = c3725e32.a;
                    c2974b322.Q = c3725e32;
                    c2974b322.R = str19;
                    c2974b322.S = arrayList4;
                    c2974b322.T = arrayList3;
                    c2974b322.U = str18;
                    c2974b322.V = hashSet;
                    c2974b322.W = it2;
                    c2974b322.X = str50;
                    c2974b322.a0 = 1;
                    c2723a323.getClass();
                    C1727Qp1 R3 = C2723a32.R(str50);
                    if (R3 == null) {
                        h = P12.a;
                        it3 = it2;
                        str21 = str50;
                    } else {
                        it3 = it2;
                        str21 = str50;
                        h = KX2.h(AbstractC7349sY.b, new C6475p22(c2723a323, (String) R3.N, str19, ((Number) R3.O).intValue(), null), c2974b322);
                    }
                    enumC7579tT3 = enumC7579tT2;
                    if (h == enumC7579tT3) {
                        return enumC7579tT3;
                    }
                    c2974b324 = c2974b322;
                    arrayList19 = arrayList3;
                    hashSet3 = hashSet;
                    str47 = str18;
                    it32 = it3;
                    arrayList20 = arrayList4;
                    c3725e323 = c3725e32;
                    str48 = str19;
                    str49 = str21;
                    T12 t122 = (T12) h;
                    if (t122 instanceof S12) {
                    }
                    if (!it2.hasNext()) {
                        if (TX2.b(str19, str8)) {
                            str20 = str5;
                        } else {
                            String str51 = str9;
                            str20 = TX2.b(str18, str51) ? str51 : str7;
                        }
                        if (arrayList3.isEmpty()) {
                            return AbstractC8195vw.s("success", "message", AbstractC2628Zg2.l(SK.R(arrayList4, ", ", null, null, null, 62), str4, str20, " kar diya."), true);
                        }
                        String str52 = str4;
                        if (!arrayList4.isEmpty()) {
                            StringBuilder h2 = AbstractC8232w42.h(SK.R(arrayList4, ", ", null, null, null, 62), str52, str20, " kar diya, par ", SK.R(arrayList3, ", ", null, null, null, 62));
                            h2.append(" reachable nahi hai — sirf jo hua wahi batao.");
                            return AbstractC8195vw.s("success", "message", h2.toString(), true);
                        }
                        String R4 = SK.R(arrayList3, ", ", null, null, null, 62);
                        c3725e32.getClass();
                        JSONObject s7 = AbstractC8195vw.s("success", "message", AbstractC3830eU.j(R4, str52, (hashSet.size() == 1 && hashSet.contains(EnumC2970b22.O)) ? "tak command nahi pahunchi — is phone pe internet nahi chal raha. Device theek ho sakta hai." : (hashSet.size() == 1 && hashSet.contains(EnumC2970b22.N)) ? "offline hai — device ki power aur uska WiFi check karo." : (hashSet.size() == 1 && hashSet.contains(EnumC2970b22.P)) ? "ne jawab nahi diya — network slow hai, ek baar phir try karo." : (hashSet.size() == 1 && hashSet.contains(EnumC2970b22.T)) ? "Bluetooth range me nahi mila — phone ko device ke paas lao, phone ka Bluetooth on rakho, aur device ki power check karo." : (hashSet.size() == 1 && hashSet.contains(EnumC2970b22.R)) ? "ka firmware purana hai, isliye ye sirf apne WiFi pe chalta hai — box update karo to kahin se bhi chalega." : (hashSet.size() == 1 && hashSet.contains(EnumC2970b22.U)) ? "kabhi internet se juda hi nahi, isliye sirf paas se chalega — uske WiFi pe ya Bluetooth se." : (hashSet.size() == 1 && hashSet.contains(EnumC2970b22.V)) ? "ka password badal diya gaya hai — Maya Home screen me uska naya password daalo, tab chalega." : (hashSet.size() == 1 && hashSet.contains(EnumC2970b22.W)) ? "button se reset hua hai — box ka button ek baar daba do, phir dobara bolo, apne aap jud jayega." : (hashSet.size() == 1 && hashSet.contains(EnumC2970b22.X)) ? "ka password abhi dala nahi gaya — Maya Home screen me uska password daalo, tab chalega." : "reachable nahi hai — WiFi/device check karo."), false);
                        if (AbstractC2396Xa2.p("unreachable")) {
                            return s7;
                        }
                        s7.put("_reason", "unreachable");
                        return s7;
                    }
                }
            }
        }
        c2974b32 = new C2974b32(this, cs);
        Object obj32 = c2974b32.Y;
        EnumC7579tT enumC7579tT4 = EnumC7579tT.N;
        i2 = c2974b32.a0;
        String str222 = "switch";
        String str232 = "toggle";
        String str242 = "on";
        String str252 = "off";
        EnumC7579tT enumC7579tT22 = enumC7579tT4;
        String str262 = "success";
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(CS cs) {
        C3224c32 c3224c32;
        int i;
        C3725e32 c3725e32;
        List<C8970z12> list;
        if (cs instanceof C3224c32) {
            c3224c32 = (C3224c32) cs;
            int i2 = c3224c32.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3224c32.U = i2 - Integer.MIN_VALUE;
                Object obj = c3224c32.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3224c32.U;
                if (i != 0) {
                    LX2.c(obj);
                    C2723a32 c2723a32 = this.a;
                    List list2 = (List) c2723a32.j.N.getValue();
                    if (list2.isEmpty()) {
                        return AbstractC8195vw.s("success", "message", "Is phone se abhi koi Maya Home box juda nahi hai, isliye light, fan ya plug main on/off nahi kar sakti. Ye kharabi nahi hai, box add karna baaki hai. Box jodne ka tareeka: app ka side menu kholo, 'Maya Home' pe jao, box ki power on karo aur Scan wala button dabao (phone aur box ek hi WiFi pe hon), ya Bluetooth se add karne wala button dabao (WiFi nahi chahiye). User ne TV ya AC kaha ho to sach batao: unhe remote (IR) ki tarah main nahi chala sakti, box ke plug se sirf unki power on/off hoti hai. User ko yahi seedha batao, aur box judne tak ye dobara mat chalao.", true);
                    }
                    ArrayList arrayList = new ArrayList(UK.t(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((C8970z12) it.next()).a);
                    }
                    c3224c32.Q = this;
                    c3224c32.R = list2;
                    c3224c32.U = 1;
                    obj = c2723a32.C(arrayList, 8000L, c3224c32);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c3725e32 = this;
                    list = list2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list = c3224c32.R;
                    c3725e32 = c3224c32.Q;
                    LX2.c(obj);
                }
                Map map = (Map) obj;
                boolean F = c3725e32.a.F();
                ArrayList arrayList2 = new ArrayList(UK.t(list, 10));
                for (C8970z12 c8970z12 : list) {
                    String str = map.containsKey(c8970z12.a) ? "online" : !F ? "pata nahi (WiFi pe nahi ho)" : "offline";
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : c8970z12.m) {
                        if (((C8720y12) obj2).g && (!AbstractC2396Xa2.p(r11.d))) {
                            arrayList3.add(obj2);
                        }
                    }
                    String R = SK.R(arrayList3, ", ", null, null, RU1.Z, 30);
                    if (AbstractC2396Xa2.p(R)) {
                        R = "(koi label nahi)";
                    }
                    arrayList2.add(AbstractC3830eU.l(c8970z12.b(), " [", str, "]: ", R));
                }
                return AbstractC8195vw.s("success", "message", "Saved devices:\n".concat(SK.R(arrayList2, "\n", null, null, null, 62)), true);
            }
        }
        c3224c32 = new C3224c32(this, cs);
        Object obj3 = c3224c32.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3224c32.U;
        if (i != 0) {
        }
        Map map2 = (Map) obj3;
        boolean F2 = c3725e32.a.F();
        ArrayList arrayList22 = new ArrayList(UK.t(list, 10));
        while (r1.hasNext()) {
        }
        return AbstractC8195vw.s("success", "message", "Saved devices:\n".concat(SK.R(arrayList22, "\n", null, null, null, 62)), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(String str, CS cs) {
        C3475d32 c3475d32;
        int i;
        int i2;
        List<C8970z12> list;
        C3725e32 c3725e32;
        X12 u12;
        int i3;
        Set set;
        X12 x12;
        C3725e32 c3725e322;
        Map map;
        String str2;
        String str3;
        if (cs instanceof C3475d32) {
            c3475d32 = (C3475d32) cs;
            int i4 = c3475d32.U;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3475d32.U = i4 - Integer.MIN_VALUE;
                Object obj = c3475d32.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3475d32.U;
                if (i == 0) {
                    if (i == 1) {
                        x12 = (X12) c3475d32.R;
                        c3725e322 = c3475d32.Q;
                        LX2.c(obj);
                        map = (Map) obj;
                        if (map != null || (str2 = (String) map.get(new Integer(((W12) x12).b.b))) == null) {
                            str2 = ((W12) x12).b.f;
                        }
                        if (map == null) {
                            return AbstractC8195vw.s("success", "message", AbstractC2628Zg2.l(((W12) x12).b.d, " abhi ", str2, " hai."), true);
                        }
                        if (!c3725e322.a.F()) {
                            return AbstractC8195vw.s("success", "message", AT0.i("Ghar ke WiFi pe nahi ho, isliye live state nahi padh payi — ", ((W12) x12).b.d, " last time ", str2, " tha. On/off karna ho to bol do, wo cloud se ho jayega."), true);
                        }
                        JSONObject s = AbstractC8195vw.s("success", "message", AbstractC2628Zg2.l(((W12) x12).b.d, " reachable nahi hai (last known: ", str2, ") — device ka power aur WiFi check karo."), false);
                        if (AbstractC2396Xa2.p("unreachable")) {
                            return s;
                        }
                        s.put("_reason", "unreachable");
                        return s;
                    }
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list = (List) c3475d32.R;
                    c3725e32 = c3475d32.Q;
                    LX2.c(obj);
                    i2 = 0;
                    Map map2 = (Map) obj;
                    int i5 = i2;
                    for (C8970z12 c8970z12 : list) {
                        Map map3 = (Map) map2.get(c8970z12.a);
                        for (C8720y12 c8720y12 : c8970z12.m) {
                            if (c8720y12.g && !AbstractC2396Xa2.p(c8720y12.d)) {
                                i2++;
                                if (map3 == null || (str3 = (String) map3.get(new Integer(c8720y12.b))) == null) {
                                    str3 = c8720y12.f;
                                }
                                if (TX2.b(str3, "on")) {
                                    i5++;
                                }
                            }
                        }
                    }
                    return AbstractC8195vw.s("success", "message", i5 + " device on hain (total " + i2 + " labelled), " + (c3725e32.a.F() ? "Ghar ke WiFi pe nahi ho, to ye last known hai — live nahi." : list.size() + " me se " + map2.size() + " reachable hain."), true);
                }
                LX2.c(obj);
                boolean z = !AbstractC2396Xa2.p(str);
                C2723a32 c2723a32 = this.a;
                if (!z) {
                    i2 = 0;
                    List list2 = (List) c2723a32.j.N.getValue();
                    if (list2.isEmpty()) {
                        return AbstractC8195vw.s("success", "message", "Is phone se abhi koi Maya Home box juda nahi hai, isliye light, fan ya plug main on/off nahi kar sakti. Ye kharabi nahi hai, box add karna baaki hai. Box jodne ka tareeka: app ka side menu kholo, 'Maya Home' pe jao, box ki power on karo aur Scan wala button dabao (phone aur box ek hi WiFi pe hon), ya Bluetooth se add karne wala button dabao (WiFi nahi chahiye). User ne TV ya AC kaha ho to sach batao: unhe remote (IR) ki tarah main nahi chala sakti, box ke plug se sirf unki power on/off hoti hai. User ko yahi seedha batao, aur box judne tak ye dobara mat chalao.", true);
                    }
                    ArrayList arrayList = new ArrayList(UK.t(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((C8970z12) it.next()).a);
                    }
                    c3475d32.Q = this;
                    c3475d32.R = list2;
                    c3475d32.U = 2;
                    Object C = c2723a32.C(arrayList, 8000L, c3475d32);
                    if (C == enumC7579tT) {
                        return enumC7579tT;
                    }
                    list = list2;
                    obj = C;
                    c3725e32 = this;
                    Map map22 = (Map) obj;
                    int i52 = i2;
                    while (r4.hasNext()) {
                    }
                    if (c3725e32.a.F()) {
                    }
                    return AbstractC8195vw.s("success", "message", i52 + " device on hain (total " + i2 + " labelled), " + (c3725e32.a.F() ? "Ghar ke WiFi pe nahi ho, to ye last known hai — live nahi." : list.size() + " me se " + map22.size() + " reachable hain."), true);
                }
                c2723a32.getClass();
                Set Q = C2723a32.Q(str);
                boolean isEmpty = Q.isEmpty();
                V12 v12 = V12.a;
                if (isEmpty) {
                    u12 = v12;
                } else {
                    C5040jJ0 c5040jJ0 = new C5040jJ0();
                    Iterator it2 = c2723a32.b.b().iterator();
                    while (it2.hasNext()) {
                        C8970z12 c8970z122 = (C8970z12) it2.next();
                        for (C8720y12 c8720y122 : c8970z122.m) {
                            if (c8720y122.g) {
                                String str4 = c8720y122.d;
                                if (AbstractC2396Xa2.p(str4)) {
                                    continue;
                                } else {
                                    V12 v122 = v12;
                                    Iterator it3 = it2;
                                    List m = TK.m(str4, c8720y122.e, c8970z122.d, c8970z122.b());
                                    ArrayList arrayList2 = new ArrayList();
                                    for (Object obj2 : m) {
                                        if (!AbstractC2396Xa2.p((String) obj2)) {
                                            arrayList2.add(obj2);
                                        }
                                    }
                                    Set Q2 = C2723a32.Q(SK.R(arrayList2, " ", null, null, null, 62));
                                    Set<String> set2 = Q;
                                    if ((set2 instanceof Collection) && set2.isEmpty()) {
                                        set = Q;
                                        i3 = 0;
                                    } else {
                                        i3 = 0;
                                        for (String str5 : set2) {
                                            Set set3 = Q;
                                            Set set4 = Q2;
                                            Set set5 = Q2;
                                            if (!(set4 instanceof Collection) || !set4.isEmpty()) {
                                                Iterator it4 = set4.iterator();
                                                while (it4.hasNext()) {
                                                    String str6 = (String) it4.next();
                                                    if (!TX2.b(str6, str5)) {
                                                        Iterator it5 = it4;
                                                        if (!AbstractC1564Pa2.x(str6, str5, false) && !AbstractC1564Pa2.x(str5, str6, false)) {
                                                            it4 = it5;
                                                        }
                                                    }
                                                    i3++;
                                                    if (i3 < 0) {
                                                        TK.r();
                                                        throw null;
                                                    }
                                                }
                                            }
                                            Q = set3;
                                            Q2 = set5;
                                        }
                                        set = Q;
                                    }
                                    if (i3 > 0) {
                                        c5040jJ0.add(new C7420sp2(c8970z122, c8720y122, Integer.valueOf(i3)));
                                    }
                                    v12 = v122;
                                    it2 = it3;
                                    Q = set;
                                }
                            }
                        }
                    }
                    V12 v123 = v12;
                    C5040jJ0 e = AbstractC4716i03.e(c5040jJ0);
                    if (e.isEmpty()) {
                        u12 = v123;
                    } else {
                        C7910un0 c7910un0 = (C7910un0) e.listIterator(0);
                        if (!c7910un0.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        int intValue = ((Number) ((C7420sp2) c7910un0.next()).P).intValue();
                        while (c7910un0.hasNext()) {
                            int intValue2 = ((Number) ((C7420sp2) c7910un0.next()).P).intValue();
                            if (intValue < intValue2) {
                                intValue = intValue2;
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        ListIterator listIterator = e.listIterator(0);
                        while (true) {
                            C7910un0 c7910un02 = (C7910un0) listIterator;
                            if (!c7910un02.hasNext()) {
                                break;
                            }
                            Object next = c7910un02.next();
                            if (((Number) ((C7420sp2) next).P).intValue() == intValue) {
                                arrayList3.add(next);
                            }
                        }
                        if (arrayList3.size() == 1) {
                            u12 = new W12((C8970z12) ((C7420sp2) arrayList3.get(0)).N, (C8720y12) ((C7420sp2) arrayList3.get(0)).O);
                        } else {
                            ArrayList arrayList4 = new ArrayList(UK.t(arrayList3, 10));
                            Iterator it6 = arrayList3.iterator();
                            while (it6.hasNext()) {
                                C7420sp2 c7420sp2 = (C7420sp2) it6.next();
                                arrayList4.add(new C1727Qp1(c7420sp2.N, c7420sp2.O));
                            }
                            u12 = new U12(arrayList4);
                        }
                    }
                }
                if (u12 instanceof V12) {
                    if (((List) c2723a32.j.N.getValue()).isEmpty()) {
                        return RZ2.a();
                    }
                    JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str, "' naam ka koi device nahi mila. Dashboard (Maya Home) me label check karo."), false);
                    if (AbstractC2396Xa2.p("not_found")) {
                        return s2;
                    }
                    s2.put("_reason", "not_found");
                    return s2;
                }
                if (u12 instanceof U12) {
                    JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Ek se zyada match: ", SK.R(((U12) u12).a, ", ", null, null, RU1.a0, 30), ". Konsa wala?"), false);
                    if (AbstractC2396Xa2.p("ambiguous")) {
                        return s3;
                    }
                    s3.put("_reason", "ambiguous");
                    return s3;
                }
                if (!(u12 instanceof W12)) {
                    throw new RuntimeException();
                }
                String str7 = ((W12) u12).a.a;
                c3475d32.Q = this;
                c3475d32.R = u12;
                c3475d32.U = 1;
                Object B = c2723a32.B(str7, c3475d32);
                if (B == enumC7579tT) {
                    return enumC7579tT;
                }
                x12 = u12;
                obj = B;
                c3725e322 = this;
                map = (Map) obj;
                if (map != null) {
                }
                str2 = ((W12) x12).b.f;
                if (map == null) {
                }
            }
        }
        c3475d32 = new C3475d32(this, cs);
        Object obj3 = c3475d32.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3475d32.U;
        if (i == 0) {
        }
    }
}
