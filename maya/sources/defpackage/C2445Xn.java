package defpackage;

/* renamed from: Xn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2445Xn extends AbstractC6793qJ2 {
    public InterfaceC0632Gb1 b;

    @Override // defpackage.AbstractC6793qJ2
    public final boolean j(QD1 qd1) {
        return qd1 == this.b.getKey();
    }

    @Override // defpackage.AbstractC6793qJ2
    public final Object l(QD1 qd1) {
        if (qd1 == this.b.getKey()) {
            return this.b.getValue();
        }
        EX2.e("Check failed.");
        throw null;
    }
}
