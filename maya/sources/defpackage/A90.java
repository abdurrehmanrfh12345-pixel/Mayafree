package defpackage;

import android.content.Context;
import java.util.List;

/* loaded from: classes.dex */
public final class A90 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC7329sT U;
    public final /* synthetic */ C6986r52 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A90(Context context, InterfaceC1367Nd1 interfaceC1367Nd1, AS as, C6986r52 c6986r52, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = interfaceC1367Nd1;
        this.U = as;
        this.V = c6986r52;
        this.W = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((A90) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new A90(this.S, this.T, (AS) this.U, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        Context context = this.S;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C9000z90 c9000z90 = new C9000z90(context, null);
            this.R = 1;
            if (KX2.h(lv, c9000z90, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        List list = I90.b;
        this.T.setValue(Boolean.FALSE);
        I90.e(this.U, this.V, context, this.W);
        return C0589Fq2.a;
    }
}
