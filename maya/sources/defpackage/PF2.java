package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class PF2 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ C6986r52 Q;
    public final /* synthetic */ C6986r52 R;
    public final /* synthetic */ C6986r52 S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PF2(boolean z, AS as, C6986r52 c6986r52, C6986r52 c6986r522, C6986r52 c6986r523, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(0);
        this.O = z;
        this.P = as;
        this.Q = c6986r52;
        this.R = c6986r522;
        this.S = c6986r523;
        this.T = context;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        boolean z = this.O;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.W;
        if (z) {
            KX2.d(this.P, null, 0, new OF2(this.T, null), 3);
            this.Q.clear();
            this.U.setValue(0);
            this.V.setValue(new UC1());
            this.R.clear();
            this.S.clear();
            interfaceC1367Nd1.setValue(0);
        } else {
            interfaceC1367Nd1.setValue(2);
        }
        return C0589Fq2.a;
    }
}
