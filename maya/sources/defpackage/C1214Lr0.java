package defpackage;

import android.content.Context;

/* renamed from: Lr0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1214Lr0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1214Lr0(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context) {
        super(2, cs);
        this.T = context;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1214Lr0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1214Lr0 c1214Lr0 = new C1214Lr0(cs, this.U, this.V, this.T);
        c1214Lr0.S = obj;
        return c1214Lr0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                Context context = this.T;
                LV lv = AbstractC7349sY.b;
                C1111Kr0 c1111Kr0 = new C1111Kr0(context, null);
                this.R = 1;
                obj = KX2.h(lv, c1111Kr0, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
        } catch (Throwable unused) {
        }
        this.U.setValue(Boolean.FALSE);
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.V;
        interfaceC1367Nd1.setValue(Integer.valueOf(FU2.d(interfaceC1367Nd1) + 1));
        return C0589Fq2.a;
    }
}
