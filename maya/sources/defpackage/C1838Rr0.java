package defpackage;

import android.content.Context;

/* renamed from: Rr0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1838Rr0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ InterfaceC0439Ef0 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1838Rr0(boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, Context context, Object obj, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, CS cs) {
        super(2, cs);
        this.T = z;
        this.U = interfaceC0439Ef0;
        this.V = context;
        this.W = obj;
        this.X = interfaceC1367Nd1;
        this.Y = interfaceC1367Nd12;
        this.Z = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1838Rr0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1838Rr0 c1838Rr0 = new C1838Rr0(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, cs);
        c1838Rr0.S = obj;
        return c1838Rr0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                Context context = this.V;
                Object obj2 = this.W;
                LV lv = AbstractC7349sY.b;
                C1734Qr0 c1734Qr0 = new C1734Qr0(context, obj2, null);
                this.R = 1;
                obj = KX2.h(lv, c1734Qr0, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            rk1 = (InterfaceC2639Zj1) obj;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (SK1.a(rk1) != null) {
            rk1 = new C2327Wj1("cancelled", null);
        }
        InterfaceC2639Zj1 interfaceC2639Zj1 = (InterfaceC2639Zj1) rk1;
        this.X.setValue(interfaceC2639Zj1);
        this.Y.setValue(Boolean.FALSE);
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.Z;
        interfaceC1367Nd1.setValue(Integer.valueOf(FU2.d(interfaceC1367Nd1) + 1));
        if ((interfaceC2639Zj1 instanceof C2535Yj1) && this.T) {
            this.U.a();
        }
        return C0589Fq2.a;
    }
}
