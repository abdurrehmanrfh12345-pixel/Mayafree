package defpackage;

/* renamed from: yM2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8804yM2 implements Cloneable, NN2 {
    public final IM2 N;
    public IM2 O;

    public AbstractC8804yM2(IM2 im2) {
        this.N = im2;
        if (im2.k()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.O = (IM2) im2.m(4, null);
    }

    @Override // defpackage.NN2
    public final boolean a() {
        return IM2.j(this.O, false);
    }

    public final void b(IM2 im2) {
        if (this.N.equals(im2)) {
            return;
        }
        if (!this.O.k()) {
            g();
        }
        IM2 im22 = this.O;
        C3809eO2.c.a(im22.getClass()).d(im22, im2);
    }

    public final IM2 c() {
        IM2 d = d();
        if (IM2.j(d, true)) {
            return d;
        }
        throw new C5066jP2();
    }

    public final Object clone() {
        AbstractC8804yM2 abstractC8804yM2 = (AbstractC8804yM2) this.N.m(5, null);
        abstractC8804yM2.O = d();
        return abstractC8804yM2;
    }

    public IM2 d() {
        if (!this.O.k()) {
            return this.O;
        }
        IM2 im2 = this.O;
        im2.getClass();
        C3809eO2.c.a(im2.getClass()).a(im2);
        im2.g();
        return this.O;
    }

    public /* bridge */ AbstractC4299gL2 e() {
        return d();
    }

    public final void f() {
        if (this.O.k()) {
            return;
        }
        g();
    }

    public void g() {
        IM2 im2 = (IM2) this.N.m(4, null);
        C3809eO2.c.a(im2.getClass()).d(im2, this.O);
        this.O = im2;
    }
}
