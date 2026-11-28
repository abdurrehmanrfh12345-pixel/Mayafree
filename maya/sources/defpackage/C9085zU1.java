package defpackage;

/* renamed from: zU1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9085zU1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ C1569Pc O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ float R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9085zU1(C1569Pc c1569Pc, boolean z, long j, float f) {
        super(1);
        this.O = c1569Pc;
        this.P = z;
        this.Q = j;
        this.R = f;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        WD0 wd0 = (WD0) obj;
        wd0.b();
        float floatValue = ((Number) this.O.d()).floatValue();
        if (floatValue > 0.0f && this.P) {
            long b = ZK.b(floatValue * 0.24f, this.Q);
            float f = this.R;
            InterfaceC2712a10.a0(wd0, b, 0L, 0L, AbstractC7583tU.a(f, f), null, 246);
        }
        return C0589Fq2.a;
    }
}
