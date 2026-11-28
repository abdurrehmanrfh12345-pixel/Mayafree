package defpackage;

/* renamed from: rt2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7186rt2 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C7436st2 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7186rt2(C7436st2 c7436st2, int i) {
        super(1);
        this.O = i;
        this.P = c7436st2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                C7436st2 c7436st2 = this.P;
                c7436st2.d = true;
                c7436st2.f.a();
                return C0589Fq2.a;
            default:
                InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
                C7436st2 c7436st22 = this.P;
                C3144bk0 c3144bk0 = c7436st22.b;
                float f = c7436st22.k;
                float f2 = c7436st22.l;
                C4526hF2 F = interfaceC2712a10.F();
                long C = F.C();
                F.t().o();
                try {
                    ((CP) F.O).C(f, f2, 0L);
                    c3144bk0.a(interfaceC2712a10);
                    AbstractC5894mj.r(F, C);
                    return C0589Fq2.a;
                } catch (Throwable th) {
                    AbstractC5894mj.r(F, C);
                    throw th;
                }
        }
    }
}
