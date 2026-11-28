package defpackage;

import android.content.Context;
import java.io.File;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* renamed from: lE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5520lE {
    public static volatile InterfaceC0439Ef0 A;
    public static volatile long B;
    public static final C1905Si C;
    public static F82 D;
    public static volatile long E;
    public static final C5520lE a = new Object();
    public static final AS b = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.a));
    public static final C4625he1 c = SN2.a();
    public static final M92 d;
    public static final ME1 e;
    public static final M92 f;
    public static volatile int g;
    public static C6774qF h;
    public static C7765uD i;
    public static C6633pg0 j;
    public static C6633pg0 k;
    public static int l;
    public static C8765yD m;
    public static C9015zD n;
    public static boolean o;
    public static AD p;
    public static long q;
    public static F82 r;
    public static AbstractC8856yZ2 s;
    public static long t;
    public static final C0021Ae2 u;
    public static final C0021Ae2 v;
    public static final MF2 w;
    public static volatile InterfaceC0543Ff0 x;
    public static volatile InterfaceC0439Ef0 y;
    public static F82 z;

    /* JADX WARN: Type inference failed for: r0v0, types: [lE, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v16, types: [Si, java.lang.Object] */
    static {
        M92 b2 = AbstractC8066vP2.b(new CD(false, null, null, null, null, null, 0L, 0L, 2097151));
        d = b2;
        e = new ME1(b2);
        f = AbstractC8066vP2.b(new C1727Qp1(0, 0));
        i = new C7765uD();
        s = C8265wD.a;
        u = new C0021Ae2(C8429ws.X);
        v = new C0021Ae2(C8429ws.W);
        w = AbstractC9086zU2.b(System.nanoTime());
        ?? obj = new Object();
        obj.N = 6;
        obj.P = new C3886ei();
        C = obj;
    }

    public static boolean E(String str) {
        Object rk1;
        try {
            InterfaceC0543Ff0 interfaceC0543Ff0 = x;
            rk1 = Boolean.valueOf(interfaceC0543Ff0 != null ? ((Boolean) interfaceC0543Ff0.l(str)).booleanValue() : false);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return ((Boolean) rk1).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0045, code lost:
    
        if (r0 == r1) goto L21;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(AbstractC8856yZ2 abstractC8856yZ2, CS cs) {
        C3766eE c3766eE;
        int i2;
        C4625he1 c4625he1;
        try {
            if (cs instanceof C3766eE) {
                C3766eE c3766eE2 = (C3766eE) cs;
                int i3 = c3766eE2.T;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c3766eE2.T = i3 - Integer.MIN_VALUE;
                    c3766eE = c3766eE2;
                    Object obj = c3766eE.S;
                    Object obj2 = EnumC7579tT.N;
                    i2 = c3766eE.T;
                    if (i2 != 0) {
                        LX2.c(obj);
                        c3766eE.Q = abstractC8856yZ2;
                        C4625he1 c4625he12 = c;
                        c3766eE.R = c4625he12;
                        c3766eE.T = 1;
                        Object d2 = c4625he12.d(c3766eE, null);
                        c4625he1 = c4625he12;
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C4625he1 c4625he13 = c3766eE.R;
                        AbstractC8856yZ2 abstractC8856yZ22 = c3766eE.Q;
                        LX2.c(obj);
                        c4625he1 = c4625he13;
                        abstractC8856yZ2 = abstractC8856yZ22;
                    }
                    s = abstractC8856yZ2;
                    a.x();
                    obj2 = C0589Fq2.a;
                    return obj2;
                }
            }
            s = abstractC8856yZ2;
            a.x();
            obj2 = C0589Fq2.a;
            return obj2;
        } finally {
            c4625he1.f(null);
        }
        c3766eE = new DS(cs);
        Object obj3 = c3766eE.S;
        Object obj22 = EnumC7579tT.N;
        i2 = c3766eE.T;
        if (i2 != 0) {
        }
    }

    public static void b(Long l2) {
        F82 f82 = r;
        if (f82 != null) {
            f82.g(null);
        }
        r = KX2.d(b, null, 0, new ED(l2, null), 3);
    }

    public static BD d(C6633pg0 c6633pg0, int i2) {
        int i3;
        int f2 = c6633pg0.f();
        int g2 = c6633pg0.g();
        C4007fB1 c4007fB1 = c6633pg0.b;
        boolean e2 = c4007fB1.e();
        int i4 = c4007fB1.b;
        C4808iN1 c4808iN1 = i.b;
        if (c4808iN1 != null) {
            i3 = c4808iN1.c;
        } else {
            C9015zD c9015zD = n;
            i3 = c9015zD != null ? c9015zD.c : 0;
        }
        return new BD(i2, f2, g2, e2, i4, i3, 6206);
    }

    public static C9015zD g(C6633pg0 c6633pg0) {
        Long valueOf;
        int i2;
        C7765uD c7765uD = i;
        C4808iN1 c4808iN1 = c7765uD.b;
        int i3 = c7765uD.a.a;
        int g2 = c6633pg0.g();
        boolean a2 = AbstractC3830eU.a(c6633pg0.f());
        int i4 = c4808iN1.c;
        double d2 = a2 ? 0.5d : g2 == i4 ? 1.0d : 0.0d;
        double d3 = i3;
        int i5 = i.a.b < 20 ? 40 : 20;
        int i6 = c4808iN1.d;
        C4808iN1 c4808iN12 = c4808iN1;
        int round = (int) Math.round(((d2 - (1.0d / (Math.pow(10.0d, (i6 - i3) / 400.0d) + 1.0d))) * i5) + d3);
        if (round < 100) {
            round = 100;
        }
        List list = i.c;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            valueOf = Long.valueOf(((C5863mb0) it.next()).a);
            while (it.hasNext()) {
                Long valueOf2 = Long.valueOf(((C5863mb0) it.next()).a);
                if (valueOf.compareTo(valueOf2) < 0) {
                    valueOf = valueOf2;
                }
            }
        } else {
            valueOf = null;
        }
        long longValue = (valueOf != null ? valueOf.longValue() : 0L) + 1;
        HashSet hashSet = new HashSet();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            hashSet.add(Long.valueOf(((C5863mb0) it2.next()).a));
        }
        long j2 = longValue;
        while (true) {
            if (!hashSet.contains(Long.valueOf(j2)) && j2 > 0) {
                break;
            }
            j2++;
            g2 = g2;
            c4808iN12 = c4808iN12;
        }
        C1727Qp1 c1727Qp1 = i4 == 0 ? new C1727Qp1("Player", "Maya") : new C1727Qp1("Maya", "Player");
        String format = new SimpleDateFormat("yyyy.MM.dd", Locale.US).format(new Date());
        C1727Qp1 c1727Qp12 = new C1727Qp1("Event", "Chess with Maya");
        C1727Qp1 c1727Qp13 = new C1727Qp1("Date", format);
        C1727Qp1 c1727Qp14 = new C1727Qp1("White", c1727Qp1.N);
        C1727Qp1 c1727Qp15 = new C1727Qp1("Black", c1727Qp1.O);
        C1727Qp1 c1727Qp16 = new C1727Qp1("WhiteElo", String.valueOf(i4 == 0 ? i3 : i6));
        if (i4 == 1) {
            i6 = i3;
        }
        Map f2 = CP0.f(c1727Qp12, c1727Qp13, c1727Qp14, c1727Qp15, c1727Qp16, new C1727Qp1("BlackElo", String.valueOf(i6)));
        LinkedHashMap d4 = CP0.d(new C1727Qp1("Event", "?"), new C1727Qp1("Site", "?"), new C1727Qp1("Date", "????.??.??"), new C1727Qp1("Round", "-"), new C1727Qp1("White", "?"), new C1727Qp1("Black", "?"), new C1727Qp1("Result", c6633pg0.e()));
        d4.putAll(f2);
        d4.put("Result", c6633pg0.e());
        String str = c6633pg0.a;
        if (!TX2.b(str, "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1")) {
            d4.put("SetUp", "1");
            d4.put("FEN", str);
        }
        StringBuilder sb = new StringBuilder();
        Iterator it3 = d4.entrySet().iterator();
        while (true) {
            i2 = 0;
            if (!it3.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it3.next();
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            sb.append('[');
            sb.append(str2);
            sb.append(" \"");
            sb.append(AbstractC2396Xa2.s(str3, "\"", "'", false));
            sb.append("\"]\n");
        }
        sb.append('\n');
        C4007fB1 g3 = AbstractC7582tT2.g(str);
        int i7 = g3.f;
        boolean z2 = g3.b == 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = c6633pg0.c;
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            int i8 = i2 + 1;
            C5256kA1 c5256kA1 = (C5256kA1) it4.next();
            if (z2) {
                arrayList.add(i7 + ". " + c5256kA1.b);
            } else if (i2 == 0) {
                arrayList.add(i7 + "... " + c5256kA1.b);
            } else {
                arrayList.add(c5256kA1.b);
            }
            if (!z2) {
                i7++;
            }
            z2 = !z2;
            i2 = i8;
        }
        arrayList.add(c6633pg0.e());
        StringBuilder sb2 = new StringBuilder();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            String str4 = (String) it5.next();
            if (sb2.length() > 0) {
                if (str4.length() + sb2.length() + 1 > 80) {
                    sb.append((CharSequence) sb2);
                    sb.append('\n');
                    sb2 = new StringBuilder();
                }
            }
            if (sb2.length() > 0) {
                sb2.append(' ');
            }
            sb2.append(str4);
        }
        sb.append((CharSequence) sb2);
        sb.append('\n');
        String sb3 = sb.toString();
        ArrayList arrayList3 = new ArrayList(UK.t(arrayList2, 10));
        Iterator it6 = arrayList2.iterator();
        while (it6.hasNext()) {
            arrayList3.add(((C5256kA1) it6.next()).c);
        }
        C4808iN1 c4808iN13 = c4808iN12;
        C5863mb0 c5863mb0 = new C5863mb0(j2, sb3, arrayList3, c6633pg0.a, c6633pg0.e(), AbstractC3830eU.e(c6633pg0.f()), System.currentTimeMillis(), c4808iN13.c, c4808iN13.d, i3, round);
        C5770mE c5770mE = i.a;
        i = new C7765uD(C5770mE.a(c5770mE, round, c5770mE.b + 1, false, 0, false, null, null, null, 252), null, SK.m0(50, SK.e0(c5863mb0, i.c)));
        k = c6633pg0;
        j = null;
        C9015zD c9015zD = new C9015zD(c6633pg0.f(), g2, c4808iN13.c, i3, round, c6633pg0.e(), j2);
        n = c9015zD;
        return c9015zD;
    }

    public static void i(InterfaceC0543Ff0 interfaceC0543Ff0) {
        KX2.d(b, null, 0, new MD(interfaceC0543Ff0, null), 3);
    }

    public static AD p(C5520lE c5520lE, C4531hH c4531hH, AbstractC6532pH abstractC6532pH, int i2, int i3) {
        if ((i3 & 2) != 0) {
            abstractC6532pH = null;
        }
        AbstractC6532pH abstractC6532pH2 = abstractC6532pH;
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        int i4 = i2;
        c5520lE.getClass();
        C4007fB1 g2 = AbstractC7582tT2.g(c4531hH.b);
        C6282oH c6282oH = C6282oH.a;
        if (i4 != 0 && TX2.b(abstractC6532pH2, c6282oH)) {
            g2.h(i4);
        }
        int[] iArr = g2.a;
        return new AD(c4531hH, Arrays.copyOf(iArr, iArr.length), g2.b, TX2.b(abstractC6532pH2, c6282oH) ? H30.N : g2.g(), abstractC6532pH2, i4, false);
    }

    public static /* synthetic */ Object t(C5520lE c5520lE, String str, String str2, CS cs, int i2) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        return c5520lE.s(str, str2, cs);
    }

    public static Object v(DS ds) {
        C6774qF c6774qF = h;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (c6774qF == null) {
            return c0589Fq2;
        }
        Object h2 = KX2.h(AbstractC7349sY.b, new YD(c6774qF, i, null), ds);
        return h2 == EnumC7579tT.N ? h2 : c0589Fq2;
    }

    public static BD z(C6633pg0 c6633pg0, AbstractC6998r82 abstractC6998r82, C5256kA1 c5256kA1, C5256kA1 c5256kA12, C3778eH c3778eH, C8765yD c8765yD, C9015zD c9015zD, C3778eH c3778eH2) {
        int f2 = c6633pg0.f();
        int g2 = c6633pg0.g();
        C4007fB1 c4007fB1 = c6633pg0.b;
        boolean e2 = c4007fB1.e();
        int i2 = c4007fB1.b;
        C4808iN1 c4808iN1 = i.b;
        return new BD(0, abstractC6998r82, c5256kA1, c3778eH2, c5256kA12, c3778eH, f2, g2, e2, i2, c4808iN1 != null ? c4808iN1.c : c9015zD != null ? c9015zD.c : 0, c8765yD, c9015zD);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0061 A[Catch: all -> 0x006f, TryCatch #1 {all -> 0x006f, blocks: (B:26:0x005c, B:28:0x0061, B:29:0x0072, B:31:0x0078, B:32:0x0086, B:34:0x0090, B:35:0x0096), top: B:25:0x005c }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0072 A[Catch: all -> 0x006f, TryCatch #1 {all -> 0x006f, blocks: (B:26:0x005c, B:28:0x0061, B:29:0x0072, B:31:0x0078, B:32:0x0086, B:34:0x0090, B:35:0x0096), top: B:25:0x005c }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A(CS cs) {
        C3516dE c3516dE;
        int i2;
        InterfaceC3872ee1 interfaceC3872ee1;
        InterfaceC3872ee1 interfaceC3872ee12;
        C6633pg0 c6633pg0;
        C9015zD c9015zD;
        C6633pg0 c6633pg02;
        BD d2;
        try {
            if (cs instanceof C3516dE) {
                c3516dE = (C3516dE) cs;
                int i3 = c3516dE.V;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c3516dE.V = i3 - Integer.MIN_VALUE;
                    Object obj = c3516dE.T;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i2 = c3516dE.V;
                    C5520lE c5520lE = a;
                    if (i2 != 0) {
                        LX2.c(obj);
                        C4625he1 c4625he1 = c;
                        c3516dE.Q = c4625he1;
                        c3516dE.V = 1;
                        if (c4625he1.d(c3516dE, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        interfaceC3872ee1 = c4625he1;
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c9015zD = c3516dE.S;
                            c6633pg02 = c3516dE.R;
                            interfaceC3872ee12 = c3516dE.Q;
                            try {
                                LX2.c(obj);
                                c5520lE.x();
                                d2 = BD.a(d(c6633pg02, 0), null, c9015zD, 4095);
                                interfaceC3872ee1 = interfaceC3872ee12;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                return d2;
                            } catch (Throwable th) {
                                th = th;
                                ((C4625he1) interfaceC3872ee12).f(null);
                                throw th;
                            }
                        }
                        interfaceC3872ee1 = c3516dE.Q;
                        LX2.c(obj);
                    }
                    c6633pg0 = j;
                    int i4 = 1;
                    if (c6633pg0 != null) {
                        d2 = new BD(i4, 0, 0, false, 0, 0, 8190);
                    } else {
                        C4808iN1 c4808iN1 = i.b;
                        if (c4808iN1 == null) {
                            d2 = new BD(i4, 0, 0, false, 0, 0, 8190);
                        } else if (AbstractC3830eU.b(c6633pg0.f())) {
                            d2 = d(c6633pg0, 3);
                        } else {
                            c6633pg0.d(c4808iN1.c);
                            C9015zD g2 = g(c6633pg0);
                            c3516dE.Q = interfaceC3872ee1;
                            c3516dE.R = c6633pg0;
                            c3516dE.S = g2;
                            c3516dE.V = 2;
                            if (v(c3516dE) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            interfaceC3872ee12 = interfaceC3872ee1;
                            c9015zD = g2;
                            c6633pg02 = c6633pg0;
                            c5520lE.x();
                            d2 = BD.a(d(c6633pg02, 0), null, c9015zD, 4095);
                            interfaceC3872ee1 = interfaceC3872ee12;
                        }
                    }
                    ((C4625he1) interfaceC3872ee1).f(null);
                    return d2;
                }
            }
            c6633pg0 = j;
            int i42 = 1;
            if (c6633pg0 != null) {
            }
            ((C4625he1) interfaceC3872ee1).f(null);
            return d2;
        } catch (Throwable th2) {
            th = th2;
            interfaceC3872ee12 = interfaceC3872ee1;
            ((C4625he1) interfaceC3872ee12).f(null);
            throw th;
        }
        c3516dE = new C3516dE(this, cs);
        Object obj2 = c3516dE.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c3516dE.V;
        C5520lE c5520lE2 = a;
        if (i2 != 0) {
        }
    }

    public final synchronized void B(AbstractC8856yZ2 abstractC8856yZ2) {
        s = abstractC8856yZ2;
        t++;
        M92 m92 = d;
        CD a2 = CD.a((CD) m92.getValue(), abstractC8856yZ2, t);
        m92.getClass();
        m92.j(null, a2);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007d A[Catch: all -> 0x009d, TryCatch #1 {all -> 0x009d, blocks: (B:25:0x0077, B:27:0x007d, B:30:0x00a1, B:33:0x00ba, B:34:0x00d1, B:37:0x00e2, B:39:0x00e8, B:42:0x0106, B:45:0x0113, B:46:0x00ef, B:47:0x00f3, B:49:0x00f9, B:55:0x0125), top: B:24:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a1 A[Catch: all -> 0x009d, TryCatch #1 {all -> 0x009d, blocks: (B:25:0x0077, B:27:0x007d, B:30:0x00a1, B:33:0x00ba, B:34:0x00d1, B:37:0x00e2, B:39:0x00e8, B:42:0x0106, B:45:0x0113, B:46:0x00ef, B:47:0x00f3, B:49:0x00f9, B:55:0x0125), top: B:24:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ba A[Catch: all -> 0x009d, TryCatch #1 {all -> 0x009d, blocks: (B:25:0x0077, B:27:0x007d, B:30:0x00a1, B:33:0x00ba, B:34:0x00d1, B:37:0x00e2, B:39:0x00e8, B:42:0x0106, B:45:0x0113, B:46:0x00ef, B:47:0x00f3, B:49:0x00f9, B:55:0x0125), top: B:24:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f9 A[Catch: all -> 0x009d, TryCatch #1 {all -> 0x009d, blocks: (B:25:0x0077, B:27:0x007d, B:30:0x00a1, B:33:0x00ba, B:34:0x00d1, B:37:0x00e2, B:39:0x00e8, B:42:0x0106, B:45:0x0113, B:46:0x00ef, B:47:0x00f3, B:49:0x00f9, B:55:0x0125), top: B:24:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0135 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object C(Boolean bool, Integer num, Boolean bool2, CS cs) {
        C4017fE c4017fE;
        EnumC7579tT enumC7579tT;
        int i2;
        Boolean bool3;
        Integer num2;
        C4625he1 c4625he1;
        Boolean bool4;
        InterfaceC3872ee1 interfaceC3872ee1;
        C5770mE c5770mE;
        C4808iN1 c4808iN1;
        C6633pg0 c6633pg0;
        C5770mE c5770mE2;
        ArrayList arrayList;
        Iterator it;
        boolean z2;
        try {
            if (cs instanceof C4017fE) {
                c4017fE = (C4017fE) cs;
                int i3 = c4017fE.W;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c4017fE.W = i3 - Integer.MIN_VALUE;
                    Object obj = c4017fE.U;
                    enumC7579tT = EnumC7579tT.N;
                    i2 = c4017fE.W;
                    C5520lE c5520lE = a;
                    if (i2 != 0) {
                        LX2.c(obj);
                        bool3 = bool;
                        c4017fE.Q = bool3;
                        num2 = num;
                        c4017fE.R = num2;
                        c4017fE.S = bool2;
                        c4625he1 = c;
                        c4017fE.T = c4625he1;
                        c4017fE.W = 1;
                        if (c4625he1.d(c4017fE, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        bool4 = bool2;
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c5770mE2 = (C5770mE) c4017fE.R;
                            interfaceC3872ee1 = (InterfaceC3872ee1) c4017fE.Q;
                            try {
                                LX2.c(obj);
                                c5520lE.x();
                                ((C4625he1) interfaceC3872ee1).f(null);
                                return c5770mE2;
                            } catch (Throwable th) {
                                th = th;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                throw th;
                            }
                        }
                        C4625he1 c4625he12 = c4017fE.T;
                        bool4 = c4017fE.S;
                        Integer num3 = (Integer) c4017fE.R;
                        Boolean bool5 = (Boolean) c4017fE.Q;
                        LX2.c(obj);
                        bool3 = bool5;
                        c4625he1 = c4625he12;
                        num2 = num3;
                    }
                    C5770mE c5770mE3 = i.a;
                    if (num2 != null) {
                        List list = F40.k;
                        c5770mE3 = C5770mE.a(c5770mE3, 0, 0, false, PO2.a(num2.intValue()), false, null, null, null, 243);
                    }
                    C5770mE c5770mE4 = c5770mE3;
                    if (bool3 != null) {
                        c5770mE4 = C5770mE.a(c5770mE4, 0, 0, bool3.booleanValue(), 0, false, null, null, null, 251);
                    }
                    c5770mE = c5770mE4;
                    if (bool4 != null) {
                        c5770mE = C5770mE.a(c5770mE, 0, 0, false, 0, bool4.booleanValue(), null, null, null, 239);
                    }
                    C7765uD a2 = C7765uD.a(i, c5770mE, null, 6);
                    i = a2;
                    c4808iN1 = a2.b;
                    c6633pg0 = j;
                    if (c4808iN1 != null && c6633pg0 != null) {
                        arrayList = c6633pg0.c;
                        if ((arrayList instanceof Collection) || !arrayList.isEmpty()) {
                            it = arrayList.iterator();
                            while (it.hasNext()) {
                                if (((C5256kA1) it.next()).e == c4808iN1.c) {
                                    break;
                                }
                            }
                        }
                        C7765uD c7765uD = i;
                        z2 = c5770mE.c;
                        int i4 = c5770mE.d;
                        int i5 = c5770mE.a;
                        List list2 = F40.k;
                        if (z2) {
                            i4 = i5;
                        }
                        i = C7765uD.a(c7765uD, null, C4808iN1.a(c4808iN1, null, PO2.a(i4), 0, 119), 5);
                    }
                    c4017fE.Q = c4625he1;
                    c4017fE.R = c5770mE;
                    c4017fE.S = null;
                    c4017fE.T = null;
                    c4017fE.W = 2;
                    if (v(c4017fE) != enumC7579tT) {
                        return enumC7579tT;
                    }
                    interfaceC3872ee1 = c4625he1;
                    c5770mE2 = c5770mE;
                    c5520lE.x();
                    ((C4625he1) interfaceC3872ee1).f(null);
                    return c5770mE2;
                }
            }
            C5770mE c5770mE32 = i.a;
            if (num2 != null) {
            }
            C5770mE c5770mE42 = c5770mE32;
            if (bool3 != null) {
            }
            c5770mE = c5770mE42;
            if (bool4 != null) {
            }
            C7765uD a22 = C7765uD.a(i, c5770mE, null, 6);
            i = a22;
            c4808iN1 = a22.b;
            c6633pg0 = j;
            if (c4808iN1 != null) {
                arrayList = c6633pg0.c;
                if (arrayList instanceof Collection) {
                }
                it = arrayList.iterator();
                while (it.hasNext()) {
                }
                C7765uD c7765uD2 = i;
                z2 = c5770mE.c;
                int i42 = c5770mE.d;
                int i52 = c5770mE.a;
                List list22 = F40.k;
                if (z2) {
                }
                i = C7765uD.a(c7765uD2, null, C4808iN1.a(c4808iN1, null, PO2.a(i42), 0, 119), 5);
            }
            c4017fE.Q = c4625he1;
            c4017fE.R = c5770mE;
            c4017fE.S = null;
            c4017fE.T = null;
            c4017fE.W = 2;
            if (v(c4017fE) != enumC7579tT) {
            }
        } catch (Throwable th2) {
            th = th2;
            interfaceC3872ee1 = c4625he1;
            ((C4625he1) interfaceC3872ee1).f(null);
            throw th;
        }
        c4017fE = new C4017fE(this, cs);
        Object obj2 = c4017fE.U;
        enumC7579tT = EnumC7579tT.N;
        i2 = c4017fE.W;
        C5520lE c5520lE2 = a;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object D(CS cs) {
        C4268gE c4268gE;
        int i2;
        C4625he1 c4625he1;
        try {
            if (cs instanceof C4268gE) {
                c4268gE = (C4268gE) cs;
                int i3 = c4268gE.T;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c4268gE.T = i3 - Integer.MIN_VALUE;
                    Object obj = c4268gE.R;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i2 = c4268gE.T;
                    if (i2 != 0) {
                        LX2.c(obj);
                        C4625he1 c4625he12 = c;
                        c4268gE.Q = c4625he12;
                        c4268gE.T = 1;
                        if (c4625he12.d(c4268gE, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c4625he1 = c4625he12;
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c4625he1 = c4268gE.Q;
                        LX2.c(obj);
                    }
                    return (CD) d.getValue();
                }
            }
            return (CD) d.getValue();
        } finally {
            c4625he1.f(null);
        }
        c4268gE = new C4268gE(this, cs);
        Object obj2 = c4268gE.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c4268gE.T;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0060 A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:26:0x005b, B:28:0x0060, B:29:0x0074, B:31:0x007c, B:32:0x008c, B:34:0x0098, B:35:0x009f, B:37:0x00a7, B:38:0x00ae, B:40:0x00b2, B:44:0x00da, B:46:0x00e2, B:49:0x00ea, B:51:0x00ee, B:52:0x00f1, B:56:0x010c, B:74:0x00f9, B:65:0x0112, B:66:0x0127, B:68:0x012d, B:70:0x0139, B:77:0x00ba, B:78:0x00bf, B:80:0x00c5, B:83:0x00cf, B:89:0x00d4, B:90:0x00d7), top: B:25:0x005b }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0074 A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:26:0x005b, B:28:0x0060, B:29:0x0074, B:31:0x007c, B:32:0x008c, B:34:0x0098, B:35:0x009f, B:37:0x00a7, B:38:0x00ae, B:40:0x00b2, B:44:0x00da, B:46:0x00e2, B:49:0x00ea, B:51:0x00ee, B:52:0x00f1, B:56:0x010c, B:74:0x00f9, B:65:0x0112, B:66:0x0127, B:68:0x012d, B:70:0x0139, B:77:0x00ba, B:78:0x00bf, B:80:0x00c5, B:83:0x00cf, B:89:0x00d4, B:90:0x00d7), top: B:25:0x005b }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object F(CS cs) {
        C4770iE c4770iE;
        int i2;
        InterfaceC3872ee1 interfaceC3872ee1;
        InterfaceC3872ee1 interfaceC3872ee12;
        C6633pg0 c6633pg0;
        int i3;
        C6633pg0 c6633pg02;
        C5256kA1 c5256kA1;
        BD d2;
        try {
            if (cs instanceof C4770iE) {
                c4770iE = (C4770iE) cs;
                int i4 = c4770iE.U;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    c4770iE.U = i4 - Integer.MIN_VALUE;
                    Object obj = c4770iE.S;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i2 = c4770iE.U;
                    C5520lE c5520lE = a;
                    if (i2 != 0) {
                        LX2.c(obj);
                        C4625he1 c4625he1 = c;
                        c4770iE.Q = c4625he1;
                        c4770iE.U = 1;
                        if (c4625he1.d(c4770iE, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        interfaceC3872ee1 = c4625he1;
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c6633pg02 = c4770iE.R;
                            interfaceC3872ee12 = c4770iE.Q;
                            try {
                                LX2.c(obj);
                                c5520lE.x();
                                d2 = d(c6633pg02, 0);
                                interfaceC3872ee1 = interfaceC3872ee12;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                return d2;
                            } catch (Throwable th) {
                                th = th;
                                ((C4625he1) interfaceC3872ee12).f(null);
                                throw th;
                            }
                        }
                        interfaceC3872ee1 = c4770iE.Q;
                        LX2.c(obj);
                    }
                    c6633pg0 = j;
                    int i5 = 1;
                    if (c6633pg0 != null) {
                        d2 = new BD(i5, 0, 0, false, 0, 0, 8190);
                    } else {
                        ArrayList arrayList = c6633pg0.c;
                        C4808iN1 c4808iN1 = i.b;
                        if (c4808iN1 == null) {
                            d2 = new BD(i5, 0, 0, false, 0, 0, 8190);
                        } else {
                            int i6 = c4808iN1.c;
                            if (AbstractC3830eU.b(c6633pg0.f())) {
                                d2 = d(c6633pg0, 3);
                            } else if (i.a.e) {
                                if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
                                    i3 = 0;
                                } else {
                                    Iterator it = arrayList.iterator();
                                    i3 = 0;
                                    while (it.hasNext()) {
                                        if (((C5256kA1) it.next()).e == i6 && (i3 = i3 + 1) < 0) {
                                            TK.r();
                                            throw null;
                                        }
                                    }
                                }
                                if (i3 == 0) {
                                    d2 = d(c6633pg0, 4);
                                } else {
                                    boolean z2 = false;
                                    while (arrayList.size() > 0 && !z2) {
                                        if (c6633pg0.d >= 0) {
                                            c6633pg0.d = -1;
                                        }
                                        if (arrayList.isEmpty()) {
                                            c5256kA1 = null;
                                        } else {
                                            c5256kA1 = (C5256kA1) arrayList.remove(arrayList.size() - 1);
                                            c6633pg0.b.m();
                                        }
                                        if (c5256kA1 == null) {
                                            break;
                                        }
                                        if (c5256kA1.e == i6) {
                                            z2 = true;
                                        }
                                    }
                                    l = 0;
                                    m = null;
                                    C7765uD c7765uD = i;
                                    ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
                                    Iterator it2 = arrayList.iterator();
                                    while (it2.hasNext()) {
                                        arrayList2.add(((C5256kA1) it2.next()).c);
                                    }
                                    i = C7765uD.a(c7765uD, null, C4808iN1.a(c4808iN1, arrayList2, 0, 0, 125), 5);
                                    c4770iE.Q = interfaceC3872ee1;
                                    c4770iE.R = c6633pg0;
                                    c4770iE.U = 2;
                                    if (v(c4770iE) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    c6633pg02 = c6633pg0;
                                    interfaceC3872ee12 = interfaceC3872ee1;
                                    c5520lE.x();
                                    d2 = d(c6633pg02, 0);
                                    interfaceC3872ee1 = interfaceC3872ee12;
                                }
                            } else {
                                d2 = d(c6633pg0, 6);
                            }
                        }
                    }
                    ((C4625he1) interfaceC3872ee1).f(null);
                    return d2;
                }
            }
            c6633pg0 = j;
            int i52 = 1;
            if (c6633pg0 != null) {
            }
            ((C4625he1) interfaceC3872ee1).f(null);
            return d2;
        } catch (Throwable th2) {
            th = th2;
            interfaceC3872ee12 = interfaceC3872ee1;
            ((C4625he1) interfaceC3872ee12).f(null);
            throw th;
        }
        c4770iE = new C4770iE(this, cs);
        Object obj2 = c4770iE.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c4770iE.U;
        C5520lE c5520lE2 = a;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0088 A[Catch: all -> 0x008b, TRY_LEAVE, TryCatch #2 {all -> 0x008b, blocks: (B:19:0x0084, B:21:0x0088), top: B:18:0x0084 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0071 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r10v16, types: [vd2, Jf0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(int i2, DD dd, CS cs) {
        C5019jE c5019jE;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i3;
        C5520lE c5520lE;
        DD dd2;
        InterfaceC3872ee1 interfaceC3872ee1;
        Throwable th;
        InterfaceC3872ee1 interfaceC3872ee12;
        DD dd3;
        C5520lE c5520lE2;
        C1905Si c1905Si;
        InterfaceC0439Ef0 interfaceC0439Ef0;
        try {
            if (cs instanceof C5019jE) {
                c5019jE = (C5019jE) cs;
                int i4 = c5019jE.W;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    c5019jE.W = i4 - Integer.MIN_VALUE;
                    obj = c5019jE.U;
                    enumC7579tT = EnumC7579tT.N;
                    i3 = c5019jE.W;
                    if (i3 != 0) {
                        LX2.c(obj);
                        C4625he1 c4625he1 = c;
                        c5019jE.Q = this;
                        c5019jE.R = dd;
                        c5019jE.S = c4625he1;
                        c5019jE.T = i2;
                        c5019jE.W = 1;
                        if (c4625he1.d(c5019jE, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c5520lE = this;
                        dd2 = dd;
                        interfaceC3872ee1 = c4625he1;
                    } else {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC3872ee12 = c5019jE.S;
                            dd3 = c5019jE.R;
                            c5520lE2 = c5019jE.Q;
                            try {
                                LX2.c(obj);
                                BD bd = (BD) obj;
                                ((C4625he1) interfaceC3872ee12).f(null);
                                if (dd3 == DD.N && bd.a == 0) {
                                    try {
                                        interfaceC0439Ef0 = y;
                                        if (interfaceC0439Ef0 != null) {
                                            interfaceC0439Ef0.a();
                                        }
                                    } catch (Throwable unused) {
                                    }
                                    c5520lE2.getClass();
                                    c1905Si = C;
                                    synchronized (c1905Si) {
                                        try {
                                            C3886ei c3886ei = (C3886ei) c1905Si.P;
                                            C3778eH c3778eH = bd.d;
                                            String g2 = c3778eH != null ? IZ2.g(c3778eH) : null;
                                            C3778eH c3778eH2 = bd.f;
                                            c3886ei.h(new C0170Bq(g2, c3778eH2 != null ? IZ2.g(c3778eH2) : null));
                                            while (true) {
                                                C3886ei c3886ei2 = (C3886ei) c1905Si.P;
                                                if (c3886ei2.P <= c1905Si.N) {
                                                    break;
                                                }
                                                c3886ei2.o();
                                            }
                                            c1905Si.O++;
                                            c1905Si.Q = bd;
                                            C8765yD c8765yD = bd.l;
                                            if (c8765yD != null) {
                                                c1905Si.R = c8765yD;
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                    E = System.nanoTime();
                                    F82 f82 = D;
                                    if (f82 == null || !f82.c()) {
                                        D = KX2.d(b, null, 0, new AbstractC8122vd2(2, null), 3);
                                    }
                                }
                                return bd;
                            } catch (Throwable th3) {
                                th = th3;
                                ((C4625he1) interfaceC3872ee12).f(null);
                                throw th;
                            }
                        }
                        i2 = c5019jE.T;
                        interfaceC3872ee1 = c5019jE.S;
                        dd2 = c5019jE.R;
                        c5520lE = c5019jE.Q;
                        LX2.c(obj);
                    }
                    C5520lE c5520lE3 = a;
                    c5019jE.Q = c5520lE;
                    c5019jE.R = dd2;
                    c5019jE.S = interfaceC3872ee1;
                    c5019jE.W = 2;
                    obj = c5520lE3.w(i2, null, dd2, c5019jE);
                    if (obj != enumC7579tT) {
                        return enumC7579tT;
                    }
                    interfaceC3872ee12 = interfaceC3872ee1;
                    dd3 = dd2;
                    c5520lE2 = c5520lE;
                    BD bd2 = (BD) obj;
                    ((C4625he1) interfaceC3872ee12).f(null);
                    if (dd3 == DD.N) {
                        interfaceC0439Ef0 = y;
                        if (interfaceC0439Ef0 != null) {
                        }
                        c5520lE2.getClass();
                        c1905Si = C;
                        synchronized (c1905Si) {
                        }
                    }
                    return bd2;
                }
            }
            C5520lE c5520lE32 = a;
            c5019jE.Q = c5520lE;
            c5019jE.R = dd2;
            c5019jE.S = interfaceC3872ee1;
            c5019jE.W = 2;
            obj = c5520lE32.w(i2, null, dd2, c5019jE);
            if (obj != enumC7579tT) {
            }
        } catch (Throwable th4) {
            InterfaceC3872ee1 interfaceC3872ee13 = interfaceC3872ee1;
            th = th4;
            interfaceC3872ee12 = interfaceC3872ee13;
            ((C4625he1) interfaceC3872ee12).f(null);
            throw th;
        }
        c5019jE = new C5019jE(this, cs);
        obj = c5019jE.U;
        enumC7579tT = EnumC7579tT.N;
        i3 = c5019jE.W;
        if (i3 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d0 A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:12:0x0031, B:13:0x00c9, B:15:0x00d0, B:16:0x00d5), top: B:11:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0065 A[Catch: all -> 0x0074, TryCatch #0 {all -> 0x0074, blocks: (B:29:0x0060, B:31:0x0065, B:32:0x0078, B:34:0x007e, B:35:0x008c, B:39:0x0099, B:40:0x009e, B:42:0x00a6, B:43:0x00ab, B:45:0x00b4, B:50:0x00da), top: B:28:0x0060 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078 A[Catch: all -> 0x0074, TryCatch #0 {all -> 0x0074, blocks: (B:29:0x0060, B:31:0x0065, B:32:0x0078, B:34:0x007e, B:35:0x008c, B:39:0x0099, B:40:0x009e, B:42:0x00a6, B:43:0x00ab, B:45:0x00b4, B:50:0x00da), top: B:28:0x0060 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v13, types: [ee1] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object H(String str, CS cs) {
        C5270kE c5270kE;
        int i2;
        String str2;
        C4625he1 c4625he1;
        ?? r1;
        C6633pg0 c6633pg0;
        BD a2;
        try {
            if (cs instanceof C5270kE) {
                c5270kE = (C5270kE) cs;
                int i3 = c5270kE.U;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c5270kE.U = i3 - Integer.MIN_VALUE;
                    Object obj = c5270kE.S;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i2 = c5270kE.U;
                    if (i2 != 0) {
                        LX2.c(obj);
                        str2 = str;
                        c5270kE.Q = str2;
                        c4625he1 = c;
                        c5270kE.R = c4625he1;
                        c5270kE.U = 1;
                        if (c4625he1.d(c5270kE, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            r1 = (InterfaceC3872ee1) c5270kE.Q;
                            try {
                                LX2.c(obj);
                                r1 = r1;
                                if (((BD) obj).a == 0) {
                                    C.b();
                                }
                                a2 = (BD) obj;
                                c4625he1 = r1;
                                c4625he1.f(null);
                                return a2;
                            } catch (Throwable th) {
                                th = th;
                                ((C4625he1) r1).f(null);
                                throw th;
                            }
                        }
                        c4625he1 = c5270kE.R;
                        String str3 = (String) c5270kE.Q;
                        LX2.c(obj);
                        str2 = str3;
                    }
                    c6633pg0 = j;
                    int i4 = 1;
                    if (c6633pg0 != null) {
                        a2 = new BD(i4, 0, 0, false, 0, 0, 8190);
                    } else {
                        C4808iN1 c4808iN1 = i.b;
                        if (c4808iN1 == null) {
                            a2 = new BD(i4, 0, 0, false, 0, 0, 8190);
                        } else {
                            boolean b2 = AbstractC3830eU.b(c6633pg0.f());
                            C5520lE c5520lE = a;
                            if (b2) {
                                a2 = d(c6633pg0, 3);
                            } else {
                                C4007fB1 c4007fB1 = c6633pg0.b;
                                if (c4007fB1.b != c4808iN1.c) {
                                    a2 = d(c6633pg0, 2);
                                } else {
                                    AbstractC6998r82 f2 = C7498t82.f(c4007fB1, str2, false);
                                    if (f2 instanceof C6749q82) {
                                        int i5 = ((C6749q82) f2).a;
                                        DD dd = DD.O;
                                        c5270kE.Q = c4625he1;
                                        c5270kE.R = null;
                                        c5270kE.U = 2;
                                        obj = c5520lE.w(i5, f2, dd, c5270kE);
                                        if (obj == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        r1 = c4625he1;
                                        if (((BD) obj).a == 0) {
                                        }
                                        a2 = (BD) obj;
                                        c4625he1 = r1;
                                    } else {
                                        a2 = BD.a(d(c6633pg0, 5), f2, null, 8189);
                                    }
                                }
                            }
                        }
                    }
                    c4625he1.f(null);
                    return a2;
                }
            }
            c6633pg0 = j;
            int i42 = 1;
            if (c6633pg0 != null) {
            }
            c4625he1.f(null);
            return a2;
        } catch (Throwable th2) {
            th = th2;
            r1 = c4625he1;
            ((C4625he1) r1).f(null);
            throw th;
        }
        c5270kE = new C5270kE(this, cs);
        Object obj2 = c5270kE.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c5270kE.U;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable c(CS cs) {
        FD fd;
        int i2;
        C8015vD c8015vD;
        if (cs instanceof FD) {
            fd = (FD) cs;
            int i3 = fd.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fd.S = i3 - Integer.MIN_VALUE;
                Object obj = fd.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = fd.S;
                if (i2 != 0) {
                    LX2.c(obj);
                    b(null);
                    F82 f82 = r;
                    if (f82 != null) {
                        fd.S = 1;
                        if (f82.r0(fd) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                AbstractC8856yZ2 abstractC8856yZ2 = s;
                c8015vD = !(abstractC8856yZ2 instanceof C8015vD) ? (C8015vD) abstractC8856yZ2 : null;
                if (c8015vD == null) {
                    return new C1727Qp1(c8015vD.a, new Integer(c8015vD.b));
                }
                return null;
            }
        }
        fd = new FD(this, cs);
        Object obj2 = fd.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = fd.S;
        if (i2 != 0) {
        }
        AbstractC8856yZ2 abstractC8856yZ22 = s;
        if (!(abstractC8856yZ22 instanceof C8015vD)) {
        }
        if (c8015vD == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(CS cs) {
        HD hd;
        EnumC7579tT enumC7579tT;
        int i2;
        InterfaceC3872ee1 interfaceC3872ee1;
        InterfaceC3872ee1 interfaceC3872ee12;
        try {
            if (cs instanceof HD) {
                hd = (HD) cs;
                int i3 = hd.T;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    hd.T = i3 - Integer.MIN_VALUE;
                    Object obj = hd.R;
                    enumC7579tT = EnumC7579tT.N;
                    i2 = hd.T;
                    C5520lE c5520lE = a;
                    if (i2 != 0) {
                        LX2.c(obj);
                        C4625he1 c4625he1 = c;
                        hd.Q = c4625he1;
                        hd.T = 1;
                        if (c4625he1.d(hd, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        interfaceC3872ee1 = c4625he1;
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC3872ee12 = hd.Q;
                            try {
                                LX2.c(obj);
                                c5520lE.x();
                                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                                ((C4625he1) interfaceC3872ee12).f(null);
                                return c0589Fq2;
                            } catch (Throwable th) {
                                th = th;
                                ((C4625he1) interfaceC3872ee12).f(null);
                                throw th;
                            }
                        }
                        interfaceC3872ee1 = hd.Q;
                        LX2.c(obj);
                    }
                    p = null;
                    C7765uD c7765uD = i;
                    i = C7765uD.a(c7765uD, C5770mE.a(c7765uD.a, 0, 0, false, 0, false, null, null, "", 127), null, 6);
                    hd.Q = interfaceC3872ee1;
                    hd.T = 2;
                    if (v(hd) != enumC7579tT) {
                        return enumC7579tT;
                    }
                    interfaceC3872ee12 = interfaceC3872ee1;
                    c5520lE.x();
                    C0589Fq2 c0589Fq22 = C0589Fq2.a;
                    ((C4625he1) interfaceC3872ee12).f(null);
                    return c0589Fq22;
                }
            }
            p = null;
            C7765uD c7765uD2 = i;
            i = C7765uD.a(c7765uD2, C5770mE.a(c7765uD2.a, 0, 0, false, 0, false, null, null, "", 127), null, 6);
            hd.Q = interfaceC3872ee1;
            hd.T = 2;
            if (v(hd) != enumC7579tT) {
            }
        } catch (Throwable th2) {
            th = th2;
            interfaceC3872ee12 = interfaceC3872ee1;
            ((C4625he1) interfaceC3872ee12).f(null);
            throw th;
        }
        hd = new HD(this, cs);
        Object obj2 = hd.R;
        enumC7579tT = EnumC7579tT.N;
        i2 = hd.T;
        C5520lE c5520lE2 = a;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00af A[Catch: all -> 0x0036, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0036, blocks: (B:12:0x0031, B:13:0x00a3, B:16:0x00af, B:18:0x00b5, B:19:0x00ba, B:20:0x00be, B:22:0x00c4, B:28:0x00da, B:31:0x00e7, B:33:0x00f1, B:34:0x00fa, B:39:0x00d5), top: B:11:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e7 A[Catch: all -> 0x0036, TRY_ENTER, TryCatch #1 {all -> 0x0036, blocks: (B:12:0x0031, B:13:0x00a3, B:16:0x00af, B:18:0x00b5, B:19:0x00ba, B:20:0x00be, B:22:0x00c4, B:28:0x00da, B:31:0x00e7, B:33:0x00f1, B:34:0x00fa, B:39:0x00d5), top: B:11:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0078 A[Catch: all -> 0x0103, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0103, blocks: (B:52:0x006e, B:56:0x0078), top: B:51:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r10v21, types: [ee1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(Context context, CS cs) {
        ID id;
        int i2;
        C4625he1 c4625he1;
        InterfaceC3872ee1 interfaceC3872ee1;
        C6774qF c6774qF;
        C4808iN1 c4808iN1;
        C6633pg0 c6633pg0;
        boolean z2;
        try {
            if (cs instanceof ID) {
                id = (ID) cs;
                int i3 = id.U;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    id.U = i3 - Integer.MIN_VALUE;
                    Object obj = id.S;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i2 = id.U;
                    C0589Fq2 c0589Fq2 = C0589Fq2.a;
                    if (i2 != 0) {
                        LX2.c(obj);
                        if (((CD) d.getValue()).a) {
                            return c0589Fq2;
                        }
                        id.Q = context;
                        c4625he1 = c;
                        id.R = c4625he1;
                        id.U = 1;
                        if (c4625he1.d(id, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c6774qF = (C6774qF) id.R;
                            interfaceC3872ee1 = (InterfaceC3872ee1) id.Q;
                            try {
                                LX2.c(obj);
                                C7765uD c7765uD = (C7765uD) obj;
                                h = c6774qF;
                                i = c7765uD;
                                c4808iN1 = c7765uD.b;
                                C5770mE c5770mE = c7765uD.a;
                                if (c4808iN1 != null) {
                                    String str = c4808iN1.a;
                                    List list = c4808iN1.b;
                                    int i4 = c4808iN1.e;
                                    try {
                                        c6633pg0 = new C6633pg0(str);
                                        Iterator it = list.iterator();
                                        while (it.hasNext() && c6633pg0.c((String) it.next()) != null) {
                                        }
                                        if (i4 == 0 || i4 == 1) {
                                            c6633pg0.d(i4);
                                        }
                                    } catch (Exception unused) {
                                    }
                                    j = c6633pg0;
                                    z2 = !AbstractC2396Xa2.p(c5770mE.h);
                                    C5520lE c5520lE = a;
                                    if (z2) {
                                        List list2 = C6782qH.a;
                                        C4531hH j2 = C6782qH.j(c5770mE.h);
                                        if (j2 != null) {
                                            p = p(c5520lE, j2, null, 0, 14);
                                        }
                                    }
                                    c5520lE.x();
                                    ((C4625he1) interfaceC3872ee1).f(null);
                                    return c0589Fq2;
                                }
                                c6633pg0 = null;
                                j = c6633pg0;
                                z2 = !AbstractC2396Xa2.p(c5770mE.h);
                                C5520lE c5520lE2 = a;
                                if (z2) {
                                }
                                c5520lE2.x();
                                ((C4625he1) interfaceC3872ee1).f(null);
                                return c0589Fq2;
                            } catch (Throwable th) {
                                th = th;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                throw th;
                            }
                        }
                        ?? r10 = (InterfaceC3872ee1) id.R;
                        Context context2 = (Context) id.Q;
                        LX2.c(obj);
                        c4625he1 = r10;
                        context = context2;
                    }
                    if (h == null) {
                        c4625he1.f(null);
                        return c0589Fq2;
                    }
                    C6774qF c6774qF2 = new C6774qF(new File(context.getApplicationContext().getFilesDir(), "chess.json"));
                    LV lv = AbstractC7349sY.b;
                    JD jd = new JD(c6774qF2, null);
                    id.Q = c4625he1;
                    id.R = c6774qF2;
                    id.U = 2;
                    Object h2 = KX2.h(lv, jd, id);
                    if (h2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    interfaceC3872ee1 = c4625he1;
                    obj = h2;
                    c6774qF = c6774qF2;
                    C7765uD c7765uD2 = (C7765uD) obj;
                    h = c6774qF;
                    i = c7765uD2;
                    c4808iN1 = c7765uD2.b;
                    C5770mE c5770mE2 = c7765uD2.a;
                    if (c4808iN1 != null) {
                    }
                    c6633pg0 = null;
                    j = c6633pg0;
                    z2 = !AbstractC2396Xa2.p(c5770mE2.h);
                    C5520lE c5520lE22 = a;
                    if (z2) {
                    }
                    c5520lE22.x();
                    ((C4625he1) interfaceC3872ee1).f(null);
                    return c0589Fq2;
                }
            }
            if (h == null) {
            }
        } catch (Throwable th2) {
            th = th2;
            interfaceC3872ee1 = c4625he1;
            ((C4625he1) interfaceC3872ee1).f(null);
            throw th;
        }
        id = new ID(this, cs);
        Object obj2 = id.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = id.U;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00b1 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:12:0x002c, B:13:0x00a9, B:15:0x00b1, B:20:0x00bd), top: B:11:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00bd A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:12:0x002c, B:13:0x00a9, B:15:0x00b1, B:20:0x00bd), top: B:11:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057 A[Catch: all -> 0x00d7, TryCatch #1 {all -> 0x00d7, blocks: (B:28:0x0053, B:30:0x0057, B:31:0x0068, B:33:0x006e, B:34:0x007a, B:36:0x0084, B:39:0x008d, B:43:0x00d9), top: B:27:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0068 A[Catch: all -> 0x00d7, TryCatch #1 {all -> 0x00d7, blocks: (B:28:0x0053, B:30:0x0057, B:31:0x0068, B:33:0x006e, B:34:0x007a, B:36:0x0084, B:39:0x008d, B:43:0x00d9), top: B:27:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v14, types: [ee1] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [ee1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable h(CS cs) {
        KD kd;
        int i2;
        C4625he1 c4625he1;
        ?? r0;
        Throwable th;
        C6633pg0 c6633pg0;
        C1727Qp1 c1727Qp1;
        C6633pg0 c6633pg02;
        C4625he1 c4625he12;
        int intValue;
        try {
            if (cs instanceof KD) {
                kd = (KD) cs;
                int i3 = kd.U;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    kd.U = i3 - Integer.MIN_VALUE;
                    Object obj = kd.S;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i2 = kd.U;
                    if (i2 != 0) {
                        LX2.c(obj);
                        c4625he1 = c;
                        kd.Q = c4625he1;
                        kd.U = 1;
                        if (c4625he1.d(kd, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c6633pg02 = kd.R;
                            r0 = kd.Q;
                            try {
                                LX2.c(obj);
                                c4625he12 = r0;
                                intValue = ((Number) obj).intValue();
                                if (intValue != 0) {
                                    c1727Qp1 = new C1727Qp1(new Integer(0), null);
                                } else {
                                    l = intValue;
                                    a.x();
                                    Integer num = new Integer(intValue);
                                    List list = C6782qH.a;
                                    c1727Qp1 = new C1727Qp1(num, C6782qH.c(c6633pg02.b, intValue));
                                }
                                c4625he1 = c4625he12;
                                c4625he1.f(null);
                                return c1727Qp1;
                            } catch (Throwable th2) {
                                th = th2;
                                ((C4625he1) r0).f(null);
                                throw th;
                            }
                        }
                        ?? r2 = kd.Q;
                        LX2.c(obj);
                        c4625he1 = r2;
                    }
                    c6633pg0 = j;
                    if (c6633pg0 != null) {
                        c1727Qp1 = new C1727Qp1(new Integer(0), null);
                    } else {
                        C4808iN1 c4808iN1 = i.b;
                        if (c4808iN1 == null) {
                            c1727Qp1 = new C1727Qp1(new Integer(0), null);
                        } else {
                            if (!AbstractC3830eU.b(c6633pg0.f())) {
                                C4007fB1 c4007fB1 = c6633pg0.b;
                                if (c4007fB1.b == c4808iN1.c) {
                                    C4007fB1 b2 = c4007fB1.b();
                                    RV rv = AbstractC7349sY.a;
                                    LD ld = new LD(b2, null);
                                    kd.Q = c4625he1;
                                    kd.R = c6633pg0;
                                    kd.U = 2;
                                    Object h2 = KX2.h(rv, ld, kd);
                                    if (h2 == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    c6633pg02 = c6633pg0;
                                    c4625he12 = c4625he1;
                                    obj = h2;
                                    intValue = ((Number) obj).intValue();
                                    if (intValue != 0) {
                                    }
                                    c4625he1 = c4625he12;
                                }
                            }
                            c1727Qp1 = new C1727Qp1(new Integer(0), null);
                        }
                    }
                    c4625he1.f(null);
                    return c1727Qp1;
                }
            }
            c6633pg0 = j;
            if (c6633pg0 != null) {
            }
            c4625he1.f(null);
            return c1727Qp1;
        } catch (Throwable th3) {
            r0 = c4625he1;
            th = th3;
            ((C4625he1) r0).f(null);
            throw th;
        }
        kd = new KD(this, cs);
        Object obj2 = kd.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = kd.U;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005a A[Catch: all -> 0x007a, TRY_LEAVE, TryCatch #0 {all -> 0x007a, blocks: (B:25:0x0054, B:28:0x005a), top: B:24:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8, types: [ee1] */
    /* JADX WARN: Type inference failed for: r2v3, types: [ee1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(int i2, CS cs) {
        ND nd;
        int i3;
        C4625he1 c4625he1;
        ?? r0;
        AD ad;
        C4625he1 c4625he12;
        AbstractC6532pH abstractC6532pH;
        try {
            if (cs instanceof ND) {
                nd = (ND) cs;
                int i4 = nd.V;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    nd.V = i4 - Integer.MIN_VALUE;
                    Object obj = nd.T;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i3 = nd.V;
                    if (i3 != 0) {
                        LX2.c(obj);
                        c4625he1 = c;
                        nd.R = c4625he1;
                        nd.Q = i2;
                        nd.V = 1;
                        if (c4625he1.d(nd, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            abstractC6532pH = nd.S;
                            r0 = nd.R;
                            try {
                                LX2.c(obj);
                                c4625he12 = r0;
                                c4625he1 = c4625he12;
                                c4625he1.f(null);
                                return abstractC6532pH;
                            } catch (Throwable th) {
                                th = th;
                                ((C4625he1) r0).f(null);
                                throw th;
                            }
                        }
                        i2 = nd.Q;
                        ?? r2 = nd.R;
                        LX2.c(obj);
                        c4625he1 = r2;
                    }
                    ad = p;
                    if (ad != null) {
                        abstractC6532pH = null;
                        c4625he1.f(null);
                        return abstractC6532pH;
                    }
                    List list = C6782qH.a;
                    AbstractC6532pH a2 = C6782qH.a(ad.a, i2);
                    C5520lE c5520lE = a;
                    nd.R = c4625he1;
                    nd.S = a2;
                    nd.V = 2;
                    if (c5520lE.y(ad, a2, i2, nd) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4625he12 = c4625he1;
                    abstractC6532pH = a2;
                    c4625he1 = c4625he12;
                    c4625he1.f(null);
                    return abstractC6532pH;
                }
            }
            ad = p;
            if (ad != null) {
            }
        } catch (Throwable th2) {
            th = th2;
            r0 = c4625he1;
            ((C4625he1) r0).f(null);
            throw th;
        }
        nd = new ND(this, cs);
        Object obj2 = nd.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i3 = nd.V;
        if (i3 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0089 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0067 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(int i2, CS cs) {
        OD od;
        int i3;
        C5520lE c5520lE;
        Object obj;
        AD ad;
        C4007fB1 c4007fB1;
        AD ad2;
        C5520lE c5520lE2;
        AbstractC6532pH abstractC6532pH;
        try {
            if (cs instanceof OD) {
                od = (OD) cs;
                int i4 = od.W;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    od.W = i4 - Integer.MIN_VALUE;
                    Object obj2 = od.U;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i3 = od.W;
                    if (i3 != 0) {
                        LX2.c(obj2);
                        od.Q = this;
                        C4625he1 c4625he1 = c;
                        od.R = c4625he1;
                        od.T = i2;
                        od.W = 1;
                        if (c4625he1.d(od, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c5520lE = this;
                        obj = c4625he1;
                    } else {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i2 = od.T;
                            c4007fB1 = od.S;
                            ad2 = (AD) od.R;
                            c5520lE2 = od.Q;
                            LX2.c(obj2);
                            abstractC6532pH = (AbstractC6532pH) obj2;
                            if (abstractC6532pH != null) {
                                return null;
                            }
                            if (c4007fB1 != null && c4007fB1.g().contains(new Integer(i2))) {
                                C4531hH c4531hH = ad2.a;
                                List list = C6782qH.a;
                                String e2 = IZ2.e(c4531hH, IZ2.g(C6782qH.c(c4007fB1, i2)), abstractC6532pH);
                                c5520lE2.getClass();
                                F82 f82 = z;
                                if (f82 != null) {
                                    f82.g(null);
                                }
                                z = KX2.d(b, null, 0, new C4519hE(e2, null), 3);
                            }
                            return abstractC6532pH;
                        }
                        i2 = od.T;
                        Object obj3 = (InterfaceC3872ee1) od.R;
                        c5520lE = od.Q;
                        LX2.c(obj2);
                        obj = obj3;
                    }
                    ad = p;
                    if (ad != null) {
                        return null;
                    }
                    C4007fB1 g2 = AbstractC7582tT2.g(ad.a.b);
                    od.Q = c5520lE;
                    od.R = ad;
                    od.S = g2;
                    od.T = i2;
                    od.W = 2;
                    Object j2 = c5520lE.j(i2, od);
                    if (j2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4007fB1 = g2;
                    ad2 = ad;
                    obj2 = j2;
                    c5520lE2 = c5520lE;
                    abstractC6532pH = (AbstractC6532pH) obj2;
                    if (abstractC6532pH != null) {
                    }
                }
            }
            ad = p;
            if (ad != null) {
            }
        } finally {
            ((C4625he1) obj).f(null);
        }
        od = new OD(this, cs);
        Object obj22 = od.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i3 = od.W;
        if (i3 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0049 A[Catch: all -> 0x0055, TRY_ENTER, TryCatch #0 {all -> 0x0055, blocks: (B:11:0x0043, B:14:0x0049, B:15:0x0057), top: B:10:0x0043 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(CS cs) {
        PD pd;
        int i2;
        C4625he1 c4625he1;
        AD ad;
        try {
            if (cs instanceof PD) {
                pd = (PD) cs;
                int i3 = pd.T;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    pd.T = i3 - Integer.MIN_VALUE;
                    Object obj = pd.R;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i2 = pd.T;
                    if (i2 != 0) {
                        LX2.c(obj);
                        C4625he1 c4625he12 = c;
                        pd.Q = c4625he12;
                        pd.T = 1;
                        if (c4625he12.d(pd, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c4625he1 = c4625he12;
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c4625he1 = pd.Q;
                        LX2.c(obj);
                    }
                    ad = p;
                    C5520lE c5520lE = a;
                    if (ad != null) {
                        p = p(c5520lE, ad.a, null, 0, 14);
                    }
                    c5520lE.x();
                    C0589Fq2 c0589Fq2 = C0589Fq2.a;
                    c4625he1.f(null);
                    return c0589Fq2;
                }
            }
            ad = p;
            C5520lE c5520lE2 = a;
            if (ad != null) {
            }
            c5520lE2.x();
            C0589Fq2 c0589Fq22 = C0589Fq2.a;
            c4625he1.f(null);
            return c0589Fq22;
        } catch (Throwable th) {
            c4625he1.f(null);
            throw th;
        }
        pd = new PD(this, cs);
        Object obj2 = pd.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = pd.T;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r0v2, types: [CS, QD] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r13v2, types: [he1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [lE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m(String str, CS cs) {
        ?? r0;
        int i2;
        InterfaceC3872ee1 interfaceC3872ee1;
        AD ad;
        AbstractC6998r82 abstractC6998r82;
        InterfaceC3872ee1 interfaceC3872ee12;
        AbstractC6532pH abstractC6532pH;
        C1727Qp1 c1727Qp1;
        AbstractC6532pH b2;
        AbstractC6532pH abstractC6532pH2;
        InterfaceC3872ee1 interfaceC3872ee13;
        try {
            try {
                if (cs instanceof QD) {
                    QD qd = (QD) cs;
                    int i3 = qd.V;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        qd.V = i3 - Integer.MIN_VALUE;
                        r0 = qd;
                        Object obj = r0.T;
                        EnumC7579tT enumC7579tT = EnumC7579tT.N;
                        i2 = r0.V;
                        if (i2 != 0) {
                            LX2.c(obj);
                            r0.Q = str;
                            ?? r13 = c;
                            r0.R = r13;
                            r0.V = 1;
                            Object d2 = r13.d(r0, null);
                            interfaceC3872ee1 = r13;
                            if (d2 == enumC7579tT) {
                                return enumC7579tT;
                            }
                        } else {
                            if (i2 != 1) {
                                if (i2 == 2) {
                                    abstractC6532pH2 = (AbstractC6532pH) r0.R;
                                    interfaceC3872ee12 = (InterfaceC3872ee1) r0.Q;
                                    LX2.c(obj);
                                    b2 = abstractC6532pH2;
                                    c1727Qp1 = new C1727Qp1(b2, null);
                                    interfaceC3872ee13 = interfaceC3872ee12;
                                    ((C4625he1) interfaceC3872ee13).f(null);
                                    return c1727Qp1;
                                }
                                if (i2 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                abstractC6532pH = r0.S;
                                abstractC6998r82 = (AbstractC6998r82) r0.R;
                                interfaceC3872ee12 = (InterfaceC3872ee1) r0.Q;
                                LX2.c(obj);
                                c1727Qp1 = new C1727Qp1(abstractC6532pH, abstractC6998r82);
                                interfaceC3872ee13 = interfaceC3872ee12;
                                ((C4625he1) interfaceC3872ee13).f(null);
                                return c1727Qp1;
                            }
                            InterfaceC3872ee1 interfaceC3872ee14 = (InterfaceC3872ee1) r0.R;
                            String str2 = (String) r0.Q;
                            LX2.c(obj);
                            interfaceC3872ee1 = interfaceC3872ee14;
                            str = str2;
                        }
                        ad = p;
                        if (ad != null) {
                            c1727Qp1 = null;
                            interfaceC3872ee13 = interfaceC3872ee1;
                        } else {
                            C4531hH c4531hH = ad.a;
                            boolean z2 = c4531hH.c instanceof C5782mH;
                            ?? r9 = a;
                            if (z2) {
                                C7314sP0 c7314sP0 = C7498t82.a;
                                int h2 = C7498t82.h(str);
                                if (h2 < 0) {
                                    b2 = new C6032nH(9);
                                } else {
                                    List list = C6782qH.a;
                                    b2 = C6782qH.b(c4531hH, h2);
                                }
                                if (h2 >= 0) {
                                    r0.Q = interfaceC3872ee1;
                                    r0.R = b2;
                                    r0.V = 2;
                                    if (r9.y(ad, b2, 0, r0) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    interfaceC3872ee12 = interfaceC3872ee1;
                                    abstractC6532pH2 = b2;
                                    b2 = abstractC6532pH2;
                                    c1727Qp1 = new C1727Qp1(b2, null);
                                    interfaceC3872ee13 = interfaceC3872ee12;
                                } else {
                                    interfaceC3872ee12 = interfaceC3872ee1;
                                    c1727Qp1 = new C1727Qp1(b2, null);
                                    interfaceC3872ee13 = interfaceC3872ee12;
                                }
                            } else {
                                C7314sP0 c7314sP02 = C7498t82.a;
                                AbstractC6998r82 f2 = C7498t82.f(AbstractC7582tT2.g(c4531hH.b), str, false);
                                if (f2 instanceof C6749q82) {
                                    List list2 = C6782qH.a;
                                    AbstractC6532pH a2 = C6782qH.a(c4531hH, ((C6749q82) f2).a);
                                    int i4 = ((C6749q82) f2).a;
                                    r0.Q = interfaceC3872ee1;
                                    r0.R = f2;
                                    r0.S = a2;
                                    r0.V = 3;
                                    if (r9.y(ad, a2, i4, r0) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    abstractC6998r82 = f2;
                                    interfaceC3872ee12 = interfaceC3872ee1;
                                    abstractC6532pH = a2;
                                    c1727Qp1 = new C1727Qp1(abstractC6532pH, abstractC6998r82);
                                    interfaceC3872ee13 = interfaceC3872ee12;
                                } else {
                                    c1727Qp1 = new C1727Qp1(new C6032nH(1), f2);
                                    interfaceC3872ee13 = interfaceC3872ee1;
                                }
                            }
                        }
                        ((C4625he1) interfaceC3872ee13).f(null);
                        return c1727Qp1;
                    }
                }
                ad = p;
                if (ad != null) {
                }
                ((C4625he1) interfaceC3872ee13).f(null);
                return c1727Qp1;
            } catch (Throwable th) {
                th = th;
                r0 = interfaceC3872ee1;
                ((C4625he1) r0).f(null);
                throw th;
            }
            if (i2 != 0) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        r0 = new QD(this, cs);
        Object obj2 = r0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = r0.V;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005a A[Catch: all -> 0x007a, TRY_LEAVE, TryCatch #0 {all -> 0x007a, blocks: (B:25:0x0054, B:28:0x005a), top: B:24:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v9, types: [ee1] */
    /* JADX WARN: Type inference failed for: r2v3, types: [ee1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(int i2, CS cs) {
        RD rd;
        int i3;
        C4625he1 c4625he1;
        ?? r0;
        AD ad;
        AbstractC6532pH b2;
        C4625he1 c4625he12;
        try {
            if (cs instanceof RD) {
                rd = (RD) cs;
                int i4 = rd.V;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    rd.V = i4 - Integer.MIN_VALUE;
                    Object obj = rd.T;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i3 = rd.V;
                    if (i3 != 0) {
                        LX2.c(obj);
                        c4625he1 = c;
                        rd.R = c4625he1;
                        rd.Q = i2;
                        rd.V = 1;
                        if (c4625he1.d(rd, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            b2 = rd.S;
                            r0 = rd.R;
                            try {
                                LX2.c(obj);
                                c4625he12 = r0;
                                c4625he1 = c4625he12;
                                c4625he1.f(null);
                                return b2;
                            } catch (Throwable th) {
                                th = th;
                                ((C4625he1) r0).f(null);
                                throw th;
                            }
                        }
                        i2 = rd.Q;
                        ?? r2 = rd.R;
                        LX2.c(obj);
                        c4625he1 = r2;
                    }
                    ad = p;
                    if (ad != null) {
                        b2 = null;
                        c4625he1.f(null);
                        return b2;
                    }
                    List list = C6782qH.a;
                    b2 = C6782qH.b(ad.a, i2);
                    C5520lE c5520lE = a;
                    rd.R = c4625he1;
                    rd.S = b2;
                    rd.V = 2;
                    if (c5520lE.y(ad, b2, 0, rd) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4625he12 = c4625he1;
                    c4625he1 = c4625he12;
                    c4625he1.f(null);
                    return b2;
                }
            }
            ad = p;
            if (ad != null) {
            }
        } catch (Throwable th2) {
            th = th2;
            r0 = c4625he1;
            ((C4625he1) r0).f(null);
            throw th;
        }
        rd = new RD(this, cs);
        Object obj2 = rd.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i3 = rd.V;
        if (i3 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0065 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(int i2, CS cs) {
        SD sd;
        int i3;
        C5520lE c5520lE;
        Object obj;
        AD ad;
        AD ad2;
        C5520lE c5520lE2;
        AbstractC6532pH abstractC6532pH;
        try {
            if (cs instanceof SD) {
                sd = (SD) cs;
                int i4 = sd.V;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    sd.V = i4 - Integer.MIN_VALUE;
                    Object obj2 = sd.T;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i3 = sd.V;
                    if (i3 != 0) {
                        LX2.c(obj2);
                        sd.Q = this;
                        C4625he1 c4625he1 = c;
                        sd.R = c4625he1;
                        sd.S = i2;
                        sd.V = 1;
                        if (c4625he1.d(sd, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c5520lE = this;
                        obj = c4625he1;
                    } else {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i2 = sd.S;
                            ad2 = (AD) sd.R;
                            c5520lE2 = sd.Q;
                            LX2.c(obj2);
                            abstractC6532pH = (AbstractC6532pH) obj2;
                            if (abstractC6532pH != null) {
                                return null;
                            }
                            C4531hH c4531hH = ad2.a;
                            StringBuilder sb = new StringBuilder();
                            sb.append((char) ((i2 & 7) + 97));
                            sb.append((char) ((i2 >> 3) + 49));
                            String e2 = IZ2.e(c4531hH, sb.toString() + " ghar", abstractC6532pH);
                            c5520lE2.getClass();
                            F82 f82 = z;
                            if (f82 != null) {
                                f82.g(null);
                            }
                            z = KX2.d(b, null, 0, new C4519hE(e2, null), 3);
                            return abstractC6532pH;
                        }
                        i2 = sd.S;
                        Object obj3 = (InterfaceC3872ee1) sd.R;
                        c5520lE = sd.Q;
                        LX2.c(obj2);
                        obj = obj3;
                    }
                    ad = p;
                    if (ad != null) {
                        return null;
                    }
                    sd.Q = c5520lE;
                    sd.R = ad;
                    sd.S = i2;
                    sd.V = 2;
                    Object n2 = c5520lE.n(i2, sd);
                    if (n2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ad2 = ad;
                    obj2 = n2;
                    c5520lE2 = c5520lE;
                    abstractC6532pH = (AbstractC6532pH) obj2;
                    if (abstractC6532pH != null) {
                    }
                }
            }
            ad = p;
            if (ad != null) {
            }
        } finally {
            ((C4625he1) obj).f(null);
        }
        sd = new SD(this, cs);
        Object obj22 = sd.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i3 = sd.V;
        if (i3 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x023a A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:14:0x0046, B:16:0x026c, B:28:0x0236, B:30:0x023a, B:31:0x0254, B:45:0x0207, B:47:0x0223), top: B:7:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0266 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0223 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:14:0x0046, B:16:0x026c, B:28:0x0236, B:30:0x023a, B:31:0x0254, B:45:0x0207, B:47:0x0223), top: B:7:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d6 A[Catch: all -> 0x0087, TRY_ENTER, TryCatch #1 {all -> 0x0087, blocks: (B:43:0x007b, B:54:0x00d6, B:55:0x00dd, B:57:0x00e5, B:60:0x0103, B:62:0x010f, B:63:0x0118, B:67:0x012e, B:70:0x014a, B:71:0x015a, B:74:0x0165, B:76:0x0181, B:77:0x0184, B:79:0x01af, B:81:0x01b7, B:83:0x01d9, B:88:0x014f), top: B:7:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e5 A[Catch: all -> 0x0087, TryCatch #1 {all -> 0x0087, blocks: (B:43:0x007b, B:54:0x00d6, B:55:0x00dd, B:57:0x00e5, B:60:0x0103, B:62:0x010f, B:63:0x0118, B:67:0x012e, B:70:0x014a, B:71:0x015a, B:74:0x0165, B:76:0x0181, B:77:0x0184, B:79:0x01af, B:81:0x01b7, B:83:0x01d9, B:88:0x014f), top: B:7:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0103 A[Catch: all -> 0x0087, TryCatch #1 {all -> 0x0087, blocks: (B:43:0x007b, B:54:0x00d6, B:55:0x00dd, B:57:0x00e5, B:60:0x0103, B:62:0x010f, B:63:0x0118, B:67:0x012e, B:70:0x014a, B:71:0x015a, B:74:0x0165, B:76:0x0181, B:77:0x0184, B:79:0x01af, B:81:0x01b7, B:83:0x01d9, B:88:0x014f), top: B:7:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x012e A[Catch: all -> 0x0087, TryCatch #1 {all -> 0x0087, blocks: (B:43:0x007b, B:54:0x00d6, B:55:0x00dd, B:57:0x00e5, B:60:0x0103, B:62:0x010f, B:63:0x0118, B:67:0x012e, B:70:0x014a, B:71:0x015a, B:74:0x0165, B:76:0x0181, B:77:0x0184, B:79:0x01af, B:81:0x01b7, B:83:0x01d9, B:88:0x014f), top: B:7:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014a A[Catch: all -> 0x0087, TryCatch #1 {all -> 0x0087, blocks: (B:43:0x007b, B:54:0x00d6, B:55:0x00dd, B:57:0x00e5, B:60:0x0103, B:62:0x010f, B:63:0x0118, B:67:0x012e, B:70:0x014a, B:71:0x015a, B:74:0x0165, B:76:0x0181, B:77:0x0184, B:79:0x01af, B:81:0x01b7, B:83:0x01d9, B:88:0x014f), top: B:7:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0181 A[Catch: all -> 0x0087, TryCatch #1 {all -> 0x0087, blocks: (B:43:0x007b, B:54:0x00d6, B:55:0x00dd, B:57:0x00e5, B:60:0x0103, B:62:0x010f, B:63:0x0118, B:67:0x012e, B:70:0x014a, B:71:0x015a, B:74:0x0165, B:76:0x0181, B:77:0x0184, B:79:0x01af, B:81:0x01b7, B:83:0x01d9, B:88:0x014f), top: B:7:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01af A[Catch: all -> 0x0087, LOOP:0: B:78:0x01ad->B:79:0x01af, LOOP_END, TryCatch #1 {all -> 0x0087, blocks: (B:43:0x007b, B:54:0x00d6, B:55:0x00dd, B:57:0x00e5, B:60:0x0103, B:62:0x010f, B:63:0x0118, B:67:0x012e, B:70:0x014a, B:71:0x015a, B:74:0x0165, B:76:0x0181, B:77:0x0184, B:79:0x01af, B:81:0x01b7, B:83:0x01d9, B:88:0x014f), top: B:7:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01d9 A[Catch: all -> 0x0087, TRY_LEAVE, TryCatch #1 {all -> 0x0087, blocks: (B:43:0x007b, B:54:0x00d6, B:55:0x00dd, B:57:0x00e5, B:60:0x0103, B:62:0x010f, B:63:0x0118, B:67:0x012e, B:70:0x014a, B:71:0x015a, B:74:0x0165, B:76:0x0181, B:77:0x0184, B:79:0x01af, B:81:0x01b7, B:83:0x01d9, B:88:0x014f), top: B:7:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x014f A[Catch: all -> 0x0087, TryCatch #1 {all -> 0x0087, blocks: (B:43:0x007b, B:54:0x00d6, B:55:0x00dd, B:57:0x00e5, B:60:0x0103, B:62:0x010f, B:63:0x0118, B:67:0x012e, B:70:0x014a, B:71:0x015a, B:74:0x0165, B:76:0x0181, B:77:0x0184, B:79:0x01af, B:81:0x01b7, B:83:0x01d9, B:88:0x014f), top: B:7:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /* JADX WARN: Type inference failed for: r0v5, types: [he1] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v2, types: [TD, CS] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Integer num, Boolean bool, Integer num2, Boolean bool2, boolean z2, CS cs) {
        ?? r2;
        ?? r5;
        Integer num3;
        Boolean bool3;
        boolean z3;
        Boolean bool4;
        Integer num4;
        C4625he1 c4625he1;
        TD td;
        int intValue;
        boolean z4;
        C6633pg0 c6633pg0;
        F82 f82;
        InterfaceC3872ee1 interfaceC3872ee1;
        long nanoTime;
        Object h2;
        InterfaceC3872ee1 interfaceC3872ee12;
        C6633pg0 c6633pg02;
        C3157bn1 c3157bn1;
        long nanoTime2;
        long g2;
        InterfaceC3872ee1 interfaceC3872ee13;
        C3778eH c3778eH;
        C5256kA1 c5256kA1;
        InterfaceC3872ee1 interfaceC3872ee14;
        C3778eH c3778eH2;
        C5256kA1 c5256kA12;
        C6633pg0 c6633pg03;
        InterfaceC3872ee1 interfaceC3872ee15;
        try {
            try {
                if (cs instanceof TD) {
                    TD td2 = (TD) cs;
                    int i2 = td2.Z;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        td2.Z = i2 - Integer.MIN_VALUE;
                        r2 = td2;
                        Object obj = r2.X;
                        EnumC7579tT enumC7579tT = EnumC7579tT.N;
                        r5 = r2.Z;
                        C5520lE c5520lE = a;
                        if (r5 != 0) {
                            LX2.c(obj);
                            ?? r0 = c;
                            r2.Q = num;
                            r2.R = bool;
                            num3 = num2;
                            r2.S = num3;
                            bool3 = bool2;
                            r2.T = bool3;
                            r2.U = r0;
                            z3 = z2;
                            r2.V = z3;
                            r2.Z = 1;
                            if (r0.d(r2, null) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            bool4 = bool;
                            num4 = num;
                            c4625he1 = r0;
                            td = r2;
                        } else if (r5 == 1) {
                            boolean z5 = r2.V;
                            C4625he1 c4625he12 = r2.U;
                            bool3 = (Boolean) r2.T;
                            Integer num5 = (Integer) r2.S;
                            bool4 = (Boolean) r2.R;
                            num4 = (Integer) r2.Q;
                            LX2.c(obj);
                            td = r2;
                            z3 = z5;
                            c4625he1 = c4625he12;
                            num3 = num5;
                        } else if (r5 == 2) {
                            nanoTime = r2.W;
                            C6633pg0 c6633pg04 = (C6633pg0) r2.R;
                            InterfaceC3872ee1 interfaceC3872ee16 = (InterfaceC3872ee1) r2.Q;
                            LX2.c(obj);
                            h2 = obj;
                            td = r2;
                            interfaceC3872ee12 = interfaceC3872ee16;
                            c6633pg02 = c6633pg04;
                            c3157bn1 = (C3157bn1) h2;
                            nanoTime2 = (System.nanoTime() - nanoTime) / 1000000;
                            g2 = w.g(0, 500) + 600;
                            interfaceC3872ee15 = interfaceC3872ee12;
                            if (nanoTime2 < g2) {
                                td.Q = interfaceC3872ee12;
                                td.R = c6633pg02;
                                td.S = c3157bn1;
                                td.Z = 3;
                                if (AbstractC4040fJ2.d(g2 - nanoTime2, td) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                interfaceC3872ee13 = interfaceC3872ee12;
                                interfaceC3872ee15 = interfaceC3872ee13;
                            }
                            o = false;
                            if (c3157bn1 != null) {
                            }
                        } else {
                            if (r5 != 3) {
                                if (r5 != 4) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                C3778eH c3778eH3 = (C3778eH) r2.T;
                                C5256kA1 c5256kA13 = (C5256kA1) r2.S;
                                C6633pg0 c6633pg05 = (C6633pg0) r2.R;
                                InterfaceC3872ee1 interfaceC3872ee17 = (InterfaceC3872ee1) r2.Q;
                                LX2.c(obj);
                                c3778eH2 = c3778eH3;
                                c5256kA12 = c5256kA13;
                                c6633pg03 = c6633pg05;
                                r2 = interfaceC3872ee17;
                                c5520lE.x();
                                BD z6 = z(c6633pg03, null, null, c5256kA12, c3778eH2, null, null, null);
                                ((C4625he1) r2).f(null);
                                return z6;
                            }
                            c3157bn1 = (C3157bn1) r2.S;
                            c6633pg02 = (C6633pg0) r2.R;
                            interfaceC3872ee13 = (InterfaceC3872ee1) r2.Q;
                            try {
                                LX2.c(obj);
                                td = r2;
                                interfaceC3872ee15 = interfaceC3872ee13;
                                o = false;
                                if (c3157bn1 != null) {
                                    List list = C6782qH.a;
                                    C3778eH c2 = C6782qH.c(c6633pg02.b, c3157bn1.a);
                                    c6633pg0 = c6633pg02;
                                    c5256kA1 = c6633pg02.b(c3157bn1.a);
                                    c3778eH = c2;
                                    interfaceC3872ee14 = interfaceC3872ee15;
                                    td.Q = interfaceC3872ee14;
                                    td.R = c6633pg0;
                                    td.S = c5256kA1;
                                    td.T = c3778eH;
                                    td.U = null;
                                    td.Z = 4;
                                    if (v(td) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    c3778eH2 = c3778eH;
                                    c5256kA12 = c5256kA1;
                                    c6633pg03 = c6633pg0;
                                    r2 = interfaceC3872ee14;
                                    c5520lE.x();
                                    BD z62 = z(c6633pg03, null, null, c5256kA12, c3778eH2, null, null, null);
                                    ((C4625he1) r2).f(null);
                                    return z62;
                                }
                                c6633pg0 = c6633pg02;
                                interfaceC3872ee1 = interfaceC3872ee15;
                                c3778eH = null;
                                c5256kA1 = null;
                                interfaceC3872ee14 = interfaceC3872ee1;
                                td.Q = interfaceC3872ee14;
                                td.R = c6633pg0;
                                td.S = c5256kA1;
                                td.T = c3778eH;
                                td.U = null;
                                td.Z = 4;
                                if (v(td) == enumC7579tT) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                r2 = interfaceC3872ee13;
                                ((C4625he1) r2).f(null);
                                throw th;
                            }
                        }
                        B = !z3 ? System.currentTimeMillis() : 0L;
                        C5770mE c5770mE = i.a;
                        if (bool4 != null) {
                            c5770mE = C5770mE.a(c5770mE, 0, 0, bool4.booleanValue(), 0, false, null, null, null, 251);
                        }
                        C5770mE c5770mE2 = c5770mE;
                        if (num3 != null) {
                            List list2 = F40.k;
                            c5770mE2 = C5770mE.a(c5770mE2, 0, 0, bool4 != null ? bool4.booleanValue() : false, PO2.a(num3.intValue()), false, null, null, null, 243);
                        }
                        C5770mE c5770mE3 = c5770mE2;
                        if (bool3 != null) {
                            c5770mE3 = C5770mE.a(c5770mE3, 0, 0, false, 0, bool3.booleanValue(), null, null, null, 239);
                        }
                        C5770mE c5770mE4 = c5770mE3;
                        intValue = num4 == null ? num4.intValue() : w.b() ? 0 : 1;
                        z4 = c5770mE4.c;
                        int i3 = c5770mE4.d;
                        int i4 = c5770mE4.a;
                        List list3 = F40.k;
                        if (z4) {
                            i3 = i4;
                        }
                        int a2 = PO2.a(i3);
                        c6633pg0 = new C6633pg0();
                        j = c6633pg0;
                        k = null;
                        l = 0;
                        m = null;
                        n = null;
                        C.b();
                        f82 = r;
                        if (f82 != null) {
                            f82.g(null);
                        }
                        s = C8265wD.a;
                        C3606da1 c3606da1 = (C3606da1) u.getValue();
                        AbstractC6140ni.s(c3606da1.b, 0L);
                        AbstractC6140ni.n(0, c3606da1.c);
                        AbstractC6140ni.n(0, c3606da1.d);
                        AbstractC6140ni.o(c3606da1.e);
                        AbstractC6140ni.o(c3606da1.f);
                        for (int[] iArr : c3606da1.j) {
                            AbstractC6140ni.n(0, iArr);
                        }
                        i = C7765uD.a(i, c5770mE4, new C4808iN1("rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1", H30.N, intValue, a2, -1, System.currentTimeMillis(), 0), 4);
                        if (intValue != 1) {
                            o = true;
                            c5520lE.x();
                            C4007fB1 b2 = c6633pg0.b.b();
                            nanoTime = System.nanoTime();
                            RV rv = AbstractC7349sY.a;
                            UD ud = new UD(b2, a2, null);
                            td.Q = c4625he1;
                            td.R = c6633pg0;
                            td.S = null;
                            td.T = null;
                            td.U = null;
                            td.W = nanoTime;
                            td.Z = 2;
                            h2 = KX2.h(rv, ud, td);
                            if (h2 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            interfaceC3872ee12 = c4625he1;
                            c6633pg02 = c6633pg0;
                            c3157bn1 = (C3157bn1) h2;
                            nanoTime2 = (System.nanoTime() - nanoTime) / 1000000;
                            g2 = w.g(0, 500) + 600;
                            interfaceC3872ee15 = interfaceC3872ee12;
                            if (nanoTime2 < g2) {
                            }
                            o = false;
                            if (c3157bn1 != null) {
                            }
                        } else {
                            interfaceC3872ee1 = c4625he1;
                            c3778eH = null;
                            c5256kA1 = null;
                            interfaceC3872ee14 = interfaceC3872ee1;
                            td.Q = interfaceC3872ee14;
                            td.R = c6633pg0;
                            td.S = c5256kA1;
                            td.T = c3778eH;
                            td.U = null;
                            td.Z = 4;
                            if (v(td) == enumC7579tT) {
                            }
                        }
                    }
                }
                if (r5 != 0) {
                }
                B = !z3 ? System.currentTimeMillis() : 0L;
                C5770mE c5770mE5 = i.a;
                if (bool4 != null) {
                }
                C5770mE c5770mE22 = c5770mE5;
                if (num3 != null) {
                }
                C5770mE c5770mE32 = c5770mE22;
                if (bool3 != null) {
                }
                C5770mE c5770mE42 = c5770mE32;
                if (num4 == null) {
                }
                z4 = c5770mE42.c;
                int i32 = c5770mE42.d;
                int i42 = c5770mE42.a;
                List list32 = F40.k;
                if (z4) {
                }
                int a22 = PO2.a(i32);
                c6633pg0 = new C6633pg0();
                j = c6633pg0;
                k = null;
                l = 0;
                m = null;
                n = null;
                C.b();
                f82 = r;
                if (f82 != null) {
                }
                s = C8265wD.a;
                C3606da1 c3606da12 = (C3606da1) u.getValue();
                AbstractC6140ni.s(c3606da12.b, 0L);
                AbstractC6140ni.n(0, c3606da12.c);
                AbstractC6140ni.n(0, c3606da12.d);
                AbstractC6140ni.o(c3606da12.e);
                AbstractC6140ni.o(c3606da12.f);
                while (r11 < r2) {
                }
                i = C7765uD.a(i, c5770mE42, new C4808iN1("rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1", H30.N, intValue, a22, -1, System.currentTimeMillis(), 0), 4);
                if (intValue != 1) {
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            r2 = r5;
        }
        r2 = new TD(this, cs);
        Object obj2 = r2.X;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        r5 = r2.Z;
        C5520lE c5520lE2 = a;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x007f A[PHI: r8
      0x007f: PHI (r8v13 java.lang.Object) = (r8v9 java.lang.Object), (r8v1 java.lang.Object) binds: [B:31:0x007c, B:10:0x0027] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(CS cs) {
        VD vd;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i2;
        C4625he1 c4625he1;
        C5520lE c5520lE;
        String str;
        C4531hH h2;
        C4531hH c4531hH;
        try {
            if (cs instanceof VD) {
                vd = (VD) cs;
                int i3 = vd.U;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    vd.U = i3 - Integer.MIN_VALUE;
                    obj = vd.S;
                    enumC7579tT = EnumC7579tT.N;
                    i2 = vd.U;
                    if (i2 != 0) {
                        LX2.c(obj);
                        vd.Q = this;
                        c4625he1 = c;
                        vd.R = c4625he1;
                        vd.U = 1;
                        if (c4625he1.d(vd, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c5520lE = this;
                    } else {
                        if (i2 != 1) {
                            if (i2 == 2) {
                                LX2.c(obj);
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c4625he1 = vd.R;
                        c5520lE = vd.Q;
                        LX2.c(obj);
                    }
                    AD ad = p;
                    str = (ad != null || (c4531hH = ad.a) == null) ? null : c4531hH.a;
                    if (str != null) {
                        h2 = null;
                    } else {
                        List list = C6782qH.a;
                        h2 = C6782qH.h(str);
                    }
                    if (h2 != null && str != null) {
                        return null;
                    }
                    String str2 = h2 == null ? h2.a : null;
                    vd.Q = null;
                    vd.R = null;
                    vd.U = 2;
                    obj = t(c5520lE, null, str2, vd, 1);
                    return obj != enumC7579tT ? enumC7579tT : obj;
                }
            }
            AD ad2 = p;
            if (ad2 != null) {
            }
            if (str != null) {
            }
            if (h2 != null) {
            }
            if (h2 == null) {
            }
            vd.Q = null;
            vd.R = null;
            vd.U = 2;
            obj = t(c5520lE, null, str2, vd, 1);
            if (obj != enumC7579tT) {
            }
        } finally {
            c4625he1.f(null);
        }
        vd = new VD(this, cs);
        obj = vd.S;
        enumC7579tT = EnumC7579tT.N;
        i2 = vd.U;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007b A[Catch: all -> 0x0085, TryCatch #0 {all -> 0x0085, blocks: (B:26:0x0073, B:28:0x007b, B:31:0x00da, B:37:0x0089, B:40:0x0093, B:41:0x0097, B:43:0x009d, B:47:0x00af, B:49:0x00b3, B:55:0x00be, B:57:0x00c6), top: B:25:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00da A[Catch: all -> 0x0085, TRY_LEAVE, TryCatch #0 {all -> 0x0085, blocks: (B:26:0x0073, B:28:0x007b, B:31:0x00da, B:37:0x0089, B:40:0x0093, B:41:0x0097, B:43:0x009d, B:47:0x00af, B:49:0x00b3, B:55:0x00be, B:57:0x00c6), top: B:25:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Type inference failed for: r1v12, types: [ee1] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(String str, String str2, CS cs) {
        WD wd;
        int i2;
        String str3;
        String str4;
        C4625he1 c4625he1;
        ?? r1;
        C4531hH d2;
        Object obj;
        C4531hH c4531hH;
        try {
            if (cs instanceof WD) {
                wd = (WD) cs;
                int i3 = wd.V;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    wd.V = i3 - Integer.MIN_VALUE;
                    Object obj2 = wd.T;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i2 = wd.V;
                    C5520lE c5520lE = a;
                    if (i2 != 0) {
                        LX2.c(obj2);
                        str3 = str;
                        wd.Q = str3;
                        str4 = str2;
                        wd.R = str4;
                        c4625he1 = c;
                        wd.S = c4625he1;
                        wd.V = 1;
                        if (c4625he1.d(wd, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c4531hH = (C4531hH) wd.R;
                            r1 = (InterfaceC3872ee1) wd.Q;
                            try {
                                LX2.c(obj2);
                                r1 = r1;
                                c5520lE.x();
                                c4625he1 = r1;
                                c4625he1.f(null);
                                return c4531hH;
                            } catch (Throwable th) {
                                th = th;
                                ((C4625he1) r1).f(null);
                                throw th;
                            }
                        }
                        C4625he1 c4625he12 = wd.S;
                        String str5 = (String) wd.R;
                        String str6 = (String) wd.Q;
                        LX2.c(obj2);
                        str3 = str6;
                        c4625he1 = c4625he12;
                        str4 = str5;
                    }
                    Set set = i.a.f;
                    if (str4 == null) {
                        List list = C6782qH.a;
                        d2 = C6782qH.j(str4);
                    } else if (str3 != null) {
                        List list2 = C6782qH.a;
                        C4029fH f2 = C6782qH.f(str3);
                        if (f2 != null) {
                            List list3 = f2.c;
                            Iterator it = list3.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    obj = null;
                                    break;
                                }
                                obj = it.next();
                                if (!set.contains(((C4531hH) obj).a)) {
                                    break;
                                }
                            }
                            C4531hH c4531hH2 = (C4531hH) obj;
                            if (c4531hH2 == null) {
                                c4531hH2 = (C4531hH) SK.K(list3);
                            }
                            d2 = c4531hH2;
                        } else {
                            d2 = null;
                        }
                    } else {
                        List list4 = C6782qH.a;
                        d2 = C6782qH.d(set);
                        if (d2 == null) {
                            d2 = (C4531hH) SK.K(((C4029fH) SK.K(C6782qH.b)).c);
                        }
                    }
                    if (d2 != null) {
                        c4531hH = null;
                        c4625he1.f(null);
                        return c4531hH;
                    }
                    p = p(c5520lE, d2, null, 0, 14);
                    q = System.currentTimeMillis();
                    C7765uD c7765uD = i;
                    i = C7765uD.a(c7765uD, C5770mE.a(c7765uD.a, 0, 0, false, 0, false, null, null, d2.a, 127), null, 6);
                    wd.Q = c4625he1;
                    wd.R = d2;
                    wd.S = null;
                    wd.V = 2;
                    if (v(wd) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4531hH = d2;
                    r1 = c4625he1;
                    c5520lE.x();
                    c4625he1 = r1;
                    c4625he1.f(null);
                    return c4531hH;
                }
            }
            Set set2 = i.a.f;
            if (str4 == null) {
            }
            if (d2 != null) {
            }
        } catch (Throwable th2) {
            th = th2;
            r1 = c4625he1;
            ((C4625he1) r1).f(null);
            throw th;
        }
        wd = new WD(this, cs);
        Object obj22 = wd.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = wd.V;
        C5520lE c5520lE2 = a;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0054 A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:11:0x0048, B:12:0x004e, B:14:0x0054, B:18:0x0067, B:24:0x006d), top: B:10:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d A[Catch: all -> 0x0064, TRY_LEAVE, TryCatch #0 {all -> 0x0064, blocks: (B:11:0x0048, B:12:0x004e, B:14:0x0054, B:18:0x0067, B:24:0x006d), top: B:10:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(String str, CS cs) {
        XD xd;
        int i2;
        C4625he1 c4625he1;
        Iterator it;
        Object obj;
        C4280gH c4280gH;
        C4531hH c4531hH;
        try {
            if (cs instanceof XD) {
                xd = (XD) cs;
                int i3 = xd.U;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    xd.U = i3 - Integer.MIN_VALUE;
                    Object obj2 = xd.S;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i2 = xd.U;
                    if (i2 != 0) {
                        LX2.c(obj2);
                        xd.Q = str;
                        c4625he1 = c;
                        xd.R = c4625he1;
                        xd.U = 1;
                        if (c4625he1.d(xd, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C4625he1 c4625he12 = xd.R;
                        String str2 = xd.Q;
                        LX2.c(obj2);
                        c4625he1 = c4625he12;
                        str = str2;
                    }
                    it = C6782qH.a.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (TX2.b(((C4280gH) obj).a, str)) {
                            break;
                        }
                    }
                    c4280gH = (C4280gH) obj;
                    if (c4280gH != null) {
                        c4531hH = null;
                    } else {
                        c4531hH = new C4531hH("puzzle." + c4280gH.a, c4280gH.b, C4782iH.d);
                        C5520lE c5520lE = a;
                        p = p(c5520lE, c4531hH, null, 0, 14);
                        q = System.currentTimeMillis();
                        c5520lE.x();
                    }
                    return c4531hH;
                }
            }
            it = C6782qH.a.iterator();
            while (true) {
                if (it.hasNext()) {
                }
            }
            c4280gH = (C4280gH) obj;
            if (c4280gH != null) {
            }
            return c4531hH;
        } finally {
            c4625he1.f(null);
        }
        xd = new XD(this, cs);
        Object obj22 = xd.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = xd.U;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x02ec A[LOOP:0: B:24:0x02e6->B:26:0x02ec, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0337 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(int i2, AbstractC6998r82 abstractC6998r82, DD dd, CS cs) {
        ZD zd;
        int i3;
        C6633pg0 c6633pg0;
        C4808iN1 c4808iN1;
        C4007fB1 b2;
        C3778eH c2;
        C5256kA1 b3;
        AbstractC6998r82 abstractC6998r822;
        int i4;
        DD dd2;
        C8765yD c8765yD;
        C5520lE c5520lE;
        C5256kA1 c5256kA1;
        C5256kA1 c5256kA12;
        C3778eH c3778eH;
        C6633pg0 c6633pg02;
        boolean z2;
        C3778eH c3778eH2;
        C8765yD c8765yD2;
        C5256kA1 c5256kA13;
        C5256kA1 c5256kA14;
        C8765yD c8765yD3;
        AbstractC6998r82 abstractC6998r823;
        C4808iN1 c4808iN12;
        C5520lE c5520lE2;
        C6633pg0 c6633pg03;
        long j2;
        C3778eH c3778eH3;
        DD dd3;
        int ordinal;
        C3157bn1 c3157bn1;
        long nanoTime;
        DD dd4;
        long g2;
        long j3;
        long j4;
        C6633pg0 c6633pg04;
        C3778eH c3778eH4;
        C4808iN1 c4808iN13;
        C6633pg0 c6633pg05;
        AbstractC6998r82 abstractC6998r824;
        Iterator it;
        C3778eH c3778eH5;
        C5256kA1 c5256kA15;
        C8765yD c8765yD4;
        C5256kA1 c5256kA16;
        C3778eH c3778eH6;
        C6633pg0 c6633pg06;
        C9015zD c9015zD;
        AbstractC6998r82 abstractC6998r825;
        C5520lE c5520lE3;
        if (cs instanceof ZD) {
            zd = (ZD) cs;
            int i5 = zd.d0;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                zd.d0 = i5 - Integer.MIN_VALUE;
                Object obj = zd.b0;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i3 = zd.d0;
                if (i3 != 0) {
                    LX2.c(obj);
                    c6633pg0 = j;
                    int i6 = 1;
                    if (c6633pg0 == null) {
                        return new BD(i6, 0, 0, false, 0, 0, 8190);
                    }
                    c4808iN1 = i.b;
                    if (c4808iN1 == null) {
                        return new BD(i6, 0, 0, false, 0, 0, 8190);
                    }
                    if (AbstractC3830eU.b(c6633pg0.f())) {
                        return d(c6633pg0, 3);
                    }
                    C4007fB1 c4007fB1 = c6633pg0.b;
                    if (c4007fB1.b != c4808iN1.c) {
                        return d(c6633pg0, 2);
                    }
                    if (!c6633pg0.a().contains(new Integer(i2))) {
                        return d(c6633pg0, 4);
                    }
                    b2 = c4007fB1.b();
                    List list = C6782qH.a;
                    c2 = C6782qH.c(c4007fB1, i2);
                    b3 = c6633pg0.b(i2);
                    if (b3 == null) {
                        return d(c6633pg0, 4);
                    }
                    l = 0;
                    m = null;
                    o = !AbstractC3830eU.b(c6633pg0.f());
                    x();
                    int i7 = c4808iN1.g + 1;
                    if (i.a.e) {
                        RV rv = AbstractC7349sY.a;
                        C3015bE c3015bE = new C3015bE(b2, i2, c6633pg0, null);
                        zd.Q = this;
                        zd.R = abstractC6998r82;
                        zd.S = dd;
                        zd.T = c6633pg0;
                        zd.U = c4808iN1;
                        zd.V = b2;
                        zd.W = c2;
                        zd.X = b3;
                        zd.Z = i7;
                        zd.d0 = 1;
                        Object h2 = KX2.h(rv, c3015bE, zd);
                        if (h2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        abstractC6998r822 = abstractC6998r82;
                        i4 = i7;
                        c5256kA1 = b3;
                        obj = h2;
                        dd2 = dd;
                        c5520lE = this;
                    } else {
                        abstractC6998r822 = abstractC6998r82;
                        i4 = i7;
                        dd2 = dd;
                        c8765yD = null;
                        c5520lE = this;
                        m = c8765yD;
                        if (AbstractC3830eU.b(c6633pg0.f())) {
                            long nanoTime2 = System.nanoTime();
                            C4007fB1 b4 = c6633pg0.b.b();
                            RV rv2 = AbstractC7349sY.a;
                            C2764aE c2764aE = new C2764aE(b4, c4808iN1, null);
                            zd.Q = c5520lE;
                            zd.R = abstractC6998r822;
                            zd.S = dd2;
                            zd.T = c6633pg0;
                            zd.U = c4808iN1;
                            zd.V = c2;
                            zd.W = b3;
                            zd.X = c8765yD;
                            zd.Z = i4;
                            zd.a0 = nanoTime2;
                            zd.d0 = 2;
                            Object h3 = KX2.h(rv2, c2764aE, zd);
                            enumC7579tT = enumC7579tT;
                            if (h3 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c5256kA14 = b3;
                            obj = h3;
                            c8765yD3 = c8765yD;
                            abstractC6998r823 = abstractC6998r822;
                            c4808iN12 = c4808iN1;
                            c5520lE2 = c5520lE;
                            c6633pg03 = c6633pg0;
                            j2 = nanoTime2;
                            DD dd5 = dd2;
                            c3778eH3 = c2;
                            dd3 = dd5;
                            c3157bn1 = (C3157bn1) obj;
                            nanoTime = (System.nanoTime() - j2) / 1000000;
                            dd4 = DD.N;
                            MF2 mf2 = w;
                            if (dd3 != dd4) {
                            }
                            j4 = g2 + j3;
                            if (nanoTime >= j4) {
                            }
                        } else {
                            c5256kA12 = b3;
                            c3778eH = c2;
                            c6633pg02 = c6633pg0;
                            z2 = false;
                            c3778eH2 = null;
                            c8765yD2 = c8765yD;
                            c5256kA13 = null;
                            o = z2;
                            C7765uD c7765uD = i;
                            ArrayList arrayList = c6633pg02.c;
                            ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
                            it = arrayList.iterator();
                            while (it.hasNext()) {
                            }
                            C9015zD c9015zD2 = null;
                            i = C7765uD.a(c7765uD, null, C4808iN1.a(c4808iN1, arrayList2, 0, i4, 61), 5);
                            if (AbstractC3830eU.b(c6633pg02.f())) {
                            }
                            zd.Q = c5520lE;
                            zd.R = abstractC6998r822;
                            zd.S = c6633pg02;
                            zd.T = c3778eH;
                            zd.U = c5256kA12;
                            zd.V = c8765yD2;
                            zd.W = c5256kA13;
                            zd.X = c3778eH2;
                            zd.Y = c9015zD2;
                            zd.d0 = 4;
                            c5520lE.getClass();
                            if (v(zd) != enumC7579tT) {
                            }
                        }
                    }
                } else if (i3 == 1) {
                    i4 = zd.Z;
                    c5256kA1 = (C5256kA1) zd.X;
                    c2 = (C3778eH) zd.W;
                    b2 = (C4007fB1) zd.V;
                    c4808iN1 = (C4808iN1) zd.U;
                    c6633pg0 = (C6633pg0) zd.T;
                    dd2 = (DD) zd.S;
                    abstractC6998r822 = zd.R;
                    c5520lE = zd.Q;
                    LX2.c(obj);
                } else {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            if (i3 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            C9015zD c9015zD3 = zd.Y;
                            C3778eH c3778eH7 = (C3778eH) zd.X;
                            C5256kA1 c5256kA17 = (C5256kA1) zd.W;
                            C8765yD c8765yD5 = (C8765yD) zd.V;
                            C5256kA1 c5256kA18 = (C5256kA1) zd.U;
                            C3778eH c3778eH8 = (C3778eH) zd.T;
                            C6633pg0 c6633pg07 = (C6633pg0) zd.S;
                            AbstractC6998r82 abstractC6998r826 = zd.R;
                            c5520lE3 = zd.Q;
                            LX2.c(obj);
                            c9015zD = c9015zD3;
                            c3778eH5 = c3778eH7;
                            c5256kA15 = c5256kA17;
                            c8765yD4 = c8765yD5;
                            c5256kA16 = c5256kA18;
                            c3778eH6 = c3778eH8;
                            c6633pg06 = c6633pg07;
                            abstractC6998r825 = abstractC6998r826;
                            c5520lE3.x();
                            return z(c6633pg06, abstractC6998r825, c5256kA16, c5256kA15, c3778eH5, c8765yD4, c9015zD, c3778eH6);
                        }
                        i4 = zd.Z;
                        c3157bn1 = (C3157bn1) zd.X;
                        c8765yD3 = (C8765yD) zd.W;
                        c5256kA14 = (C5256kA1) zd.V;
                        c3778eH4 = (C3778eH) zd.U;
                        c4808iN13 = (C4808iN1) zd.T;
                        c6633pg05 = (C6633pg0) zd.S;
                        abstractC6998r824 = zd.R;
                        c5520lE = zd.Q;
                        LX2.c(obj);
                        c4808iN1 = c4808iN13;
                        c6633pg04 = c6633pg05;
                        abstractC6998r823 = abstractC6998r824;
                        c3778eH3 = c3778eH4;
                        if (c3157bn1 != null) {
                            List list2 = C6782qH.a;
                            C4007fB1 c4007fB12 = c6633pg04.b;
                            int i8 = c3157bn1.a;
                            c3778eH2 = C6782qH.c(c4007fB12, i8);
                            c5256kA13 = c6633pg04.b(i8);
                            abstractC6998r822 = abstractC6998r823;
                            c8765yD2 = c8765yD3;
                            c5256kA12 = c5256kA14;
                            c3778eH = c3778eH3;
                        } else {
                            abstractC6998r822 = abstractC6998r823;
                            c8765yD2 = c8765yD3;
                            c5256kA12 = c5256kA14;
                            c3778eH = c3778eH3;
                            c3778eH2 = null;
                            c5256kA13 = null;
                        }
                        c6633pg02 = c6633pg04;
                        z2 = false;
                        o = z2;
                        C7765uD c7765uD2 = i;
                        ArrayList arrayList3 = c6633pg02.c;
                        ArrayList arrayList22 = new ArrayList(UK.t(arrayList3, 10));
                        it = arrayList3.iterator();
                        while (it.hasNext()) {
                            arrayList22.add(((C5256kA1) it.next()).c);
                        }
                        C9015zD c9015zD22 = null;
                        i = C7765uD.a(c7765uD2, null, C4808iN1.a(c4808iN1, arrayList22, 0, i4, 61), 5);
                        if (AbstractC3830eU.b(c6633pg02.f())) {
                            c5520lE.getClass();
                            c9015zD22 = g(c6633pg02);
                        }
                        zd.Q = c5520lE;
                        zd.R = abstractC6998r822;
                        zd.S = c6633pg02;
                        zd.T = c3778eH;
                        zd.U = c5256kA12;
                        zd.V = c8765yD2;
                        zd.W = c5256kA13;
                        zd.X = c3778eH2;
                        zd.Y = c9015zD22;
                        zd.d0 = 4;
                        c5520lE.getClass();
                        if (v(zd) != enumC7579tT) {
                            return enumC7579tT;
                        }
                        c3778eH5 = c3778eH2;
                        c5256kA15 = c5256kA13;
                        c8765yD4 = c8765yD2;
                        c5256kA16 = c5256kA12;
                        c3778eH6 = c3778eH;
                        c6633pg06 = c6633pg02;
                        c9015zD = c9015zD22;
                        abstractC6998r825 = abstractC6998r822;
                        c5520lE3 = c5520lE;
                        c5520lE3.x();
                        return z(c6633pg06, abstractC6998r825, c5256kA16, c5256kA15, c3778eH5, c8765yD4, c9015zD, c3778eH6);
                    }
                    j2 = zd.a0;
                    i4 = zd.Z;
                    C8765yD c8765yD6 = (C8765yD) zd.X;
                    C5256kA1 c5256kA19 = (C5256kA1) zd.W;
                    c3778eH3 = (C3778eH) zd.V;
                    c4808iN12 = (C4808iN1) zd.U;
                    c6633pg03 = (C6633pg0) zd.T;
                    dd3 = (DD) zd.S;
                    abstractC6998r823 = zd.R;
                    c5520lE2 = zd.Q;
                    LX2.c(obj);
                    c5256kA14 = c5256kA19;
                    c8765yD3 = c8765yD6;
                    c3157bn1 = (C3157bn1) obj;
                    nanoTime = (System.nanoTime() - j2) / 1000000;
                    dd4 = DD.N;
                    MF2 mf22 = w;
                    if (dd3 != dd4) {
                        g2 = mf22.g(0, 1500);
                        j3 = 1700;
                    } else {
                        g2 = mf22.g(0, 500);
                        j3 = 600;
                    }
                    j4 = g2 + j3;
                    if (nanoTime >= j4) {
                        zd.Q = c5520lE2;
                        zd.R = abstractC6998r823;
                        zd.S = c6633pg03;
                        zd.T = c4808iN12;
                        zd.U = c3778eH3;
                        zd.V = c5256kA14;
                        zd.W = c8765yD3;
                        zd.X = c3157bn1;
                        zd.Z = i4;
                        zd.d0 = 3;
                        if (AbstractC4040fJ2.d(j4 - nanoTime, zd) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c3778eH4 = c3778eH3;
                        c4808iN13 = c4808iN12;
                        c6633pg05 = c6633pg03;
                        abstractC6998r824 = abstractC6998r823;
                        c5520lE = c5520lE2;
                        c4808iN1 = c4808iN13;
                        c6633pg04 = c6633pg05;
                        abstractC6998r823 = abstractC6998r824;
                        c3778eH3 = c3778eH4;
                        if (c3157bn1 != null) {
                        }
                        c6633pg02 = c6633pg04;
                        z2 = false;
                        o = z2;
                        C7765uD c7765uD22 = i;
                        ArrayList arrayList32 = c6633pg02.c;
                        ArrayList arrayList222 = new ArrayList(UK.t(arrayList32, 10));
                        it = arrayList32.iterator();
                        while (it.hasNext()) {
                        }
                        C9015zD c9015zD222 = null;
                        i = C7765uD.a(c7765uD22, null, C4808iN1.a(c4808iN1, arrayList222, 0, i4, 61), 5);
                        if (AbstractC3830eU.b(c6633pg02.f())) {
                        }
                        zd.Q = c5520lE;
                        zd.R = abstractC6998r822;
                        zd.S = c6633pg02;
                        zd.T = c3778eH;
                        zd.U = c5256kA12;
                        zd.V = c8765yD2;
                        zd.W = c5256kA13;
                        zd.X = c3778eH2;
                        zd.Y = c9015zD222;
                        zd.d0 = 4;
                        c5520lE.getClass();
                        if (v(zd) != enumC7579tT) {
                        }
                    } else {
                        c6633pg04 = c6633pg03;
                        c5520lE = c5520lE2;
                        c4808iN1 = c4808iN12;
                        if (c3157bn1 != null) {
                        }
                        c6633pg02 = c6633pg04;
                        z2 = false;
                        o = z2;
                        C7765uD c7765uD222 = i;
                        ArrayList arrayList322 = c6633pg02.c;
                        ArrayList arrayList2222 = new ArrayList(UK.t(arrayList322, 10));
                        it = arrayList322.iterator();
                        while (it.hasNext()) {
                        }
                        C9015zD c9015zD2222 = null;
                        i = C7765uD.a(c7765uD222, null, C4808iN1.a(c4808iN1, arrayList2222, 0, i4, 61), 5);
                        if (AbstractC3830eU.b(c6633pg02.f())) {
                        }
                        zd.Q = c5520lE;
                        zd.R = abstractC6998r822;
                        zd.S = c6633pg02;
                        zd.T = c3778eH;
                        zd.U = c5256kA12;
                        zd.V = c8765yD2;
                        zd.W = c5256kA13;
                        zd.X = c3778eH2;
                        zd.Y = c9015zD2222;
                        zd.d0 = 4;
                        c5520lE.getClass();
                        if (v(zd) != enumC7579tT) {
                        }
                    }
                }
                C0844Ic1 c0844Ic1 = (C0844Ic1) obj;
                List list3 = C6782qH.a;
                EnumC0636Gc1 enumC0636Gc1 = c0844Ic1.d;
                int i9 = c4808iN1.g;
                ordinal = enumC0636Gc1.ordinal();
                if (ordinal != 2 ? i9 < 4 : ordinal != 3 && ordinal != 4) {
                    b3 = c5256kA1;
                    c8765yD = null;
                    m = c8765yD;
                    if (AbstractC3830eU.b(c6633pg0.f())) {
                    }
                }
                int i10 = b2.i(c0844Ic1.g);
                C8765yD c8765yD7 = new C8765yD(c6633pg0.c.size() - 1, c0844Ic1.d, c0844Ic1.e, i10 != 0 ? IZ2.g(C6782qH.c(b2, i10)) : c0844Ic1.f, c0844Ic1.g);
                b3 = c5256kA1;
                c8765yD = c8765yD7;
                i4 = 0;
                m = c8765yD;
                if (AbstractC3830eU.b(c6633pg0.f())) {
                }
            }
        }
        zd = new ZD(this, cs);
        Object obj2 = zd.b0;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i3 = zd.d0;
        if (i3 != 0) {
        }
        C0844Ic1 c0844Ic12 = (C0844Ic1) obj2;
        List list32 = C6782qH.a;
        EnumC0636Gc1 enumC0636Gc12 = c0844Ic12.d;
        int i92 = c4808iN1.g;
        ordinal = enumC0636Gc12.ordinal();
        if (ordinal != 2) {
            b3 = c5256kA1;
            c8765yD = null;
        } else {
            b3 = c5256kA1;
            c8765yD = null;
        }
        m = c8765yD;
        if (AbstractC3830eU.b(c6633pg0.f())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a A[Catch: all -> 0x0008, TryCatch #0 {all -> 0x0008, blocks: (B:3:0x0001, B:5:0x0005, B:6:0x000b, B:8:0x0012, B:10:0x001e, B:12:0x002a, B:13:0x00c0, B:18:0x0041, B:21:0x004c, B:23:0x005c, B:25:0x0072, B:27:0x0086, B:29:0x008c, B:31:0x0092, B:33:0x0096, B:35:0x00a0, B:36:0x009d, B:37:0x0060, B:39:0x006c, B:41:0x0016, B:43:0x001a), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0041 A[Catch: all -> 0x0008, TryCatch #0 {all -> 0x0008, blocks: (B:3:0x0001, B:5:0x0005, B:6:0x000b, B:8:0x0012, B:10:0x001e, B:12:0x002a, B:13:0x00c0, B:18:0x0041, B:21:0x004c, B:23:0x005c, B:25:0x0072, B:27:0x0086, B:29:0x008c, B:31:0x0092, B:33:0x0096, B:35:0x00a0, B:36:0x009d, B:37:0x0060, B:39:0x006c, B:41:0x0016, B:43:0x001a), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x() {
        int i2;
        int i3;
        int i4;
        CD cd;
        synchronized (this) {
            try {
                C6633pg0 c6633pg0 = j;
                if (c6633pg0 == null) {
                    c6633pg0 = k;
                }
                C7765uD c7765uD = i;
                C4808iN1 c4808iN1 = c7765uD.b;
                if (c4808iN1 != null) {
                    i3 = c4808iN1.c;
                } else {
                    C9015zD c9015zD = n;
                    if (c9015zD != null) {
                        i3 = c9015zD.c;
                    } else {
                        i2 = 0;
                        long j2 = t + 1;
                        t = j2;
                        M92 m92 = d;
                        if (c6633pg0 != null) {
                            cd = new CD(true, n, c7765uD.a, c7765uD.c, s, p, q, j2, 16382);
                        } else {
                            int f2 = c6633pg0.f();
                            boolean z2 = j != null;
                            int[] iArr = c6633pg0.b.a;
                            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
                            int i5 = c6633pg0.b.b;
                            if (c4808iN1 != null) {
                                i4 = c4808iN1.d;
                            } else {
                                C5863mb0 c5863mb0 = (C5863mb0) SK.T(i.c);
                                i4 = c5863mb0 != null ? c5863mb0.i : 200;
                            }
                            int i6 = i4;
                            List q0 = SK.q0(c6633pg0.c);
                            int g2 = c6633pg0.g();
                            boolean e2 = c6633pg0.b.e();
                            List a2 = (j == null || AbstractC3830eU.b(f2) || c6633pg0.b.b != i2 || o) ? H30.N : c6633pg0.a();
                            boolean z3 = o;
                            int i7 = l;
                            C8765yD c8765yD = m;
                            C9015zD c9015zD2 = n;
                            C7765uD c7765uD2 = i;
                            cd = new CD(true, z2, copyOf, i5, i2, i6, q0, f2, g2, e2, a2, z3, i7, c8765yD, c9015zD2, c7765uD2.a, c7765uD2.c, s, p, q, t);
                        }
                        m92.getClass();
                        m92.j(null, cd);
                    }
                }
                i2 = i3;
                long j22 = t + 1;
                t = j22;
                M92 m922 = d;
                if (c6633pg0 != null) {
                }
                m922.getClass();
                m922.j(null, cd);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(AD ad, AbstractC6532pH abstractC6532pH, int i2, CS cs) {
        C3265cE c3265cE;
        int i3;
        C5520lE c5520lE;
        C5770mE a2;
        if (cs instanceof C3265cE) {
            c3265cE = (C3265cE) cs;
            int i4 = c3265cE.T;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3265cE.T = i4 - Integer.MIN_VALUE;
                Object obj = c3265cE.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i3 = c3265cE.T;
                if (i3 != 0) {
                    LX2.c(obj);
                    if (TX2.b(abstractC6532pH, C6282oH.a)) {
                        p = p(this, ad.a, abstractC6532pH, i2, 8);
                        String str = ad.a.a;
                        C7765uD c7765uD = i;
                        if (AbstractC2396Xa2.u(str, "puzzle.", false)) {
                            C5770mE c5770mE = i.a;
                            a2 = C5770mE.a(c5770mE, 0, 0, false, 0, false, null, AbstractC7835uU1.g(c5770mE.g, AbstractC1564Pa2.X("puzzle.", str)), null, 191);
                        } else {
                            C5770mE c5770mE2 = i.a;
                            a2 = C5770mE.a(c5770mE2, 0, 0, false, 0, false, AbstractC7835uU1.g(c5770mE2.f, str), null, null, 223);
                        }
                        i = C7765uD.a(c7765uD, a2, null, 6);
                        c3265cE.Q = this;
                        c3265cE.T = 1;
                        if (v(c3265cE) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        p = new AD(ad.a, ad.b, ad.c, ad.d, abstractC6532pH, i2, i2 != 0);
                    }
                    c5520lE = this;
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c5520lE = c3265cE.Q;
                    LX2.c(obj);
                }
                c5520lE.x();
                return C0589Fq2.a;
            }
        }
        c3265cE = new C3265cE(this, cs);
        Object obj2 = c3265cE.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i3 = c3265cE.T;
        if (i3 != 0) {
        }
        c5520lE.x();
        return C0589Fq2.a;
    }
}
