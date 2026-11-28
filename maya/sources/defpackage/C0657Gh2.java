package defpackage;

/* renamed from: Gh2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0657Gh2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ InterfaceC1367Nd1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0657Gh2(InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.T = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0657Gh2) r((CS) obj2, Long.valueOf(((Number) obj).longValue()))).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0657Gh2(this.T, cs);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [vd2, Jf0] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            C7002r92 c7002r92 = C7002r92.s0;
            this.S = 1;
            if (AbstractC7542tJ2.f(this.O).z(c7002r92, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC1367Nd1 = this.R;
                LX2.c(obj);
                C0341Dg2 c0341Dg2 = AbstractC1073Kh2.a;
                interfaceC1367Nd1.setValue((C1727Qp1) obj);
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        RV rv = AbstractC7349sY.a;
        ?? abstractC8122vd2 = new AbstractC8122vd2(2, null);
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.T;
        this.R = interfaceC1367Nd12;
        this.S = 2;
        obj = KX2.h(rv, abstractC8122vd2, this);
        if (obj == enumC7579tT) {
            return enumC7579tT;
        }
        interfaceC1367Nd1 = interfaceC1367Nd12;
        C0341Dg2 c0341Dg22 = AbstractC1073Kh2.a;
        interfaceC1367Nd1.setValue((C1727Qp1) obj);
        return C0589Fq2.a;
    }
}
