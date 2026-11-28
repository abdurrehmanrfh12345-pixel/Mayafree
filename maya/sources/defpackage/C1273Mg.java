package defpackage;

import android.content.Context;

/* renamed from: Mg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1273Mg extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1273Mg(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, Context context) {
        super(2, cs);
        this.T = context;
        this.U = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1273Mg) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1273Mg c1273Mg = new C1273Mg(cs, this.U, this.T);
        c1273Mg.S = obj;
        return c1273Mg;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        Context context = this.T;
        try {
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (i == 0) {
            LX2.c(obj);
            C3699dy c3699dy = new C3699dy(context);
            this.R = 1;
            RV rv = AbstractC7349sY.a;
            obj = KX2.h(AbstractC5315kP0.a, new C1445Nx(c3699dy, null), this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC1367Nd1 = (InterfaceC1367Nd1) this.S;
                LX2.c(obj);
                interfaceC1367Nd1.setValue((Long) obj);
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        rk1 = (byte[]) obj;
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        LV lv = AbstractC7349sY.b;
        C1170Lg c1170Lg = new C1170Lg(context, (byte[]) rk1, null);
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.U;
        this.S = interfaceC1367Nd12;
        this.R = 2;
        Object h = KX2.h(lv, c1170Lg, this);
        if (h == enumC7579tT) {
            return enumC7579tT;
        }
        interfaceC1367Nd1 = interfaceC1367Nd12;
        obj = h;
        interfaceC1367Nd1.setValue((Long) obj);
        return C0589Fq2.a;
    }
}
