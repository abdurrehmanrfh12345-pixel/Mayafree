package defpackage;

/* renamed from: ad0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2865ad0 extends AbstractC0112Bb1 implements ZO, InterfaceC4390gi1 {
    public C5525lF0 a0;
    public boolean b0;

    @Override // defpackage.AbstractC0112Bb1
    public final boolean F0() {
        return false;
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void K0() {
        C5525lF0 c5525lF0 = this.a0;
        if (c5525lF0 != null) {
            c5525lF0.c();
        }
        this.a0 = null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, UG1] */
    @Override // defpackage.InterfaceC4390gi1
    public final void M() {
        ?? obj = new Object();
        BO2.a(this, new B80(2, obj, this));
        C5525lF0 c5525lF0 = (C5525lF0) obj.N;
        if (this.b0) {
            C5525lF0 c5525lF02 = this.a0;
            if (c5525lF02 != null) {
                c5525lF02.c();
            }
            if (c5525lF0 != null) {
                c5525lF0.b();
            } else {
                c5525lF0 = null;
            }
            this.a0 = c5525lF0;
        }
    }
}
