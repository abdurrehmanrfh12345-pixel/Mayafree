package defpackage;

import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;

/* loaded from: classes.dex */
public abstract class GJ2 {
    public static final C3841eW2 a = new C3841eW2(27);

    public static final void a(C3846eY c3846eY, TO to, int i) {
        to.d0(294589392);
        if ((((i & 14) == 0 ? (to.g(c3846eY) ? 4 : 2) | i : i) & 11) == 2 && to.F()) {
            to.V();
        } else {
            C3554dN1 a2 = AbstractC4100fY2.a(to);
            InterfaceC1367Nd1 b = AbstractC6217o03.b(c3846eY.b().e, to);
            List list = (List) b.getValue();
            to.c0(467378629);
            boolean booleanValue = ((Boolean) to.l(AbstractC0823Hx0.a)).booleanValue();
            to.c0(1157296644);
            boolean g = to.g(list);
            Object Q = to.Q();
            Object obj = OO.a;
            Object obj2 = Q;
            if (g || Q == obj) {
                C6986r52 c6986r52 = new C6986r52();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list) {
                    if (booleanValue ? true : ((C1995Te1) obj3).U.d.a(EnumC6037nI0.Q)) {
                        arrayList.add(obj3);
                    }
                }
                c6986r52.addAll(arrayList);
                to.l0(c6986r52);
                obj2 = c6986r52;
            }
            boolean z = false;
            to.r(false);
            C6986r52 c6986r522 = (C6986r52) obj2;
            to.r(false);
            b(c6986r522, (List) b.getValue(), to, 64);
            InterfaceC1367Nd1 b2 = AbstractC6217o03.b(c3846eY.b().f, to);
            to.c0(-492369756);
            Object Q2 = to.Q();
            if (Q2 == obj) {
                Q2 = AbstractC5894mj.f(to);
            }
            to.r(false);
            C6986r52 c6986r523 = (C6986r52) Q2;
            to.c0(875188318);
            ListIterator listIterator = c6986r522.listIterator();
            while (true) {
                C7910un0 c7910un0 = (C7910un0) listIterator;
                if (!c7910un0.hasNext()) {
                    break;
                }
                C1995Te1 c1995Te1 = (C1995Te1) c7910un0.next();
                C3596dY c3596dY = (C3596dY) c1995Te1.O;
                DS2.a(new D1(25, c3846eY, c1995Te1), c3596dY.W, AbstractC1416Np2.j(1129586364, to, new ZX(c1995Te1, a2, c6986r523, c3846eY, c3596dY, 0)), to, 384, 0);
                a2 = a2;
                z = false;
            }
            to.r(z);
            Set set = (Set) b2.getValue();
            to.c0(1618982084);
            boolean g2 = to.g(b2) | to.g(c3846eY) | to.g(c6986r523);
            Object Q3 = to.Q();
            if (g2 || Q3 == obj) {
                Q3 = new C2844aY(b2, c3846eY, c6986r523, null);
                to.l0(Q3);
            }
            to.r(false);
            AbstractC6793qJ2.f(set, c6986r523, (InterfaceC0959Jf0) Q3, to);
        }
        C5276kF1 v = to.v();
        if (v == null) {
            return;
        }
        v.d = new C5234k5(c3846eY, i, 5);
    }

    public static final void b(C6986r52 c6986r52, List list, TO to, int i) {
        to.d0(1537894851);
        boolean booleanValue = ((Boolean) to.l(AbstractC0823Hx0.a)).booleanValue();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1995Te1 c1995Te1 = (C1995Te1) it.next();
            AbstractC6793qJ2.b(c1995Te1.U, new C0234Cg(c1995Te1, c6986r52, booleanValue), to);
        }
        C5276kF1 v = to.v();
        if (v == null) {
            return;
        }
        v.d = new C8217w1(c6986r52, list, i, 18);
    }

    public static Object c(C2966b13 c2966b13) {
        String name;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IllegalStateException("Must not be called on the main application thread");
        }
        Looper myLooper = Looper.myLooper();
        if (myLooper != null && ((name = myLooper.getThread().getName()) == "GoogleApiHandler" || (name != null && name.equals("GoogleApiHandler")))) {
            throw new IllegalStateException("Must not be called on GoogleApiHandler thread.");
        }
        if (c2966b13.e()) {
            return h(c2966b13);
        }
        C9126ze2 c9126ze2 = new C9126ze2(13, (byte) 0);
        ExecutorC5600lY executorC5600lY = AbstractC6135ng2.b;
        c2966b13.b(executorC5600lY, c9126ze2);
        c2966b13.a(executorC5600lY, c9126ze2);
        c2966b13.b.y(new IP2(executorC5600lY, (InterfaceC5896mj1) c9126ze2));
        c2966b13.l();
        ((CountDownLatch) c9126ze2.O).await();
        return h(c2966b13);
    }

    public static final int d(ArrayList arrayList, int i) {
        int size = arrayList.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            C1935Sp1 c1935Sp1 = (C1935Sp1) arrayList.get(i3);
            char c = c1935Sp1.b > i ? (char) 1 : c1935Sp1.c <= i ? (char) 65535 : (char) 0;
            if (c < 0) {
                i2 = i3 + 1;
            } else {
                if (c <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final int e(int i, List list) {
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            C1935Sp1 c1935Sp1 = (C1935Sp1) list.get(i3);
            char c = c1935Sp1.d > i ? (char) 1 : c1935Sp1.e <= i ? (char) 65535 : (char) 0;
            if (c < 0) {
                i2 = i3 + 1;
            } else {
                if (c <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final int f(float f, List list) {
        if (f <= 0.0f) {
            return 0;
        }
        if (f >= ((C1935Sp1) SK.S(list)).g) {
            return TK.l(list);
        }
        int size = list.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) >>> 1;
            C1935Sp1 c1935Sp1 = (C1935Sp1) list.get(i2);
            char c = c1935Sp1.f > f ? (char) 1 : c1935Sp1.g <= f ? (char) 65535 : (char) 0;
            if (c < 0) {
                i = i2 + 1;
            } else {
                if (c <= 0) {
                    return i2;
                }
                size = i2 - 1;
            }
        }
        return -(i + 1);
    }

    public static final void g(ArrayList arrayList, long j, InterfaceC0543Ff0 interfaceC0543Ff0) {
        int size = arrayList.size();
        for (int d = d(arrayList, C4904il2.e(j)); d < size; d++) {
            C1935Sp1 c1935Sp1 = (C1935Sp1) arrayList.get(d);
            if (c1935Sp1.b >= C4904il2.d(j)) {
                return;
            }
            if (c1935Sp1.b != c1935Sp1.c) {
                interfaceC0543Ff0.l(c1935Sp1);
            }
        }
    }

    public static Object h(C2966b13 c2966b13) {
        if (c2966b13.f()) {
            return c2966b13.d();
        }
        if (c2966b13.d) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(c2966b13.c());
    }
}
