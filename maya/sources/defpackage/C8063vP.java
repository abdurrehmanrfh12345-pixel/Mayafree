package defpackage;

/* renamed from: vP, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8063vP extends C4181ft {
    public final int Z;

    public C8063vP(int i, int i2, InterfaceC0543Ff0 interfaceC0543Ff0) {
        super(i, interfaceC0543Ff0);
        this.Z = i2;
        if (i2 != 1) {
            if (i < 1) {
                throw new IllegalArgumentException(AbstractC5894mj.i("Buffered channel capacity must be at least 1, but ", i, " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + AbstractC5784mH1.a(C4181ft.class).b() + " instead").toString());
        }
    }

    @Override // defpackage.C4181ft
    public final boolean A() {
        return this.Z == 2;
    }

    public final Object M(Object obj, boolean z) {
        AC ac;
        InterfaceC0543Ff0 interfaceC0543Ff0;
        TL a;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (this.Z == 3) {
            Object o = super.o(obj);
            if ((!(o instanceof C8761yC)) || (o instanceof C8511xC)) {
                return o;
            }
            if (!z || (interfaceC0543Ff0 = this.O) == null || (a = UO2.a(interfaceC0543Ff0, obj, null)) == null) {
                return c0589Fq2;
            }
            throw a;
        }
        InterfaceC8118vc2 interfaceC8118vc2 = AbstractC4683ht.d;
        AC ac2 = (AC) C4181ft.U.get(this);
        while (true) {
            long andIncrement = C4181ft.Q.getAndIncrement(this);
            long j = andIncrement & 1152921504606846975L;
            boolean y = y(andIncrement, false);
            int i = AbstractC4683ht.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (ac2.P != j3) {
                AC c = C4181ft.c(this, j3, ac2);
                if (c != null) {
                    ac = c;
                } else if (y) {
                    return new C8511xC(v());
                }
            } else {
                ac = ac2;
            }
            int e = C4181ft.e(this, ac, i2, obj, j, interfaceC8118vc2, y);
            if (e == 0) {
                ac.a();
                return c0589Fq2;
            }
            if (e == 1) {
                return c0589Fq2;
            }
            if (e == 2) {
                if (y) {
                    ac.i();
                    return new C8511xC(v());
                }
                InterfaceC2388Wy2 interfaceC2388Wy2 = interfaceC8118vc2 instanceof InterfaceC2388Wy2 ? (InterfaceC2388Wy2) interfaceC8118vc2 : null;
                if (interfaceC2388Wy2 != null) {
                    interfaceC2388Wy2.a(ac, i2 + i);
                }
                k((ac.P * j2) + i2);
                return c0589Fq2;
            }
            if (e == 3) {
                throw new IllegalStateException("unexpected".toString());
            }
            if (e == 4) {
                if (j < C4181ft.R.get(this)) {
                    ac.a();
                }
                return new C8511xC(v());
            }
            if (e == 5) {
                ac.a();
            }
            ac2 = ac;
        }
    }

    @Override // defpackage.C4181ft, defpackage.HT1
    public final Object a(CS cs, Object obj) {
        TL a;
        if (!(M(obj, true) instanceof C8511xC)) {
            return C0589Fq2.a;
        }
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.O;
        if (interfaceC0543Ff0 == null || (a = UO2.a(interfaceC0543Ff0, obj, null)) == null) {
            throw v();
        }
        AbstractC4817iP2.c(a, v());
        throw a;
    }

    @Override // defpackage.C4181ft, defpackage.HT1
    public final Object o(Object obj) {
        return M(obj, false);
    }
}
