package defpackage;

/* renamed from: Yr2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2568Yr2 implements InterfaceC5079jT {
    public final C2568Yr2 N;
    public final C4838iV O;

    public C2568Yr2(C2568Yr2 c2568Yr2, C4838iV c4838iV) {
        this.N = c2568Yr2;
        this.O = c4838iV;
    }

    @Override // defpackage.InterfaceC5580lT
    public final Object D(Object obj, InterfaceC0959Jf0 interfaceC0959Jf0) {
        return interfaceC0959Jf0.j(obj, this);
    }

    @Override // defpackage.InterfaceC5580lT
    public final InterfaceC5580lT I(InterfaceC5580lT interfaceC5580lT) {
        return AbstractC6588pV.c(this, interfaceC5580lT);
    }

    @Override // defpackage.InterfaceC5580lT
    public final InterfaceC5079jT P(InterfaceC5330kT interfaceC5330kT) {
        return AbstractC7204ry0.b(this, interfaceC5330kT);
    }

    public final void a(FU fu) {
        if (this.O == fu) {
            throw new IllegalStateException("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.".toString());
        }
        C2568Yr2 c2568Yr2 = this.N;
        if (c2568Yr2 != null) {
            c2568Yr2.a(fu);
        }
    }

    @Override // defpackage.InterfaceC5580lT
    public final InterfaceC5580lT f0(InterfaceC5330kT interfaceC5330kT) {
        return AbstractC7204ry0.d(this, interfaceC5330kT);
    }

    @Override // defpackage.InterfaceC5079jT
    public final InterfaceC5330kT getKey() {
        return UG.c0;
    }
}
