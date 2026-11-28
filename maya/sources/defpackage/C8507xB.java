package defpackage;

import java.util.List;

/* renamed from: xB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8507xB extends QK1 implements InterfaceC0959Jf0 {
    public C1902Sh0 P;
    public int Q;
    public /* synthetic */ Object R;
    public final /* synthetic */ int S;
    public final /* synthetic */ J92 T;
    public final /* synthetic */ C2663Zp1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ C2663Zp1 W;
    public final /* synthetic */ C2663Zp1 X;
    public final /* synthetic */ J92 Y;
    public final /* synthetic */ J92 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8507xB(int i, InterfaceC1367Nd1 interfaceC1367Nd1, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd12, C2663Zp1 c2663Zp12, C2663Zp1 c2663Zp13, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, CS cs) {
        super(cs);
        this.S = i;
        this.T = interfaceC1367Nd1;
        this.U = c2663Zp1;
        this.V = interfaceC1367Nd12;
        this.W = c2663Zp12;
        this.X = c2663Zp13;
        this.Y = interfaceC1367Nd13;
        this.Z = interfaceC1367Nd14;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8507xB) r((CS) obj2, (C0017Ad2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8507xB c8507xB = new C8507xB(this.S, (InterfaceC1367Nd1) this.T, this.U, this.V, this.W, this.X, (InterfaceC1367Nd1) this.Y, (InterfaceC1367Nd1) this.Z, cs);
        c8507xB.R = obj;
        return c8507xB;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x011a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x012d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0118 -> B:6:0x011b). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C0017Ad2 c0017Ad2;
        Object c;
        EnumC7579tT enumC7579tT;
        C1902Sh0 c1902Sh0;
        C0017Ad2 c0017Ad22;
        Object b;
        OA1 oa1;
        C1902Sh0 c1902Sh02;
        EnumC7579tT enumC7579tT2;
        EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
        int i = this.Q;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        int i2 = this.S;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.V;
        C2663Zp1 c2663Zp1 = this.U;
        if (i == 0) {
            LX2.c(obj);
            c0017Ad2 = (C0017Ad2) this.R;
            this.R = c0017Ad2;
            this.Q = 1;
            c = AbstractC3380cg2.c(c0017Ad2, null, this, 3);
            if (c == enumC7579tT3) {
                return enumC7579tT3;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c1902Sh0 = this.P;
                c0017Ad22 = (C0017Ad2) this.R;
                LX2.c(obj);
                b = obj;
                enumC7579tT = enumC7579tT3;
                oa1 = (OA1) SK.M(((HA1) b).a);
                C2663Zp1 c2663Zp12 = this.W;
                C2663Zp1 c2663Zp13 = this.X;
                if (oa1 == null || !oa1.d) {
                    if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                    }
                    return c0589Fq2;
                }
                oa1.a();
                C1727Qp1 c2 = c1902Sh0.c(oa1.c);
                double doubleValue = ((Number) c2.N).doubleValue();
                double doubleValue2 = ((Number) c2.O).doubleValue();
                if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                    c1902Sh02 = c1902Sh0;
                    enumC7579tT2 = enumC7579tT;
                    c2663Zp1.i(BU2.l(AbstractC4078fT0.d(((doubleValue - 618086) * 1000.0d) / 1794867), 0, 1000));
                } else {
                    c1902Sh02 = c1902Sh0;
                    enumC7579tT2 = enumC7579tT;
                    double longValue = Long.valueOf(((c2663Zp1.h() * 1794867) / 1000) + 618086).longValue() - doubleValue;
                    double longValue2 = ((Number) 480870L).longValue() - doubleValue2;
                    double hypot = Math.hypot(longValue, longValue2);
                    if (hypot > 16384.0d) {
                        double degrees = Math.toDegrees(Math.atan2(longValue, longValue2));
                        if (degrees < 0.0d) {
                            degrees += 360.0d;
                        }
                        c2663Zp12.i(AbstractC4078fT0.d(degrees * 100) % 36000);
                        c2663Zp13.i(BU2.l(AbstractC4078fT0.d(((hypot - 16384.0d) / 614400.0d) * 1000), 0, 1000));
                    } else {
                        c2663Zp13.i(0);
                    }
                }
                c1902Sh0 = c1902Sh02;
                enumC7579tT = enumC7579tT2;
                this.R = c0017Ad22;
                this.P = c1902Sh0;
                this.Q = 2;
                b = c0017Ad22.b(IA1.O, this);
                if (b == enumC7579tT) {
                    return enumC7579tT;
                }
                oa1 = (OA1) SK.M(((HA1) b).a);
                C2663Zp1 c2663Zp122 = this.W;
                C2663Zp1 c2663Zp132 = this.X;
                if (oa1 == null) {
                    oa1.a();
                    C1727Qp1 c22 = c1902Sh0.c(oa1.c);
                    double doubleValue3 = ((Number) c22.N).doubleValue();
                    double doubleValue22 = ((Number) c22.O).doubleValue();
                    if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                    }
                    c1902Sh0 = c1902Sh02;
                    enumC7579tT = enumC7579tT2;
                    this.R = c0017Ad22;
                    this.P = c1902Sh0;
                    this.Q = 2;
                    b = c0017Ad22.b(IA1.O, this);
                    if (b == enumC7579tT) {
                    }
                    oa1 = (OA1) SK.M(((HA1) b).a);
                    C2663Zp1 c2663Zp1222 = this.W;
                    C2663Zp1 c2663Zp1322 = this.X;
                    if (oa1 == null) {
                    }
                }
                if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                    int h = c2663Zp1322.h();
                    interfaceC1367Nd1.setValue(Boolean.FALSE);
                    c2663Zp1322.i(0);
                    if (h >= 40) {
                        List list = C3504dB.a;
                        if (!C3504dB.c((C6758qB) this.Y.getValue(), i2, c2663Zp1.h())) {
                            ((InterfaceC0543Ff0) this.Z.getValue()).l(new KY1(c2663Zp1.h(), c2663Zp1222.h(), h));
                        }
                    }
                }
                return c0589Fq2;
            }
            c0017Ad2 = (C0017Ad2) this.R;
            LX2.c(obj);
            c = obj;
        }
        OA1 oa12 = (OA1) c;
        if (!((Boolean) this.T.getValue()).booleanValue()) {
            return c0589Fq2;
        }
        C1902Sh0 c1902Sh03 = new C1902Sh0((int) (c0017Ad2.R.j0 >> 32), i2);
        long h2 = ((c2663Zp1.h() * 1794867) / 1000) + 618086;
        C1727Qp1 c1727Qp1 = i2 == 1 ? new C1727Qp1(Long.valueOf(3031040 - h2), 2550170L) : new C1727Qp1(Long.valueOf(h2), 480870L);
        boolean z = C7891ui1.d(C7891ui1.h(oa12.c, c1902Sh03.a(((Number) c1727Qp1.N).longValue(), ((Number) c1727Qp1.O).longValue()))) < (((float) 84582) * c1902Sh03.d) * 2.2f;
        enumC7579tT = enumC7579tT3;
        C0017Ad2 c0017Ad23 = c0017Ad2;
        boolean z2 = Math.abs(((Number) c1902Sh03.c(oa12.c).O).doubleValue() - ((double) 480870)) < 286720.0d;
        if (!z && !z2) {
            return c0589Fq2;
        }
        oa12.a();
        if (z) {
            interfaceC1367Nd1.setValue(Boolean.TRUE);
        }
        c1902Sh0 = c1902Sh03;
        c0017Ad22 = c0017Ad23;
        this.R = c0017Ad22;
        this.P = c1902Sh0;
        this.Q = 2;
        b = c0017Ad22.b(IA1.O, this);
        if (b == enumC7579tT) {
        }
        oa1 = (OA1) SK.M(((HA1) b).a);
        C2663Zp1 c2663Zp12222 = this.W;
        C2663Zp1 c2663Zp13222 = this.X;
        if (oa1 == null) {
        }
        if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
        }
        return c0589Fq2;
    }
}
