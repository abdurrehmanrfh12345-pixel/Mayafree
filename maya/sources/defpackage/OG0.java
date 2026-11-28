package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class OG0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6029nG0 S;
    public final /* synthetic */ VF0 T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OG0(C6029nG0 c6029nG0, VF0 vf0, Context context, CS cs) {
        super(2, cs);
        this.S = c6029nG0;
        this.T = vf0;
        this.U = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((OG0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new OG0(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (this.S.i(this.T, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        AS as = AbstractC9072zR0.a;
        this.R = 2;
        if (AbstractC9072zR0.c(this.U, this) == enumC7579tT) {
            return enumC7579tT;
        }
        return C0589Fq2.a;
    }
}
