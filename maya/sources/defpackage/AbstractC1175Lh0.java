package defpackage;

/* renamed from: Lh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1175Lh0 implements Cloneable {
    public final AbstractC1382Nh0 N;
    public AbstractC1382Nh0 O;

    public AbstractC1175Lh0(AbstractC1382Nh0 abstractC1382Nh0) {
        this.N = abstractC1382Nh0;
        if (abstractC1382Nh0.j()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.O = abstractC1382Nh0.l();
    }

    public final AbstractC1382Nh0 a() {
        AbstractC1382Nh0 b = b();
        b.getClass();
        if (AbstractC1382Nh0.i(b, true)) {
            return b;
        }
        throw new C0277Cq2();
    }

    public final AbstractC1382Nh0 b() {
        if (!this.O.j()) {
            return this.O;
        }
        AbstractC1382Nh0 abstractC1382Nh0 = this.O;
        abstractC1382Nh0.getClass();
        MD1 md1 = MD1.c;
        md1.getClass();
        md1.a(abstractC1382Nh0.getClass()).makeImmutable(abstractC1382Nh0);
        abstractC1382Nh0.k();
        return this.O;
    }

    public final void c() {
        if (this.O.j()) {
            return;
        }
        AbstractC1382Nh0 l = this.N.l();
        AbstractC1382Nh0 abstractC1382Nh0 = this.O;
        MD1 md1 = MD1.c;
        md1.getClass();
        md1.a(l.getClass()).mergeFrom(l, abstractC1382Nh0);
        this.O = l;
    }

    public final Object clone() {
        AbstractC1175Lh0 abstractC1175Lh0 = (AbstractC1175Lh0) this.N.f(5);
        abstractC1175Lh0.O = b();
        return abstractC1175Lh0;
    }
}
