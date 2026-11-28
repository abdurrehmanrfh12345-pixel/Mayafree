package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class Q70 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ C2663Zp1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q70(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C2663Zp1 c2663Zp1, Context context) {
        super(2, cs);
        this.S = context;
        this.T = interfaceC1367Nd1;
        this.U = interfaceC1367Nd12;
        this.V = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((Q70) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new Q70(cs, this.T, this.U, this.V, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            P70 p70 = new P70(null, this.T, this.U, this.V, this.S);
            this.R = 1;
            if (KX2.h(lv, p70, this) == enumC7579tT) {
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
