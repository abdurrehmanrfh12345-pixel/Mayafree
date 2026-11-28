package defpackage;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class OS1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6315oP0 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OS1(C6315oP0 c6315oP0, InterfaceC1367Nd1 interfaceC1367Nd1, Context context, CS cs) {
        super(2, cs);
        this.S = c6315oP0;
        this.T = interfaceC1367Nd1;
        this.U = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((OS1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new OS1(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            JS1.b.i(null);
            ExecutorService executorService = XS1.b;
            if (!((Boolean) this.T.getValue()).booleanValue()) {
                this.S.b("android.permission.CAMERA");
            }
            LV lv = AbstractC7349sY.b;
            NS1 ns1 = new NS1(this.U, null);
            this.R = 1;
            if (KX2.h(lv, ns1, this) == enumC7579tT) {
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
