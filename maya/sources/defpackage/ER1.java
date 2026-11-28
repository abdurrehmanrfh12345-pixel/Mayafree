package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class ER1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ IW1 S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ER1(IW1 iw1, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, CS cs) {
        super(2, cs);
        this.S = iw1;
        this.T = context;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC1367Nd13;
        this.X = interfaceC1367Nd14;
        this.Y = interfaceC1367Nd15;
        this.Z = interfaceC1367Nd16;
        this.a0 = interfaceC1367Nd17;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((ER1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new ER1(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0082  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        boolean booleanValue;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.Z;
        IW1 iw1 = this.S;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (DT2.c(UU1.a(IW1.g, iw1.a), new C6094nW1(null), this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                    interfaceC1367Nd1.setValue(null);
                    return C0589Fq2.a;
                }
                LX2.c(obj);
                Boolean bool = (Boolean) obj;
                booleanValue = bool.booleanValue();
                this.V.setValue(bool);
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.Y;
                if (booleanValue) {
                    KY2.b(interfaceC1367Nd12, false);
                    this.a0.setValue(EnumC3704dz0.R);
                    interfaceC1367Nd1.setValue(EnumC7725u3.R);
                    return C0589Fq2.a;
                }
                this.W.setValue(Boolean.FALSE);
                KY2.c(this.X, true);
                KY2.b(interfaceC1367Nd12, true);
                EnumC4457gz0 enumC4457gz0 = EnumC4457gz0.P;
                this.R = 3;
                if (iw1.L(enumC4457gz0, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                interfaceC1367Nd1.setValue(null);
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        LV lv = AbstractC7349sY.b;
        DR1 dr1 = new DR1(null, this.U, iw1, this.T);
        this.R = 2;
        obj = KX2.h(lv, dr1, this);
        if (obj == enumC7579tT) {
            return enumC7579tT;
        }
        Boolean bool2 = (Boolean) obj;
        booleanValue = bool2.booleanValue();
        this.V.setValue(bool2);
        InterfaceC1367Nd1 interfaceC1367Nd122 = this.Y;
        if (booleanValue) {
        }
    }
}
