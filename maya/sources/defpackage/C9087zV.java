package defpackage;

/* renamed from: zV, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9087zV extends AbstractC0112Bb1 implements Z00 {
    public final C7121rd1 a0;
    public boolean b0;
    public boolean c0;
    public boolean d0;

    public C9087zV(C7121rd1 c7121rd1) {
        this.a0 = c7121rd1;
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void I0() {
        KX2.d(E0(), null, 0, new C8837yV(this, null), 3);
    }

    @Override // defpackage.Z00
    public final void e(WD0 wd0) {
        wd0.b();
        boolean z = this.b0;
        C3954ez c3954ez = wd0.N;
        if (z) {
            InterfaceC2712a10.b0(wd0, ZK.b(0.3f, ZK.b), 0L, c3954ez.d(), 0.0f, null, 122);
        } else if (this.c0 || this.d0) {
            InterfaceC2712a10.b0(wd0, ZK.b(0.1f, ZK.b), 0L, c3954ez.d(), 0.0f, null, 122);
        }
    }
}
