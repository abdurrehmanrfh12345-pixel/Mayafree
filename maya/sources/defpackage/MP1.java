package defpackage;

import java.io.File;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class MP1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ OP1 S;
    public final /* synthetic */ DP1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MP1(OP1 op1, DP1 dp1, CS cs) {
        super(2, cs);
        this.S = op1;
        this.T = dp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((MP1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new MP1(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        DP1 dp1 = this.T;
        OP1 op1 = this.S;
        try {
            if (i == 0) {
                LX2.c(obj);
                this.R = 1;
                if (OP1.a(op1, dp1, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            File file = W5.a;
            YK1.d("SCRIPT crashed: ", e2.getMessage());
            C7562tO2 c7562tO2 = C7562tO2.W;
            String s = AbstractC5894mj.s("Script likhte likhte kuch toot gaya: ", e2.getMessage());
            synchronized (c7562tO2) {
                C7562tO2.c0 = s;
                C7562tO2.X = "failed";
                op1.i.i(Boolean.FALSE, dp1.a, null);
            }
        }
        return C0589Fq2.a;
    }
}
