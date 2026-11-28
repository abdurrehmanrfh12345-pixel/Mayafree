package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class SF1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC7329sT W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ Context a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SF1(Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC7329sT interfaceC7329sT, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, Context context2, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = interfaceC1367Nd1;
        this.U = interfaceC1367Nd12;
        this.V = interfaceC1367Nd13;
        this.W = interfaceC7329sT;
        this.X = interfaceC1367Nd14;
        this.Y = interfaceC1367Nd15;
        this.Z = interfaceC1367Nd16;
        this.a0 = context2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((SF1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new SF1(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C4971j2 t = C4971j2.f.t(this.S);
            String str = (String) this.T.getValue();
            String str2 = (String) this.U.getValue();
            this.R = 1;
            obj = KX2.h(AbstractC7349sY.b, new C2716a2(t, str, str2, null), this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        KF1 kf1 = (KF1) obj;
        TU2.c(this.V, false);
        if (kf1 == KF1.N) {
            TU2.e(this.W, this.X, this.Y, this.S, this.Z, "account");
        } else {
            this.Y.setValue(TU2.d(this.a0, kf1));
        }
        return C0589Fq2.a;
    }
}
