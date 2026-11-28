package defpackage;

/* renamed from: Fq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0586Fq extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ AbstractC1321Ms P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ float S;
    public final /* synthetic */ long T;
    public final /* synthetic */ long U;
    public final /* synthetic */ C2500Ya2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0586Fq(boolean z, AbstractC1321Ms abstractC1321Ms, long j, float f, float f2, long j2, long j3, C2500Ya2 c2500Ya2) {
        super(1);
        this.O = z;
        this.P = abstractC1321Ms;
        this.Q = j;
        this.R = f;
        this.S = f2;
        this.T = j2;
        this.U = j3;
        this.V = c2500Ya2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        long j;
        WD0 wd0 = (WD0) obj;
        wd0.b();
        if (this.O) {
            InterfaceC2712a10.o0(wd0, this.P, 0L, 0L, this.Q, 0.0f, null, 246);
        } else {
            long j2 = this.Q;
            float b = AbstractC4579hT.b(j2);
            float f = this.R;
            if (b < f) {
                float f2 = this.S;
                C3954ez c3954ez = wd0.N;
                float d = C5716m02.d(c3954ez.d());
                float f3 = this.S;
                float f4 = d - f3;
                float b2 = C5716m02.b(c3954ez.d()) - f3;
                AbstractC1321Ms abstractC1321Ms = this.P;
                long j3 = this.Q;
                C4526hF2 c4526hF2 = c3954ez.O;
                long C = c4526hF2.C();
                c4526hF2.t().o();
                try {
                    ((CP) c4526hF2.O).p(f2, f2, f4, b2, 0);
                    try {
                        InterfaceC2712a10.o0(wd0, abstractC1321Ms, 0L, 0L, j3, 0.0f, null, 246);
                        AbstractC5894mj.r(c4526hF2, C);
                    } catch (Throwable th) {
                        th = th;
                        j = C;
                        AbstractC5894mj.r(c4526hF2, j);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = C;
                }
            } else {
                InterfaceC2712a10.o0(wd0, this.P, this.T, this.U, BX2.f(f, j2), 0.0f, this.V, 208);
            }
        }
        return C0589Fq2.a;
    }
}
