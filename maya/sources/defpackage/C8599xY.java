package defpackage;

/* renamed from: xY, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8599xY implements II1 {
    public final InterfaceC0543Ff0 N;
    public InterfaceC8849yY O;

    public C8599xY(InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.N = interfaceC0543Ff0;
    }

    @Override // defpackage.II1
    public final void b() {
        this.O = (InterfaceC8849yY) this.N.l(AbstractC6793qJ2.a);
    }

    @Override // defpackage.II1
    public final void c() {
    }

    @Override // defpackage.II1
    public final void d() {
        InterfaceC8849yY interfaceC8849yY = this.O;
        if (interfaceC8849yY != null) {
            interfaceC8849yY.a();
        }
        this.O = null;
    }
}
