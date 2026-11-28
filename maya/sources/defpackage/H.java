package defpackage;

import android.view.KeyEvent;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public abstract class H extends AbstractC9091zW implements RA1, DB0, InterfaceC9116zc0, InterfaceC7081rT1, InterfaceC2915ap2 {
    public static final C7562tO2 t0 = new C7562tO2(17);
    public C7121rd1 c0;
    public InterfaceC0507Ew0 d0;
    public String e0;
    public JL1 f0;
    public boolean g0;
    public InterfaceC0439Ef0 h0;
    public final C2610Zc0 j0;
    public C0329Dd2 k0;
    public InterfaceC8341wW l0;
    public SB1 m0;
    public C2138Uo0 n0;
    public C7121rd1 q0;
    public boolean r0;
    public final C7562tO2 s0;
    public final C2194Vc0 i0 = new AbstractC0112Bb1();
    public final LinkedHashMap o0 = new LinkedHashMap();
    public long p0 = 0;

    /* JADX WARN: Type inference failed for: r2v1, types: [Bb1, Vc0] */
    public H(C7121rd1 c7121rd1, InterfaceC0507Ew0 interfaceC0507Ew0, boolean z, String str, JL1 jl1, InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.c0 = c7121rd1;
        this.d0 = interfaceC0507Ew0;
        this.e0 = str;
        this.f0 = jl1;
        this.g0 = z;
        this.h0 = interfaceC0439Ef0;
        this.j0 = new C2610Zc0(c7121rd1);
        C7121rd1 c7121rd12 = this.c0;
        this.q0 = c7121rd12;
        this.r0 = c7121rd12 == null && this.d0 != null;
        this.s0 = t0;
    }

    @Override // defpackage.AbstractC0112Bb1
    public final boolean F0() {
        return false;
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void I0() {
        if (!this.r0) {
            W0();
        }
        if (this.g0) {
            Q0(this.i0);
            Q0(this.j0);
        }
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void J0() {
        V0();
        if (this.q0 == null) {
            this.c0 = null;
        }
        InterfaceC8341wW interfaceC8341wW = this.l0;
        if (interfaceC8341wW != null) {
            R0(interfaceC8341wW);
        }
        this.l0 = null;
    }

    @Override // defpackage.RA1
    public final void K(HA1 ha1, IA1 ia1, long j) {
        long j2 = ((j >> 33) << 32) | (((j << 32) >> 33) & 4294967295L);
        this.p0 = HO2.a((int) (j2 >> 32), (int) (j2 & 4294967295L));
        W0();
        if (this.g0 && ia1 == IA1.O) {
            int i = ha1.d;
            if (AbstractC3579dT2.c(i, 4)) {
                KX2.d(E0(), null, 0, new E(this, null), 3);
            } else if (AbstractC3579dT2.c(i, 5)) {
                KX2.d(E0(), null, 0, new F(this, null), 3);
            }
        }
        if (this.k0 == null) {
            G g = new G(this, null);
            HA1 ha12 = AbstractC8372wd2.a;
            C0329Dd2 c0329Dd2 = new C0329Dd2(null, null, null, g);
            Q0(c0329Dd2);
            this.k0 = c0329Dd2;
        }
        C0329Dd2 c0329Dd22 = this.k0;
        if (c0329Dd22 != null) {
            c0329Dd22.K(ha1, ia1, j);
        }
    }

    @Override // defpackage.InterfaceC7081rT1
    public final void N(C6332oT1 c6332oT1) {
        JL1 jl1 = this.f0;
        if (jl1 != null) {
            AbstractC9081zT1.f(c6332oT1, jl1.a);
        }
        String str = this.e0;
        C8461x c8461x = new C8461x(this, 0);
        WA0[] wa0Arr = AbstractC9081zT1.a;
        c6332oT1.f(AbstractC6082nT1.b, new I0(str, c8461x));
        if (this.g0) {
            this.j0.N(c6332oT1);
        } else {
            c6332oT1.f(C8581xT1.i, C0589Fq2.a);
        }
        T0(c6332oT1);
    }

    public void T0(C6332oT1 c6332oT1) {
    }

    public abstract Object U0(C0329Dd2 c0329Dd2, CS cs);

    public final void V0() {
        C7121rd1 c7121rd1 = this.c0;
        LinkedHashMap linkedHashMap = this.o0;
        if (c7121rd1 != null) {
            SB1 sb1 = this.m0;
            if (sb1 != null) {
                c7121rd1.b(new RB1(sb1));
            }
            C2138Uo0 c2138Uo0 = this.n0;
            if (c2138Uo0 != null) {
                c7121rd1.b(new C2242Vo0(c2138Uo0));
            }
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                c7121rd1.b(new RB1((SB1) it.next()));
            }
        }
        this.m0 = null;
        this.n0 = null;
        linkedHashMap.clear();
    }

    @Override // defpackage.DB0
    public final boolean W(KeyEvent keyEvent) {
        int k;
        W0();
        boolean z = this.g0;
        LinkedHashMap linkedHashMap = this.o0;
        if (z) {
            int i = NG.b;
            if (AbstractC6103nY2.a(AbstractC4508hB0.l(keyEvent), 2) && ((k = (int) (AbstractC4508hB0.k(keyEvent) >> 32)) == 23 || k == 66 || k == 160)) {
                if (linkedHashMap.containsKey(new ZA0(AbstractC7102rY2.a(keyEvent.getKeyCode())))) {
                    return false;
                }
                SB1 sb1 = new SB1(this.p0);
                linkedHashMap.put(new ZA0(AbstractC7102rY2.a(keyEvent.getKeyCode())), sb1);
                if (this.c0 != null) {
                    KX2.d(E0(), null, 0, new C(this, sb1, null), 3);
                }
                return true;
            }
        }
        if (!this.g0) {
            return false;
        }
        int i2 = NG.b;
        if (!AbstractC6103nY2.a(AbstractC4508hB0.l(keyEvent), 1)) {
            return false;
        }
        int k2 = (int) (AbstractC4508hB0.k(keyEvent) >> 32);
        if (k2 != 23 && k2 != 66 && k2 != 160) {
            return false;
        }
        SB1 sb12 = (SB1) linkedHashMap.remove(new ZA0(AbstractC7102rY2.a(keyEvent.getKeyCode())));
        if (sb12 != null && this.c0 != null) {
            KX2.d(E0(), null, 0, new D(this, sb12, null), 3);
        }
        this.h0.a();
        return true;
    }

    public final void W0() {
        InterfaceC0507Ew0 interfaceC0507Ew0;
        if (this.l0 == null && (interfaceC0507Ew0 = this.d0) != null) {
            if (this.c0 == null) {
                this.c0 = new C7121rd1();
            }
            this.j0.T0(this.c0);
            InterfaceC8341wW b = interfaceC0507Ew0.b(this.c0);
            Q0(b);
            this.l0 = b;
        }
    }

    @Override // defpackage.InterfaceC9116zc0
    public final void X(EnumC1778Rc0 enumC1778Rc0) {
        if (enumC1778Rc0.a()) {
            W0();
        }
        if (this.g0) {
            this.j0.X(enumC1778Rc0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0076, code lost:
    
        if (r3.l0 == null) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X0(C7121rd1 c7121rd1, InterfaceC0507Ew0 interfaceC0507Ew0, boolean z, String str, JL1 jl1, InterfaceC0439Ef0 interfaceC0439Ef0) {
        boolean z2;
        InterfaceC8341wW interfaceC8341wW;
        boolean z3 = false;
        boolean z4 = true;
        if (TX2.b(this.q0, c7121rd1)) {
            z2 = false;
        } else {
            V0();
            this.q0 = c7121rd1;
            this.c0 = c7121rd1;
            z2 = true;
        }
        if (!TX2.b(this.d0, interfaceC0507Ew0)) {
            this.d0 = interfaceC0507Ew0;
            z2 = true;
        }
        boolean z5 = this.g0;
        C2610Zc0 c2610Zc0 = this.j0;
        if (z5 != z) {
            InterfaceC8341wW interfaceC8341wW2 = this.i0;
            if (z) {
                Q0(interfaceC8341wW2);
                Q0(c2610Zc0);
            } else {
                R0(interfaceC8341wW2);
                R0(c2610Zc0);
                V0();
            }
            AbstractC3102bZ2.c(this);
            this.g0 = z;
        }
        if (!TX2.b(this.e0, str)) {
            this.e0 = str;
            AbstractC3102bZ2.c(this);
        }
        if (!TX2.b(this.f0, jl1)) {
            this.f0 = jl1;
            AbstractC3102bZ2.c(this);
        }
        this.h0 = interfaceC0439Ef0;
        boolean z6 = this.r0;
        C7121rd1 c7121rd12 = this.q0;
        if (z6 != (c7121rd12 == null && this.d0 != null)) {
            if (c7121rd12 == null && this.d0 != null) {
                z3 = true;
            }
            this.r0 = z3;
            if (!z3) {
            }
        }
        z4 = z2;
        if (z4 && ((interfaceC8341wW = this.l0) != null || !this.r0)) {
            if (interfaceC8341wW != null) {
                R0(interfaceC8341wW);
            }
            this.l0 = null;
            W0();
        }
        c2610Zc0.T0(this.c0);
    }

    @Override // defpackage.DB0
    public final boolean m(KeyEvent keyEvent) {
        return false;
    }

    @Override // defpackage.RA1
    public final void m0() {
        C2138Uo0 c2138Uo0;
        C7121rd1 c7121rd1 = this.c0;
        if (c7121rd1 != null && (c2138Uo0 = this.n0) != null) {
            c7121rd1.b(new C2242Vo0(c2138Uo0));
        }
        this.n0 = null;
        C0329Dd2 c0329Dd2 = this.k0;
        if (c0329Dd2 != null) {
            c0329Dd2.m0();
        }
    }

    @Override // defpackage.InterfaceC2915ap2
    public final Object q() {
        return this.s0;
    }

    @Override // defpackage.InterfaceC7081rT1
    public final boolean q0() {
        return true;
    }
}
