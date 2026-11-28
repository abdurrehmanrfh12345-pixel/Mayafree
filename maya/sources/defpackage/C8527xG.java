package defpackage;

/* renamed from: xG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8527xG extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1854Rv0 O;
    public final /* synthetic */ float P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ float T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8527xG(C1854Rv0 c1854Rv0, float f, float f2, boolean z, boolean z2, float f3, int i, int i2) {
        super(2);
        this.O = c1854Rv0;
        this.P = f;
        this.Q = f2;
        this.R = z;
        this.S = z2;
        this.T = f3;
        this.U = i;
        this.V = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.U | 1);
        boolean z = this.S;
        float f = this.T;
        FG.c(this.O, this.P, this.Q, this.R, z, f, (TO) obj, h, this.V);
        return C0589Fq2.a;
    }
}
