package defpackage;

/* renamed from: oD1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6268oD1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ long O;
    public final /* synthetic */ C2500Ya2 P;
    public final /* synthetic */ J92 Q;
    public final /* synthetic */ J92 R;
    public final /* synthetic */ J92 S;
    public final /* synthetic */ J92 T;
    public final /* synthetic */ float U;
    public final /* synthetic */ long V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6268oD1(long j, C2500Ya2 c2500Ya2, C2945ax0 c2945ax0, C2945ax0 c2945ax02, C2945ax0 c2945ax03, C2945ax0 c2945ax04, float f, long j2) {
        super(1);
        this.O = j;
        this.P = c2500Ya2;
        this.Q = c2945ax0;
        this.R = c2945ax02;
        this.S = c2945ax03;
        this.T = c2945ax04;
        this.U = f;
        this.V = j2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        float f;
        InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
        AbstractC7517tD1.d(interfaceC2712a10, 0.0f, 360.0f, this.O, this.P);
        float floatValue = (((Number) this.Q.getValue()).floatValue() * 216.0f) % 360.0f;
        float floatValue2 = ((Number) this.R.getValue()).floatValue();
        J92 j92 = this.S;
        float abs = Math.abs(floatValue2 - ((Number) j92.getValue()).floatValue());
        float floatValue3 = ((Number) j92.getValue()).floatValue() + ((Number) this.T.getValue()).floatValue() + (floatValue - 90.0f);
        C2500Ya2 c2500Ya2 = this.P;
        if (AbstractC1417Nq.g(c2500Ya2.c, 0)) {
            f = 0.0f;
        } else {
            f = ((this.U / (AbstractC7517tD1.e / 2)) * 57.29578f) / 2.0f;
        }
        AbstractC7517tD1.d(interfaceC2712a10, f + floatValue3, Math.max(abs, 0.1f), this.V, c2500Ya2);
        return C0589Fq2.a;
    }
}
