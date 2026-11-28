package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.security.crypto.MasterKey;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: Zn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2653Zn extends AbstractC0112Bb1 implements OD0, Z00, InterfaceC7081rT1, RA1, InterfaceC0528Fb1, InterfaceC0736Hb1, InterfaceC3920eq1, ED0, InterfaceC7144rj0, InterfaceC9116zc0, InterfaceC1258Mc0, InterfaceC1570Pc0, InterfaceC2659Zo1, InterfaceC6184nt {
    public InterfaceC0008Ab1 a0;
    public C2445Xn b0;
    public HashSet c0;

    @Override // defpackage.InterfaceC2659Zo1
    public final boolean C() {
        return this.Z;
    }

    @Override // defpackage.InterfaceC3920eq1
    public final Object I(PW pw, Object obj) {
        return ((InterfaceC3669dq1) this.a0).j();
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void I0() {
        Q0(true);
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void J0() {
        R0();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.RA1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K(HA1 ha1, IA1 ia1, long j) {
        boolean z;
        int i;
        IA1 ia12;
        C3874ef c3874ef = ((SA1) this.a0).e;
        c3874ef.getClass();
        List list = ha1.a;
        SA1 sa1 = (SA1) c3874ef.Q;
        if (!sa1.d) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                OA1 oa1 = (OA1) list.get(i2);
                if (!AbstractC2827aT2.a(oa1) && !AbstractC2827aT2.c(oa1)) {
                }
            }
            z = false;
            i = c3874ef.O;
            ia12 = IA1.P;
            if (i != 3) {
                if (ia1 == IA1.N && z) {
                    c3874ef.g(ha1);
                }
                if (ia1 == ia12 && !z) {
                    c3874ef.g(ha1);
                }
            }
            if (ia1 != ia12) {
                int size2 = list.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    if (!AbstractC2827aT2.c((OA1) list.get(i3))) {
                        return;
                    }
                }
                c3874ef.O = 1;
                sa1.d = false;
                return;
            }
            return;
        }
        z = true;
        i = c3874ef.O;
        ia12 = IA1.P;
        if (i != 3) {
        }
        if (ia1 != ia12) {
        }
    }

    @Override // defpackage.InterfaceC7081rT1
    public final void N(C6332oT1 c6332oT1) {
        C6332oT1 l = ((InterfaceC6582pT1) this.a0).l();
        if (l.O) {
            c6332oT1.O = true;
        }
        if (l.P) {
            c6332oT1.P = true;
        }
        for (Map.Entry entry : l.N.entrySet()) {
            AT1 at1 = (AT1) entry.getKey();
            Object value = entry.getValue();
            LinkedHashMap linkedHashMap = c6332oT1.N;
            if (!linkedHashMap.containsKey(at1)) {
                linkedHashMap.put(at1, value);
            } else if (value instanceof I0) {
                I0 i0 = (I0) linkedHashMap.get(at1);
                String str = i0.a;
                if (str == null) {
                    str = ((I0) value).a;
                }
                InterfaceC0751Hf0 interfaceC0751Hf0 = i0.b;
                if (interfaceC0751Hf0 == null) {
                    interfaceC0751Hf0 = ((I0) value).b;
                }
                linkedHashMap.put(at1, new I0(str, interfaceC0751Hf0));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [Xn, java.lang.Object] */
    public final void Q0(boolean z) {
        if (!this.Z) {
            EX2.e("initializeModifier called on unattached node");
            throw null;
        }
        InterfaceC0008Ab1 interfaceC0008Ab1 = this.a0;
        if ((this.P & 32) != 0) {
            if (interfaceC0008Ab1 instanceof InterfaceC0320Db1) {
                C2549Yn c2549Yn = new C2549Yn(this, 0);
                C2199Vd1 c2199Vd1 = ((C4105fa) AbstractC4793iJ2.h(this)).d1;
                if (!c2199Vd1.i(c2549Yn)) {
                    c2199Vd1.c(c2549Yn);
                }
            }
            if (interfaceC0008Ab1 instanceof InterfaceC0632Gb1) {
                InterfaceC0632Gb1 interfaceC0632Gb1 = (InterfaceC0632Gb1) interfaceC0008Ab1;
                C2445Xn c2445Xn = this.b0;
                if (c2445Xn == null || !c2445Xn.j(interfaceC0632Gb1.getKey())) {
                    ?? obj = new Object();
                    obj.b = interfaceC0632Gb1;
                    this.b0 = obj;
                    if (((C8630xf2) AbstractC4793iJ2.g(this).j0.e).a0) {
                        C0424Eb1 modifierLocalManager = ((C4105fa) AbstractC4793iJ2.h(this)).getModifierLocalManager();
                        QD1 key = interfaceC0632Gb1.getKey();
                        modifierLocalManager.b.c(this);
                        modifierLocalManager.c.c(key);
                        modifierLocalManager.a();
                    }
                } else {
                    c2445Xn.b = interfaceC0632Gb1;
                    C0424Eb1 modifierLocalManager2 = ((C4105fa) AbstractC4793iJ2.h(this)).getModifierLocalManager();
                    QD1 key2 = interfaceC0632Gb1.getKey();
                    modifierLocalManager2.b.c(this);
                    modifierLocalManager2.c.c(key2);
                    modifierLocalManager2.a();
                }
            }
        }
        if ((this.P & 4) != 0 && !z) {
            AbstractC4793iJ2.e(this, 2).f1();
        }
        if ((this.P & 2) != 0) {
            if (((C8630xf2) AbstractC4793iJ2.g(this).j0.e).a0) {
                AbstractC8883yg1 abstractC8883yg1 = this.U;
                ((QD0) abstractC8883yg1).x1(this);
                InterfaceC1619Po1 interfaceC1619Po1 = abstractC8883yg1.r0;
                if (interfaceC1619Po1 != null) {
                    interfaceC1619Po1.invalidate();
                }
            }
            if (!z) {
                AbstractC4793iJ2.e(this, 2).f1();
                AbstractC4793iJ2.g(this).A();
            }
        }
        if (interfaceC0008Ab1 instanceof NE0) {
            ((NE0) interfaceC0008Ab1).m(AbstractC4793iJ2.g(this));
        }
        if ((this.P & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 && (interfaceC0008Ab1 instanceof C2337Wm) && ((C8630xf2) AbstractC4793iJ2.g(this).j0.e).a0) {
            AbstractC4793iJ2.g(this).A();
        }
        int i = this.P;
        if ((i & 16) != 0 && (interfaceC0008Ab1 instanceof SA1)) {
            ((SA1) interfaceC0008Ab1).e.P = this.U;
        }
        if ((i & 8) != 0) {
            ((C4105fa) AbstractC4793iJ2.h(this)).y();
        }
    }

    public final void R0() {
        if (!this.Z) {
            EX2.e("unInitializeModifier called on unattached node");
            throw null;
        }
        InterfaceC0008Ab1 interfaceC0008Ab1 = this.a0;
        if ((this.P & 32) != 0) {
            if (interfaceC0008Ab1 instanceof InterfaceC0632Gb1) {
                C0424Eb1 modifierLocalManager = ((C4105fa) AbstractC4793iJ2.h(this)).getModifierLocalManager();
                QD1 key = ((InterfaceC0632Gb1) interfaceC0008Ab1).getKey();
                modifierLocalManager.d.c(AbstractC4793iJ2.g(this));
                modifierLocalManager.e.c(key);
                modifierLocalManager.a();
            }
            if (interfaceC0008Ab1 instanceof InterfaceC0320Db1) {
                ((InterfaceC0320Db1) interfaceC0008Ab1).f(AbstractC5815mP0.b);
            }
        }
        if ((this.P & 8) != 0) {
            ((C4105fa) AbstractC4793iJ2.h(this)).y();
        }
    }

    public final void S0() {
        if (this.Z) {
            this.c0.clear();
            ((C4105fa) AbstractC4793iJ2.h(this)).getSnapshotObserver().a(this, C2908ao.P, new C2549Yn(this, 1));
        }
    }

    @Override // defpackage.InterfaceC1258Mc0
    public final void V(InterfaceC0947Jc0 interfaceC0947Jc0) {
        EX2.e("applyFocusProperties called on wrong node");
        throw null;
    }

    @Override // defpackage.InterfaceC9116zc0
    public final void X(EnumC1778Rc0 enumC1778Rc0) {
        EX2.e("onFocusEvent called on wrong node");
        throw null;
    }

    @Override // defpackage.RA1
    public final boolean Z() {
        ((SA1) this.a0).e.getClass();
        return true;
    }

    @Override // defpackage.InterfaceC6184nt
    public final PW a() {
        return AbstractC4793iJ2.g(this).e0;
    }

    @Override // defpackage.OD0
    public final int b(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return ((MD0) this.a0).b(interfaceC5459kz0, f61, i);
    }

    @Override // defpackage.OD0
    public final int c(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return ((MD0) this.a0).c(interfaceC5459kz0, f61, i);
    }

    @Override // defpackage.InterfaceC6184nt
    public final long d() {
        return OX2.c(AbstractC4793iJ2.e(this, 128).P);
    }

    @Override // defpackage.Z00
    public final void e(WD0 wd0) {
        ((Y00) this.a0).e(wd0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [Bb1] */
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
    @Override // defpackage.InterfaceC0528Fb1, defpackage.InterfaceC0736Hb1
    public final Object f(QD1 qd1) {
        XO xo;
        this.c0.add(qd1);
        AbstractC0112Bb1 abstractC0112Bb1 = this.N;
        if (!abstractC0112Bb1.Z) {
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

    @Override // defpackage.OD0
    public final int g(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return ((MD0) this.a0).g(interfaceC5459kz0, f61, i);
    }

    @Override // defpackage.InterfaceC6184nt
    public final HD0 getLayoutDirection() {
        return AbstractC4793iJ2.g(this).f0;
    }

    @Override // defpackage.OD0
    public final J61 h(K61 k61, F61 f61, long j) {
        return ((MD0) this.a0).h(k61, f61, j);
    }

    @Override // defpackage.OD0
    public final int i(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return ((MD0) this.a0).i(interfaceC5459kz0, f61, i);
    }

    @Override // defpackage.InterfaceC0528Fb1
    public final AbstractC6793qJ2 k() {
        C2445Xn c2445Xn = this.b0;
        return c2445Xn != null ? c2445Xn : J30.b;
    }

    @Override // defpackage.RA1
    public final void m0() {
        C3874ef c3874ef = ((SA1) this.a0).e;
        if (c3874ef.O == 2) {
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            obtain.setSource(0);
            SA1 sa1 = (SA1) c3874ef.Q;
            InterfaceC0543Ff0 interfaceC0543Ff0 = sa1.b;
            if (interfaceC0543Ff0 == null) {
                interfaceC0543Ff0 = null;
            }
            interfaceC0543Ff0.l(obtain);
            obtain.recycle();
            c3874ef.O = 1;
            sa1.d = false;
        }
    }

    @Override // defpackage.ED0
    public final void p(GD0 gd0) {
    }

    @Override // defpackage.ED0
    public final void t(long j) {
    }

    @Override // defpackage.Z00
    public final void t0() {
        AbstractC4044fK2.d(this);
    }

    public final String toString() {
        return this.a0.toString();
    }

    @Override // defpackage.InterfaceC7144rj0
    public final void v(AbstractC8883yg1 abstractC8883yg1) {
        C2337Wm c2337Wm = (C2337Wm) this.a0;
        if (c2337Wm.b) {
            return;
        }
        c2337Wm.b = true;
        SM1 sm1 = c2337Wm.c;
        if (sm1 != null) {
            sm1.k(C0589Fq2.a);
        }
        c2337Wm.c = null;
    }

    @Override // defpackage.RA1
    public final void x0() {
        ((SA1) this.a0).e.getClass();
    }
}
