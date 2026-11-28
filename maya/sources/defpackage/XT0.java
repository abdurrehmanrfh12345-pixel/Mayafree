package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class XT0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C5129jf1 T;
    public final /* synthetic */ J92 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC7329sT W;
    public final /* synthetic */ String X;
    public final /* synthetic */ C5218k10 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XT0(C5129jf1 c5129jf1, InterfaceC1367Nd1 interfaceC1367Nd1, Context context, InterfaceC7329sT interfaceC7329sT, String str, C5218k10 c5218k10, CS cs) {
        super(2, cs);
        this.T = c5129jf1;
        this.U = interfaceC1367Nd1;
        this.V = context;
        this.W = interfaceC7329sT;
        this.X = str;
        this.Y = c5218k10;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((XT0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        InterfaceC7329sT interfaceC7329sT = this.W;
        XT0 xt0 = new XT0(this.T, (InterfaceC1367Nd1) this.U, this.V, interfaceC7329sT, this.X, this.Y, cs);
        xt0.S = obj;
        return xt0;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0069  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        C5129jf1 c5129jf1 = this.T;
        boolean z = true;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            J92 j92 = this.U;
            if (((String) j92.getValue()) != null && c5129jf1.f() != null) {
                if (!TX2.b((String) j92.getValue(), "mic")) {
                    LV lv = AbstractC7349sY.b;
                    WT0 wt0 = new WT0(this.V, null);
                    this.S = interfaceC7329sT;
                    this.R = 1;
                    obj = KX2.h(lv, wt0, this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                AbstractC3759eC0.b.i(null);
                if (z) {
                    AbstractC3876ef1 f = c5129jf1.f();
                    if (!TX2.b(f != null ? f.U : null, "key_setup")) {
                        try {
                            L7.k(this.W, this.X, c5129jf1, this.Y, "key_setup");
                            rk1 = c0589Fq2;
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        SK1.a(rk1);
                    }
                }
                AS as = AbstractC3759eC0.a;
                AbstractC3759eC0.d = null;
            }
            return c0589Fq2;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LX2.c(obj);
        if (!((Boolean) obj).booleanValue()) {
            z = false;
        }
        AbstractC3759eC0.b.i(null);
        if (z) {
        }
        AS as2 = AbstractC3759eC0.a;
        AbstractC3759eC0.d = null;
        return c0589Fq2;
    }
}
