package defpackage;

import android.content.Context;

/* renamed from: Xr1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2463Xr1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;
    public final /* synthetic */ InterfaceC7329sT Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ C4971j2 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2463Xr1(Context context, InterfaceC7329sT interfaceC7329sT, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, C4971j2 c4971j2, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, int i) {
        super(0);
        this.O = i;
        this.P = context;
        this.Q = interfaceC7329sT;
        this.R = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
        this.U = interfaceC1367Nd14;
        this.V = c4971j2;
        this.W = interfaceC1367Nd15;
        this.X = interfaceC1367Nd16;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                AbstractC2819aR2.m(this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, false);
                return C0589Fq2.a;
            default:
                AbstractC2819aR2.m(this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, true);
                return C0589Fq2.a;
        }
    }
}
