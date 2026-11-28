package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class CM0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C1569Pc T;
    public final /* synthetic */ int U;
    public final /* synthetic */ List V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CM0(C1569Pc c1569Pc, int i, List list, CS cs) {
        super(2, cs);
        this.T = c1569Pc;
        this.U = i;
        this.V = list;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((CM0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        CM0 cm0 = new CM0(this.T, this.U, this.V, cs);
        cm0.S = obj;
        return cm0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            KX2.d((InterfaceC7329sT) this.S, null, 0, new BM0(this.V, null), 3);
            int i2 = this.U;
            Float f = new Float(i2);
            C0793Hp2 q = AbstractC4833iT2.q(i2, 0, AbstractC5473l20.d, 2);
            this.R = 1;
            if (C1569Pc.c(this.T, f, q, null, this, 12) == enumC7579tT) {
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
