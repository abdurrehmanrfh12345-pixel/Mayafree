package defpackage;

import android.content.Context;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: x03, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8466x03 {
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0043, code lost:
    
        if (r1 == false) goto L15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, TO] */
    /* JADX WARN: Type inference failed for: r2v4, types: [dt1] */
    /* JADX WARN: Type inference failed for: r2v8, types: [dt1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(SD1 sd1, InterfaceC0959Jf0 interfaceC0959Jf0, TO to, int i) {
        InterfaceC3431ct1 c3681dt1;
        boolean z;
        InterfaceC3431ct1 interfaceC3431ct1;
        C5276kF1 v;
        InterfaceC3431ct1 interfaceC3431ct12;
        InterfaceC3431ct1 c3681dt12;
        to.d0(-1350970552);
        InterfaceC3431ct1 n = to.n();
        to.Y(201, ZE2.b);
        Object Q = to.Q();
        InterfaceC6687pt2 interfaceC6687pt2 = TX2.b(Q, OO.a) ? null : (InterfaceC6687pt2) Q;
        PD1 pd1 = sd1.a;
        InterfaceC6687pt2 c = pd1.c(sd1, interfaceC6687pt2);
        boolean z2 = !c.equals(interfaceC6687pt2);
        if (z2) {
            to.l0(c);
        }
        if (to.O) {
            if (!sd1.f) {
                boolean containsKey = ((C3181bt1) n).containsKey(pd1);
                c3681dt12 = n;
            }
            C3181bt1 c3181bt1 = (C3181bt1) n;
            c3181bt1.getClass();
            C8155vm u = c3181bt1.N.u(pd1, pd1.hashCode(), 0, c);
            c3681dt12 = c3181bt1;
            if (u != null) {
                c3681dt12 = new C3681dt1((C6421op2) u.b, c3181bt1.O + u.a);
            }
            to.I = true;
            interfaceC3431ct12 = c3681dt12;
        } else {
            C5971n12 c5971n12 = to.F;
            InterfaceC3431ct1 interfaceC3431ct13 = (InterfaceC3431ct1) c5971n12.b(c5971n12.g, c5971n12.b);
            if ((!to.F() || z2) && (sd1.f || !((C3181bt1) n).containsKey(pd1))) {
                C3181bt1 c3181bt12 = (C3181bt1) n;
                c3181bt12.getClass();
                C8155vm u2 = c3181bt12.N.u(pd1, pd1.hashCode(), 0, c);
                c3681dt1 = c3181bt12;
                if (u2 != null) {
                    c3681dt1 = new C3681dt1((C6421op2) u2.b, c3181bt12.O + u2.a);
                }
            } else {
                c3681dt1 = interfaceC3431ct13;
            }
            interfaceC3431ct12 = c3681dt1;
            if (to.x || interfaceC3431ct13 != c3681dt1) {
                z = true;
                interfaceC3431ct1 = c3681dt1;
                if (z && !to.O) {
                    to.O(interfaceC3431ct1);
                }
                boolean z3 = to.v;
                C0655Gh0 c0655Gh0 = to.w;
                c0655Gh0.b(z3 ? 1 : 0);
                to.v = z;
                to.J = interfaceC3431ct1;
                to.W(ZE2.c, 202, 0, interfaceC3431ct1);
                interfaceC0959Jf0.j(to, Integer.valueOf((i >> 3) & 14));
                to.r(false);
                to.r(false);
                to.v = c0655Gh0.a() != 0;
                to.J = null;
                v = to.v();
                if (v == null) {
                    v.d = new C8217w1(sd1, interfaceC0959Jf0, i, 14);
                    return;
                }
                return;
            }
        }
        z = false;
        interfaceC3431ct1 = interfaceC3431ct12;
        if (z) {
            to.O(interfaceC3431ct1);
        }
        boolean z32 = to.v;
        C0655Gh0 c0655Gh02 = to.w;
        c0655Gh02.b(z32 ? 1 : 0);
        to.v = z;
        to.J = interfaceC3431ct1;
        to.W(ZE2.c, 202, 0, interfaceC3431ct1);
        interfaceC0959Jf0.j(to, Integer.valueOf((i >> 3) & 14));
        to.r(false);
        to.r(false);
        to.v = c0655Gh02.a() != 0;
        to.J = null;
        v = to.v();
        if (v == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v4, types: [ct1, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(SD1[] sd1Arr, InterfaceC0959Jf0 interfaceC0959Jf0, TO to, int i) {
        C3181bt1 k0;
        boolean z;
        C5276kF1 v;
        to.d0(-1390796515);
        InterfaceC3431ct1 n = to.n();
        to.Y(201, ZE2.b);
        if (to.O) {
            k0 = to.k0(n, AbstractC8716y03.c(sd1Arr, n, C3181bt1.Q));
            to.I = true;
        } else {
            C5971n12 c5971n12 = to.F;
            ?? r1 = (InterfaceC3431ct1) c5971n12.g(c5971n12.g, 0);
            C5971n12 c5971n122 = to.F;
            InterfaceC3431ct1 interfaceC3431ct1 = (InterfaceC3431ct1) c5971n122.g(c5971n122.g, 1);
            C3181bt1 c = AbstractC8716y03.c(sd1Arr, n, interfaceC3431ct1);
            if (to.F() && !to.x && interfaceC3431ct1.equals(c)) {
                to.k = to.F.l() + to.k;
                k0 = r1;
            } else {
                k0 = to.k0(n, c);
                if (to.x || !TX2.b(k0, r1)) {
                    z = true;
                    if (z && !to.O) {
                        to.O(k0);
                    }
                    boolean z2 = to.v;
                    C0655Gh0 c0655Gh0 = to.w;
                    c0655Gh0.b(z2 ? 1 : 0);
                    to.v = z;
                    to.J = k0;
                    to.W(ZE2.c, 202, 0, k0);
                    interfaceC0959Jf0.j(to, Integer.valueOf((i >> 3) & 14));
                    to.r(false);
                    to.r(false);
                    to.v = c0655Gh0.a() != 0;
                    to.J = null;
                    v = to.v();
                    if (v == null) {
                        v.d = new C8217w1(sd1Arr, interfaceC0959Jf0, i, 13);
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        if (z) {
            to.O(k0);
        }
        boolean z22 = to.v;
        C0655Gh0 c0655Gh02 = to.w;
        c0655Gh02.b(z22 ? 1 : 0);
        to.v = z;
        to.J = k0;
        to.W(ZE2.c, 202, 0, k0);
        interfaceC0959Jf0.j(to, Integer.valueOf((i >> 3) & 14));
        to.r(false);
        to.r(false);
        to.v = c0655Gh02.a() != 0;
        to.J = null;
        v = to.v();
        if (v == null) {
        }
    }

    public static C4061fP c(InterfaceC0439Ef0 interfaceC0439Ef0) {
        return new C4061fP(interfaceC0439Ef0, C7562tO2.d0);
    }

    public static final float d(long j, float f, PW pw) {
        float c;
        long b = C7404sl2.b(j);
        if (C7654tl2.a(b, 4294967296L)) {
            if (pw.n() <= 1.05d) {
                return pw.k0(j);
            }
            c = C7404sl2.c(j) / C7404sl2.c(pw.r0(f));
        } else {
            if (!C7654tl2.a(b, 8589934592L)) {
                return Float.NaN;
            }
            c = C7404sl2.c(j);
        }
        return c * f;
    }

    public static final void e(Spannable spannable, long j, int i, int i2) {
        if (j != 16) {
            spannable.setSpan(new ForegroundColorSpan(AbstractC5216k03.j(j)), i, i2, 33);
        }
    }

    public static final void f(Spannable spannable, long j, PW pw, int i, int i2) {
        long b = C7404sl2.b(j);
        if (C7654tl2.a(b, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(AbstractC4078fT0.e(pw.k0(j)), false), i, i2, 33);
        } else if (C7654tl2.a(b, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(C7404sl2.c(j)), i, i2, 33);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [ca2, PD1] */
    public static final C3356ca2 g(InterfaceC0439Ef0 interfaceC0439Ef0) {
        return new PD1(interfaceC0439Ef0);
    }

    public static List h(Context context) {
        String g = AbstractC8195vw.g(context, "maya_marketing", 0, "calendar_upcoming", "");
        List d0 = AbstractC1564Pa2.d0(g != null ? g : "", new char[]{','}, 0, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = d0.iterator();
        while (it.hasNext()) {
            Long l = AbstractC2292Wa2.l(AbstractC1564Pa2.s0((String) it.next()).toString());
            if (l != null) {
                arrayList.add(l);
            }
        }
        return SK.j0(arrayList);
    }
}
