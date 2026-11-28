package defpackage;

import java.util.List;

/* renamed from: p32, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6479p32 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C3857ea2 T;
    public final /* synthetic */ C1569Pc U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6479p32(C3857ea2 c3857ea2, C1569Pc c1569Pc, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.T = c3857ea2;
        this.U = c1569Pc;
        this.V = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6479p32) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6479p32 c6479p32 = new C6479p32(this.T, this.U, this.V, cs);
        c6479p32.S = obj;
        return c6479p32;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            C7882ug0.b(C7882ug0.a, EnumC3097bY1.Y, 0.0f, 6);
            KX2.d(interfaceC7329sT, null, 0, new C6229o32(this.U, null), 3);
            C0767Hj0 c0767Hj0 = C0767Hj0.j0;
            C3857ea2 c3857ea2 = this.T;
            List Q = c0767Hj0.Q(c3857ea2.d, c3857ea2.e);
            C0793Hp2 q = AbstractC4833iT2.q(1200, 0, AbstractC5473l20.a, 2);
            C0176Br1 c0176Br1 = new C0176Br1(7, Q, this.V);
            this.R = 1;
            if (AbstractC1416Np2.c(0.0f, 1.0f, q, c0176Br1, this, 4) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
