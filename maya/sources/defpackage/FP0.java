package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class FP0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC0543Ff0 T;
    public final /* synthetic */ List U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FP0(InterfaceC0543Ff0 interfaceC0543Ff0, List list, CS cs) {
        super(2, cs);
        this.T = interfaceC0543Ff0;
        this.U = list;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((FP0) r((CS) obj2, (C0329Dd2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        FP0 fp0 = new FP0(this.T, this.U, cs);
        fp0.S = obj;
        return fp0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C0329Dd2 c0329Dd2 = (C0329Dd2) this.S;
            EP0 ep0 = new EP0(this.T, this.U, null);
            this.R = 1;
            if (c0329Dd2.Q0(ep0, this) == enumC7579tT) {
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
