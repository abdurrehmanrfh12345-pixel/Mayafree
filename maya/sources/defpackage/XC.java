package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class XC extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ Context R;
    public final /* synthetic */ InterfaceC1367Nd1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XC(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context) {
        super(0);
        this.P = as;
        this.Q = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.R = context;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                this.Q.setValue(Boolean.FALSE);
                this.S.setValue(null);
                KX2.d(this.P, AbstractC7349sY.b, 0, new WC(this.R, null), 2);
                return C0589Fq2.a;
            default:
                Boolean bool = Boolean.TRUE;
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
                interfaceC1367Nd1.setValue(bool);
                KX2.d(this.P, null, 0, new C1214Lr0(null, interfaceC1367Nd1, this.S, this.R), 3);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XC(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, Context context, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(0);
        this.P = as;
        this.Q = interfaceC1367Nd1;
        this.R = context;
        this.S = interfaceC1367Nd12;
    }
}
