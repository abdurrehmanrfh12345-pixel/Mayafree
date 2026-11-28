package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* renamed from: ms2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5933ms2 {
    public InterfaceC6683ps2 d;
    public final InterfaceC6683ps2 e;
    public InterfaceC6683ps2 f;
    public C1086Kl g;
    public InterfaceC6683ps2 h;
    public Rect i;
    public InterfaceC1030Jx k;
    public final HashSet a = new HashSet();
    public final Object b = new Object();
    public int c = 2;
    public Matrix j = new Matrix();
    public C4836iU1 l = C4836iU1.a();

    public AbstractC5933ms2(InterfaceC6683ps2 interfaceC6683ps2) {
        this.e = interfaceC6683ps2;
        this.f = interfaceC6683ps2;
    }

    public final void A(InterfaceC1030Jx interfaceC1030Jx) {
        x();
        AbstractC8232w42.l(this.f.d(InterfaceC7682ts2.M, null));
        synchronized (this.b) {
            AbstractC9082zT2.e(interfaceC1030Jx == this.k);
            this.a.remove(this.k);
            this.k = null;
        }
        this.g = null;
        this.i = null;
        this.f = this.e;
        this.d = null;
        this.h = null;
    }

    public final void B(C4836iU1 c4836iU1) {
        this.l = c4836iU1;
        for (AbstractC4842iW abstractC4842iW : c4836iU1.b()) {
            if (abstractC4842iW.j == null) {
                abstractC4842iW.j = getClass();
            }
        }
    }

    public final void a(InterfaceC1030Jx interfaceC1030Jx, InterfaceC6683ps2 interfaceC6683ps2, InterfaceC6683ps2 interfaceC6683ps22) {
        synchronized (this.b) {
            this.k = interfaceC1030Jx;
            this.a.add(interfaceC1030Jx);
        }
        this.d = interfaceC6683ps2;
        this.h = interfaceC6683ps22;
        InterfaceC6683ps2 m = m(interfaceC1030Jx.h(), this.d, this.h);
        this.f = m;
        AbstractC8232w42.l(m.d(InterfaceC7682ts2.M, null));
        q();
    }

    public final int b() {
        return ((Integer) ((InterfaceC4186fu0) this.f).d(InterfaceC4186fu0.n, -1)).intValue();
    }

    public final InterfaceC1030Jx c() {
        InterfaceC1030Jx interfaceC1030Jx;
        synchronized (this.b) {
            interfaceC1030Jx = this.k;
        }
        return interfaceC1030Jx;
    }

    public final InterfaceC8199vx d() {
        synchronized (this.b) {
            try {
                InterfaceC1030Jx interfaceC1030Jx = this.k;
                if (interfaceC1030Jx == null) {
                    return InterfaceC8199vx.d;
                }
                return interfaceC1030Jx.k();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String e() {
        InterfaceC1030Jx c = c();
        AbstractC9082zT2.g(c, "No camera attached to use case: " + this);
        return c.h().e();
    }

    public abstract InterfaceC6683ps2 f(boolean z, InterfaceC7432ss2 interfaceC7432ss2);

    public final String g() {
        String str = (String) this.f.d(InterfaceC5134jg2.z, "<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(str);
        return str;
    }

    public int h(InterfaceC1030Jx interfaceC1030Jx, boolean z) {
        int h = interfaceC1030Jx.h().h(((Integer) ((InterfaceC4186fu0) this.f).d(InterfaceC4186fu0.m, 0)).intValue());
        if (interfaceC1030Jx.g() || !z) {
            return h;
        }
        RectF rectF = AbstractC0373Do2.a;
        return (((-h) % 360) + 360) % 360;
    }

    public Set i() {
        return Collections.emptySet();
    }

    public abstract InterfaceC6433os2 j(InterfaceC5814mP interfaceC5814mP);

    public final boolean k(String str) {
        if (c() == null) {
            return false;
        }
        return Objects.equals(str, e());
    }

    public final boolean l(InterfaceC1030Jx interfaceC1030Jx) {
        int intValue = ((Integer) ((InterfaceC4186fu0) this.f).d(InterfaceC4186fu0.o, 0)).intValue();
        if (intValue == 0) {
            return false;
        }
        if (intValue == 1) {
            return true;
        }
        if (intValue == 2) {
            return interfaceC1030Jx.h().c() == 0;
        }
        throw new AssertionError(AbstractC4244g8.j("Unknown mirrorMode: ", intValue));
    }

    public final InterfaceC6683ps2 m(InterfaceC0822Hx interfaceC0822Hx, InterfaceC6683ps2 interfaceC6683ps2, InterfaceC6683ps2 interfaceC6683ps22) {
        C0120Bd1 g;
        if (interfaceC6683ps22 != null) {
            g = C0120Bd1.m(interfaceC6683ps22);
            g.N.remove(InterfaceC5134jg2.z);
        } else {
            g = C0120Bd1.g();
        }
        C2641Zk c2641Zk = InterfaceC4186fu0.l;
        InterfaceC6683ps2 interfaceC6683ps23 = this.e;
        boolean a = interfaceC6683ps23.a(c2641Zk);
        TreeMap treeMap = g.N;
        if (a || interfaceC6683ps23.a(InterfaceC4186fu0.p)) {
            C2641Zk c2641Zk2 = InterfaceC4186fu0.t;
            if (treeMap.containsKey(c2641Zk2)) {
                treeMap.remove(c2641Zk2);
            }
        }
        C2641Zk c2641Zk3 = InterfaceC4186fu0.t;
        if (interfaceC6683ps23.a(c2641Zk3)) {
            C2641Zk c2641Zk4 = InterfaceC4186fu0.r;
            if (treeMap.containsKey(c2641Zk4) && ((C5546lK1) interfaceC6683ps23.h(c2641Zk3)).b != null) {
                treeMap.remove(c2641Zk4);
            }
        }
        Iterator it = interfaceC6683ps23.f().iterator();
        while (it.hasNext()) {
            InterfaceC5814mP.q(g, g, interfaceC6683ps23, (C2641Zk) it.next());
        }
        if (interfaceC6683ps2 != null) {
            for (C2641Zk c2641Zk5 : interfaceC6683ps2.f()) {
                if (!c2641Zk5.a.equals(InterfaceC5134jg2.z.a)) {
                    InterfaceC5814mP.q(g, g, interfaceC6683ps2, c2641Zk5);
                }
            }
        }
        if (treeMap.containsKey(InterfaceC4186fu0.p)) {
            C2641Zk c2641Zk6 = InterfaceC4186fu0.l;
            if (treeMap.containsKey(c2641Zk6)) {
                treeMap.remove(c2641Zk6);
            }
        }
        C2641Zk c2641Zk7 = InterfaceC4186fu0.t;
        if (treeMap.containsKey(c2641Zk7) && ((C5546lK1) g.h(c2641Zk7)).c != 0) {
            g.p(InterfaceC6683ps2.J, Boolean.TRUE);
        }
        return s(interfaceC0822Hx, j(g));
    }

    public final void n() {
        this.c = 1;
        p();
    }

    public final void o() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC1030Jx) it.next()).d(this);
        }
    }

    public final void p() {
        int C = AbstractC8195vw.C(this.c);
        HashSet hashSet = this.a;
        if (C == 0) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((InterfaceC1030Jx) it.next()).i(this);
            }
        } else {
            if (C != 1) {
                return;
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                ((InterfaceC1030Jx) it2.next()).l(this);
            }
        }
    }

    public void q() {
    }

    public void r() {
    }

    public abstract InterfaceC6683ps2 s(InterfaceC0822Hx interfaceC0822Hx, InterfaceC6433os2 interfaceC6433os2);

    public void t() {
    }

    public void u() {
    }

    public abstract C1086Kl v(InterfaceC5814mP interfaceC5814mP);

    public abstract C1086Kl w(C1086Kl c1086Kl);

    public void x() {
    }

    public void y(Matrix matrix) {
        this.j = new Matrix(matrix);
    }

    public void z(Rect rect) {
        this.i = rect;
    }
}
