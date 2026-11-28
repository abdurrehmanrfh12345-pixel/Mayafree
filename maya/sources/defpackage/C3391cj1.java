package defpackage;

/* renamed from: cj1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3391cj1 implements InterfaceC1657Py {
    public final AbstractC2219Vi1 N;
    public final /* synthetic */ C3642dj1 O;

    public C3391cj1(C3642dj1 c3642dj1, AbstractC2219Vi1 abstractC2219Vi1) {
        this.O = c3642dj1;
        this.N = abstractC2219Vi1;
    }

    @Override // defpackage.InterfaceC1657Py
    public final void cancel() {
        C3642dj1 c3642dj1 = this.O;
        C3886ei c3886ei = c3642dj1.b;
        AbstractC2219Vi1 abstractC2219Vi1 = this.N;
        c3886ei.remove(abstractC2219Vi1);
        if (TX2.b(c3642dj1.c, abstractC2219Vi1)) {
            abstractC2219Vi1.getClass();
            c3642dj1.c = null;
        }
        abstractC2219Vi1.b.remove(this);
        InterfaceC0439Ef0 interfaceC0439Ef0 = abstractC2219Vi1.c;
        if (interfaceC0439Ef0 != null) {
            interfaceC0439Ef0.a();
        }
        abstractC2219Vi1.c = null;
    }
}
