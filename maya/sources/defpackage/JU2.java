package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class JU2 {
    public static void a(C6721q12 c6721q12, List list, YO yo) {
        if (!list.isEmpty()) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                int c = c6721q12.c((C3245c9) list.get(i));
                int H = c6721q12.H(c6721q12.p(c), c6721q12.b);
                Object obj = H < c6721q12.f(c6721q12.p(c + 1), c6721q12.b) ? c6721q12.c[c6721q12.g(H)] : OO.a;
                C5276kF1 c5276kF1 = obj instanceof C5276kF1 ? (C5276kF1) obj : null;
                if (c5276kF1 != null) {
                    c5276kF1.b = yo;
                }
            }
        }
    }

    public static C2608Zb2 b(String str) {
        HashMap hashMap = new HashMap();
        int i = 0;
        while (i < str.length()) {
            int codePointAt = str.codePointAt(i);
            if (AbstractC9155zm.l0.contains(Integer.valueOf(codePointAt)) && !hashMap.containsKey(Integer.valueOf(codePointAt))) {
                hashMap.put(Integer.valueOf(codePointAt), Integer.valueOf(i));
            }
            i += Character.charCount(codePointAt);
        }
        C1727Qp1 l = AbstractC9155zm.l(str);
        return new C2608Zb2((List) l.N, (int[]) l.O, AbstractC1564Pa2.K(str, '!', 0, false, 6) >= 0, AbstractC1564Pa2.K(str, '?', 0, false, 6) >= 0 || AbstractC1564Pa2.K(str, (char) 1567, 0, false, 6) >= 0, hashMap);
    }

    /* JADX WARN: Code restructure failed: missing block: B:157:0x038c, code lost:
    
        if (r25 > 0.0d) goto L107;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static WQ1 c(ArrayList arrayList, UQ1 uq1, double d, double d2, int i, int i2, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02) {
        boolean z;
        H30 h30;
        H30 h302;
        double d3;
        boolean isEmpty = arrayList.isEmpty();
        H30 h303 = H30.N;
        if (isEmpty || i <= 0) {
            return new WQ1(false, h303, h303, uq1, Double.NaN, i2, false);
        }
        Iterator it = arrayList.iterator();
        double d4 = 0.0d;
        double d5 = 0.0d;
        while (it.hasNext()) {
            double d6 = ((C7930us0) it.next()).e;
            if (d6 > d5) {
                d5 = d6;
            }
        }
        UQ1 uq12 = UQ1.HYBRID;
        boolean z2 = uq1 == uq12 && !Double.isNaN(d);
        int size = arrayList.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        double[] dArr3 = new double[size];
        double d7 = Double.NaN;
        int i3 = 0;
        while (i3 < size) {
            C7930us0 c7930us0 = (C7930us0) arrayList.get(i3);
            dArr2[i3] = d5 > d4 ? c7930us0.e / d5 : 0.0d;
            if (z2) {
                boolean isNaN = Double.isNaN(c7930us0.d);
                h302 = h303;
                d3 = d5;
                double d8 = c7930us0.d;
                double d9 = isNaN ? d : d8;
                double d10 = Double.isNaN(d8) ? Double.NaN : (d8 - d) / (d2 + 1.0E-9d);
                dArr3[i3] = d10;
                if (!Double.isNaN(d10) && (Double.isNaN(d7) || dArr3[i3] > d7)) {
                    d7 = dArr3[i3];
                }
                dArr[i3] = (dArr2[i3] * 0.05d) + d9;
            } else {
                h302 = h303;
                d3 = d5;
                dArr3[i3] = Double.NaN;
                dArr[i3] = dArr2[i3];
            }
            i3++;
            h303 = h302;
            d5 = d3;
            d4 = 0.0d;
        }
        H30 h304 = h303;
        double d11 = d5;
        List k0 = SK.k0(BU2.v(0, size), new C7107ra(new F10(dArr, 1), 9));
        UQ1 uq13 = UQ1.KEYWORD;
        if (!z2) {
            List m = XT1.m(XT1.l(XT1.f(new C6390oi(k0, 1), new C2893ak0(dArr2, 5)), Math.max(i, 20)));
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : m) {
                if (((Boolean) interfaceC0543Ff0.l(Long.valueOf(((C7930us0) arrayList.get(((Number) obj).intValue())).a))).booleanValue()) {
                    arrayList2.add(obj);
                }
            }
            List l0 = SK.l0(arrayList2, i);
            ArrayList arrayList3 = new ArrayList(UK.t(l0, 10));
            Iterator it2 = l0.iterator();
            while (it2.hasNext()) {
                int intValue = ((Number) it2.next()).intValue();
                C7930us0 c7930us02 = (C7930us0) arrayList.get(intValue);
                arrayList3.add(new SQ1(c7930us02.a, c7930us02.b, c7930us02.c, dArr[intValue], Double.NaN, dArr2[intValue], Double.NaN));
            }
            boolean z3 = !arrayList3.isEmpty();
            List l02 = SK.l0(m, i);
            ArrayList arrayList4 = new ArrayList(UK.t(l02, 10));
            Iterator it3 = l02.iterator();
            while (it3.hasNext()) {
                int intValue2 = ((Number) it3.next()).intValue();
                C7930us0 c7930us03 = (C7930us0) arrayList.get(intValue2);
                arrayList4.add(new SQ1(c7930us03.a, c7930us03.b, c7930us03.c, dArr[intValue2], Double.NaN, dArr2[intValue2], Double.NaN));
            }
            return new WQ1(z3, arrayList3, arrayList4, uq13, Double.NaN, i2, false);
        }
        if (!z2 || size >= 12) {
            List l03 = SK.l0(k0, i);
            ArrayList arrayList5 = new ArrayList(UK.t(l03, 10));
            Iterator it4 = l03.iterator();
            while (it4.hasNext()) {
                int intValue3 = ((Number) it4.next()).intValue();
                C7930us0 c7930us04 = (C7930us0) arrayList.get(intValue3);
                arrayList5.add(new SQ1(c7930us04.a, c7930us04.b, c7930us04.c, dArr[intValue3], z2 ? c7930us04.d : Double.NaN, dArr2[intValue3], dArr3[intValue3]));
            }
            boolean z4 = !Double.isNaN(d7) && d7 >= 2.5d;
            if (z2) {
                if (z4) {
                    if (d7 < 3.0d) {
                        List l04 = SK.l0(k0, 8);
                        if (!l04.isEmpty()) {
                            Iterator it5 = l04.iterator();
                            while (it5.hasNext()) {
                                if (((Boolean) interfaceC0543Ff02.l(Long.valueOf(((C7930us0) arrayList.get(((Number) it5.next()).intValue())).a))).booleanValue()) {
                                }
                            }
                        }
                    }
                    z = true;
                    break;
                }
                z = false;
            }
            if (z2) {
                h30 = arrayList5;
            } else {
                ArrayList arrayList6 = new ArrayList();
                Iterator it6 = arrayList5.iterator();
                while (it6.hasNext()) {
                    Object next = it6.next();
                    if (((SQ1) next).f > 0.0d) {
                        arrayList6.add(next);
                    }
                }
                h30 = arrayList6;
            }
            return new WQ1(z, z ? h30 : h304, h30, z2 ? uq12 : uq13, d7, i2, false);
        }
        List l05 = SK.l0(k0, Math.max(i, 20));
        ArrayList arrayList7 = new ArrayList();
        for (Object obj2 : l05) {
            if (((Boolean) interfaceC0543Ff0.l(Long.valueOf(((C7930us0) arrayList.get(((Number) obj2).intValue())).a))).booleanValue()) {
                arrayList7.add(obj2);
            }
        }
        List l06 = SK.l0(arrayList7, i);
        ArrayList arrayList8 = new ArrayList(UK.t(l06, 10));
        Iterator it7 = l06.iterator();
        while (it7.hasNext()) {
            int intValue4 = ((Number) it7.next()).intValue();
            C7930us0 c7930us05 = (C7930us0) arrayList.get(intValue4);
            arrayList8.add(new SQ1(c7930us05.a, c7930us05.b, c7930us05.c, dArr[intValue4], c7930us05.d, dArr2[intValue4], dArr3[intValue4]));
            it7 = it7;
            uq12 = uq12;
        }
        UQ1 uq14 = uq12;
        boolean z5 = !arrayList8.isEmpty();
        List l07 = SK.l0(k0, i);
        ArrayList arrayList9 = new ArrayList(UK.t(l07, 10));
        Iterator it8 = l07.iterator();
        while (it8.hasNext()) {
            int intValue5 = ((Number) it8.next()).intValue();
            C7930us0 c7930us06 = (C7930us0) arrayList.get(intValue5);
            arrayList9.add(new SQ1(c7930us06.a, c7930us06.b, c7930us06.c, dArr[intValue5], c7930us06.d, dArr2[intValue5], dArr3[intValue5]));
            dArr3 = dArr3;
            dArr2 = dArr2;
        }
        return new WQ1(z5, arrayList8, arrayList9, uq14, d7, i2, false);
    }

    public static final JSONObject d(String str, AG2 ag2) {
        String g;
        String a = ag2.a();
        if (a == null || (g = AbstractC1815Rl1.g("\"", a, "\"")) == null) {
            g = AbstractC1815Rl1.g("'", str, "'");
        }
        if (ag2 instanceof C9030zG2) {
            int i = MG2.a[0];
            return i != 1 ? i != 2 ? AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("YouTube pe ", g, " chala diya — chal raha hai."), true) : AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("YouTube pe ", g, " laga diya, par pehle ek ad chal raha hai jo skip nahi hota — khatam hote hi shuru ho jayega."), true) : AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Ad skip karke YouTube pe ", g, " chala diya — chal raha hai."), true);
        }
        if (ag2 instanceof C8530xG2) {
            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("YouTube pe ", g, " khol diya — pehle ek ad chal raha hai. Skip ka button aate hi main khud skip kar dungi, phir video chalega. 'Chal raha hai' abhi mat bolna."), true);
        }
        if (!(ag2 instanceof C8780yG2)) {
            throw new RuntimeException();
        }
        C8780yG2 c8780yG2 = (C8780yG2) ag2;
        if (!TX2.b(c8780yG2.b, Boolean.FALSE)) {
            JSONObject s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("YouTube pe ", g, " khol diya, par awaaz shuru hoti confirm NAHI hui — chala hua mat bolna. User se kaho screen dekh le, ya play dabaa de."), false);
            if (AbstractC2396Xa2.p("error")) {
                return s;
            }
            s.put("_reason", "error");
            return s;
        }
        List list = AbstractC0470En.a;
        String a2 = AbstractC0470En.a(c8780yG2.c);
        String k = AbstractC3830eU.k("YouTube pe ", g, " kholne ko bola, par YouTube screen pe aaya hi nahi (Android ne background se kholne nahi diya, ya phone lock hai) — gaana chala NAHI, 'chal raha hai' mat bolna. ", a2.length() == 0 ? "User se kaho phone unlock karke dobara bolein." : AbstractC1564Pa2.s0(a2).toString());
        String str2 = a2.length() == 0 ? "blocked_by_os" : "needs_permission";
        JSONObject s2 = AbstractC8195vw.s("success", "message", k, false);
        if (!AbstractC2396Xa2.p(str2)) {
            s2.put("_reason", str2);
        }
        return s2;
    }
}
