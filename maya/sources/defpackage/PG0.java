package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class PG0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6029nG0 S;
    public final /* synthetic */ long T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PG0(C6029nG0 c6029nG0, long j, Context context, CS cs) {
        super(2, cs);
        this.S = c6029nG0;
        this.T = j;
        this.U = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((PG0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new PG0(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            C6029nG0 c6029nG0 = this.S;
            c6029nG0.getClass();
            if (KX2.h(AbstractC7349sY.b, new C3525dG0(c6029nG0, this.T, null), this) == enumC7579tT) {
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
