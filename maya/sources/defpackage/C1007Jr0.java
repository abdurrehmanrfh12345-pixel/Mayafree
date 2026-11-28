package defpackage;

import android.content.Context;

/* renamed from: Jr0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1007Jr0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ Context Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1007Jr0(AS as, Context context, int i) {
        super(0);
        this.O = i;
        this.P = as;
        this.Q = context;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                KX2.d(this.P, null, 0, new C0903Ir0(this.Q, null), 3);
                return C0589Fq2.a;
            case 1:
                KX2.d(this.P, null, 0, new C0405Dw2(this.Q, null), 3);
                return C0589Fq2.a;
            case 2:
                KX2.d(this.P, null, 0, new C0509Ew2(this.Q, null), 3);
                return C0589Fq2.a;
            case 3:
                KX2.d(this.P, null, 0, new C0717Gw2(this.Q, null), 3);
                return C0589Fq2.a;
            default:
                KX2.d(this.P, null, 0, new C0821Hw2(this.Q, null), 3);
                return C0589Fq2.a;
        }
    }
}
