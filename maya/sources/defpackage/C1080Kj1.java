package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* renamed from: Kj1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1080Kj1 {
    public static volatile boolean b;
    public static final C1080Kj1 a = new Object();
    public static volatile List c = H30.N;

    public static InterfaceC3916ep1 a(C1080Kj1 c1080Kj1, Context context) {
        C3415cp1 c3415cp1;
        C5496l8 c5496l8 = C5496l8.a;
        c1080Kj1.getClass();
        InterfaceC0772Hk1 b2 = SO2.b(context);
        if (b2 instanceof C0564Fk1) {
            C0564Fk1 c0564Fk1 = (C0564Fk1) b2;
            return new C3415cp1(new C7645tj1(c0564Fk1.a, c0564Fk1.b));
        }
        b2.equals(C0668Gk1.a);
        C5654ll1 e = e(context);
        if (e != null) {
            C0048Al1 c0048Al1 = C0048Al1.a;
            File file = e.b;
            if (C0048Al1.n(file) instanceof C4402gl1) {
                return new C3665dp1(new H40(e.a, file));
            }
            c3415cp1 = new C3415cp1(new C7895uj1("the pack is no longer whole"));
        } else {
            C0048Al1 c0048Al12 = C0048Al1.a;
            String str = C0048Al1.g().a;
            C2564Yq2 c2564Yq2 = C5496l8.d;
            EnumC5169jp1 a2 = c2564Yq2.a(str);
            I40 i40 = null;
            if (a2 == EnumC5169jp1.O || a2 == EnumC5169jp1.P) {
                GA1 ga1 = GA1.a;
                KX2.d(GA1.b, null, 0, new CA1("key ".concat(a2.name().toLowerCase(Locale.ROOT)), null), 3);
                return new C3415cp1(new C6896qj1(a2));
            }
            Context applicationContext = context.getApplicationContext();
            HQ1 hq1 = C0048Al1.b;
            File p = C0048Al1.p(applicationContext, hq1);
            InterfaceC2898al1 j = C0048Al1.j(p, hq1);
            HQ1 hq12 = (HQ1) SK.N(C0048Al1.b(j, c2564Yq2.a(hq1.a), C0048Al1.e(applicationContext, c5496l8)), C0048Al1.c);
            if (hq12 != null) {
                i40 = new I40(hq12, C0048Al1.p(applicationContext, hq12), c5496l8, new C80(29, applicationContext, hq12));
            } else if (j instanceof C2643Zk1) {
                i40 = new I40(hq1, p, c5496l8, new Q7(applicationContext, 13));
            }
            if (i40 != null) {
                return new C3665dp1(i40);
            }
            HQ1 hq13 = AbstractC3953ey2.a;
            InterfaceC2898al1 j2 = C0048Al1.j(C0048Al1.p(context, hq13), hq13);
            if (j2.equals(C2435Xk1.a)) {
                c3415cp1 = new C3415cp1(C8145vj1.a);
            } else {
                if (j2 instanceof C2539Yk1) {
                    return new C3415cp1(new C7895uj1(((C2539Yk1) j2).c));
                }
                if (!(j2 instanceof C2643Zk1)) {
                    throw new RuntimeException();
                }
                c3415cp1 = new C3415cp1(new C7895uj1("changed while being read"));
            }
        }
        return c3415cp1;
    }

    public static void b(Context context, String str) {
        context.getApplicationContext().getSharedPreferences("ondevice_voice", 0).edit().putString("pack", str).apply();
    }

    public static String c(Context context) {
        String g = AbstractC8195vw.g(context, "ondevice_voice", 0, "pack", "");
        return g == null ? "" : g;
    }

    public static C1942Sr0 d(Context context, String str, boolean z, boolean z2, boolean z3, EnumC2046Tr0 enumC2046Tr0, int i) {
        InterfaceC2639Zj1 O;
        InterfaceC2639Zj1 interfaceC2639Zj1;
        C5496l8 c5496l8 = C5496l8.a;
        boolean z4 = (i & 32) != 0 ? false : z3;
        C5654ll1 e = e(context);
        C0048Al1 c0048Al1 = C0048Al1.a;
        HQ1 g = C0048Al1.g();
        if (b) {
            if (e != null) {
                C0920Iv1 c0920Iv1 = e.a;
                O = C0767Hj0.O(context, c0920Iv1.a, C0767Hj0.z(new H40(c0920Iv1, e.b)));
            } else {
                O = C0767Hj0.O(context, g.a, g.h);
            }
            interfaceC2639Zj1 = O;
        } else {
            interfaceC2639Zj1 = null;
        }
        InterfaceC0772Hk1 f = b ? SO2.f(context) : null;
        InterfaceC7403sl1 interfaceC7403sl1 = (InterfaceC7403sl1) C0048Al1.f.N.getValue();
        HQ1 hq1 = AbstractC3953ey2.a;
        long j = hq1.f;
        String str2 = g.a;
        C2564Yq2 c2564Yq2 = C5496l8.d;
        return new C1942Sr0(str, z, f, interfaceC7403sl1, j, interfaceC2639Zj1, c2564Yq2.a(str2), z2, e != null, C0048Al1.d >= 0, c2564Yq2.a(hq1.a) == EnumC5169jp1.N, z4, enumC2046Tr0);
    }

    public static C5654ll1 e(Context context) {
        String c2 = c(context);
        Object obj = null;
        if (c2.length() == 0) {
            return null;
        }
        Iterator it = c.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (TX2.b(((C5654ll1) next).a.a, c2)) {
                obj = next;
                break;
            }
        }
        return (C5654ll1) obj;
    }

    public static EnumC2046Tr0 f(long j, Context context, String str) {
        boolean b2 = TX2.b(AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(str).toString(), '/'), "maya-plan://agentic");
        C3443cw1 g = OR2.g(context);
        EnumC2046Tr0 enumC2046Tr0 = EnumC2046Tr0.N;
        if (g == null) {
            return enumC2046Tr0;
        }
        int C = AbstractC8195vw.C(g.a);
        EnumC2046Tr0 enumC2046Tr02 = EnumC2046Tr0.Q;
        if (C == 0) {
            long j2 = g.b;
            if (1 > j2 || j2 > j) {
                return b2 ? EnumC2046Tr0.O : EnumC2046Tr0.P;
            }
        } else if (C != 1) {
            if (C == 2) {
                return enumC2046Tr0;
            }
            throw new RuntimeException();
        }
        return enumC2046Tr02;
    }

    public static void h(Context context) {
        Object rk1;
        Context applicationContext = context.getApplicationContext();
        try {
            SO2.b(applicationContext);
        } catch (Throwable unused) {
        }
        try {
            C0048Al1.a.o(applicationContext);
        } catch (Throwable unused2) {
        }
        try {
            i(applicationContext);
        } catch (Throwable unused3) {
        }
        try {
            C0048Al1 c0048Al1 = C0048Al1.a;
            rk1 = C0048Al1.l(C0048Al1.m(applicationContext));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = H30.N;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        c = (List) rk1;
        b = true;
        try {
            C5149jk1.d(60000L, applicationContext, "refresh");
        } catch (Throwable unused4) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0165 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0139 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void i(Context context) {
        String str;
        String str2;
        Object rk1;
        Object rk12;
        SharedPreferences sharedPreferences = context.getSharedPreferences("ondevice_voice", 0);
        C0048Al1 c0048Al1 = C0048Al1.a;
        C5496l8 c5496l8 = C5496l8.a;
        HQ1 hq1 = C0048Al1.b;
        boolean z = (C0048Al1.j(C0048Al1.p(context, hq1), hq1) instanceof C2643Zk1) && C5496l8.d.a(hq1.a) == EnumC5169jp1.N;
        String string = sharedPreferences.getString("pushed_retired_for", null);
        String str3 = AbstractC3953ey2.a.a;
        if (!z || TX2.b(string, str3)) {
            return;
        }
        String c2 = c(context);
        sharedPreferences.edit().putString("pack", "").commit();
        Context applicationContext = context.getApplicationContext();
        try {
            GA1 ga1 = GA1.a;
            KX2.d(GA1.b, null, 0, new CA1("pushed packs retired", null), 3);
        } catch (Throwable unused) {
        }
        File m = C0048Al1.m(applicationContext);
        ArrayList i = C0048Al1.i(applicationContext);
        ArrayList arrayList = new ArrayList(UK.t(i, 10));
        Iterator it = i.iterator();
        while (it.hasNext()) {
            arrayList.add((File) ((C1727Qp1) it.next()).O);
        }
        TreeSet treeSet = new TreeSet();
        AbstractC6140ni.I(new String[0], treeSet);
        List l = C0048Al1.l(m);
        ArrayList arrayList2 = new ArrayList(UK.t(l, 10));
        Iterator it2 = l.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C5654ll1) it2.next()).a.a);
        }
        Set t0 = SK.t0(arrayList2);
        File[] listFiles = m.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                try {
                    rk12 = Boolean.valueOf(AbstractC1250Ma0.f(file));
                } catch (Throwable th) {
                    rk12 = new RK1(th);
                }
                Object obj = Boolean.FALSE;
                if (rk12 instanceof RK1) {
                    rk12 = obj;
                }
                if (((Boolean) rk12).booleanValue() && !file.exists() && t0.contains(file.getName())) {
                    treeSet.add(file.getName());
                }
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            File[] listFiles2 = ((File) it3.next()).listFiles();
            if (listFiles2 != null) {
                ArrayList arrayList3 = new ArrayList();
                for (File file2 : listFiles2) {
                    if (file2.isDirectory()) {
                        arrayList3.add(file2);
                    }
                }
                Iterator it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    File file3 = (File) it4.next();
                    InterfaceC4653hl1 n = C0048Al1.n(file3);
                    if (n instanceof C4402gl1) {
                        str2 = ((C4402gl1) n).a.a;
                    } else if (n instanceof C3399cl1) {
                        str2 = ((C3399cl1) n).a.a;
                    } else {
                        str = null;
                        if (str == null) {
                            try {
                                rk1 = Boolean.valueOf(AbstractC1250Ma0.f(file3));
                            } catch (Throwable th2) {
                                rk1 = new RK1(th2);
                            }
                            Object obj2 = Boolean.FALSE;
                            if (rk1 instanceof RK1) {
                                rk1 = obj2;
                            }
                            if (((Boolean) rk1).booleanValue() && !file3.exists()) {
                                treeSet.add(str);
                            }
                        }
                    }
                    str = str2;
                    if (str == null) {
                    }
                }
            }
        }
        List q0 = SK.q0(treeSet);
        Iterator it5 = q0.iterator();
        while (it5.hasNext()) {
            try {
                try {
                    applicationContext.getApplicationContext().getSharedPreferences("ondevice_voice", 0).edit().remove("speed.".concat((String) it5.next())).apply();
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
            }
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        HQ1 hq12 = AbstractC3953ey2.a;
        edit.putString("pushed_retired_for", hq12.a).apply();
        try {
            File file4 = W5.a;
            String str4 = hq12.a;
            int size = q0.size();
            String R = SK.R(q0, ",", null, null, null, 62);
            if (R.length() == 0) {
                R = "-";
            }
            if (c2.length() == 0) {
                c2 = "hosted";
            }
            W5.c("TTS-LOCAL pushed packs retired for " + str4 + ": removed=" + size + " ids=" + ((Object) R) + " chosen_was=" + ((Object) c2));
        } catch (Throwable unused4) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, TG1] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, TG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(Context context, String str, Object obj, InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        C0976Jj1 c0976Jj1;
        int i;
        List list;
        TG1 tg1;
        long j;
        TG1 tg12;
        D40 d40;
        if (cs instanceof C0976Jj1) {
            c0976Jj1 = (C0976Jj1) cs;
            int i2 = c0976Jj1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0976Jj1.V = i2 - Integer.MIN_VALUE;
                C0976Jj1 c0976Jj12 = c0976Jj1;
                Object obj2 = c0976Jj12.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0976Jj12.V;
                C0768Hj1 c0768Hj1 = C0768Hj1.a;
                if (i != 0) {
                    LX2.c(obj2);
                    Context applicationContext = context.getApplicationContext();
                    if (!b) {
                        h(applicationContext);
                    }
                    InterfaceC3916ep1 a2 = a(this, applicationContext);
                    if (!(a2 instanceof C3665dp1)) {
                        if (a2 instanceof C3415cp1) {
                            return new C0560Fj1(((C3415cp1) a2).a);
                        }
                        throw new RuntimeException();
                    }
                    J40 j40 = ((C3665dp1) a2).a;
                    Map map = C1395Nk1.a;
                    InterfaceC1188Lk1 e = C1395Nk1.e(str, "neutral", j40.c());
                    C0876Ik1 c0876Ik1 = e instanceof C0876Ik1 ? (C0876Ik1) e : null;
                    if (c0876Ik1 == null || (list = c0876Ik1.a) == null) {
                        return c0768Hj1;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    ?? obj3 = new Object();
                    obj3.N = -1L;
                    ?? obj4 = new Object();
                    C8206vy2 c8206vy2 = new C8206vy2(DQ2.i(j40.a()), 2);
                    if (!(j40.a() instanceof C6920qp1)) {
                        try {
                            File file = W5.a;
                            W5.c("TTS-LOCAL test line " + DQ2.f(j40.a()) + " pack=" + j40.b());
                        } catch (Throwable unused) {
                        }
                    }
                    GA1 ga1 = GA1.a;
                    U31 u31 = new U31((ArrayList) list, c8206vy2, interfaceC0543Ff0, (TG1) obj3, currentTimeMillis, (TG1) obj4);
                    c0976Jj12.R = obj3;
                    c0976Jj12.S = obj4;
                    c0976Jj12.Q = currentTimeMillis;
                    c0976Jj12.V = 1;
                    Object j2 = ga1.j(j40, obj, 30000L, 20000L, u31, c0976Jj12);
                    if (j2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    tg1 = obj3;
                    j = currentTimeMillis;
                    tg12 = obj4;
                    obj2 = j2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j = c0976Jj12.Q;
                    tg12 = c0976Jj12.S;
                    tg1 = c0976Jj12.R;
                    LX2.c(obj2);
                }
                d40 = (D40) obj2;
                if (!TX2.b(d40, A40.a)) {
                    return C0456Ej1.a;
                }
                if (d40 instanceof C40) {
                    return new C0560Fj1(((C40) d40).a);
                }
                if (!(d40 instanceof B40)) {
                    throw new RuntimeException();
                }
                D72 d72 = (D72) ((B40) d40).a;
                if ((d72 instanceof A72) && tg12.N == 0) {
                    return new C0560Fj1(new C6646pj1(((A72) d72).a));
                }
                long j3 = tg12.N;
                return j3 == 0 ? c0768Hj1 : new C0664Gj1(tg1.N, (j3 * 1000) / 48000, System.currentTimeMillis() - j);
            }
        }
        c0976Jj1 = new C0976Jj1(this, cs);
        C0976Jj1 c0976Jj122 = c0976Jj1;
        Object obj22 = c0976Jj122.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0976Jj122.V;
        C0768Hj1 c0768Hj12 = C0768Hj1.a;
        if (i != 0) {
        }
        d40 = (D40) obj22;
        if (!TX2.b(d40, A40.a)) {
        }
    }
}
