package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: ge1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C4374ge1 implements InterfaceC1761Qy, InterfaceC2388Wy2 {
    public final C1865Ry N;
    public final Object O;
    public final /* synthetic */ C4625he1 P;

    public C4374ge1(C4625he1 c4625he1, C1865Ry c1865Ry, Object obj) {
        this.P = c4625he1;
        this.N = c1865Ry;
        this.O = obj;
    }

    @Override // defpackage.InterfaceC1761Qy
    public final R50 C(Throwable th) {
        return this.N.C(th);
    }

    @Override // defpackage.InterfaceC1761Qy
    public final void K(Object obj) {
        this.N.K(obj);
    }

    @Override // defpackage.InterfaceC2388Wy2
    public final void a(GR1 gr1, int i) {
        this.N.a(gr1, i);
    }

    @Override // defpackage.InterfaceC1761Qy
    public final boolean c() {
        return this.N.c();
    }

    @Override // defpackage.InterfaceC1761Qy
    public final void f(AbstractC5830mT abstractC5830mT) {
        this.N.f(abstractC5830mT);
    }

    @Override // defpackage.CS
    public final InterfaceC5580lT h() {
        return this.N.R;
    }

    @Override // defpackage.CS
    public final void k(Object obj) {
        this.N.k(obj);
    }

    @Override // defpackage.InterfaceC1761Qy
    public final boolean p(Throwable th) {
        return this.N.p(th);
    }

    @Override // defpackage.InterfaceC1761Qy
    public final R50 t(Object obj, InterfaceC0543Ff0 interfaceC0543Ff0) {
        C4625he1 c4625he1 = this.P;
        C4123fe1 c4123fe1 = new C4123fe1(c4625he1, this, 1);
        R50 H = this.N.H((C0589Fq2) obj, c4123fe1);
        if (H != null) {
            C4625he1.h.set(c4625he1, this.O);
        }
        return H;
    }

    @Override // defpackage.InterfaceC1761Qy
    public final void v(Object obj, InterfaceC0543Ff0 interfaceC0543Ff0) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C4625he1.h;
        Object obj2 = this.O;
        C4625he1 c4625he1 = this.P;
        atomicReferenceFieldUpdater.set(c4625he1, obj2);
        this.N.v(c0589Fq2, new C4123fe1(c4625he1, this, 0));
    }
}
