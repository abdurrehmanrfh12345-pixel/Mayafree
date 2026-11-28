package defpackage;

/* renamed from: v91, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8001v91 implements KO1 {
    public final AbstractC4461h0 a;
    public final C0797Hq2 b;
    public final G60 c;

    public C8001v91(C0797Hq2 c0797Hq2, G60 g60, AbstractC4461h0 abstractC4461h0) {
        this.b = c0797Hq2;
        g60.getClass();
        this.c = g60;
        this.a = abstractC4461h0;
    }

    @Override // defpackage.KO1
    public final void a(Object obj, CP cp) {
        this.c.getClass();
        AbstractC8232w42.l(obj);
        throw null;
    }

    @Override // defpackage.KO1
    public final void b(Object obj, NK nk, F60 f60) {
        this.b.getClass();
        C0797Hq2.a(obj);
        this.c.getClass();
        AbstractC8232w42.l(obj);
        throw null;
    }

    @Override // defpackage.KO1
    public final boolean equals(Object obj, Object obj2) {
        C0797Hq2 c0797Hq2 = this.b;
        c0797Hq2.getClass();
        C0693Gq2 c0693Gq2 = ((AbstractC1382Nh0) obj).unknownFields;
        c0797Hq2.getClass();
        return c0693Gq2.equals(((AbstractC1382Nh0) obj2).unknownFields);
    }

    @Override // defpackage.KO1
    public final int getSerializedSize(Object obj) {
        this.b.getClass();
        C0693Gq2 c0693Gq2 = ((AbstractC1382Nh0) obj).unknownFields;
        int i = c0693Gq2.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < c0693Gq2.a; i3++) {
            int i4 = c0693Gq2.b[i3] >>> 3;
            i2 += PK.l(3, (C2573Yt) c0693Gq2.c[i3]) + PK.D(2, i4) + (PK.C(1) * 2);
        }
        c0693Gq2.d = i2;
        return i2;
    }

    @Override // defpackage.KO1
    public final int hashCode(Object obj) {
        this.b.getClass();
        return ((AbstractC1382Nh0) obj).unknownFields.hashCode();
    }

    @Override // defpackage.KO1
    public final boolean isInitialized(Object obj) {
        this.c.getClass();
        AbstractC8232w42.l(obj);
        throw null;
    }

    @Override // defpackage.KO1
    public final void makeImmutable(Object obj) {
        this.b.getClass();
        C0797Hq2.b(obj);
        this.c.getClass();
        AbstractC8232w42.l(obj);
        throw null;
    }

    @Override // defpackage.KO1
    public final void mergeFrom(Object obj, Object obj2) {
        OO1.B(this.b, obj, obj2);
    }

    @Override // defpackage.KO1
    public final AbstractC1382Nh0 newInstance() {
        AbstractC4461h0 abstractC4461h0 = this.a;
        return abstractC4461h0 instanceof AbstractC1382Nh0 ? ((AbstractC1382Nh0) abstractC4461h0).l() : ((AbstractC1175Lh0) ((AbstractC1382Nh0) abstractC4461h0).f(5)).b();
    }
}
