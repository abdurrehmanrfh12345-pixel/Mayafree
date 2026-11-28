package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class B71 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B71(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context) {
        super(2, cs);
        this.T = context;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((B71) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        B71 b71 = new B71(cs, this.U, this.V, this.T);
        b71.S = obj;
        return b71;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                G81 m = G81.o.m(this.T);
                this.R = 1;
                obj = KX2.h(AbstractC7349sY.b, new C8747y81(m, null), this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            rk1 = (EnumC7743u71) obj;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (((EnumC7743u71) (rk1 instanceof RK1 ? null : rk1)) == EnumC7743u71.FETCH) {
            this.U.setValue(Boolean.TRUE);
        } else {
            InterfaceC1367Nd1 interfaceC1367Nd1 = this.V;
            interfaceC1367Nd1.setValue(Integer.valueOf(((Number) interfaceC1367Nd1.getValue()).intValue() + 1));
        }
        return C0589Fq2.a;
    }
}
