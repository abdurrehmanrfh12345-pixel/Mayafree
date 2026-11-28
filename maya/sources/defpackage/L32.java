package defpackage;

/* loaded from: classes.dex */
public final class L32 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((L32) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [CS, vd2, L32] */
    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        ?? abstractC8122vd2 = new AbstractC8122vd2(2, cs);
        abstractC8122vd2.S = obj;
        return abstractC8122vd2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        int i;
        Object rk1;
        C1727Qp1 k;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.R;
        if (i2 == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.S;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7329sT = (InterfaceC7329sT) this.S;
            LX2.c(obj);
        }
        do {
            C7866uc0 c7866uc0 = N32.p;
            synchronized (c7866uc0) {
                i = c7866uc0.c;
            }
            if (i > 0) {
                if ((System.nanoTime() - N32.r) / 1000000 > 90000) {
                    c7866uc0.c();
                } else {
                    try {
                        C5520lE c5520lE = C5520lE.a;
                        InterfaceC0439Ef0 interfaceC0439Ef0 = C5520lE.A;
                        rk1 = interfaceC0439Ef0 != null ? (Long) interfaceC0439Ef0.a() : null;
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    Long l = (Long) (rk1 instanceof RK1 ? null : rk1);
                    long longValue = l != null ? l.longValue() : 0L;
                    C7866uc0 c7866uc02 = N32.p;
                    if (longValue >= (c7866uc02.h() ? 1200L : 3500L) && (k = c7866uc02.k()) != null) {
                        C5520lE c5520lE2 = C5520lE.a;
                        if (C5520lE.E((String) k.N)) {
                            c7866uc02.m(((Number) k.O).intValue());
                        }
                    }
                    this.S = interfaceC7329sT;
                    this.R = 1;
                }
            }
            return C0589Fq2.a;
        } while (AbstractC4040fJ2.d(400L, this) != enumC7579tT);
        return enumC7579tT;
    }
}
