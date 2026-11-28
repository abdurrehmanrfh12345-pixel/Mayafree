package defpackage;

/* renamed from: Fb1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC0528Fb1 extends InterfaceC0736Hb1, InterfaceC8341wW {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [wW, Fb1] */
    @Override // defpackage.InterfaceC0736Hb1
    default Object f(QD1 qd1) {
        XO xo;
        AbstractC0112Bb1 abstractC0112Bb1 = ((AbstractC0112Bb1) this).N;
        boolean z = abstractC0112Bb1.Z;
        if (!z) {
            EX2.d("ModifierLocal accessed from an unattached node");
            throw null;
        }
        if (!z) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1.R;
        UD0 g = AbstractC4793iJ2.g(this);
        while (g != null) {
            if ((((AbstractC0112Bb1) g.j0.f).Q & 32) != 0) {
                while (abstractC0112Bb12 != null) {
                    if ((abstractC0112Bb12.P & 32) != 0) {
                        AbstractC9091zW abstractC9091zW = abstractC0112Bb12;
                        ?? r4 = 0;
                        while (abstractC9091zW != 0) {
                            if (abstractC9091zW instanceof InterfaceC0528Fb1) {
                                InterfaceC0528Fb1 interfaceC0528Fb1 = (InterfaceC0528Fb1) abstractC9091zW;
                                if (interfaceC0528Fb1.k().j(qd1)) {
                                    return interfaceC0528Fb1.k().l(qd1);
                                }
                            } else if ((abstractC9091zW.P & 32) != 0 && (abstractC9091zW instanceof AbstractC9091zW)) {
                                AbstractC0112Bb1 abstractC0112Bb13 = abstractC9091zW.b0;
                                int i = 0;
                                abstractC9091zW = abstractC9091zW;
                                r4 = r4;
                                while (abstractC0112Bb13 != null) {
                                    if ((abstractC0112Bb13.P & 32) != 0) {
                                        i++;
                                        r4 = r4;
                                        if (i == 1) {
                                            abstractC9091zW = abstractC0112Bb13;
                                        } else {
                                            if (r4 == 0) {
                                                r4 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                            }
                                            if (abstractC9091zW != 0) {
                                                r4.c(abstractC9091zW);
                                                abstractC9091zW = 0;
                                            }
                                            r4.c(abstractC0112Bb13);
                                        }
                                    }
                                    abstractC0112Bb13 = abstractC0112Bb13.S;
                                    abstractC9091zW = abstractC9091zW;
                                    r4 = r4;
                                }
                                if (i == 1) {
                                }
                            }
                            abstractC9091zW = AbstractC4793iJ2.b(r4);
                        }
                    }
                    abstractC0112Bb12 = abstractC0112Bb12.R;
                }
            }
            g = g.s();
            abstractC0112Bb12 = (g == null || (xo = g.j0) == null) ? null : (C8630xf2) xo.e;
        }
        return qd1.a.a();
    }

    default AbstractC6793qJ2 k() {
        return J30.b;
    }
}
