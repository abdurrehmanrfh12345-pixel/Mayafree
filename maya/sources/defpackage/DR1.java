package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class DR1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public EnumC4457gz0 R;
    public C7567tQ S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ IW1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DR1(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, IW1 iw1, Context context) {
        super(2, cs);
        this.V = context;
        this.W = iw1;
        this.X = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((DR1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        DR1 dr1 = new DR1(cs, this.X, this.W, this.V);
        dr1.U = obj;
        return dr1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        EnumC4457gz0 enumC4457gz0;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        C7567tQ c7567tQ;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        try {
            if (i == 0) {
                LX2.c(obj);
                Context context = this.V;
                IW1 iw1 = this.W;
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.X;
                C7567tQ r = C7567tQ.f.r(context);
                enumC4457gz0 = EnumC4457gz0.P;
                this.U = interfaceC1367Nd12;
                this.R = enumC4457gz0;
                this.S = r;
                this.T = 1;
                Object k = iw1.k(this);
                if (k == enumC7579tT) {
                    return enumC7579tT;
                }
                interfaceC1367Nd1 = interfaceC1367Nd12;
                c7567tQ = r;
                obj = k;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C7567tQ c7567tQ2 = this.S;
                EnumC4457gz0 enumC4457gz02 = this.R;
                InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) this.U;
                LX2.c(obj);
                enumC4457gz0 = enumC4457gz02;
                c7567tQ = c7567tQ2;
                interfaceC1367Nd1 = interfaceC1367Nd13;
            }
            rk1 = c7567tQ.d(enumC4457gz0, (String) obj, true, ((Boolean) interfaceC1367Nd1.getValue()).booleanValue(), "opt_in");
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return Boolean.valueOf(!(rk1 instanceof RK1));
    }
}
