package defpackage;

import android.content.Context;

/* renamed from: n1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5968n1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC7329sT R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ C2663Zp1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5968n1(Context context, InterfaceC1367Nd1 interfaceC1367Nd1, AS as, InterfaceC1367Nd1 interfaceC1367Nd12, C2663Zp1 c2663Zp1, int i) {
        super(0);
        this.O = i;
        this.P = context;
        this.Q = interfaceC1367Nd1;
        this.R = as;
        this.S = interfaceC1367Nd12;
        this.T = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                KQ2.d((AS) this.R, this.S, this.T, new C5718m1(this.P, this.Q, null, 0));
                return C0589Fq2.a;
            case 1:
                KQ2.d((AS) this.R, this.S, this.T, new C5718m1(this.P, this.Q, null, 1));
                return C0589Fq2.a;
            default:
                KQ2.d((AS) this.R, this.S, this.T, new C6218o1(null, this.Q, this.P));
                return C0589Fq2.a;
        }
    }
}
