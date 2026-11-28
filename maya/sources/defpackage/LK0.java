package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class LK0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C0204By1 S;
    public final /* synthetic */ C4628hf0 T;
    public final /* synthetic */ C3299cM1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LK0(C0204By1 c0204By1, C4628hf0 c4628hf0, C3299cM1 c3299cM1, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.S = c0204By1;
        this.T = c4628hf0;
        this.U = c3299cM1;
        this.V = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((LK0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new LK0(this.S, this.T, this.U, this.V, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x004b, code lost:
    
        if (defpackage.FK0.a(r0.a, r0.b, r0.c) == 8) goto L17;
     */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        boolean z = true;
        if (i == 0) {
            LX2.c(obj);
            C4628hf0 c4628hf0 = this.T;
            C5756mA1 c5756mA1 = new C5756mA1(c4628hf0.a, c4628hf0.b);
            C3299cM1 c3299cM1 = this.U;
            String str = c3299cM1.b;
            this.R = 1;
            obj = this.S.I(c5756mA1, str, c3299cM1.a, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        AbstractC4701hx1 abstractC4701hx1 = (AbstractC4701hx1) obj;
        if (abstractC4701hx1 instanceof C3697dx1) {
            List list = FK0.a;
            C3697dx1 c3697dx1 = (C3697dx1) abstractC4701hx1;
        }
        z = false;
        if (!(abstractC4701hx1 instanceof C4199fx1) && !z) {
            this.V.setValue(abstractC4701hx1);
        }
        return C0589Fq2.a;
    }
}
