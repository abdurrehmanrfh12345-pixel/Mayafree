package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class U4 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U4(C6906qm c6906qm, EnumC2336Wl2 enumC2336Wl2, F3 f3, boolean z, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, Context context, InterfaceC1367Nd1 interfaceC1367Nd14) {
        super(0);
        this.W = c6906qm;
        this.X = enumC2336Wl2;
        this.Y = f3;
        this.S = z;
        this.P = as;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.U = interfaceC1367Nd13;
        this.T = context;
        this.V = interfaceC1367Nd14;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                C6906qm c6906qm = (C6906qm) this.W;
                EnumC2336Wl2 w = AbstractC7074rR2.w(c6906qm, false, (EnumC2336Wl2) this.X);
                if (w != null) {
                    this.Q.setValue(new C1727Qp1(c6906qm.c, w));
                } else {
                    InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.Y;
                    String str = c6906qm.a;
                    interfaceC0543Ff0.l(str);
                    if (!this.S) {
                        InterfaceC1367Nd1 interfaceC1367Nd1 = this.R;
                        if (((String) interfaceC1367Nd1.getValue()) == null) {
                            interfaceC1367Nd1.setValue(str);
                            this.U.setValue(null);
                            KX2.d(this.P, null, 0, new T4((C6906qm) this.W, null, this.U, this.R, this.V, this.T), 3);
                        }
                    }
                }
                return C0589Fq2.a;
            default:
                FU2.i(this.P, this.Q, this.R, this.S, (InterfaceC0439Ef0) this.W, this.T, this.X, this.U, this.V, (InterfaceC1367Nd1) this.Y);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U4(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, boolean z, C8758yB0 c8758yB0, Context context, Object obj, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15) {
        super(0);
        this.P = as;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.S = z;
        this.W = c8758yB0;
        this.T = context;
        this.X = obj;
        this.U = interfaceC1367Nd13;
        this.V = interfaceC1367Nd14;
        this.Y = interfaceC1367Nd15;
    }
}
