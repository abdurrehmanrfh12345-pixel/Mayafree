package defpackage;

/* renamed from: qG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6778qG extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ WW O;
    public final /* synthetic */ InterfaceC5424kq1 P;
    public final /* synthetic */ AbstractC1321Ms Q;
    public final /* synthetic */ WW R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ float T;
    public final /* synthetic */ float U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6778qG(WW ww, C0526Fb c0526Fb, OI0 oi0, WW ww2, boolean z, float f, float f2) {
        super(1);
        this.O = ww;
        this.P = c0526Fb;
        this.Q = oi0;
        this.R = ww2;
        this.S = z;
        this.T = f;
        this.U = f2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
        WW ww = this.O;
        if (ww != null) {
            JZ2.e(interfaceC2712a10, ww);
        }
        InterfaceC2712a10.j(interfaceC2712a10, this.P, this.Q, 0.0f, null, 60);
        WW ww2 = this.R;
        if (ww2 != null) {
            JZ2.e(interfaceC2712a10, ww2);
        }
        if (this.S) {
            float f = this.T;
            float f2 = f / 2.0f;
            long j = AbstractC2772aG.a;
            float f3 = -f2;
            long a = HO2.a(f3, f3);
            long a2 = KZ2.a(C5716m02.d(interfaceC2712a10.d()) + f, C5716m02.b(interfaceC2712a10.d()) + f);
            float f4 = this.U + f2;
            InterfaceC2712a10.a0(interfaceC2712a10, j, a, a2, AbstractC7583tU.a(f4, f4), new C2500Ya2(this.T, 0.0f, 0, 0, null, 30), 224);
        }
        return C0589Fq2.a;
    }
}
