package defpackage;

import java.util.Arrays;

/* renamed from: qJ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6793qJ2 {
    public static final C9099zY a = new Object();

    public static QW a() {
        return new QW(1.0f, 1.0f);
    }

    public static final void b(Object obj, InterfaceC0543Ff0 interfaceC0543Ff0, TO to) {
        boolean g = to.g(obj);
        Object Q = to.Q();
        if (g || Q == OO.a) {
            Q = new C8599xY(interfaceC0543Ff0);
            to.l0(Q);
        }
    }

    public static final void c(Object obj, Object obj2, InterfaceC0543Ff0 interfaceC0543Ff0, TO to) {
        boolean g = to.g(obj) | to.g(obj2);
        Object Q = to.Q();
        if (g || Q == OO.a) {
            Q = new C8599xY(interfaceC0543Ff0);
            to.l0(Q);
        }
    }

    public static final void d(Object[] objArr, InterfaceC0543Ff0 interfaceC0543Ff0, TO to) {
        boolean z = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            z |= to.g(obj);
        }
        Object Q = to.Q();
        if (z || Q == OO.a) {
            to.l0(new C8599xY(interfaceC0543Ff0));
        }
    }

    public static final void e(TO to, InterfaceC0959Jf0 interfaceC0959Jf0, Object obj) {
        InterfaceC5580lT h = to.b.h();
        boolean g = to.g(obj);
        Object Q = to.Q();
        if (g || Q == OO.a) {
            Q = new BD0(h, interfaceC0959Jf0);
            to.l0(Q);
        }
    }

    public static final void f(Object obj, Object obj2, InterfaceC0959Jf0 interfaceC0959Jf0, TO to) {
        InterfaceC5580lT h = to.b.h();
        boolean g = to.g(obj) | to.g(obj2);
        Object Q = to.Q();
        if (g || Q == OO.a) {
            Q = new BD0(h, interfaceC0959Jf0);
            to.l0(Q);
        }
    }

    public static final void g(Object obj, Object obj2, Object obj3, InterfaceC0959Jf0 interfaceC0959Jf0, TO to) {
        InterfaceC5580lT h = to.b.h();
        boolean g = to.g(obj) | to.g(obj2) | to.g(obj3);
        Object Q = to.Q();
        if (g || Q == OO.a) {
            Q = new BD0(h, interfaceC0959Jf0);
            to.l0(Q);
        }
    }

    public static final void h(Object[] objArr, InterfaceC0959Jf0 interfaceC0959Jf0, TO to) {
        InterfaceC5580lT h = to.b.h();
        boolean z = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            z |= to.g(obj);
        }
        Object Q = to.Q();
        if (z || Q == OO.a) {
            to.l0(new BD0(h, interfaceC0959Jf0));
        }
    }

    public static final void i(InterfaceC0439Ef0 interfaceC0439Ef0, TO to) {
        C4511hC c4511hC = to.L.b;
        c4511hC.getClass();
        C1611Pm1 c1611Pm1 = C1611Pm1.c;
        C2906an1 c2906an1 = c4511hC.c;
        c2906an1.i(c1611Pm1);
        AbstractC6067nP2.b(c2906an1, 0, interfaceC0439Ef0);
        int i = c2906an1.i;
        int i2 = c1611Pm1.a;
        int c = C2906an1.c(c2906an1, i2);
        int i3 = c1611Pm1.b;
        if (i == c && c2906an1.j == C2906an1.c(c2906an1, i3)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            if (((1 << i5) & c2906an1.i) != 0) {
                if (i4 > 0) {
                    sb.append(", ");
                }
                sb.append(c1611Pm1.b(i5));
                i4++;
            }
        }
        String sb2 = sb.toString();
        StringBuilder sb3 = new StringBuilder();
        int i6 = 0;
        for (int i7 = 0; i7 < i3; i7++) {
            if (((1 << i7) & c2906an1.j) != 0) {
                if (i4 > 0) {
                    sb3.append(", ");
                }
                sb3.append(c1611Pm1.c(i7));
                i6++;
            }
        }
        String sb4 = sb3.toString();
        StringBuilder sb5 = new StringBuilder("Error while pushing ");
        sb5.append(c1611Pm1);
        sb5.append(". Not all arguments were provided. Missing ");
        sb5.append(i4);
        sb5.append(" int arguments (");
        AbstractC6454oy.h(i6, sb2, ") and ", " object arguments (", sb5);
        AbstractC6454oy.i(sb5, sb4, ").");
        throw null;
    }

    public static final AS k(TO to) {
        F30 f30 = F30.N;
        C1779Rc1 c1779Rc1 = C1779Rc1.S;
        InterfaceC5580lT h = to.b.h();
        return AbstractC5815mP0.a(h.I(new C2494Xz0((InterfaceC1974Sz0) h.P(c1779Rc1))).I(f30));
    }

    public abstract boolean j(QD1 qd1);

    public abstract Object l(QD1 qd1);
}
