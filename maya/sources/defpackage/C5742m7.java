package defpackage;

import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* renamed from: m7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5742m7 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1974Sz0 R;
    public C8487x6 S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ C8237w6 V;
    public final /* synthetic */ C8741y7 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5742m7(C8237w6 c8237w6, C8741y7 c8741y7, CS cs) {
        super(2, cs);
        this.V = c8237w6;
        this.W = c8741y7;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5742m7) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5742m7 c5742m7 = new C5742m7(this.V, this.W, cs);
        c5742m7.U = obj;
        return c5742m7;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000a. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0112 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x018f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01a0  */
    /* JADX WARN: Type inference failed for: r4v17, types: [Sz0] */
    /* JADX WARN: Type inference failed for: r7v6, types: [Sz0] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC1974Sz0 d;
        Object c;
        InterfaceC1974Sz0 interfaceC1974Sz0;
        F82 f82;
        C8487x6 c8487x6;
        Object x;
        F82 f822;
        InterfaceC1974Sz0 interfaceC1974Sz02;
        EnumC1385Ni enumC1385Ni;
        Object obj2;
        C8237w6 c8237w6;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        switch (this.T) {
            case 0:
                LX2.c(obj);
                InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.U;
                d = KX2.d(interfaceC7329sT, null, 0, new C4742i7(this.V, this.W, null), 3);
                F82 d2 = KX2.d(interfaceC7329sT, null, 0, new C4991j7(this.V, this.W, null), 3);
                C8487x6 c8487x62 = this.V.h;
                if (c8487x62 != null) {
                    MR1 mr1 = new MR1(this.O);
                    NL nl = c8487x62.d;
                    nl.getClass();
                    C4253gA0 c4253gA0 = C4253gA0.V;
                    AbstractC1416Np2.h(3, c4253gA0);
                    C4504hA0 c4504hA0 = C4504hA0.V;
                    AbstractC1416Np2.h(3, c4504hA0);
                    mr1.g(new KR1(mr1, nl, c4253gA0, c4504hA0, null, new AbstractC8122vd2(2, null), null), false);
                    C4755iA0 c4755iA0 = C4755iA0.V;
                    AbstractC1416Np2.h(3, c4755iA0);
                    mr1.g(new KR1(mr1, d2, c4755iA0, C7809uO.a0, AbstractC2811aP2.e, new AbstractC8122vd2(1, null), null), false);
                    this.U = d;
                    this.R = d2;
                    this.S = c8487x62;
                    this.T = 1;
                    c = MR1.S.get(mr1) instanceof KR1 ? mr1.c(this) : mr1.d(this);
                    if (c == enumC7579tT) {
                        return enumC7579tT;
                    }
                    interfaceC1974Sz0 = d;
                    f82 = d2;
                    c8487x6 = c8487x62;
                    if (((Boolean) c).booleanValue() && this.V.i) {
                        d2 = f82;
                        d = interfaceC1974Sz0;
                    } else {
                        NL nl2 = c8487x6.d;
                        this.U = interfaceC1974Sz0;
                        this.R = f82;
                        this.S = c8487x6;
                        this.T = 2;
                        x = nl2.x(this);
                        if (x != enumC7579tT) {
                            return enumC7579tT;
                        }
                        InterfaceC1974Sz0 interfaceC1974Sz03 = interfaceC1974Sz0;
                        f822 = f82;
                        d = interfaceC1974Sz03;
                        enumC1385Ni = (EnumC1385Ni) x;
                        long currentTimeMillis = System.currentTimeMillis();
                        InterfaceC0543Ff0 interfaceC0543Ff0 = this.W.r;
                        String lowerCase = enumC1385Ni.name().toLowerCase(Locale.ROOT);
                        long j = currentTimeMillis - c8487x6.a;
                        long j2 = c8487x6.e > 0 ? currentTimeMillis - c8487x6.e : 0L;
                        StringBuilder n = AbstractC8195vw.n("ATTEND voice who=", lowerCase, " wait_ms=", j);
                        n.append(" line_held_ms=");
                        n.append(j2);
                        n.append(" path=speculate");
                        interfaceC0543Ff0.l(n.toString());
                        Set set = AbstractC1489Oi.a;
                        if (enumC1385Ni != EnumC1385Ni.P) {
                            C5988n6 c5988n6 = this.V.d;
                            synchronized (c5988n6) {
                                if (c5988n6.b == null) {
                                    c5988n6.b = Boolean.FALSE;
                                    c5988n6.b();
                                }
                            }
                            this.U = d;
                            obj2 = null;
                            this.R = null;
                            this.S = null;
                            this.T = 3;
                            if (AbstractC3599dY2.c(f822, this) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            this.U = obj2;
                            this.T = 4;
                            if (AbstractC3599dY2.c(d, this) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            C8741y7.F(this.W, this.V, "attendOverheard", "speculate");
                            return C0589Fq2.a;
                        }
                        C5988n6 c5988n62 = this.V.d;
                        synchronized (c5988n62) {
                            if (c5988n62.b == null) {
                                c5988n62.b = Boolean.TRUE;
                                c5988n62.b();
                            }
                        }
                        d2 = f822;
                    }
                }
                this.U = d;
                this.R = null;
                this.S = null;
                this.T = 5;
                if (d2.r0(this) == enumC7579tT) {
                    return enumC7579tT;
                }
                interfaceC1974Sz02 = d;
                if (this.V.i) {
                    this.V.d.a(true);
                    C7987v6 c7987v6 = this.V.a;
                    synchronized (c7987v6) {
                        try {
                            Iterator it = c7987v6.a.b().iterator();
                            while (it.hasNext()) {
                                c7987v6.b.add(new C7487t6((String) it.next(), c7987v6.e));
                            }
                            c7987v6.c = true;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    c7987v6.d.o(C0589Fq2.a);
                    this.U = null;
                    this.T = 7;
                    if (interfaceC1974Sz02.r0(this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    return C0589Fq2.a;
                }
                this.U = null;
                this.T = 6;
                if (AbstractC3599dY2.c(interfaceC1974Sz02, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                c8237w6 = this.V;
                if (c8237w6.g) {
                    this.W.r.l("ATTEND silent by=llm on a line nobody spoke - nothing said, record kept");
                } else if (c8237w6.n != null) {
                    C8741y7 c8741y7 = this.W;
                    synchronized (c8741y7.C) {
                        c8741y7.P = true;
                    }
                    InterfaceC0543Ff0 interfaceC0543Ff02 = this.W.r;
                    EnumC1281Mi enumC1281Mi = this.V.n;
                    interfaceC0543Ff02.l(AbstractC8195vw.j("ATTEND silent again after overrule why=", enumC1281Mi != null ? enumC1281Mi.N : null, " chars=", this.V.q.length(), " - nothing said, line kept on the record"));
                } else {
                    C8741y7.F(this.W, this.V, "attendAside", "llm");
                }
                return C0589Fq2.a;
            case 1:
                c8487x6 = this.S;
                ?? r7 = this.R;
                interfaceC1974Sz0 = (InterfaceC1974Sz0) this.U;
                LX2.c(obj);
                c = obj;
                f82 = r7;
                if (((Boolean) c).booleanValue()) {
                    break;
                }
                NL nl22 = c8487x6.d;
                this.U = interfaceC1974Sz0;
                this.R = f82;
                this.S = c8487x6;
                this.T = 2;
                x = nl22.x(this);
                if (x != enumC7579tT) {
                }
                break;
            case 2:
                c8487x6 = this.S;
                ?? r4 = this.R;
                d = (InterfaceC1974Sz0) this.U;
                LX2.c(obj);
                f822 = r4;
                x = obj;
                enumC1385Ni = (EnumC1385Ni) x;
                long currentTimeMillis2 = System.currentTimeMillis();
                InterfaceC0543Ff0 interfaceC0543Ff03 = this.W.r;
                String lowerCase2 = enumC1385Ni.name().toLowerCase(Locale.ROOT);
                long j3 = currentTimeMillis2 - c8487x6.a;
                if (c8487x6.e > 0) {
                }
                StringBuilder n2 = AbstractC8195vw.n("ATTEND voice who=", lowerCase2, " wait_ms=", j3);
                n2.append(" line_held_ms=");
                n2.append(j2);
                n2.append(" path=speculate");
                interfaceC0543Ff03.l(n2.toString());
                Set set2 = AbstractC1489Oi.a;
                if (enumC1385Ni != EnumC1385Ni.P) {
                }
                break;
            case 3:
                InterfaceC1974Sz0 interfaceC1974Sz04 = (InterfaceC1974Sz0) this.U;
                LX2.c(obj);
                d = interfaceC1974Sz04;
                obj2 = null;
                this.U = obj2;
                this.T = 4;
                if (AbstractC3599dY2.c(d, this) == enumC7579tT) {
                }
                C8741y7.F(this.W, this.V, "attendOverheard", "speculate");
                return C0589Fq2.a;
            case 4:
                LX2.c(obj);
                C8741y7.F(this.W, this.V, "attendOverheard", "speculate");
                return C0589Fq2.a;
            case 5:
                interfaceC1974Sz02 = (InterfaceC1974Sz0) this.U;
                LX2.c(obj);
                if (this.V.i) {
                }
                break;
            case 6:
                LX2.c(obj);
                c8237w6 = this.V;
                if (c8237w6.g) {
                }
                return C0589Fq2.a;
            case 7:
                LX2.c(obj);
                return C0589Fq2.a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
