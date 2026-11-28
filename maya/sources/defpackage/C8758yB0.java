package defpackage;

import android.content.Context;

/* renamed from: yB0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8758yB0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0439Ef0 P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8758yB0(C3417cq c3417cq, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(0);
        this.O = i;
        this.P = c3417cq;
        this.Q = context;
        this.R = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                AS as = AbstractC3759eC0.a;
                AbstractC3759eC0.e = null;
                AS as2 = AbstractC2102Uf0.a;
                AbstractC2102Uf0.b(this.Q, "KEYGUIDE retry-saved from=" + ((String) this.R.getValue()));
                this.P.a();
                return C0589Fq2.a;
            case 1:
                AbstractC1444Nw2.g(this.P, this.Q, this.R);
                return C0589Fq2.a;
            default:
                AbstractC1444Nw2.g(this.P, this.Q, this.R);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8758yB0(Context context, C1461Ob c1461Ob, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(0);
        this.O = 0;
        this.Q = context;
        this.P = c1461Ob;
        this.R = interfaceC1367Nd1;
    }
}
