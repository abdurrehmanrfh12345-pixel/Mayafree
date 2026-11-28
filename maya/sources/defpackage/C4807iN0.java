package defpackage;

/* renamed from: iN0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4807iN0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4807iN0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [CS, vd2, iN0] */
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
        boolean z;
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
            MV mv = C5056jN0.u;
            synchronized (mv) {
                i = mv.b;
            }
            if (i > 0) {
                if ((System.nanoTime() - C5056jN0.w) / 1000000 > 90000) {
                    mv.b();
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
                    MV mv2 = C5056jN0.u;
                    synchronized (mv2) {
                        z = mv2.c;
                    }
                    if (longValue >= (z ? 1200L : 3500L)) {
                        C1727Qp1 c1727Qp1 = C5056jN0.x;
                        if (c1727Qp1 != null) {
                            C1727Qp1 d = mv2.d((C8060vO0) c1727Qp1.N, (OO0) c1727Qp1.O, false);
                            if (d != null) {
                                C5520lE c5520lE2 = C5520lE.a;
                                if (C5520lE.E((String) d.N)) {
                                    mv2.e(((Number) d.O).intValue());
                                }
                            }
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
