package defpackage;

/* renamed from: jE0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5020jE0 implements InterfaceC0841Ib2 {
    public final /* synthetic */ C5271kE0 a;
    public final /* synthetic */ Object b;

    public C5020jE0(C5271kE0 c5271kE0, Object obj) {
        this.a = c5271kE0;
        this.b = obj;
    }

    @Override // defpackage.InterfaceC0841Ib2
    public final void a() {
        C5271kE0 c5271kE0 = this.a;
        c5271kE0.b();
        UD0 ud0 = (UD0) c5271kE0.W.remove(this.b);
        if (ud0 != null) {
            if (c5271kE0.b0 <= 0) {
                throw new IllegalStateException("No pre-composed items to dispose".toString());
            }
            UD0 ud02 = c5271kE0.N;
            int indexOf = ud02.p().indexOf(ud0);
            int size = ud02.p().size();
            int i = c5271kE0.b0;
            if (indexOf < size - i) {
                throw new IllegalStateException("Item is not in pre-composed item range".toString());
            }
            c5271kE0.a0++;
            c5271kE0.b0 = i - 1;
            int size2 = (ud02.p().size() - c5271kE0.b0) - c5271kE0.a0;
            ud02.Y = true;
            ud02.I(indexOf, size2, 1);
            ud02.Y = false;
            c5271kE0.a(size2);
        }
    }

    @Override // defpackage.InterfaceC0841Ib2
    public final int b() {
        UD0 ud0 = (UD0) this.a.W.get(this.b);
        if (ud0 != null) {
            return ud0.n().size();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [E41] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // defpackage.InterfaceC0841Ib2
    public final void c(E41 e41) {
        XO xo;
        AbstractC0112Bb1 abstractC0112Bb1;
        EnumC2660Zo2 enumC2660Zo2;
        UD0 ud0 = (UD0) this.a.W.get(this.b);
        if (ud0 == null || (xo = ud0.j0) == null || (abstractC0112Bb1 = (AbstractC0112Bb1) xo.f) == null) {
            return;
        }
        AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1.N;
        if (!abstractC0112Bb12.Z) {
            EX2.e("visitSubtreeIf called on an unattached node");
            throw null;
        }
        C2199Vd1 c2199Vd1 = new C2199Vd1(new AbstractC0112Bb1[16]);
        AbstractC0112Bb1 abstractC0112Bb13 = abstractC0112Bb12.S;
        if (abstractC0112Bb13 == null) {
            AbstractC4793iJ2.a(c2199Vd1, abstractC0112Bb12);
        } else {
            c2199Vd1.c(abstractC0112Bb13);
        }
        while (c2199Vd1.m()) {
            AbstractC0112Bb1 abstractC0112Bb14 = (AbstractC0112Bb1) c2199Vd1.o(c2199Vd1.P - 1);
            if ((abstractC0112Bb14.Q & 262144) != 0) {
                for (AbstractC0112Bb1 abstractC0112Bb15 = abstractC0112Bb14; abstractC0112Bb15 != null; abstractC0112Bb15 = abstractC0112Bb15.S) {
                    if ((abstractC0112Bb15.P & 262144) != 0) {
                        ?? r8 = 0;
                        AbstractC9091zW abstractC9091zW = abstractC0112Bb15;
                        while (abstractC9091zW != 0) {
                            if (abstractC9091zW instanceof InterfaceC2915ap2) {
                                InterfaceC2915ap2 interfaceC2915ap2 = (InterfaceC2915ap2) abstractC9091zW;
                                boolean equals = "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode".equals(interfaceC2915ap2.q());
                                EnumC2660Zo2 enumC2660Zo22 = EnumC2660Zo2.O;
                                if (equals) {
                                    e41.l(interfaceC2915ap2);
                                    enumC2660Zo2 = enumC2660Zo22;
                                } else {
                                    enumC2660Zo2 = EnumC2660Zo2.N;
                                }
                                if (enumC2660Zo2 == EnumC2660Zo2.P) {
                                    return;
                                }
                                if (enumC2660Zo2 == enumC2660Zo22) {
                                    break;
                                }
                            } else if ((abstractC9091zW.P & 262144) != 0 && (abstractC9091zW instanceof AbstractC9091zW)) {
                                AbstractC0112Bb1 abstractC0112Bb16 = abstractC9091zW.b0;
                                int i = 0;
                                abstractC9091zW = abstractC9091zW;
                                r8 = r8;
                                while (abstractC0112Bb16 != null) {
                                    if ((abstractC0112Bb16.P & 262144) != 0) {
                                        i++;
                                        r8 = r8;
                                        if (i == 1) {
                                            abstractC9091zW = abstractC0112Bb16;
                                        } else {
                                            if (r8 == 0) {
                                                r8 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                            }
                                            if (abstractC9091zW != 0) {
                                                r8.c(abstractC9091zW);
                                                abstractC9091zW = 0;
                                            }
                                            r8.c(abstractC0112Bb16);
                                        }
                                    }
                                    abstractC0112Bb16 = abstractC0112Bb16.S;
                                    abstractC9091zW = abstractC9091zW;
                                    r8 = r8;
                                }
                                if (i == 1) {
                                }
                            }
                            abstractC9091zW = AbstractC4793iJ2.b(r8);
                        }
                    }
                }
            }
            AbstractC4793iJ2.a(c2199Vd1, abstractC0112Bb14);
        }
    }

    @Override // defpackage.InterfaceC0841Ib2
    public final void d(int i, long j) {
        C5271kE0 c5271kE0 = this.a;
        UD0 ud0 = (UD0) c5271kE0.W.get(this.b);
        if (ud0 == null || !ud0.E()) {
            return;
        }
        int size = ud0.n().size();
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException("Index (" + i + ") is out of bound of [0, " + size + ')');
        }
        if (!(!ud0.F())) {
            throw new IllegalArgumentException("Pre-measure called on node that is not placed".toString());
        }
        UD0 ud02 = c5271kE0.N;
        ud02.Y = true;
        ((C4105fa) XD0.a(ud0)).q((UD0) ud0.n().get(i), j);
        ud02.Y = false;
    }
}
