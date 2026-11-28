package defpackage;

/* renamed from: ip0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C4918ip0 implements InterfaceC4856iZ1 {
    public final C8374we0 N;
    public boolean O;
    public final /* synthetic */ C2872af P;

    public C4918ip0(C2872af c2872af) {
        this.P = c2872af;
        this.N = new C8374we0(((InterfaceC5183jt) c2872af.e).f());
    }

    @Override // defpackage.InterfaceC4856iZ1, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.O) {
            return;
        }
        this.O = true;
        ((InterfaceC5183jt) this.P.e).j0("0\r\n\r\n");
        C2872af c2872af = this.P;
        C8374we0 c8374we0 = this.N;
        c2872af.getClass();
        C3655dm2 c3655dm2 = c8374we0.e;
        c8374we0.e = C3655dm2.d;
        c3655dm2.a();
        c3655dm2.b();
        this.P.a = 3;
    }

    @Override // defpackage.InterfaceC4856iZ1
    public final C3655dm2 f() {
        return this.N;
    }

    @Override // defpackage.InterfaceC4856iZ1, java.io.Flushable
    public final synchronized void flush() {
        if (this.O) {
            return;
        }
        ((InterfaceC5183jt) this.P.e).flush();
    }

    @Override // defpackage.InterfaceC4856iZ1
    public final void j(C1945Ss c1945Ss, long j) {
        if (!(!this.O)) {
            throw new IllegalStateException("closed".toString());
        }
        if (j == 0) {
            return;
        }
        C2872af c2872af = this.P;
        ((InterfaceC5183jt) c2872af.e).n(j);
        InterfaceC5183jt interfaceC5183jt = (InterfaceC5183jt) c2872af.e;
        interfaceC5183jt.j0("\r\n");
        interfaceC5183jt.j(c1945Ss, j);
        interfaceC5183jt.j0("\r\n");
    }
}
