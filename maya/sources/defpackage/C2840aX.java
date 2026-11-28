package defpackage;

/* renamed from: aX, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2840aX extends T92 implements J92 {
    public final InterfaceC0439Ef0 O;
    public final InterfaceC4486h52 P;
    public YW Q = new YW();

    public C2840aX(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC4486h52 interfaceC4486h52) {
        this.O = interfaceC0439Ef0;
        this.P = interfaceC4486h52;
    }

    @Override // defpackage.S92
    public final V92 d() {
        return this.Q;
    }

    @Override // defpackage.S92
    public final void f(V92 v92) {
        this.Q = (YW) v92;
    }

    @Override // defpackage.J92
    public final Object getValue() {
        InterfaceC0543Ff0 f = AbstractC2731a52.k().f();
        if (f != null) {
            f.l(this);
        }
        V42 k = AbstractC2731a52.k();
        return h((YW) AbstractC2731a52.j(this.Q, k), k, true, this.O).f;
    }

    /* JADX WARN: Finally extract failed */
    public final YW h(YW yw, V42 v42, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0) {
        int i;
        InterfaceC4486h52 interfaceC4486h52;
        int i2;
        YW yw2 = yw;
        if (yw2.c(this, v42)) {
            if (z) {
                C2199Vd1 d = AbstractC6217o03.d();
                int i3 = d.P;
                if (i3 > 0) {
                    Object[] objArr = d.N;
                    int i4 = 0;
                    do {
                        ((SO) objArr[i4]).b();
                        i4++;
                    } while (i4 < i3);
                }
                try {
                    C8871yd1 c8871yd1 = yw2.e;
                    C0556Fi1 c0556Fi1 = AbstractC4737i52.a;
                    C0203By0 c0203By0 = (C0203By0) c0556Fi1.g();
                    if (c0203By0 == null) {
                        c0203By0 = new C0203By0(0);
                        c0556Fi1.x(c0203By0);
                    }
                    int i5 = c0203By0.a;
                    Object[] objArr2 = c8871yd1.b;
                    int[] iArr = c8871yd1.c;
                    long[] jArr = c8871yd1.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i6 = 0;
                        while (true) {
                            long j = jArr[i6];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i7 = 8;
                                int i8 = 8 - ((~(i6 - length)) >>> 31);
                                int i9 = 0;
                                while (i9 < i8) {
                                    if ((j & 255) < 128) {
                                        int i10 = (i6 << 3) + i9;
                                        S92 s92 = (S92) objArr2[i10];
                                        c0203By0.a = i5 + iArr[i10];
                                        InterfaceC0543Ff0 f = v42.f();
                                        if (f != null) {
                                            f.l(s92);
                                        }
                                        i2 = 8;
                                    } else {
                                        i2 = i7;
                                    }
                                    j >>= i2;
                                    i9++;
                                    i7 = i2;
                                }
                                if (i8 != i7) {
                                    break;
                                }
                            }
                            if (i6 == length) {
                                break;
                            }
                            i6++;
                        }
                    }
                    c0203By0.a = i5;
                    int i11 = d.P;
                    if (i11 > 0) {
                        Object[] objArr3 = d.N;
                        int i12 = 0;
                        do {
                            ((SO) objArr3[i12]).a();
                            i12++;
                        } while (i12 < i11);
                    }
                } catch (Throwable th) {
                    int i13 = d.P;
                    if (i13 > 0) {
                        Object[] objArr4 = d.N;
                        int i14 = 0;
                        do {
                            ((SO) objArr4[i14]).a();
                            i14++;
                        } while (i14 < i13);
                    }
                    throw th;
                }
            }
            return yw2;
        }
        C8871yd1 c8871yd12 = new C8871yd1();
        C0556Fi1 c0556Fi12 = AbstractC4737i52.a;
        C0203By0 c0203By02 = (C0203By0) c0556Fi12.g();
        if (c0203By02 == null) {
            i = 0;
            c0203By02 = new C0203By0(0);
            c0556Fi12.x(c0203By02);
        } else {
            i = 0;
        }
        C0203By0 c0203By03 = c0203By02;
        int i15 = c0203By03.a;
        C2199Vd1 d2 = AbstractC6217o03.d();
        int i16 = d2.P;
        if (i16 > 0) {
            Object[] objArr5 = d2.N;
            int i17 = i;
            do {
                ((SO) objArr5[i17]).b();
                i17++;
            } while (i17 < i16);
        }
        try {
            c0203By03.a = i15 + 1;
            Object e = AbstractC4965j03.e(new ZW(this, c0203By03, c8871yd12, i15, 0), interfaceC0439Ef0);
            c0203By03.a = i15;
            int i18 = d2.P;
            if (i18 > 0) {
                Object[] objArr6 = d2.N;
                do {
                    ((SO) objArr6[i]).a();
                    i++;
                } while (i < i18);
            }
            Object obj = AbstractC2731a52.b;
            synchronized (obj) {
                try {
                    V42 k = AbstractC2731a52.k();
                    Object obj2 = yw2.f;
                    if (obj2 == YW.h || (interfaceC4486h52 = this.P) == null || !interfaceC4486h52.f(e, obj2)) {
                        YW yw3 = this.Q;
                        synchronized (obj) {
                            V92 m = AbstractC2731a52.m(yw3, this);
                            m.a(yw3);
                            m.a = k.d();
                            yw2 = (YW) m;
                            yw2.e = c8871yd12;
                            yw2.g = yw2.d(this, k);
                            yw2.f = e;
                        }
                        return yw2;
                    }
                    yw2.e = c8871yd12;
                    yw2.g = yw2.d(this, k);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            C0203By0 c0203By04 = (C0203By0) AbstractC4737i52.a.g();
            if (c0203By04 != null && c0203By04.a == 0) {
                AbstractC2731a52.k().m();
                synchronized (obj) {
                    V42 k2 = AbstractC2731a52.k();
                    yw2.c = k2.d();
                    yw2.d = k2.h();
                }
            }
            return yw2;
        } catch (Throwable th3) {
            int i19 = d2.P;
            if (i19 > 0) {
                Object[] objArr7 = d2.N;
                do {
                    ((SO) objArr7[i]).a();
                    i++;
                } while (i < i19);
            }
            throw th3;
        }
    }

    public final YW i() {
        V42 k = AbstractC2731a52.k();
        return h((YW) AbstractC2731a52.j(this.Q, k), k, false, this.O);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        YW yw = (YW) AbstractC2731a52.i(this.Q);
        sb.append(yw.c(this, AbstractC2731a52.k()) ? String.valueOf(yw.f) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}
