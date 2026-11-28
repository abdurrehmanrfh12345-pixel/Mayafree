package defpackage;

/* renamed from: El1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0464El1 extends AbstractC0112Bb1 implements ED0 {
    public InterfaceC0543Ff0 a0;
    public long b0;

    @Override // defpackage.AbstractC0112Bb1
    public final boolean F0() {
        return true;
    }

    @Override // defpackage.ED0
    public final void t(long j) {
        if (C0411Dy0.a(this.b0, j)) {
            return;
        }
        this.a0.l(new C0411Dy0(j));
        this.b0 = j;
    }
}
