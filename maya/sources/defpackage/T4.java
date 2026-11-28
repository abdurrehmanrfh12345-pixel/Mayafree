package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class T4 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C6906qm U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T4(C6906qm c6906qm, CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, Context context) {
        super(2, cs);
        this.T = context;
        this.U = c6906qm;
        this.V = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
        this.X = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((T4) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new T4(this.U, cs, this.V, this.W, this.X, this.T);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            C0021Ae2 c0021Ae2 = C1401Nm.a;
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.V;
            C6975r3 c6975r3 = new C6975r3(interfaceC1367Nd12, 3);
            this.R = interfaceC1367Nd12;
            this.S = 1;
            obj = KX2.h(AbstractC7349sY.b, new C1297Mm(this.T, this.U, c6975r3, null), this);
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
        interfaceC1367Nd1.setValue((InterfaceC1090Km) obj);
        this.W.setValue(null);
        InterfaceC1367Nd1 interfaceC1367Nd13 = this.X;
        interfaceC1367Nd13.setValue(Integer.valueOf(((Number) interfaceC1367Nd13.getValue()).intValue() + 1));
        return C0589Fq2.a;
    }
}
