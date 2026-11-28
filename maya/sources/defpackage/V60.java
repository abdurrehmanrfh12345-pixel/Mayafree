package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class V60 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ C2663Zp1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V60(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, Context context, C2663Zp1 c2663Zp1) {
        super(0);
        this.P = as;
        this.R = interfaceC1367Nd1;
        this.S = context;
        this.Q = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                this.R.setValue(Boolean.FALSE);
                KX2.d(this.P, null, 0, new U60(this.S, this.Q, null), 3);
                return C0589Fq2.a;
            default:
                AbstractC7074rR2.m((AS) this.P, this.R, this.S, this.Q);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V60(AS as, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd1, Context context) {
        super(0);
        this.P = as;
        this.Q = c2663Zp1;
        this.R = interfaceC1367Nd1;
        this.S = context;
    }
}
