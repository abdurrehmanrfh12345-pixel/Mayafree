package defpackage;

import android.hardware.camera2.TotalCaptureResult;

/* renamed from: Ew, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0506Ew implements InterfaceC1337Mw {
    public final C6446ow a;
    public final C8893yj b;
    public final int c;
    public boolean d = false;

    public C0506Ew(C6446ow c6446ow, int i, C8893yj c8893yj) {
        this.a = c6446ow;
        this.c = i;
        this.b = c8893yj;
    }

    @Override // defpackage.InterfaceC1337Mw
    public final boolean a() {
        return this.c == 0;
    }

    @Override // defpackage.InterfaceC1337Mw
    public final InterfaceFutureC8790yJ0 b(TotalCaptureResult totalCaptureResult) {
        if (!C1753Qw.b(this.c, totalCaptureResult)) {
            return OJ2.f(Boolean.FALSE);
        }
        this.d = true;
        C2414Xf0 b = C2414Xf0.b(AbstractC4853iY2.b(new N2(this, 6)));
        C0574Fn c0574Fn = new C0574Fn(1);
        ExecutorC5600lY k = AbstractC7102rY2.k();
        b.getClass();
        return OJ2.j(b, new C0123Be0(c0574Fn, 1), k);
    }

    @Override // defpackage.InterfaceC1337Mw
    public final void c() {
        if (this.d) {
            this.a.T.a(false, true);
            this.b.b = false;
        }
    }
}
