package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: Dd2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0329Dd2 extends AbstractC0112Bb1 implements PW, RA1 {
    public Object a0;
    public Object b0;
    public Object[] c0;
    public InterfaceC0959Jf0 d0;
    public F82 e0;
    public HA1 i0;
    public HA1 f0 = AbstractC8372wd2.a;
    public final C2199Vd1 g0 = new C2199Vd1(new C0017Ad2[16]);
    public final C2199Vd1 h0 = new C2199Vd1(new C0017Ad2[16]);
    public long j0 = 0;

    public C0329Dd2(Object obj, Object obj2, Object[] objArr, InterfaceC0959Jf0 interfaceC0959Jf0) {
        this.a0 = obj;
        this.b0 = obj2;
        this.c0 = objArr;
        this.d0 = interfaceC0959Jf0;
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void J0() {
        S0();
    }

    @Override // defpackage.RA1
    public final void K(HA1 ha1, IA1 ia1, long j) {
        this.j0 = j;
        if (ia1 == IA1.N) {
            this.f0 = ha1;
        }
        if (this.e0 == null) {
            this.e0 = KX2.d(E0(), null, 4, new C0225Cd2(this, null), 1);
        }
        R0(ha1, ia1);
        List list = ha1.a;
        int size = list.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                z = true;
                break;
            } else if (!AbstractC2827aT2.c((OA1) list.get(i))) {
                break;
            } else {
                i++;
            }
        }
        if (!(!z)) {
            ha1 = null;
        }
        this.i0 = ha1;
    }

    public final Object Q0(InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        C1865Ry c1865Ry = new C1865Ry(1, UX2.b(cs));
        c1865Ry.w();
        C0017Ad2 c0017Ad2 = new C0017Ad2(this, c1865Ry);
        synchronized (this.g0) {
            this.g0.c(c0017Ad2);
            new SM1(UX2.b(UX2.a(c0017Ad2, interfaceC0959Jf0, c0017Ad2)), EnumC7579tT.N).k(C0589Fq2.a);
        }
        c1865Ry.y(new C0121Bd2(c0017Ad2, 0));
        return c1865Ry.u();
    }

    public final void R0(HA1 ha1, IA1 ia1) {
        InterfaceC1761Qy interfaceC1761Qy;
        InterfaceC1761Qy interfaceC1761Qy2;
        synchronized (this.g0) {
            C2199Vd1 c2199Vd1 = this.h0;
            c2199Vd1.d(c2199Vd1.P, this.g0);
        }
        try {
            int ordinal = ia1.ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    C2199Vd1 c2199Vd12 = this.h0;
                    int i = c2199Vd12.P;
                    if (i > 0) {
                        int i2 = i - 1;
                        Object[] objArr = c2199Vd12.N;
                        do {
                            C0017Ad2 c0017Ad2 = (C0017Ad2) objArr[i2];
                            if (ia1 == c0017Ad2.Q && (interfaceC1761Qy2 = c0017Ad2.P) != null) {
                                c0017Ad2.P = null;
                                interfaceC1761Qy2.k(ha1);
                            }
                            i2--;
                        } while (i2 >= 0);
                    }
                } else if (ordinal != 2) {
                }
            }
            C2199Vd1 c2199Vd13 = this.h0;
            int i3 = c2199Vd13.P;
            if (i3 > 0) {
                Object[] objArr2 = c2199Vd13.N;
                int i4 = 0;
                do {
                    C0017Ad2 c0017Ad22 = (C0017Ad2) objArr2[i4];
                    if (ia1 == c0017Ad22.Q && (interfaceC1761Qy = c0017Ad22.P) != null) {
                        c0017Ad22.P = null;
                        interfaceC1761Qy.k(ha1);
                    }
                    i4++;
                } while (i4 < i3);
            }
        } finally {
            this.h0.h();
        }
    }

    public final void S0() {
        F82 f82 = this.e0;
        if (f82 != null) {
            f82.B(new C5283kH0("Pointer input was reset", 4));
            this.e0 = null;
        }
    }

    @Override // defpackage.PW
    public final float a() {
        return AbstractC4793iJ2.g(this).e0.a();
    }

    @Override // defpackage.RA1
    public final void i0() {
        S0();
    }

    @Override // defpackage.RA1
    public final void l() {
        S0();
    }

    @Override // defpackage.RA1
    public final void m0() {
        HA1 ha1 = this.i0;
        if (ha1 == null) {
            return;
        }
        List list = ha1.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!(!((OA1) list.get(i)).d)) {
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    OA1 oa1 = (OA1) list.get(i2);
                    long j = oa1.a;
                    boolean z = oa1.d;
                    long j2 = oa1.b;
                    long j3 = oa1.c;
                    arrayList.add(new OA1(j, j2, j3, false, oa1.e, j2, j3, z, z, 1, 0L));
                }
                HA1 ha12 = new HA1(arrayList, null);
                this.f0 = ha12;
                R0(ha12, IA1.N);
                R0(ha12, IA1.O);
                R0(ha12, IA1.P);
                this.i0 = null;
                return;
            }
        }
    }

    @Override // defpackage.PW
    public final float n() {
        return AbstractC4793iJ2.g(this).e0.n();
    }
}
