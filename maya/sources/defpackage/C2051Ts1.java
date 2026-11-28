package defpackage;

import android.content.Context;

/* renamed from: Ts1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2051Ts1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2051Ts1(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, Context context) {
        super(2, cs);
        this.T = context;
        this.U = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2051Ts1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2051Ts1(cs, this.U, this.T);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C1947Ss1 c1947Ss1 = new C1947Ss1(this.T, null);
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.U;
            this.R = interfaceC1367Nd12;
            this.S = 1;
            obj = KX2.h(lv, c1947Ss1, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC1367Nd1 = interfaceC1367Nd12;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1367Nd1 = this.R;
            LX2.c(obj);
        }
        interfaceC1367Nd1.setValue((C2887ai2) obj);
        return C0589Fq2.a;
    }
}
