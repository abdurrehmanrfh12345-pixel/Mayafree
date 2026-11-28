package defpackage;

import java.util.concurrent.CancellationException;

/* loaded from: classes2.dex */
public final class SC1 extends M implements TC1, InterfaceC5262kC {
    public final InterfaceC5262kC Q;

    public SC1(InterfaceC5580lT interfaceC5580lT, C4181ft c4181ft) {
        super(interfaceC5580lT, true);
        this.Q = c4181ft;
    }

    @Override // defpackage.C5004jA0
    public final void B(CancellationException cancellationException) {
        this.Q.g(cancellationException);
        A(cancellationException);
    }

    @Override // defpackage.HT1
    public final Object a(CS cs, Object obj) {
        return this.Q.a(cs, obj);
    }

    @Override // defpackage.HT1
    public final boolean b(Throwable th) {
        return this.Q.b(th);
    }

    @Override // defpackage.C5004jA0, defpackage.InterfaceC1974Sz0
    public final void g(CancellationException cancellationException) {
        if (c0()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new C2182Uz0(F(), null, this);
        }
        B(cancellationException);
    }

    @Override // defpackage.InterfaceC5025jF1
    public final C2928at iterator() {
        return this.Q.iterator();
    }

    @Override // defpackage.InterfaceC5025jF1
    public final Object j(CS cs) {
        return this.Q.j(cs);
    }

    @Override // defpackage.HT1
    public final void l(AC0 ac0) {
        this.Q.l(ac0);
    }

    @Override // defpackage.InterfaceC5025jF1
    public final Object n() {
        return this.Q.n();
    }

    @Override // defpackage.HT1
    public final Object o(Object obj) {
        return this.Q.o(obj);
    }

    @Override // defpackage.HT1
    public final boolean q() {
        return this.Q.q();
    }

    @Override // defpackage.InterfaceC5025jF1
    public final Object r(CS cs) {
        return this.Q.r(cs);
    }

    @Override // defpackage.M
    public final void t0(Throwable th, boolean z) {
        if (this.Q.b(th) || z) {
            return;
        }
        AbstractC5565lP0.c(this.P, th);
    }

    @Override // defpackage.M
    public final void u0(Object obj) {
        this.Q.b(null);
    }
}
