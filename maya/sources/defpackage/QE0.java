package defpackage;

import androidx.compose.foundation.lazy.layout.a;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class QE0 implements InterfaceC8069vQ1 {
    public static final C4275gF2 t = EZ2.a(C6060nO.r0, C0619Fy0.j0);
    public final HE0 b;
    public float e;
    public UD0 h;
    public final C6525pF0 m;
    public final C3419cq1 r;
    public final C3419cq1 s;
    public final MV a = new MV(2, 0);
    public final C3419cq1 c = AbstractC6217o03.g(SE0.a, UG.Y);
    public final C7121rd1 d = new C7121rd1();
    public final XV f = new XV(new C2893ak0(this, 10));
    public final boolean g = true;
    public final NE0 i = new NE0(this, 0);
    public final C2337Wm j = new Object();
    public final a k = new a();
    public final C0123Be0 l = new C0123Be0(11);
    public final C2258Vs0 n = new C2258Vs0(this, 3);
    public final C5775mF0 o = new C5775mF0();
    public final InterfaceC1367Nd1 p = AbstractC9062zO2.a();
    public final InterfaceC1367Nd1 q = AbstractC9062zO2.a();

    /* JADX WARN: Type inference failed for: r5v7, types: [Wm, java.lang.Object] */
    public QE0(int i, int i2) {
        this.b = new HE0(i, i2, 0);
        this.m = new C6525pF0(new V6(this, i, 3));
        Boolean bool = Boolean.FALSE;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        this.r = AbstractC6217o03.g(bool, c7562tO2);
        this.s = AbstractC6217o03.g(bool, c7562tO2);
    }

    @Override // defpackage.InterfaceC8069vQ1
    public final boolean a() {
        return ((Boolean) this.s.getValue()).booleanValue();
    }

    @Override // defpackage.InterfaceC8069vQ1
    public final boolean b() {
        return this.f.b();
    }

    @Override // defpackage.InterfaceC8069vQ1
    public final boolean c() {
        return ((Boolean) this.r.getValue()).booleanValue();
    }

    @Override // defpackage.InterfaceC8069vQ1
    public final float d(float f) {
        return this.f.d(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0062 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // defpackage.InterfaceC8069vQ1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(EnumC2407Xd1 enumC2407Xd1, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        OE0 oe0;
        EnumC7579tT enumC7579tT;
        int i;
        QE0 qe0;
        XV xv;
        if (cs instanceof OE0) {
            oe0 = (OE0) cs;
            int i2 = oe0.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                oe0.V = i2 - Integer.MIN_VALUE;
                Object obj = oe0.T;
                enumC7579tT = EnumC7579tT.N;
                i = oe0.V;
                if (i != 0) {
                    LX2.c(obj);
                    oe0.Q = this;
                    oe0.R = enumC2407Xd1;
                    oe0.S = interfaceC0959Jf0;
                    oe0.V = 1;
                    if (this.j.m(oe0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    qe0 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        return C0589Fq2.a;
                    }
                    interfaceC0959Jf0 = oe0.S;
                    enumC2407Xd1 = oe0.R;
                    qe0 = oe0.Q;
                    LX2.c(obj);
                }
                xv = qe0.f;
                oe0.Q = null;
                oe0.R = null;
                oe0.S = null;
                oe0.V = 2;
                if (xv.e(enumC2407Xd1, interfaceC0959Jf0, oe0) == enumC7579tT) {
                    return enumC7579tT;
                }
                return C0589Fq2.a;
            }
        }
        oe0 = new OE0(this, cs);
        Object obj2 = oe0.T;
        enumC7579tT = EnumC7579tT.N;
        i = oe0.V;
        if (i != 0) {
        }
        xv = qe0.f;
        oe0.Q = null;
        oe0.R = null;
        oe0.S = null;
        oe0.V = 2;
        if (xv.e(enumC2407Xd1, interfaceC0959Jf0, oe0) == enumC7579tT) {
        }
        return C0589Fq2.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(EE0 ee0, boolean z) {
        Object obj;
        int i;
        int i2;
        FE0[] fe0Arr;
        int i3;
        FE0[] fe0Arr2;
        this.e -= ee0.d;
        this.c.setValue(ee0);
        int i4 = 0;
        GE0 ge0 = ee0.a;
        this.s.setValue(Boolean.valueOf(((ge0 != null ? ge0.a : 0) == 0 && ee0.b == 0) ? false : true));
        this.r.setValue(Boolean.valueOf(ee0.c));
        HE0 he0 = this.b;
        if (z) {
            int i5 = ee0.b;
            if (i5 >= 0.0f) {
                he0.c.i(i5);
                return;
            }
            he0.getClass();
            throw new IllegalStateException(("scrollOffset should be non-negative (" + i5 + ')').toString());
        }
        he0.getClass();
        if (ge0 != null && (fe0Arr2 = ge0.b) != null) {
            FE0 fe0 = fe0Arr2.length == 0 ? null : fe0Arr2[0];
            if (fe0 != null) {
                obj = fe0.b;
                he0.e = obj;
                if (!he0.d || ee0.j > 0) {
                    he0.d = true;
                    i = ee0.b;
                    if (i >= 0.0f) {
                        throw new IllegalStateException(("scrollOffset should be non-negative (" + i + ')').toString());
                    }
                    if (ge0 != null && (fe0Arr = ge0.b) != null) {
                        FE0 fe02 = fe0Arr.length != 0 ? fe0Arr[0] : null;
                        if (fe02 != null) {
                            i2 = fe02.a;
                            he0.c(i2, i);
                        }
                    }
                    i2 = 0;
                    he0.c(i2, i);
                }
                if (this.g) {
                    MV mv = this.a;
                    if (mv.b != -1) {
                        List list = ee0.g;
                        if (!list.isEmpty()) {
                            boolean z2 = mv.c;
                            EnumC2135Un1 enumC2135Un1 = EnumC2135Un1.N;
                            EnumC2135Un1 enumC2135Un12 = ee0.k;
                            if (z2) {
                                FE0 fe03 = (FE0) SK.S(list);
                                i3 = (enumC2135Un12 == enumC2135Un1 ? fe03.r : fe03.s) + 1;
                            } else {
                                FE0 fe04 = (FE0) SK.K(list);
                                i3 = (enumC2135Un12 == enumC2135Un1 ? fe04.r : fe04.s) - 1;
                            }
                            if (mv.b != i3) {
                                mv.b = -1;
                                C2199Vd1 c2199Vd1 = (C2199Vd1) mv.d;
                                int i6 = c2199Vd1.P;
                                if (i6 > 0) {
                                    Object[] objArr = c2199Vd1.N;
                                    do {
                                        ((InterfaceC6275oF0) objArr[i4]).cancel();
                                        i4++;
                                    } while (i4 < i6);
                                }
                                c2199Vd1.h();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
        obj = null;
        he0.e = obj;
        if (!he0.d) {
        }
        he0.d = true;
        i = ee0.b;
        if (i >= 0.0f) {
        }
    }

    public final EE0 g() {
        return (EE0) this.c.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(float f, EE0 ee0) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        Q10 q10;
        int i6;
        if (this.g) {
            MV mv = this.a;
            mv.getClass();
            if (!ee0.g.isEmpty()) {
                boolean z = f < 0.0f;
                EnumC2135Un1 enumC2135Un1 = EnumC2135Un1.N;
                EnumC2135Un1 enumC2135Un12 = ee0.k;
                List list = ee0.g;
                if (z) {
                    FE0 fe0 = (FE0) SK.S(list);
                    i = (enumC2135Un12 == enumC2135Un1 ? fe0.r : fe0.s) + 1;
                    i2 = ((FE0) SK.S(list)).a + 1;
                } else {
                    FE0 fe02 = (FE0) SK.K(list);
                    i = (enumC2135Un12 == enumC2135Un1 ? fe02.r : fe02.s) - 1;
                    i2 = ((FE0) SK.K(list)).a - 1;
                }
                if (i2 < 0 || i2 >= ee0.j) {
                    return;
                }
                int i7 = mv.b;
                C2199Vd1 c2199Vd1 = (C2199Vd1) mv.d;
                if (i != i7) {
                    if (mv.c != z && (i6 = c2199Vd1.P) > 0) {
                        Object[] objArr = c2199Vd1.N;
                        int i8 = 0;
                        do {
                            ((InterfaceC6275oF0) objArr[i8]).cancel();
                            i8++;
                        } while (i8 < i6);
                    }
                    mv.c = z;
                    mv.b = i;
                    c2199Vd1.h();
                    C2258Vs0 c2258Vs0 = this.n;
                    c2258Vs0.getClass();
                    ArrayList arrayList = new ArrayList();
                    QE0 qe0 = (QE0) c2258Vs0.O;
                    V42 c = AbstractC4965j03.c();
                    InterfaceC0543Ff0 f2 = c != null ? c.f() : null;
                    V42 d = AbstractC4965j03.d(c);
                    try {
                        List list2 = (List) ((EE0) qe0.c.getValue()).f.l(Integer.valueOf(i));
                        int size = list2.size();
                        int i9 = 0;
                        while (i9 < size) {
                            C1727Qp1 c1727Qp1 = (C1727Qp1) list2.get(i9);
                            List list3 = list2;
                            C6525pF0 c6525pF0 = qe0.m;
                            QE0 qe02 = qe0;
                            int intValue = ((Number) c1727Qp1.N).intValue();
                            long j = ((JQ) c1727Qp1.O).a;
                            C0556Fi1 c0556Fi1 = c6525pF0.c;
                            if (c0556Fi1 != null) {
                                i5 = size;
                                DB1 db1 = new DB1(c0556Fi1, intValue, j, c6525pF0.b);
                                ((FB1) c0556Fi1.Q).a(db1);
                                q10 = db1;
                            } else {
                                i5 = size;
                                q10 = Q10.a;
                            }
                            arrayList.add(q10);
                            i9++;
                            list2 = list3;
                            qe0 = qe02;
                            size = i5;
                        }
                        AbstractC4965j03.f(c, d, f2);
                        c2199Vd1.e(c2199Vd1.P, arrayList);
                    } catch (Throwable th) {
                        AbstractC4965j03.f(c, d, f2);
                        throw th;
                    }
                }
                if (!z) {
                    if (ee0.h - ZY2.c((FE0) SK.K(list), enumC2135Un12) >= f || (i3 = c2199Vd1.P) <= 0) {
                        return;
                    }
                    Object[] objArr2 = c2199Vd1.N;
                    int i10 = 0;
                    do {
                        ((InterfaceC6275oF0) objArr2[i10]).a();
                        i10++;
                    } while (i10 < i3);
                    return;
                }
                FE0 fe03 = (FE0) SK.S(list);
                if (((ZY2.c(fe03, enumC2135Un12) + ((int) (enumC2135Un12 == enumC2135Un1 ? fe03.p & 4294967295L : fe03.p >> 32))) + ee0.m) - ee0.i >= (-f) || (i4 = c2199Vd1.P) <= 0) {
                    return;
                }
                Object[] objArr3 = c2199Vd1.N;
                int i11 = 0;
                do {
                    ((InterfaceC6275oF0) objArr3[i11]).a();
                    i11++;
                } while (i11 < i4);
            }
        }
    }
}
