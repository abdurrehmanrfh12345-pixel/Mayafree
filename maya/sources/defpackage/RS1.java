package defpackage;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class RS1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RS1(boolean z, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.T = z;
        this.U = context;
        this.V = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((RS1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new RS1(this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            if (this.T) {
                RV rv = AbstractC7349sY.a;
                QS1 qs1 = new QS1(this.U, null);
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.V;
                this.R = interfaceC1367Nd12;
                this.S = 1;
                obj = KX2.h(rv, qs1, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                interfaceC1367Nd1 = interfaceC1367Nd12;
            }
            return C0589Fq2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC1367Nd1 = this.R;
        LX2.c(obj);
        Boolean bool = (Boolean) obj;
        bool.getClass();
        ExecutorService executorService = XS1.b;
        interfaceC1367Nd1.setValue(bool);
        return C0589Fq2.a;
    }
}
