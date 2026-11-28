package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class OF1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC7329sT X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ Context b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OF1(Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC7329sT interfaceC7329sT, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, Context context2, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = interfaceC1367Nd1;
        this.U = interfaceC1367Nd12;
        this.V = interfaceC1367Nd13;
        this.W = interfaceC1367Nd14;
        this.X = interfaceC7329sT;
        this.Y = interfaceC1367Nd15;
        this.Z = interfaceC1367Nd16;
        this.a0 = interfaceC1367Nd17;
        this.b0 = context2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((OF1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new OF1(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, cs);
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
            String str3 = (String) this.V.getValue();
            this.R = 1;
            obj = KX2.h(AbstractC7349sY.b, new C2967b2(t, null, str, str2, str3), this);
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
        TU2.c(this.W, false);
        if (kf1 == KF1.N) {
            TU2.e(this.X, this.Y, this.Z, this.S, this.a0, "account_code");
        } else {
            this.Z.setValue(TU2.d(this.b0, kf1));
        }
        return C0589Fq2.a;
    }
}
