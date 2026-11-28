package defpackage;

import java.util.concurrent.Executor;

/* renamed from: xQ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8567xQ implements InterfaceC3888ei1 {
    public static final C8567xQ O = new C8567xQ(null);
    public final C5196jw0 N;

    public C8567xQ(C0982Jl c0982Jl) {
        this.N = OJ2.f(c0982Jl);
    }

    @Override // defpackage.InterfaceC3888ei1
    public final InterfaceFutureC8790yJ0 b() {
        return this.N;
    }

    @Override // defpackage.InterfaceC3888ei1
    public final void c(Executor executor, InterfaceC3638di1 interfaceC3638di1) {
        this.N.a(new D7(18, this, interfaceC3638di1), executor);
    }

    @Override // defpackage.InterfaceC3888ei1
    public final void d(InterfaceC3638di1 interfaceC3638di1) {
    }
}
