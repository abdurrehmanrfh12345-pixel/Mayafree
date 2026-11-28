package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class EM0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ List T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ C8060vO0 W;
    public final /* synthetic */ InterfaceC0543Ff0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EM0(List list, int i, int i2, C8060vO0 c8060vO0, InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        super(2, cs);
        this.T = list;
        this.U = i;
        this.V = i2;
        this.W = c8060vO0;
        this.X = interfaceC0543Ff0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((EM0) r((CS) obj2, (C0329Dd2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        EM0 em0 = new EM0(this.T, this.U, this.V, this.W, this.X, cs);
        em0.S = obj;
        return em0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C0329Dd2 c0329Dd2 = (C0329Dd2) this.S;
            C5676lr c5676lr = new C5676lr(this.T, this.U, c0329Dd2, this.V, this.W, this.X);
            this.R = 1;
            if (AbstractC3380cg2.d(c0329Dd2, null, c5676lr, this, 7) == enumC7579tT) {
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
