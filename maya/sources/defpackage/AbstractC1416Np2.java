package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* renamed from: Np2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1416Np2 {
    public static final Object a = new Object();
    public static C1854Rv0 b;

    public static final Object a(float f, float f2, float f3, InterfaceC6370od interfaceC6370od, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        C0897Ip2 c0897Ip2 = AbstractC7936ut2.a;
        Float f4 = new Float(f);
        Float f5 = new Float(f2);
        C6870qd c6870qd = new C6870qd(new Float(f3).floatValue());
        Object b2 = b(new C6620pd(c0897Ip2, f4, c6870qd, 56), new C4884ig2(interfaceC6370od, c0897Ip2, f4, f5, c6870qd), Long.MIN_VALUE, new C6916qo1(interfaceC0959Jf0), cs);
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (b2 != enumC7579tT) {
            b2 = c0589Fq2;
        }
        return b2 == enumC7579tT ? b2 : c0589Fq2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0118 A[Catch: CancellationException -> 0x0040, TryCatch #1 {CancellationException -> 0x0040, blocks: (B:13:0x0038, B:16:0x0104, B:18:0x0118, B:20:0x013b, B:27:0x0153, B:36:0x0054), top: B:8:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0165 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0175  */
    /* JADX WARN: Type inference failed for: r10v0, types: [CS, rd2, DS] */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r1v21, types: [Nb1] */
    /* JADX WARN: Type inference failed for: r1v26, types: [Nb1] */
    /* JADX WARN: Type inference failed for: r1v32, types: [Nb1] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [UG1] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v9, types: [Nb1] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [pd] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(C6620pd c6620pd, InterfaceC5370kd interfaceC5370kd, long j, InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        DS ds;
        ?? r10;
        EnumC7579tT enumC7579tT;
        UG1 ug1;
        C6620pd c6620pd2;
        UG1 ug12;
        C6120nd c6120nd;
        C6120nd c6120nd2;
        InterfaceC0543Ff0 interfaceC0543Ff02;
        Object z;
        UG1 ug13;
        Object z2;
        C6620pd c6620pd3 = c6620pd;
        InterfaceC5370kd interfaceC5370kd2 = interfaceC5370kd;
        try {
            if (cs instanceof C7122rd2) {
                C7122rd2 c7122rd2 = (C7122rd2) cs;
                int i = c7122rd2.V;
                c6620pd2 = -2147483648;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c7122rd2.V = i - Integer.MIN_VALUE;
                    ds = c7122rd2;
                    r10 = ds;
                    Object obj = r10.U;
                    enumC7579tT = EnumC7579tT.N;
                    ug1 = r10.V;
                    C7363sb1 c7363sb1 = C7363sb1.j0;
                    if (ug1 != 0) {
                        LX2.c(obj);
                        Object b2 = interfaceC5370kd2.b(0L);
                        AbstractC7869ud f = interfaceC5370kd2.f(0L);
                        ?? obj2 = new Object();
                        InterfaceC5580lT interfaceC5580lT = r10.O;
                        if (j == Long.MIN_VALUE) {
                            try {
                                C7622td2 c7622td2 = new C7622td2(obj2, b2, interfaceC5370kd, f, c6620pd, m(interfaceC5580lT), interfaceC0543Ff0);
                                r10.Q = c6620pd3;
                                r10.R = interfaceC5370kd2;
                                interfaceC0543Ff02 = interfaceC0543Ff0;
                                r10.S = interfaceC0543Ff02;
                                r10.T = obj2;
                                r10.V = 1;
                                if (interfaceC5370kd.a()) {
                                    AbstractC3637di0.n(r10.h().P(c7363sb1));
                                    z = AbstractC7542tJ2.f(r10.h()).z(c7622td2, r10);
                                } else {
                                    z = AbstractC7542tJ2.f(interfaceC5580lT).z(new C3683du(14, c7622td2), r10);
                                }
                                if (z == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c6620pd2 = c6620pd3;
                                ug1 = obj2;
                            } catch (CancellationException e) {
                                e = e;
                                ug12 = obj2;
                                c6120nd = (C6120nd) ug12.N;
                                if (c6120nd != null) {
                                    c6120nd.i.setValue(Boolean.FALSE);
                                }
                                c6120nd2 = (C6120nd) ug12.N;
                                if (c6120nd2 != null && c6120nd2.g == c6620pd3.Q) {
                                    c6620pd3.S = false;
                                }
                                throw e;
                            }
                        } else {
                            interfaceC0543Ff02 = interfaceC0543Ff0;
                            try {
                                ug13 = obj2;
                            } catch (CancellationException e2) {
                                e = e2;
                                ug13 = obj2;
                            }
                            try {
                                C6120nd c6120nd3 = new C6120nd(b2, interfaceC5370kd.d(), f, j, interfaceC5370kd.e(), j, new C7372sd2(1, c6620pd3));
                                l(c6120nd3, j, m(interfaceC5580lT), interfaceC5370kd, c6620pd, interfaceC0543Ff0);
                                ug13.N = c6120nd3;
                                c6620pd2 = c6620pd3;
                                ug1 = ug13;
                            } catch (CancellationException e3) {
                                e = e3;
                                ug12 = ug13;
                                c6120nd = (C6120nd) ug12.N;
                                if (c6120nd != null) {
                                }
                                c6120nd2 = (C6120nd) ug12.N;
                                if (c6120nd2 != null) {
                                    c6620pd3.S = false;
                                }
                                throw e;
                            }
                        }
                    } else if (ug1 == 1) {
                        UG1 ug14 = r10.T;
                        InterfaceC0543Ff0 interfaceC0543Ff03 = r10.S;
                        InterfaceC5370kd interfaceC5370kd3 = r10.R;
                        C6620pd c6620pd4 = r10.Q;
                        LX2.c(obj);
                        interfaceC0543Ff02 = interfaceC0543Ff03;
                        interfaceC5370kd2 = interfaceC5370kd3;
                        ug1 = ug14;
                        c6620pd2 = c6620pd4;
                    } else {
                        if (ug1 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        UG1 ug15 = r10.T;
                        InterfaceC0543Ff0 interfaceC0543Ff04 = r10.S;
                        InterfaceC5370kd interfaceC5370kd4 = r10.R;
                        C6620pd c6620pd5 = r10.Q;
                        LX2.c(obj);
                        interfaceC0543Ff02 = interfaceC0543Ff04;
                        interfaceC5370kd2 = interfaceC5370kd4;
                        ug1 = ug15;
                        c6620pd2 = c6620pd5;
                    }
                    do {
                        InterfaceC5580lT interfaceC5580lT2 = r10.O;
                        if (((Boolean) ((C6120nd) ug1.N).i.getValue()).booleanValue()) {
                            return C0589Fq2.a;
                        }
                        C7872ud2 c7872ud2 = new C7872ud2(ug1, m(interfaceC5580lT2), interfaceC5370kd2, c6620pd2, interfaceC0543Ff02);
                        r10.Q = c6620pd2;
                        r10.R = interfaceC5370kd2;
                        r10.S = interfaceC0543Ff02;
                        r10.T = ug1;
                        r10.V = 2;
                        if (interfaceC5370kd2.a()) {
                            AbstractC3637di0.n(r10.h().P(c7363sb1));
                            z2 = AbstractC7542tJ2.f(r10.h()).z(c7872ud2, r10);
                        } else {
                            z2 = AbstractC7542tJ2.f(interfaceC5580lT2).z(new C3683du(14, c7872ud2), r10);
                        }
                    } while (z2 != enumC7579tT);
                    return enumC7579tT;
                }
            }
            if (ug1 != 0) {
            }
            do {
                InterfaceC5580lT interfaceC5580lT22 = r10.O;
                if (((Boolean) ((C6120nd) ug1.N).i.getValue()).booleanValue()) {
                }
            } while (z2 != enumC7579tT);
            return enumC7579tT;
        } catch (CancellationException e4) {
            e = e4;
            c6620pd3 = c6620pd2;
            ug12 = ug1;
        }
        ds = new DS(cs);
        r10 = ds;
        Object obj3 = r10.U;
        enumC7579tT = EnumC7579tT.N;
        ug1 = r10.V;
        C7363sb1 c7363sb12 = C7363sb1.j0;
    }

    public static /* synthetic */ Object c(float f, float f2, InterfaceC6370od interfaceC6370od, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs, int i) {
        if ((i & 8) != 0) {
            interfaceC6370od = AbstractC4833iT2.o(0.0f, 0.0f, null, 7);
        }
        return a(f, f2, 0.0f, interfaceC6370od, interfaceC0959Jf0, cs);
    }

    public static Object d(C6620pd c6620pd, Float f, C8498x82 c8498x82, boolean z, InterfaceC0543Ff0 interfaceC0543Ff0, CS cs, int i) {
        if ((i & 2) != 0) {
            c8498x82 = AbstractC4833iT2.o(0.0f, 0.0f, null, 7);
        }
        C8498x82 c8498x822 = c8498x82;
        if ((i & 8) != 0) {
            interfaceC0543Ff0 = C7002r92.Y;
        }
        Object b2 = b(c6620pd, new C4884ig2(c8498x822, c6620pd.N, c6620pd.O.getValue(), f, c6620pd.P), z ? c6620pd.Q : Long.MIN_VALUE, interfaceC0543Ff0, cs);
        return b2 == EnumC7579tT.N ? b2 : C0589Fq2.a;
    }

    public static Collection e(Object obj) {
        if ((obj instanceof PA0) && !(obj instanceof QA0)) {
            q(obj, "kotlin.collections.MutableCollection");
            throw null;
        }
        try {
            return (Collection) obj;
        } catch (ClassCastException e) {
            TX2.h(e, AbstractC1416Np2.class.getName());
            throw e;
        }
    }

    public static List f(Object obj) {
        if ((obj instanceof PA0) && !(obj instanceof RA0)) {
            q(obj, "kotlin.collections.MutableList");
            throw null;
        }
        try {
            return (List) obj;
        } catch (ClassCastException e) {
            TX2.h(e, AbstractC1416Np2.class.getName());
            throw e;
        }
    }

    public static Map g(Object obj) {
        if ((obj instanceof PA0) && !(obj instanceof TA0)) {
            q(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e) {
            TX2.h(e, AbstractC1416Np2.class.getName());
            throw e;
        }
    }

    public static void h(int i, Object obj) {
        if (obj == null || n(i, obj)) {
            return;
        }
        q(obj, "kotlin.jvm.functions.Function" + i);
        throw null;
    }

    public static final int i(int i, int i2) {
        return i << (((i2 % 10) * 3) + 1);
    }

    public static final C5802mM j(int i, TO to, AbstractC5016jD0 abstractC5016jD0) {
        C5802mM c5802mM;
        to.Z(Integer.rotateLeft(i, 1), a);
        Object Q = to.Q();
        if (Q == OO.a) {
            c5802mM = new C5802mM(abstractC5016jD0, true, i);
            to.l0(c5802mM);
        } else {
            c5802mM = (C5802mM) Q;
            c5802mM.m(abstractC5016jD0);
        }
        to.r(false);
        return c5802mM;
    }

    public static final boolean k(WF1 wf1, float f, float f2) {
        return f <= wf1.c && wf1.a <= f && f2 <= wf1.d && wf1.b <= f2;
    }

    public static final void l(C6120nd c6120nd, long j, float f, InterfaceC5370kd interfaceC5370kd, C6620pd c6620pd, InterfaceC0543Ff0 interfaceC0543Ff0) {
        long c = f == 0.0f ? interfaceC5370kd.c() : ((float) (j - c6120nd.c)) / f;
        c6120nd.g = j;
        c6120nd.e.setValue(interfaceC5370kd.b(c));
        c6120nd.f = interfaceC5370kd.f(c);
        if (interfaceC5370kd.g(c)) {
            c6120nd.h = c6120nd.g;
            c6120nd.i.setValue(Boolean.FALSE);
        }
        r(c6120nd, c6620pd);
        interfaceC0543Ff0.l(c6120nd);
    }

    public static final float m(InterfaceC5580lT interfaceC5580lT) {
        InterfaceC1983Tb1 interfaceC1983Tb1 = (InterfaceC1983Tb1) interfaceC5580lT.P(C8356wZ2.V);
        float g0 = interfaceC1983Tb1 != null ? interfaceC1983Tb1.g0() : 1.0f;
        if (g0 >= 0.0f) {
            return g0;
        }
        throw new IllegalStateException("negative scale factor");
    }

    public static boolean n(int i, Object obj) {
        int i2;
        if (!(obj instanceof InterfaceC0751Hf0)) {
            return false;
        }
        if (obj instanceof InterfaceC1686Qf0) {
            i2 = ((InterfaceC1686Qf0) obj).b();
        } else if (obj instanceof InterfaceC0439Ef0) {
            i2 = 0;
        } else if (obj instanceof InterfaceC0543Ff0) {
            i2 = 1;
        } else if (obj instanceof InterfaceC0959Jf0) {
            i2 = 2;
        } else if (obj instanceof InterfaceC1063Kf0) {
            i2 = 3;
        } else if (obj instanceof InterfaceC1167Lf0) {
            i2 = 4;
        } else {
            boolean z = obj instanceof C5802mM;
            i2 = z ? 5 : obj instanceof InterfaceC1270Mf0 ? 6 : obj instanceof InterfaceC1374Nf0 ? 7 : z ? 8 : z ? 9 : z ? 10 : z ? 11 : z ? 13 : z ? 14 : z ? 15 : z ? 16 : z ? 17 : z ? 18 : z ? 19 : z ? 20 : z ? 21 : -1;
        }
        return i2 == i;
    }

    public static final C5802mM o(int i, TO to, AbstractC5016jD0 abstractC5016jD0) {
        Object Q = to.Q();
        if (Q == OO.a) {
            Q = new C5802mM(abstractC5016jD0, true, i);
            to.l0(Q);
        }
        C5802mM c5802mM = (C5802mM) Q;
        c5802mM.m(abstractC5016jD0);
        return c5802mM;
    }

    public static final boolean p(C5276kF1 c5276kF1, C5276kF1 c5276kF12) {
        return c5276kF1 == null || ((c5276kF1 instanceof C5276kF1) && (!c5276kF1.a() || c5276kF1.equals(c5276kF12) || TX2.b(c5276kF1.c, c5276kF12.c)));
    }

    public static void q(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(AbstractC3830eU.j(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        TX2.h(classCastException, AbstractC1416Np2.class.getName());
        throw classCastException;
    }

    public static final void r(C6120nd c6120nd, C6620pd c6620pd) {
        c6620pd.O.setValue(c6120nd.e.getValue());
        AbstractC7869ud abstractC7869ud = c6620pd.P;
        AbstractC7869ud abstractC7869ud2 = c6120nd.f;
        int b2 = abstractC7869ud.b();
        for (int i = 0; i < b2; i++) {
            abstractC7869ud.e(abstractC7869ud2.a(i), i);
        }
        c6620pd.R = c6120nd.h;
        c6620pd.Q = c6120nd.g;
        c6620pd.S = ((Boolean) c6120nd.i.getValue()).booleanValue();
    }
}
