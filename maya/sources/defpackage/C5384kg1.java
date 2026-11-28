package defpackage;

/* renamed from: kg1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5384kg1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ float O;
    public final /* synthetic */ float P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ long S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5384kg1(float f, float f2, float f3, long j, long j2) {
        super(1);
        this.O = f;
        this.P = f2;
        this.Q = f3;
        this.R = j;
        this.S = j2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
        float f = this.O;
        long a = AbstractC7583tU.a(interfaceC2712a10.B(f), interfaceC2712a10.B(f));
        float B = interfaceC2712a10.B(this.P);
        float max = Math.max(interfaceC2712a10.B(this.Q), 0.1f);
        PN2.a(interfaceC2712a10, HO2.a(B, B), a, this.R, max);
        float f2 = -B;
        PN2.a(interfaceC2712a10, HO2.a(f2, f2), a, this.S, max);
        return C0589Fq2.a;
    }
}
