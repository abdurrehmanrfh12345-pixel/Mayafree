package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: eV, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3834eV extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C4838iV T;
    public final /* synthetic */ InterfaceC0959Jf0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3834eV(C4838iV c4838iV, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        super(2, cs);
        this.T = c4838iV;
        this.U = interfaceC0959Jf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3834eV) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3834eV c3834eV = new C3834eV(this.T, this.U, cs);
        c3834eV.S = obj;
        return c3834eV;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            NL a = AbstractC6717q03.a();
            C4838iV c4838iV = this.T;
            C6002n91 c6002n91 = new C6002n91(this.U, a, c4838iV.T.s(), interfaceC7329sT.i());
            C1476Oe2 c1476Oe2 = c4838iV.X;
            Object o = ((C4181ft) c1476Oe2.Q).o(c6002n91);
            if (o instanceof C8511xC) {
                C8511xC c8511xC = o instanceof C8511xC ? (C8511xC) o : null;
                Throwable th = c8511xC != null ? c8511xC.a : null;
                if (th == null) {
                    throw new IllegalStateException("Channel was closed normally");
                }
                throw th;
            }
            if (!(!(o instanceof C8761yC))) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (((AtomicInteger) ((CP) c1476Oe2.R).O).getAndIncrement() == 0) {
                KX2.d((InterfaceC7329sT) c1476Oe2.O, null, 0, new XY1(c1476Oe2, null), 3);
            }
            this.R = 1;
            obj = a.x(this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return obj;
    }
}
