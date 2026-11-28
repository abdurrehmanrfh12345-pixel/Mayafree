package defpackage;

/* loaded from: classes.dex */
public final class SU0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ RG1 O;
    public final /* synthetic */ float P;
    public final /* synthetic */ InterfaceC7329sT Q;
    public final /* synthetic */ C5218k10 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SU0(RG1 rg1, float f, InterfaceC7329sT interfaceC7329sT, C5218k10 c5218k10) {
        super(2);
        this.O = rg1;
        this.P = f;
        this.Q = interfaceC7329sT;
        this.R = c5218k10;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        OA1 oa1 = (OA1) obj;
        float floatValue = ((Number) obj2).floatValue();
        RG1 rg1 = this.O;
        float f = rg1.N + floatValue;
        rg1.N = f;
        if (f > this.P) {
            oa1.a();
            rg1.N = Float.NEGATIVE_INFINITY;
            KX2.d(this.Q, null, 0, new RU0(this.R, null), 3);
        }
        return C0589Fq2.a;
    }
}
