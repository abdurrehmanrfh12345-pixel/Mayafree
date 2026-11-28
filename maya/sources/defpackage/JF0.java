package defpackage;

import androidx.compose.foundation.lazy.layout.a;
import java.util.List;

/* loaded from: classes.dex */
public final class JF0 implements InterfaceC8069vQ1 {
    public static final C4275gF2 x = EZ2.a(C6060nO.s0, C0619Fy0.n0);
    public boolean b;
    public DF0 c;
    public final HE0 d;
    public float h;
    public UD0 k;
    public final C6525pF0 p;
    public final C3419cq1 t;
    public final C3419cq1 u;
    public final InterfaceC1367Nd1 v;
    public C6620pd w;
    public final MV a = new MV(2, 1);
    public final C2258Vs0 e = new C2258Vs0(this, 4);
    public final C3419cq1 f = AbstractC6217o03.g(KF0.b, UG.Y);
    public final C7121rd1 g = new C7121rd1();
    public final XV i = new XV(new C2893ak0(this, 13));
    public final boolean j = true;
    public final NE0 l = new NE0(this, 1);
    public final C2337Wm m = new Object();
    public final a n = new a();
    public final C0123Be0 o = new C0123Be0(11);
    public final C0123Be0 q = new C0123Be0(this, 12);
    public final C5775mF0 r = new C5775mF0();
    public final InterfaceC1367Nd1 s = AbstractC9062zO2.a();

    /* JADX WARN: Type inference failed for: r11v8, types: [Wm, java.lang.Object] */
    public JF0(int i, int i2) {
        this.d = new HE0(i, i2, 1);
        this.p = new C6525pF0(new V6(this, i, 4));
        Boolean bool = Boolean.FALSE;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        this.t = AbstractC6217o03.g(bool, c7562tO2);
        this.u = AbstractC6217o03.g(bool, c7562tO2);
        this.v = AbstractC9062zO2.a();
        this.w = new C6620pd(AbstractC7936ut2.a, Float.valueOf(0.0f), new C6870qd(0.0f), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public static Object f(JF0 jf0, int i, CS cs) {
        PW pw = ((DF0) jf0.f.getValue()).h;
        float f = AbstractC7020rE0.a;
        C2258Vs0 c2258Vs0 = jf0.e;
        Object e = ((JF0) c2258Vs0.O).e(EnumC2407Xd1.N, new C6771qE0(i, pw, c2258Vs0, 0, null), cs);
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (e != enumC7579tT) {
            e = c0589Fq2;
        }
        if (e != enumC7579tT) {
            e = c0589Fq2;
        }
        return e == enumC7579tT ? e : c0589Fq2;
    }

    @Override // defpackage.InterfaceC8069vQ1
    public final boolean a() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    @Override // defpackage.InterfaceC8069vQ1
    public final boolean b() {
        return this.i.b();
    }

    @Override // defpackage.InterfaceC8069vQ1
    public final boolean c() {
        return ((Boolean) this.t.getValue()).booleanValue();
    }

    @Override // defpackage.InterfaceC8069vQ1
    public final float d(float f) {
        return this.i.d(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0062 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // defpackage.InterfaceC8069vQ1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(EnumC2407Xd1 enumC2407Xd1, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        FF0 ff0;
        EnumC7579tT enumC7579tT;
        int i;
        JF0 jf0;
        XV xv;
        if (cs instanceof FF0) {
            ff0 = (FF0) cs;
            int i2 = ff0.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ff0.V = i2 - Integer.MIN_VALUE;
                Object obj = ff0.T;
                enumC7579tT = EnumC7579tT.N;
                i = ff0.V;
                if (i != 0) {
                    LX2.c(obj);
                    ff0.Q = this;
                    ff0.R = enumC2407Xd1;
                    ff0.S = interfaceC0959Jf0;
                    ff0.V = 1;
                    if (this.m.m(ff0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    jf0 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        return C0589Fq2.a;
                    }
                    interfaceC0959Jf0 = ff0.S;
                    enumC2407Xd1 = ff0.R;
                    jf0 = ff0.Q;
                    LX2.c(obj);
                }
                xv = jf0.i;
                ff0.Q = null;
                ff0.R = null;
                ff0.S = null;
                ff0.V = 2;
                if (xv.e(enumC2407Xd1, interfaceC0959Jf0, ff0) == enumC7579tT) {
                    return enumC7579tT;
                }
                return C0589Fq2.a;
            }
        }
        ff0 = new FF0(this, cs);
        Object obj2 = ff0.T;
        enumC7579tT = EnumC7579tT.N;
        i = ff0.V;
        if (i != 0) {
        }
        xv = jf0.i;
        ff0.Q = null;
        ff0.R = null;
        ff0.S = null;
        ff0.V = 2;
        if (xv.e(enumC2407Xd1, interfaceC0959Jf0, ff0) == enumC7579tT) {
        }
        return C0589Fq2.a;
    }

    public final void g(DF0 df0, boolean z, boolean z2) {
        if (!z && this.b) {
            this.c = df0;
            return;
        }
        if (z) {
            this.b = true;
        }
        EF0 ef0 = df0.a;
        this.u.setValue(Boolean.valueOf(((ef0 != null ? ef0.a : 0) == 0 && df0.b == 0) ? false : true));
        this.t.setValue(Boolean.valueOf(df0.c));
        this.h -= df0.d;
        this.f.setValue(df0);
        HE0 he0 = this.d;
        if (z2) {
            int i = df0.b;
            if (i < 0.0f) {
                he0.getClass();
                throw new IllegalStateException(("scrollOffset should be non-negative (" + i + ')').toString());
            }
            he0.c.i(i);
        } else {
            he0.getClass();
            he0.e = ef0 != null ? ef0.j : null;
            if (he0.d || df0.m > 0) {
                he0.d = true;
                int i2 = df0.b;
                if (i2 < 0.0f) {
                    throw new IllegalStateException(("scrollOffset should be non-negative (" + i2 + ')').toString());
                }
                he0.c(ef0 != null ? ef0.a : 0, i2);
            }
            if (this.j) {
                MV mv = this.a;
                if (mv.b != -1) {
                    List list = df0.j;
                    if (!list.isEmpty()) {
                        if (mv.b != (mv.c ? ((EF0) SK.S(list)).a + 1 : ((EF0) SK.K(list)).a - 1)) {
                            mv.b = -1;
                            InterfaceC6275oF0 interfaceC6275oF0 = (InterfaceC6275oF0) mv.d;
                            if (interfaceC6275oF0 != null) {
                                interfaceC6275oF0.cancel();
                            }
                            mv.d = null;
                        }
                    }
                }
            }
        }
        if (z) {
            float B = df0.h.B(KF0.a);
            float f = df0.e;
            if (f <= B) {
                return;
            }
            V42 c = AbstractC4965j03.c();
            InterfaceC0543Ff0 f2 = c != null ? c.f() : null;
            V42 d = AbstractC4965j03.d(c);
            try {
                float floatValue = ((Number) this.w.O.getValue()).floatValue();
                C6620pd c6620pd = this.w;
                boolean z3 = c6620pd.S;
                InterfaceC7329sT interfaceC7329sT = df0.g;
                if (z3) {
                    this.w = AbstractC5333kT2.i(c6620pd, floatValue - f);
                    KX2.d(interfaceC7329sT, null, 0, new HF0(this, null), 3);
                } else {
                    this.w = new C6620pd(AbstractC7936ut2.a, Float.valueOf(-f), null, 60);
                    KX2.d(interfaceC7329sT, null, 0, new IF0(this, null), 3);
                }
                AbstractC4965j03.f(c, d, f2);
            } catch (Throwable th) {
                AbstractC4965j03.f(c, d, f2);
                throw th;
            }
        }
    }

    public final DF0 h() {
        return (DF0) this.f.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i(float f, DF0 df0) {
        InterfaceC6275oF0 interfaceC6275oF0;
        InterfaceC6275oF0 interfaceC6275oF02;
        Q10 q10;
        InterfaceC6275oF0 interfaceC6275oF03;
        if (this.j) {
            MV mv = this.a;
            mv.getClass();
            if (!df0.j.isEmpty()) {
                boolean z = f < 0.0f;
                List list = df0.j;
                int i = z ? ((EF0) SK.S(list)).a + 1 : ((EF0) SK.K(list)).a - 1;
                if (i < 0 || i >= df0.m) {
                    return;
                }
                if (i != mv.b) {
                    if (mv.c != z && (interfaceC6275oF03 = (InterfaceC6275oF0) mv.d) != null) {
                        interfaceC6275oF03.cancel();
                    }
                    mv.c = z;
                    mv.b = i;
                    JF0 jf0 = (JF0) this.q.O;
                    V42 c = AbstractC4965j03.c();
                    InterfaceC0543Ff0 f2 = c != null ? c.f() : null;
                    V42 d = AbstractC4965j03.d(c);
                    try {
                        long j = ((DF0) jf0.f.getValue()).i;
                        AbstractC4965j03.f(c, d, f2);
                        C6525pF0 c6525pF0 = jf0.p;
                        C0556Fi1 c0556Fi1 = c6525pF0.c;
                        if (c0556Fi1 != null) {
                            DB1 db1 = new DB1(c0556Fi1, i, j, c6525pF0.b);
                            ((FB1) c0556Fi1.Q).a(db1);
                            q10 = db1;
                        } else {
                            q10 = Q10.a;
                        }
                        mv.d = q10;
                    } catch (Throwable th) {
                        AbstractC4965j03.f(c, d, f2);
                        throw th;
                    }
                }
                if (!z) {
                    if (df0.k - ((EF0) SK.K(list)).m >= f || (interfaceC6275oF0 = (InterfaceC6275oF0) mv.d) == null) {
                        return;
                    }
                    interfaceC6275oF0.a();
                    return;
                }
                EF0 ef0 = (EF0) SK.S(list);
                if (((ef0.m + ef0.n) + df0.p) - df0.l >= (-f) || (interfaceC6275oF02 = (InterfaceC6275oF0) mv.d) == null) {
                    return;
                }
                interfaceC6275oF02.a();
            }
        }
    }

    public final Object j(int i, int i2, CS cs) {
        Object e = e(EnumC2407Xd1.N, new GF0(this, i, i2, null), cs);
        return e == EnumC7579tT.N ? e : C0589Fq2.a;
    }

    public final void k(int i, int i2) {
        HE0 he0 = this.d;
        if (he0.b.h() != i || he0.c.h() != i2) {
            this.n.e();
        }
        he0.c(i, i2);
        he0.e = null;
        UD0 ud0 = this.k;
        if (ud0 != null) {
            ud0.k();
        }
    }
}
