package defpackage;

import java.util.Iterator;
import java.util.List;

/* renamed from: q32, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6729q32 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C3857ea2 R;
    public Iterator S;
    public long T;
    public int U;
    public final /* synthetic */ C3857ea2 V;
    public final /* synthetic */ long W;
    public final /* synthetic */ C2918aq1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ J92 Z;
    public final /* synthetic */ C2663Zp1 a0;
    public final /* synthetic */ C2559Yp1 b0;
    public final /* synthetic */ C1569Pc c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6729q32(C3857ea2 c3857ea2, long j, C2918aq1 c2918aq1, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C2663Zp1 c2663Zp1, C2559Yp1 c2559Yp1, C1569Pc c1569Pc, CS cs) {
        super(2, cs);
        this.V = c3857ea2;
        this.W = j;
        this.X = c2918aq1;
        this.Y = interfaceC1367Nd1;
        this.Z = interfaceC1367Nd12;
        this.a0 = c2663Zp1;
        this.b0 = c2559Yp1;
        this.c0 = c1569Pc;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6729q32) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C2663Zp1 c2663Zp1 = this.a0;
        return new C6729q32(this.V, this.W, this.X, this.Y, (InterfaceC1367Nd1) this.Z, c2663Zp1, this.b0, this.c0, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0245 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x019e A[Catch: all -> 0x018f, TryCatch #3 {all -> 0x018f, blocks: (B:20:0x0236, B:33:0x017d, B:59:0x0174, B:37:0x019e, B:41:0x01b9, B:44:0x01cf, B:46:0x01da, B:48:0x0205, B:51:0x01e9), top: B:32:0x017d }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x017b -> B:32:0x017d). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C2918aq1 c2918aq1;
        J92 j92;
        C2663Zp1 c2663Zp1;
        C3857ea2 c3857ea2;
        long a;
        C2918aq1 c2918aq12;
        long j;
        C3857ea2 c3857ea22;
        Iterator it;
        C2663Zp1 c2663Zp12;
        C2918aq1 c2918aq13;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.U;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        C2559Yp1 c2559Yp1 = this.b0;
        C2663Zp1 c2663Zp13 = this.a0;
        J92 j922 = this.Z;
        C2918aq1 c2918aq14 = this.X;
        long j2 = this.W;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.Y;
        int i2 = 2;
        try {
            if (i == 0) {
                LX2.c(obj);
                c3857ea2 = this.V;
                if (c3857ea2 != null) {
                    int i3 = c3857ea2.a;
                    List list = AbstractC7478t32.a;
                    if (j2 != c2918aq14.h()) {
                        ((InterfaceC0543Ff0) j922.getValue()).l(Boolean.TRUE);
                        c2663Zp13.i(i3);
                        int i4 = c3857ea2.c;
                        C5229k32 c5229k32 = C5229k32.c;
                        C1727Qp1 b = WZ2.b(i4);
                        a = b == null ? HO2.a((i3 * 0.75f) + 0.55f, 10.45f) : HO2.a(((Number) b.N).floatValue() + 0.5f, (9 - ((Number) b.O).intValue()) + 0.5f);
                        interfaceC1367Nd1.setValue(new C7891ui1(a));
                        this.R = c3857ea2;
                        this.T = a;
                        this.U = 1;
                        c2918aq12 = c2918aq14;
                        try {
                            if (AbstractC4040fJ2.d(700L, this) == enumC7579tT) {
                                return enumC7579tT;
                            }
                        } catch (Throwable th) {
                            th = th;
                            c2663Zp1 = c2663Zp13;
                            c2918aq1 = c2918aq12;
                            j92 = j922;
                            List list2 = AbstractC7478t32.a;
                            c2918aq1.i(j2);
                            interfaceC1367Nd1.setValue(null);
                            c2663Zp1.i(-1);
                            c2559Yp1.i(0.0f);
                            ((InterfaceC0543Ff0) j92.getValue()).l(Boolean.FALSE);
                            throw th;
                        }
                    }
                }
                List list3 = AbstractC7478t32.a;
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
            }
            if (i == 1) {
                a = this.T;
                c3857ea2 = this.R;
                LX2.c(obj);
                c2918aq12 = c2918aq14;
            } else {
                if (i != 2) {
                    if (i == 3) {
                        LX2.c(obj);
                    } else {
                        if (i != 4) {
                            if (i != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj);
                            c2918aq13 = c2918aq14;
                            j92 = j922;
                            c2663Zp12 = c2663Zp13;
                            List list4 = AbstractC7478t32.a;
                            c2918aq13.i(j2);
                            interfaceC1367Nd1.setValue(null);
                            c2663Zp12.i(-1);
                            c2559Yp1.i(0.0f);
                            ((InterfaceC0543Ff0) j92.getValue()).l(Boolean.FALSE);
                            return c0589Fq2;
                        }
                        LX2.c(obj);
                    }
                    c2918aq13 = c2918aq14;
                    j92 = j922;
                    c2663Zp12 = c2663Zp13;
                    this.R = null;
                    this.S = null;
                    this.U = 5;
                    if (AbstractC4040fJ2.d(250L, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    List list42 = AbstractC7478t32.a;
                    c2918aq13.i(j2);
                    interfaceC1367Nd1.setValue(null);
                    c2663Zp12.i(-1);
                    c2559Yp1.i(0.0f);
                    ((InterfaceC0543Ff0) j92.getValue()).l(Boolean.FALSE);
                    return c0589Fq2;
                }
                long j3 = this.T;
                Iterator it2 = this.S;
                C3857ea2 c3857ea23 = this.R;
                LX2.c(obj);
                c2918aq13 = c2918aq14;
                j92 = j922;
                c2663Zp12 = c2663Zp13;
                j = j3;
                c3857ea22 = c3857ea23;
                it = it2;
                try {
                    C7882ug0.b(C7882ug0.a, EnumC3097bY1.V, 0.0f, 6);
                    j922 = j92;
                    c2918aq12 = c2918aq13;
                    c2663Zp13 = c2663Zp12;
                    i2 = 2;
                    if (it.hasNext()) {
                        try {
                            int intValue = ((Number) it.next()).intValue();
                            C5229k32 c5229k322 = C5229k32.c;
                            C1727Qp1 b2 = WZ2.b(intValue);
                            long a2 = b2 == null ? HO2.a((0 * 0.75f) + 0.55f, 10.45f) : HO2.a(((Number) b2.N).floatValue() + 0.5f, (9 - ((Number) b2.O).intValue()) + 0.5f);
                            C0793Hp2 q = AbstractC4833iT2.q(170, 0, AbstractC5473l20.d, i2);
                            C5729m32 c5729m32 = new C5729m32(j, a2, this.Y, this.b0);
                            this.R = c3857ea22;
                            this.S = it;
                            this.T = a2;
                            this.U = i2;
                            c2918aq13 = c2918aq12;
                            j92 = j922;
                            c2663Zp12 = c2663Zp13;
                            if (AbstractC1416Np2.c(0.0f, 1.0f, q, c5729m32, this, 4) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            j = a2;
                            C7882ug0.b(C7882ug0.a, EnumC3097bY1.V, 0.0f, 6);
                            j922 = j92;
                            c2918aq12 = c2918aq13;
                            c2663Zp13 = c2663Zp12;
                            i2 = 2;
                            if (it.hasNext()) {
                                c2663Zp12 = c2663Zp13;
                                c2918aq13 = c2918aq12;
                                j92 = j922;
                                List list5 = AbstractC7478t32.a;
                                c2559Yp1.i(0.0f);
                                int C = AbstractC8195vw.C(c3857ea22.f);
                                if (C == 1) {
                                    int i5 = c3857ea22.e;
                                    C5229k32 c5229k323 = C5229k32.c;
                                    C1727Qp1 b3 = WZ2.b(i5);
                                    long a3 = b3 == null ? HO2.a((0 * 0.75f) + 0.55f, 10.45f) : HO2.a(((Number) b3.N).floatValue() + 0.5f, (9 - ((Number) b3.O).intValue()) + 0.5f);
                                    C7882ug0.b(C7882ug0.a, EnumC3097bY1.Z, 0.0f, 6);
                                    C0793Hp2 q2 = AbstractC4833iT2.q(900, 0, AbstractC5473l20.a, 2);
                                    C5979n32 c5979n32 = new C5979n32(j, a3, this.Y);
                                    this.R = null;
                                    this.S = null;
                                    this.U = 3;
                                    if (AbstractC1416Np2.c(0.0f, 1.0f, q2, c5979n32, this, 4) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                } else if (C == 2) {
                                    C6479p32 c6479p32 = new C6479p32(c3857ea22, this.c0, interfaceC1367Nd1, null);
                                    this.R = null;
                                    this.S = null;
                                    this.U = 4;
                                    if (AbstractC5815mP0.c(c6479p32, this) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                }
                                this.R = null;
                                this.S = null;
                                this.U = 5;
                                if (AbstractC4040fJ2.d(250L, this) == enumC7579tT) {
                                }
                                List list422 = AbstractC7478t32.a;
                                c2918aq13.i(j2);
                                interfaceC1367Nd1.setValue(null);
                                c2663Zp12.i(-1);
                                c2559Yp1.i(0.0f);
                                ((InterfaceC0543Ff0) j92.getValue()).l(Boolean.FALSE);
                                return c0589Fq2;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            c2663Zp12 = c2663Zp13;
                            c2918aq13 = c2918aq12;
                            j92 = j922;
                            c2918aq1 = c2918aq13;
                            c2663Zp1 = c2663Zp12;
                            List list22 = AbstractC7478t32.a;
                            c2918aq1.i(j2);
                            interfaceC1367Nd1.setValue(null);
                            c2663Zp1.i(-1);
                            c2559Yp1.i(0.0f);
                            ((InterfaceC0543Ff0) j92.getValue()).l(Boolean.FALSE);
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    c2918aq1 = c2918aq13;
                    c2663Zp1 = c2663Zp12;
                    List list222 = AbstractC7478t32.a;
                    c2918aq1.i(j2);
                    interfaceC1367Nd1.setValue(null);
                    c2663Zp1.i(-1);
                    c2559Yp1.i(0.0f);
                    ((InterfaceC0543Ff0) j92.getValue()).l(Boolean.FALSE);
                    throw th;
                }
            }
            j = a;
            c3857ea22 = c3857ea2;
            it = c3857ea2.a().iterator();
            if (it.hasNext()) {
            }
        } catch (Throwable th4) {
            th = th4;
            c2918aq1 = c2918aq14;
            j92 = j922;
            c2663Zp1 = c2663Zp13;
        }
    }
}
