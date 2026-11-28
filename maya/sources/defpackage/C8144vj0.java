package defpackage;

import java.util.List;

/* renamed from: vj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8144vj0 extends C1263Md1 {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C8144vj0(int i, Z42 z42) {
        super(i, z42, null, r2);
        InterfaceC0543Ff0 interfaceC0543Ff0;
        synchronized (AbstractC2731a52.b) {
            List list = AbstractC2731a52.h;
            interfaceC0543Ff0 = (InterfaceC0543Ff0) SK.i0(list);
            interfaceC0543Ff0 = interfaceC0543Ff0 == null ? new C1457Oa(15, list) : interfaceC0543Ff0;
        }
    }

    @Override // defpackage.C1263Md1
    public final C1263Md1 B(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02) {
        return (C1263Md1) ((V42) AbstractC2731a52.f(new C3683du(13, new C7894uj0(interfaceC0543Ff0, interfaceC0543Ff02, 0))));
    }

    @Override // defpackage.C1263Md1, defpackage.V42
    public final void c() {
        synchronized (AbstractC2731a52.b) {
            int i = this.d;
            if (i >= 0) {
                AbstractC2731a52.u(i);
                this.d = -1;
            }
        }
    }

    @Override // defpackage.C1263Md1, defpackage.V42
    public final void k() {
        AbstractC6067nP2.d();
        throw null;
    }

    @Override // defpackage.C1263Md1, defpackage.V42
    public final void l() {
        AbstractC6067nP2.d();
        throw null;
    }

    @Override // defpackage.C1263Md1, defpackage.V42
    public final void m() {
        AbstractC2731a52.a();
    }

    @Override // defpackage.C1263Md1, defpackage.V42
    public final V42 t(InterfaceC0543Ff0 interfaceC0543Ff0) {
        return (V42) AbstractC2731a52.f(new C3683du(13, new C3683du(6, interfaceC0543Ff0)));
    }

    @Override // defpackage.C1263Md1
    public final AbstractC5216k03 v() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot".toString());
    }
}
