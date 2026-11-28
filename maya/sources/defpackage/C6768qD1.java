package defpackage;

/* renamed from: qD1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6768qD1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ long O;
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6768qD1(int i, long j) {
        super(1);
        this.O = j;
        this.P = i;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
        float min = Math.min(interfaceC2712a10.B(AbstractC6018nD1.d), C5716m02.b(interfaceC2712a10.d()));
        float b = (C5716m02.b(interfaceC2712a10.d()) - min) / 2;
        boolean g = AbstractC1417Nq.g(this.P, 1);
        long j = this.O;
        if (g) {
            float f = min / 2.0f;
            interfaceC2712a10.D(j, f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : HO2.a((C5716m02.d(interfaceC2712a10.d()) - f) - b, C5716m02.b(interfaceC2712a10.d()) / 2.0f), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
        } else {
            InterfaceC2712a10.b0(interfaceC2712a10, j, HO2.a((C5716m02.d(interfaceC2712a10.d()) - min) - b, (C5716m02.b(interfaceC2712a10.d()) - min) / 2.0f), KZ2.a(min, min), 0.0f, null, 120);
        }
        return C0589Fq2.a;
    }
}
