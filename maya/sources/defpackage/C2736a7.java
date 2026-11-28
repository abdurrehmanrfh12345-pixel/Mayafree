package defpackage;

import java.util.concurrent.CancellationException;

/* renamed from: a7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2736a7 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public ML R;
    public int S;
    public final /* synthetic */ ML T;
    public final /* synthetic */ C8741y7 U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2736a7(NL nl, C8741y7 c8741y7, String str, CS cs) {
        super(2, cs);
        this.T = nl;
        this.U = c8741y7;
        this.V = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2736a7) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2736a7((NL) this.T, this.U, this.V, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        ML ml;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        ML ml2 = this.T;
        try {
            if (i == 0) {
                LX2.c(obj);
                C8741y7 c8741y7 = this.U;
                String str = this.V;
                this.R = ml2;
                this.S = 1;
                obj = c8741y7.y0(this, str, true);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                ml = ml2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ml = this.R;
                LX2.c(obj);
            }
            ((NL) ml).h0(obj);
        } catch (CancellationException e) {
            ((C5004jA0) ml2).g(null);
            throw e;
        } catch (Throwable th) {
            ((NL) ml2).t0(th);
        }
        return C0589Fq2.a;
    }
}
