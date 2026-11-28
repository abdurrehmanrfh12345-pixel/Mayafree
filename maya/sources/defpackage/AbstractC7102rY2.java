package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.VerticalAlignElement;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: rY2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7102rY2 {
    public static final long a(int i) {
        long j = (i << 32) | (0 & 4294967295L);
        int i2 = ZA0.n;
        return j;
    }

    public static final void b(int i, TO to) {
        to.d0(-1298040267);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
            to.b0(1781607144);
            Object Q2 = to.Q();
            C0900Iq1 c0900Iq1 = C0900Iq1.a;
            if (Q2 == c0767Hj0) {
                Q2 = Boolean.valueOf(c0900Iq1.a(context));
                to.l0(Q2);
            }
            boolean booleanValue = ((Boolean) Q2).booleanValue();
            to.r(false);
            to.b0(1781609368);
            Object Q3 = to.Q();
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q3 == c0767Hj0) {
                Q3 = AbstractC6217o03.g(Boolean.valueOf(c0900Iq1.k(context)), c7562tO2);
                to.l0(Q3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q3;
            Object k = AbstractC2628Zg2.k(1781612214, to, false);
            if (k == c0767Hj0) {
                k = AbstractC6217o03.g(c0900Iq1.o(context), c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(1781614866, to, false);
            if (k2 == c0767Hj0) {
                k2 = AbstractC6217o03.g(c0900Iq1.q(context), c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(1781617340, to, false);
            if (k3 == c0767Hj0) {
                k3 = AbstractC6217o03.g(Boolean.valueOf(c0900Iq1.j(context)), c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(1781620183, to, false);
            if (k4 == c0767Hj0) {
                k4 = AbstractC6217o03.g("", c7562tO2);
                to.l0(k4);
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k4;
            Object k5 = AbstractC2628Zg2.k(1781621893, to, false);
            if (k5 == c0767Hj0) {
                k5 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k5);
            }
            InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k5;
            Object k6 = AbstractC2628Zg2.k(1781623938, to, false);
            if (k6 == c0767Hj0) {
                k6 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k6);
            }
            InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k6;
            Object k7 = AbstractC2628Zg2.k(1781626021, to, false);
            if (k7 == c0767Hj0) {
                k7 = AbstractC6217o03.g(EnumC2685Zv.N, c7562tO2);
                to.l0(k7);
            }
            InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) k7;
            Object k8 = AbstractC2628Zg2.k(1781628054, to, false);
            if (k8 == c0767Hj0) {
                k8 = IB0.f(0, c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) k8;
            Object k9 = AbstractC2628Zg2.k(1781629690, to, false);
            if (k9 == c0767Hj0) {
                k9 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k9);
            }
            InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) k9;
            Object k10 = AbstractC2628Zg2.k(1781631543, to, false);
            if (k10 == c0767Hj0) {
                k10 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k10);
            }
            InterfaceC1367Nd1 interfaceC1367Nd111 = (InterfaceC1367Nd1) k10;
            Object k11 = AbstractC2628Zg2.k(1781634266, to, false);
            if (k11 == c0767Hj0) {
                k11 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k11);
            }
            InterfaceC1367Nd1 interfaceC1367Nd112 = (InterfaceC1367Nd1) k11;
            Object k12 = AbstractC2628Zg2.k(1781639196, to, false);
            if (k12 == c0767Hj0) {
                k12 = FU2.p(context);
                to.l0(k12);
            }
            Point point = (Point) k12;
            to.r(false);
            float f = point.y;
            int i2 = point.x;
            if (i2 < 1) {
                i2 = 1;
            }
            float e = BU2.e(f / i2, 1.0f);
            to.b0(1781645219);
            Object Q4 = to.Q();
            if (Q4 == c0767Hj0) {
                Q4 = c0900Iq1.e(context);
                to.l0(Q4);
            }
            C0692Gq1 c0692Gq1 = (C0692Gq1) Q4;
            Object k13 = AbstractC2628Zg2.k(1781647257, to, false);
            if (k13 == c0767Hj0) {
                k13 = AbstractC6217o03.g(Float.valueOf((c0692Gq1.a() / 2.0f) + c0692Gq1.b), c7562tO2);
                to.l0(k13);
            }
            InterfaceC1367Nd1 interfaceC1367Nd113 = (InterfaceC1367Nd1) k13;
            Object k14 = AbstractC2628Zg2.k(1781650006, to, false);
            if (k14 == c0767Hj0) {
                k14 = AbstractC6217o03.g(Float.valueOf(c0692Gq1.b()), c7562tO2);
                to.l0(k14);
            }
            InterfaceC1367Nd1 interfaceC1367Nd114 = (InterfaceC1367Nd1) k14;
            Object k15 = AbstractC2628Zg2.k(1781652670, to, false);
            if (k15 == c0767Hj0) {
                SharedPreferences r = c0900Iq1.r(context);
                k15 = AbstractC6454oy.c(!((r == null || r.getBoolean("auto_grid", true)) ? false : true), c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd115 = (InterfaceC1367Nd1) k15;
            Object k16 = AbstractC2628Zg2.k(1781655608, to, false);
            if (k16 == c0767Hj0) {
                SharedPreferences r2 = c0900Iq1.r(context);
                k16 = AbstractC6217o03.g(Integer.valueOf(BU2.l(r2 != null ? r2.getInt("segment_ms", 150) : 150, 80, 400)), c7562tO2);
                to.l0(k16);
            }
            InterfaceC1367Nd1 interfaceC1367Nd116 = (InterfaceC1367Nd1) k16;
            Object k17 = AbstractC2628Zg2.k(1781658426, to, false);
            if (k17 == c0767Hj0) {
                k17 = AbstractC6217o03.g(c0900Iq1.v(context), c7562tO2);
                to.l0(k17);
            }
            InterfaceC1367Nd1 interfaceC1367Nd117 = (InterfaceC1367Nd1) k17;
            to.r(false);
            R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(-1201430017, to, new C6066nP1(booleanValue, (((List) interfaceC1367Nd12.getValue()).isEmpty() ^ true) || ((String) interfaceC1367Nd13.getValue()).length() > 0, interfaceC1367Nd1, interfaceC1367Nd14, context, interfaceC1367Nd111, interfaceC1367Nd12, interfaceC1367Nd16, interfaceC1367Nd19, interfaceC1367Nd17, interfaceC1367Nd18, interfaceC1367Nd13, interfaceC1367Nd15, interfaceC1367Nd110, (AS) interfaceC7329sT, interfaceC1367Nd112, interfaceC1367Nd117, e, interfaceC1367Nd115, interfaceC1367Nd113, interfaceC1367Nd114, interfaceC1367Nd116)), to, 196608, 31);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8993z71(i, 8);
        }
    }

    public static final void c(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, String str, EnumC2685Zv enumC2685Zv) {
        interfaceC1367Nd1.setValue(str);
        interfaceC1367Nd12.setValue(enumC2685Zv);
    }

    public static final void e(String str, String str2, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(-602146353);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && to.F()) {
            to.V();
        } else {
            int i3 = i2 << 3;
            AbstractC5106jZ2.i(z ? AbstractC9086zU2.e() : AbstractC9086zU2.e(), str, str2, interfaceC0439Ef0, null, 0L, "screenlock.tuning", to, (i2 & 7168) | (i3 & 896) | (i3 & 112) | 1572864);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6746q8(str, str2, z, interfaceC0439Ef0, i, 8);
        }
    }

    public static final void f(C0692Gq1 c0692Gq1, float f, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        to.d0(-768084831);
        if ((i & 14) == 0) {
            i2 = (to.g(c0692Gq1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.d(f) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            float B = ((PW) to.l(AbstractC3560dP.f)).B(3);
            float f2 = 104;
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.e, C7363sb1.X, to, 6);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, interfaceC0216Cb1);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z = to.a instanceof InterfaceC1693Qh;
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            C6060nO c6060nO = JO.f;
            YQ2.c(to, c6060nO, b);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 f3 = LZ2.f(d.f(d.p(c9113zb1, f2), f2 * f), AbstractC6304oM1.b(16));
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            InterfaceC0216Cb1 b2 = a.b(f3, C1589Ph.c().f, PO2.a);
            I61 e = AbstractC5426kr.e(C7363sb1.O, false);
            int i4 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, b2);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, e);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            InterfaceC0216Cb1 a = b.a.a();
            to.b0(-704924323);
            boolean d = ((i2 & 14) == 4) | to.d(B);
            Object Q = to.Q();
            if (d || Q == OO.a) {
                Q = new C1810Rk0(c0692Gq1, B, 1);
                to.l0(Q);
            }
            to.r(false);
            FY2.a(a, (InterfaceC0543Ff0) Q, to, 0);
            to.r(true);
            AbstractC8216w03.a(to, d.p(c9113zb1, X51.d));
            String g = p13.g(R.string.settings_safety_screenlock_grid_preview_note, to);
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(g, new VerticalAlignElement(), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65528);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3812eP1(c0692Gq1, f, interfaceC0216Cb1, i);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v8 ??, still in use, count: 1, list:
          (r5v8 ?? I:java.lang.Object) from 0x016c: INVOKE (r28v0 ?? I:TO), (r5v8 ?? I:java.lang.Object) VIRTUAL call: TO.l0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:72)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:54)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:34)
        */
    public static final void g(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v8 ??, still in use, count: 1, list:
          (r5v8 ?? I:java.lang.Object) from 0x016c: INVOKE (r28v0 ?? I:TO), (r5v8 ?? I:java.lang.Object) VIRTUAL call: TO.l0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:72)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:54)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r25v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:237)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    public static final void h(C0692Gq1 c0692Gq1, C6986r52 c6986r52, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, long j) {
        C1727Qp1 c1727Qp1 = (C1727Qp1) interfaceC1367Nd1.getValue();
        float floatValue = ((Number) c1727Qp1.N).floatValue();
        float floatValue2 = ((Number) c1727Qp1.O).floatValue();
        if (floatValue <= 0.0f || floatValue2 <= 0.0f) {
            return;
        }
        interfaceC1367Nd12.setValue(new C7891ui1(j));
        float e = C7891ui1.e(j);
        float f = C7891ui1.f(j);
        float min = (Math.min(c0692Gq1.b() * ((int) floatValue), c0692Gq1.a() * ((int) floatValue2)) / 3.0f) * 0.3f;
        Object obj = null;
        float f2 = Float.MAX_VALUE;
        for (int i = 0; i < 9; i++) {
            float hypot = (float) Math.hypot(e - (((((((i % 3) * 2) + 1) / 6.0f) * c0692Gq1.b()) + c0692Gq1.a) * r15), f - (((((((i / 3) * 2) + 1) / 6.0f) * c0692Gq1.a()) + c0692Gq1.b) * r12));
            if (hypot <= min && hypot < f2) {
                obj = Integer.valueOf(i);
                f2 = hypot;
            }
        }
        if (obj == null || c6986r52.contains(obj)) {
            return;
        }
        ArrayList e0 = SK.e0(obj, c6986r52);
        ArrayList arrayList = new ArrayList(9);
        Iterator it = e0.iterator();
        while (it.hasNext()) {
            int intValue = ((Number) it.next()).intValue();
            if (intValue >= 0 && intValue < 9 && !arrayList.contains(Integer.valueOf(intValue))) {
                Integer num = (Integer) SK.T(arrayList);
                if (num != null) {
                    int intValue2 = (intValue / 3) - (num.intValue() / 3);
                    int intValue3 = (intValue % 3) - (num.intValue() % 3);
                    int intValue4 = num.intValue() / 3;
                    int intValue5 = num.intValue() % 3;
                    if (Math.abs(intValue2) == 2 && Math.abs(intValue3) != 1) {
                        intValue4 += intValue2 > 0 ? 1 : -1;
                    }
                    if (Math.abs(intValue3) == 2 && Math.abs(intValue2) != 1) {
                        intValue5 += intValue3 > 0 ? 1 : -1;
                    }
                    int i2 = (intValue4 * 3) + intValue5;
                    if (i2 != num.intValue() && !arrayList.contains(Integer.valueOf(i2))) {
                        arrayList.add(Integer.valueOf(i2));
                    }
                }
                arrayList.add(Integer.valueOf(intValue));
            }
        }
        c6986r52.clear();
        c6986r52.addAll(arrayList);
    }

    public static final void i(boolean z, boolean z2, boolean z3, TO to, int i) {
        int i2;
        C7420sp2 c7420sp2;
        to.d0(768049973);
        if ((i & 14) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.h(z2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.h(z3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            if (!z3) {
                to.b0(1606999504);
                C1589Ph.a.a();
                c7420sp2 = new C7420sp2(new ZK(C1589Ph.c().r), p13.g(R.string.settings_safety_screenlock_status_none_title, to), p13.g(R.string.settings_safety_screenlock_status_none_detail, to));
                to.r(false);
            } else if (!z) {
                to.b0(1607007086);
                C1589Ph.a.a();
                c7420sp2 = new C7420sp2(new ZK(C1589Ph.c().r), p13.g(R.string.settings_safety_screenlock_status_off_title, to), p13.g(R.string.settings_safety_screenlock_status_off_detail, to));
                to.r(false);
            } else if (z2) {
                to.b0(1607014546);
                C1589Ph.a.a();
                c7420sp2 = new C7420sp2(new ZK(C1589Ph.c().m), p13.g(R.string.settings_safety_screenlock_status_paused_title, to), p13.g(R.string.settings_safety_screenlock_status_paused_detail, to));
                to.r(false);
            } else {
                to.b0(1607022065);
                C1589Ph.a.a();
                c7420sp2 = new C7420sp2(new ZK(C1589Ph.c().n), p13.g(R.string.settings_safety_screenlock_status_ready_title, to), p13.g(R.string.settings_safety_screenlock_status_ready_detail, to));
                to.r(false);
            }
            long j = ((ZK) c7420sp2.N).a;
            String str = (String) c7420sp2.O;
            String str2 = (String) c7420sp2.P;
            C2553Yo c2553Yo = C7363sb1.Y;
            C9113zb1 c9113zb1 = C9113zb1.b;
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z4 = to.a instanceof InterfaceC1693Qh;
            if (!z4) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            C6060nO c6060nO = JO.f;
            YQ2.c(to, c6060nO, b);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            InterfaceC0216Cb1 b2 = a.b(LZ2.f(d.l(c9113zb1, 40), AbstractC6304oM1.b(12)), ZK.b(0.12f, j), PO2.a);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i4 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, b2);
            if (!z4) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, e);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            AbstractC0699Gs0.a((!z || z2) ? TZ2.b() : M03.q(), null, d.l(c9113zb1, 20), j, to, 432, 0);
            to.r(true);
            AbstractC8216w03.a(to, d.p(c9113zb1, X51.c));
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i5 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, layoutWeightElement);
            if (!z4) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, a);
            YQ2.c(to, c6060nO2, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h3);
            C6655pl2 z5 = C1779Rc1.z();
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z5, to, 0, 0, 65530);
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(str2, androidx.compose.foundation.layout.a.q(c9113zb1, 0.0f, 2, 0.0f, 0.0f, 13), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 48, 0, 65528);
            to.r(true);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6316oP1(i, z, z2, z3);
        }
    }

    public static final R02 j(TO to) {
        to.b0(-1700320966);
        W02 w02 = W02.a;
        C1589Ph c1589Ph = C1589Ph.a;
        c1589Ph.a();
        long j = C1589Ph.c().k;
        c1589Ph.a();
        long j2 = C1589Ph.c().k;
        c1589Ph.a();
        R02 c = W02.c(j, j2, 0L, C1589Ph.c().j, 0L, to, 1012);
        to.r(false);
        return c;
    }

    public static ExecutorC5600lY k() {
        if (ExecutorC5600lY.O != null) {
            return ExecutorC5600lY.O;
        }
        synchronized (ExecutorC5600lY.class) {
            try {
                if (ExecutorC5600lY.O == null) {
                    ExecutorC5600lY.O = new ExecutorC5600lY(0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ExecutorC5600lY.O;
    }

    public static ExecutorC6411on0 l() {
        if (ExecutorC6411on0.P != null) {
            return ExecutorC6411on0.P;
        }
        synchronized (ExecutorC6411on0.class) {
            try {
                if (ExecutorC6411on0.P == null) {
                    ExecutorC6411on0.P = new ExecutorC6411on0(0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ExecutorC6411on0.P;
    }

    public static ExecutorC1143Kz0 m() {
        if (ExecutorC1143Kz0.P != null) {
            return ExecutorC1143Kz0.P;
        }
        synchronized (ExecutorC1143Kz0.class) {
            try {
                if (ExecutorC1143Kz0.P == null) {
                    ExecutorC1143Kz0.P = new ExecutorC1143Kz0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ExecutorC1143Kz0.P;
    }

    public static ScheduledExecutorServiceC3653dm0 n() {
        if (AbstractC5815mP0.a != null) {
            return AbstractC5815mP0.a;
        }
        synchronized (AbstractC5815mP0.class) {
            try {
                if (AbstractC5815mP0.a == null) {
                    AbstractC5815mP0.a = new ScheduledExecutorServiceC3653dm0(new Handler(Looper.getMainLooper()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return AbstractC5815mP0.a;
    }
}
