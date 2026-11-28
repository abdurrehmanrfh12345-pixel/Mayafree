package defpackage;

import android.content.Context;

/* renamed from: ug, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7881ug extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ C2313Wg V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7881ug(boolean z, Context context, C2313Wg c2313Wg, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.T = z;
        this.U = context;
        this.V = c2313Wg;
        this.W = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7881ug) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7881ug(this.T, this.U, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C7631tg c7631tg = new C7631tg(this.T, this.U, this.V, null);
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.W;
            this.R = interfaceC1367Nd12;
            this.S = 1;
            obj = KX2.h(lv, c7631tg, this);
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
        Boolean bool = (Boolean) obj;
        bool.getClass();
        interfaceC1367Nd1.setValue(bool);
        return C0589Fq2.a;
    }
}
