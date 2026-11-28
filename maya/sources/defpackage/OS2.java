package defpackage;

import android.graphics.Paint;
import android.os.Build;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class OS2 {
    public static final C8861yb a() {
        return new C8861yb(new Paint(7));
    }

    public static final InterfaceC0216Cb1 b(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC5352kY1 interfaceC5352kY1, long j, ZK zk, float f, Y51 y51, O31 o31, float f2, boolean z) {
        List m;
        List m2;
        OI0 oi0;
        int ordinal = y51.ordinal();
        C2366Wt0 c2366Wt0 = PO2.a;
        InterfaceC0216Cb1 interfaceC0216Cb12 = C9113zb1.b;
        if (ordinal == 0) {
            long j2 = ZK.b;
            InterfaceC0216Cb1 b = a.b(LZ2.f(AbstractC7356sZ2.c(interfaceC0216Cb1, f, interfaceC5352kY1, false, ZK.b(0.5f, j2), ZK.b(0.5f, j2)), interfaceC5352kY1), j, c2366Wt0);
            if (zk != null) {
                interfaceC0216Cb12 = BX2.c(1, zk.a, interfaceC0216Cb12, interfaceC5352kY1);
            }
            return b.k(interfaceC0216Cb12);
        }
        boolean z2 = o31.t;
        if (ordinal == 1) {
            float f3 = f * 3.0f;
            long j3 = ZK.b;
            InterfaceC0216Cb1 b2 = a.b(LZ2.f(AbstractC7356sZ2.c(interfaceC0216Cb1, f3, interfaceC5352kY1, false, ZK.b(z2 ? 0.18f : 0.75f, j3), ZK.b(z2 ? 0.22f : 0.85f, j3)), interfaceC5352kY1), ZK.b(z2 ? 0.92f : 0.58f, j), c2366Wt0);
            if (z2) {
                long j4 = ZK.d;
                m = TK.m(new ZK(ZK.b(0.55f, j4)), new ZK(ZK.b(0.06f, j4)));
            } else {
                long j5 = ZK.d;
                m = TK.m(new ZK(ZK.b(0.075f, j5)), new ZK(ZK.b(0.012f, j5)));
            }
            InterfaceC0216Cb1 a = a.a(b2, UG.g0(m, 0.0f, 0.0f, 14), interfaceC5352kY1, 4);
            float f4 = 1;
            if (z2) {
                m2 = TK.m(new ZK(ZK.b(0.1f, j3)), new ZK(ZK.b(0.05f, j3)));
            } else {
                long j6 = ZK.d;
                m2 = TK.m(new ZK(ZK.b(0.26f, j6)), new ZK(ZK.b(0.05f, j6)));
            }
            return a.k(new BorderModifierNodeElement(f4, UG.L(14, 0L, m2), interfaceC5352kY1));
        }
        if (ordinal != 2) {
            if (ordinal != 3) {
                throw new RuntimeException();
            }
            EnumC6528pG enumC6528pG = EnumC6528pG.P;
            C1589Ph.a.a();
            return LZ2.f(JZ2.g(interfaceC0216Cb1, enumC6528pG, ((LZ) BU2.g(new LZ(C1589Ph.b().O * 32), new LZ(20))).N), interfaceC5352kY1);
        }
        float f5 = 4;
        float f6 = Float.compare(f, f5) > 0 ? AbstractC3473d30.c : AbstractC3473d30.a;
        float f7 = Float.compare(f, f5) > 0 ? AbstractC3473d30.d : AbstractC3473d30.b;
        long j7 = o31.f;
        C1727Qp1 c1727Qp1 = z2 ? new C1727Qp1(new ZK(ZK.b(0.55f, PN2.b(0.72f, j7))), new ZK(ZK.d)) : new C1727Qp1(new ZK(PN2.b(0.5f, j7)), new ZK(PN2.b(2.7f, j7)));
        long j8 = ((ZK) c1727Qp1.N).a;
        long j9 = ((ZK) c1727Qp1.O).a;
        if (Build.VERSION.SDK_INT >= 28) {
            interfaceC0216Cb12 = androidx.compose.ui.draw.a.a(interfaceC0216Cb12, new C5384kg1(f2, f6, f7, j8, j9));
        }
        InterfaceC0216Cb1 f8 = LZ2.f(interfaceC0216Cb1.k(interfaceC0216Cb12), interfaceC5352kY1);
        if (z) {
            oi0 = new OI0(TK.m(new ZK(PN2.b(z2 ? 0.92f : 0.72f, j)), new ZK(PN2.b(z2 ? 1.0f : 1.1f, j))), null, 0L, HO2.a(320.0f, 320.0f), 0);
        } else {
            oi0 = new OI0(TK.m(new ZK(PN2.b(z2 ? 1.03f : 1.34f, j)), new ZK(PN2.b(z2 ? 0.93f : 0.74f, j))), null, 0L, HO2.a(320.0f, 320.0f), 0);
        }
        InterfaceC0216Cb1 a2 = a.a(f8, oi0, interfaceC5352kY1, 4);
        Float valueOf = Float.valueOf(0.0f);
        long j10 = ZK.d;
        return BX2.c(1, z2 ? ZK.b(0.06f, ZK.b) : ZK.b(0.08f, j10), a.a(a2, UG.h0(new C1727Qp1[]{new C1727Qp1(valueOf, new ZK(ZK.b(z2 ? 0.9f : 0.14f, j10))), new C1727Qp1(Float.valueOf(0.045f), new ZK(ZK.g))}, 0.0f, 14), interfaceC5352kY1, 4), interfaceC5352kY1);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String c(String str, ArrayList arrayList) {
        String l0;
        int length;
        String lowerCase = AbstractC1815Rl1.l("\\s+", AbstractC1564Pa2.s0(str).toString(), " ").toLowerCase(Locale.ROOT);
        if (lowerCase.length() == 0) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (AbstractC1815Rl1.l("\\s+", AbstractC1564Pa2.s0(((C0101Ay2) next).b).toString(), " ").toLowerCase(Locale.ROOT).equals(lowerCase)) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList(UK.t(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Long.valueOf(((C0101Ay2) it2.next()).a));
        }
        if (SK.E(arrayList3).size() != 1) {
            return null;
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            String obj = AbstractC1564Pa2.s0(((C0101Ay2) it3.next()).c).toString();
            if (AbstractC2396Xa2.m(obj, "@s.whatsapp.net", false) && 8 <= (length = (l0 = AbstractC1564Pa2.l0(obj, '@', obj)).length()) && length < 16) {
                for (int i = 0; i < l0.length(); i++) {
                    if (Character.isDigit(l0.charAt(i))) {
                    }
                }
                if (l0 == null) {
                    arrayList4.add(l0);
                }
            }
            l0 = null;
            if (l0 == null) {
            }
        }
        return (String) SK.i0(SK.E(arrayList4));
    }
}
