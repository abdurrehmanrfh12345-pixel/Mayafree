package defpackage;

/* renamed from: rD1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7017rD1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ float P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ long S;
    public final /* synthetic */ InterfaceC0543Ff0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7017rD1(int i, float f, InterfaceC0439Ef0 interfaceC0439Ef0, long j, long j2, InterfaceC0543Ff0 interfaceC0543Ff0) {
        super(1);
        this.O = i;
        this.P = f;
        this.Q = interfaceC0439Ef0;
        this.R = j;
        this.S = j2;
        this.T = interfaceC0543Ff0;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
        float b = C5716m02.b(interfaceC2712a10.d());
        boolean g = AbstractC1417Nq.g(this.O, 0);
        float f = this.P;
        if (!g && C5716m02.b(interfaceC2712a10.d()) <= C5716m02.d(interfaceC2712a10.d())) {
            f += interfaceC2712a10.B0(b);
        }
        float B0 = f / interfaceC2712a10.B0(C5716m02.d(interfaceC2712a10.d()));
        float floatValue = ((Number) this.Q.a()).floatValue();
        float min = Math.min(floatValue, B0) + floatValue;
        if (min <= 1.0f) {
            AbstractC7517tD1.c(interfaceC2712a10, min, 1.0f, this.R, b, this.O);
        }
        AbstractC7517tD1.c(interfaceC2712a10, 0.0f, floatValue, this.S, b, this.O);
        this.T.l(interfaceC2712a10);
        return C0589Fq2.a;
    }
}
