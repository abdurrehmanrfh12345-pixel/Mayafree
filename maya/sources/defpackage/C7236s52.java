package defpackage;

/* renamed from: s52, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7236s52 extends V92 {
    public InterfaceC6186nt1 c;
    public int d;

    public C7236s52(InterfaceC6186nt1 interfaceC6186nt1) {
        this.c = interfaceC6186nt1;
    }

    @Override // defpackage.V92
    public final void a(V92 v92) {
        C7236s52 c7236s52 = (C7236s52) v92;
        synchronized (AbstractC6067nP2.a) {
            this.c = c7236s52.c;
            this.d = c7236s52.d;
        }
    }

    @Override // defpackage.V92
    public final V92 b() {
        return new C7236s52(this.c);
    }
}
