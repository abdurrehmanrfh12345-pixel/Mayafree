package defpackage;

import android.content.Context;

/* renamed from: Nr0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1422Nr0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ C6675pq2 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1422Nr0(Context context, Object obj, C6675pq2 c6675pq2, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, CS cs) {
        super(2, cs);
        this.T = context;
        this.U = obj;
        this.V = c6675pq2;
        this.W = interfaceC1367Nd1;
        this.X = interfaceC1367Nd12;
        this.Y = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1422Nr0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1422Nr0(this.T, this.U, this.V, this.W, this.X, this.Y, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C1318Mr0 c1318Mr0 = new C1318Mr0(this.T, this.U, this.V, null);
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.W;
            this.R = interfaceC1367Nd12;
            this.S = 1;
            obj = KX2.h(lv, c1318Mr0, this);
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
        interfaceC1367Nd1.setValue((C1727Qp1) obj);
        this.X.setValue(Boolean.FALSE);
        InterfaceC1367Nd1 interfaceC1367Nd13 = this.Y;
        interfaceC1367Nd13.setValue(Integer.valueOf(FU2.d(interfaceC1367Nd13) + 1));
        return C0589Fq2.a;
    }
}
