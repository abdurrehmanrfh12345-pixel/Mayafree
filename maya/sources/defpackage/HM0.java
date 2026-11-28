package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class HM0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ C8060vO0 O;
    public final /* synthetic */ long P;
    public final /* synthetic */ C1569Pc Q;
    public final /* synthetic */ C5807mN0 R;
    public final /* synthetic */ int S;
    public final /* synthetic */ List T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ C2918aq1 W;
    public final /* synthetic */ C2663Zp1 X;
    public final /* synthetic */ J92 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HM0(C8060vO0 c8060vO0, long j, C1569Pc c1569Pc, C5807mN0 c5807mN0, int i, List list, int i2, int i3, C2918aq1 c2918aq1, C2663Zp1 c2663Zp1, C2945ax0 c2945ax0) {
        super(1);
        this.O = c8060vO0;
        this.P = j;
        this.Q = c1569Pc;
        this.R = c5807mN0;
        this.S = i;
        this.T = list;
        this.U = i2;
        this.V = i3;
        this.W = c2918aq1;
        this.X = c2663Zp1;
        this.Y = c2945ax0;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0603 A[SYNTHETIC] */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        int h;
        C8060vO0 c8060vO0;
        double d;
        GM0 gm0;
        float f;
        HM0 hm0;
        LinkedHashMap linkedHashMap;
        C8060vO0 c8060vO02;
        int i;
        int i2;
        float f2;
        long j;
        float f3;
        ArrayList arrayList;
        InterfaceC2712a10 interfaceC2712a10;
        C1727Qp1 c1727Qp1;
        float f4;
        C1727Qp1 a;
        int i3;
        C1727Qp1 c1727Qp12;
        int i4;
        int i5 = 6;
        InterfaceC2712a10 interfaceC2712a102 = (InterfaceC2712a10) obj;
        float d2 = C5716m02.d(interfaceC2712a102.d()) / 15.0f;
        int i6 = this.V;
        FM0 fm0 = new FM0(d2, i6);
        int i7 = i6;
        InterfaceC2712a10.b0(interfaceC2712a102, AbstractC5557lN0.a, 0L, KZ2.a(C5716m02.d(interfaceC2712a102.d()), C5716m02.b(interfaceC2712a102.d())), 0.0f, null, 120);
        C8060vO0 c8060vO03 = this.O;
        Set t0 = SK.t0(C0555Fi0.g(c8060vO03.a));
        C2980b50 c2980b50 = PM0.V;
        C2957b0 j2 = AbstractC3637di0.j(c2980b50, c2980b50);
        while (j2.hasNext()) {
            PM0 pm0 = (PM0) j2.next();
            C1727Qp1 c = RM0.c(pm0);
            float intValue = ((Number) c.N).intValue();
            float intValue2 = ((Number) c.O).intValue();
            C7891ui1 c7891ui1 = (C7891ui1) fm0.j(Float.valueOf(intValue), Float.valueOf(intValue2));
            C7891ui1 c7891ui12 = (C7891ui1) fm0.j(Float.valueOf(intValue + 6.0f), Float.valueOf(intValue2 + 6.0f));
            long j3 = c7891ui1.a;
            float e = C7891ui1.e(j3);
            long j4 = c7891ui12.a;
            long a2 = HO2.a(Math.min(e, C7891ui1.e(j4)), Math.min(C7891ui1.f(j3), C7891ui1.f(j4)));
            float f5 = i5 * d2;
            Set set = t0;
            int i8 = i7;
            C8060vO0 c8060vO04 = c8060vO03;
            InterfaceC2712a10.b0(interfaceC2712a102, t0.contains(pm0) ? AbstractC5557lN0.b(pm0) : ZK.b(0.35f, AbstractC5557lN0.b(pm0)), a2, KZ2.a(f5, f5), 0.0f, null, 120);
            long j5 = ZK.d;
            float f6 = d2 * 0.8f;
            long i9 = C7891ui1.i(a2, HO2.a(f6, f6));
            float f7 = 4.4f * d2;
            long a3 = KZ2.a(f7, f7);
            float f8 = d2 * 0.5f;
            float f9 = d2;
            InterfaceC2712a10.a0(interfaceC2712a102, j5, i9, a3, AbstractC7583tU.a(f8, f8), null, 240);
            for (int i10 = 0; i10 < 4; i10++) {
                C1727Qp1 a4 = RM0.a(pm0, -1, i10);
                float floatValue = ((Number) a4.N).floatValue();
                float floatValue2 = ((Number) a4.O).floatValue();
                float f10 = f9 * 0.55f;
                interfaceC2712a102.D(ZK.b(0.45f, ZK.b(0.18f, AbstractC5557lN0.b(pm0))), f10, (r19 & 4) != 0 ? interfaceC2712a102.Y() : ((C7891ui1) fm0.j(Float.valueOf(floatValue), Float.valueOf(floatValue2))).a, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                interfaceC2712a102.D(ZK.b(0.35f, AbstractC5557lN0.a(pm0)), f10, (r19 & 4) != 0 ? interfaceC2712a102.Y() : ((C7891ui1) fm0.j(Float.valueOf(floatValue), Float.valueOf(floatValue2))).a, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : new C2500Ya2(f9 * 0.05f, 0.0f, 0, 0, null, 30), null, 3);
            }
            c8060vO03 = c8060vO04;
            t0 = set;
            i7 = i8;
            d2 = f9;
            i5 = 6;
        }
        float f11 = d2;
        int i11 = i7;
        C8060vO0 c8060vO05 = c8060vO03;
        ListIterator listIterator = RM0.a.listIterator(0);
        int i12 = 0;
        while (true) {
            C7910un0 c7910un0 = (C7910un0) listIterator;
            Object obj2 = null;
            if (!c7910un0.hasNext()) {
                C2980b50 c2980b502 = PM0.V;
                C2957b0 j6 = AbstractC3637di0.j(c2980b502, c2980b502);
                while (j6.hasNext()) {
                    PM0 pm02 = (PM0) j6.next();
                    for (C1727Qp1 c1727Qp13 : RM0.b(pm02)) {
                        NM0.c(fm0, interfaceC2712a102, f11, ((Number) c1727Qp13.N).intValue(), ((Number) c1727Qp13.O).intValue(), AbstractC5557lN0.b(pm02));
                    }
                }
                C7891ui1 c7891ui13 = (C7891ui1) fm0.j(Float.valueOf(7.5f), Float.valueOf(7.5f));
                C2980b50 c2980b503 = PM0.V;
                C2957b0 j7 = AbstractC3637di0.j(c2980b503, c2980b503);
                while (j7.hasNext()) {
                    PM0 pm03 = (PM0) j7.next();
                    int ordinal = pm03.ordinal();
                    if (ordinal == 0) {
                        c1727Qp12 = new C1727Qp1(new C1727Qp1(Float.valueOf(6.0f), Float.valueOf(6.0f)), new C1727Qp1(Float.valueOf(9.0f), Float.valueOf(6.0f)));
                    } else if (ordinal == 1) {
                        c1727Qp12 = new C1727Qp1(new C1727Qp1(Float.valueOf(6.0f), Float.valueOf(6.0f)), new C1727Qp1(Float.valueOf(6.0f), Float.valueOf(9.0f)));
                    } else if (ordinal == 2) {
                        c1727Qp12 = new C1727Qp1(new C1727Qp1(Float.valueOf(6.0f), Float.valueOf(9.0f)), new C1727Qp1(Float.valueOf(9.0f), Float.valueOf(9.0f)));
                    } else {
                        if (ordinal != 3) {
                            throw new RuntimeException();
                        }
                        c1727Qp12 = new C1727Qp1(new C1727Qp1(Float.valueOf(9.0f), Float.valueOf(6.0f)), new C1727Qp1(Float.valueOf(9.0f), Float.valueOf(9.0f)));
                    }
                    C1727Qp1 c1727Qp14 = (C1727Qp1) c1727Qp12.N;
                    C1727Qp1 c1727Qp15 = (C1727Qp1) c1727Qp12.O;
                    C0526Fb a5 = TS2.a();
                    C7891ui1 c7891ui14 = (C7891ui1) fm0.j(c1727Qp14.N, c1727Qp14.O);
                    C7891ui1 c7891ui15 = (C7891ui1) fm0.j(c1727Qp15.N, c1727Qp15.O);
                    long j8 = c7891ui14.a;
                    a5.i(C7891ui1.e(j8), C7891ui1.f(j8));
                    long j9 = c7891ui15.a;
                    a5.h(C7891ui1.e(j9), C7891ui1.f(j9));
                    long j10 = c7891ui13.a;
                    a5.h(C7891ui1.e(j10), C7891ui1.f(j10));
                    a5.e();
                    InterfaceC2712a10.O(interfaceC2712a102, a5, AbstractC5557lN0.b(pm03), null, 60);
                    InterfaceC2712a10.O(interfaceC2712a102, a5, ZK.b(0.35f, AbstractC5557lN0.b), new C2500Ya2(f11 * 0.03f, 0.0f, 0, 0, null, 30), 52);
                }
                int i13 = 0;
                int i14 = -1;
                InterfaceC2712a10.b0(interfaceC2712a102, ZK.b(0.6f, AbstractC5557lN0.b), 0L, KZ2.a(C5716m02.d(interfaceC2712a102.d()), C5716m02.b(interfaceC2712a102.d())), 0.0f, new C2500Ya2(f11 * 0.08f, 0.0f, 0, 0, null, 30), 104);
                boolean z = this.W.h() != this.P;
                float floatValue3 = z ? 0.0f : ((Number) this.Q.d()).floatValue();
                C5807mN0 c5807mN0 = this.R;
                if (!z || c5807mN0 == null) {
                    h = this.X.h();
                } else {
                    C5056jN0 c5056jN0 = C5056jN0.a;
                    h = (int) C5056jN0.a(c5807mN0);
                }
                if (c5807mN0 == null || floatValue3 >= h) {
                    c5807mN0 = null;
                }
                ArrayList arrayList2 = new ArrayList();
                int i15 = 0;
                while (i15 < c8060vO05.a) {
                    PM0 c2 = c8060vO05.c(i15);
                    int i16 = i13;
                    int i17 = 4;
                    while (i16 < i17) {
                        int j11 = c8060vO05.j(i15, i16);
                        if (c5807mN0 != null) {
                            C5307kN0 c5307kN0 = c5807mN0.b;
                            if (!c5307kN0.c) {
                                int i18 = c5807mN0.d;
                                int i19 = c5807mN0.c;
                                int i20 = i19 == i14 ? 1 : i18 - i19;
                                float f12 = i20 * 150.0f;
                                int i21 = c5307kN0.b;
                                int i22 = c5807mN0.a;
                                if (i15 == i22 && i16 == i21 && floatValue3 < f12) {
                                    interfaceC2712a10 = interfaceC2712a102;
                                    int l = BU2.l((int) (floatValue3 / 150.0f), 0, i20 - 1);
                                    float f13 = (floatValue3 - (l * 150.0f)) / 150.0f;
                                    if (i19 == -1) {
                                        arrayList = arrayList2;
                                        i3 = -1;
                                        a = RM0.a(c2, -1, i16);
                                    } else {
                                        a = RM0.a(c2, i19 + l, i16);
                                        arrayList = arrayList2;
                                        i3 = -1;
                                    }
                                    C1727Qp1 a6 = i19 == i3 ? RM0.a(c2, 0, i16) : RM0.a(c2, i19 + l + 1, i16);
                                    Number number = (Number) a.N;
                                    Float valueOf = Float.valueOf(((((Number) a6.N).floatValue() - number.floatValue()) * f13) + number.floatValue());
                                    Number number2 = (Number) a.O;
                                    c1727Qp1 = new C1727Qp1(valueOf, Float.valueOf(((((Number) a6.O).floatValue() - number2.floatValue()) * f13) + number2.floatValue()));
                                    f4 = ((float) Math.sin(f13 * 3.141592653589793d)) * 0.35f;
                                } else {
                                    arrayList = arrayList2;
                                    interfaceC2712a10 = interfaceC2712a102;
                                    c1727Qp1 = null;
                                    f4 = 0.0f;
                                }
                                if (c5807mN0.e.contains(new C1727Qp1(Integer.valueOf(i15), Integer.valueOf(i16)))) {
                                    C5040jJ0 c5040jJ0 = RM0.a;
                                    C1727Qp1 a7 = RM0.a(c8060vO05.c(i22), i18, i21);
                                    C1727Qp1 a8 = RM0.a(c2, -1, i16);
                                    if (floatValue3 < f12) {
                                        c1727Qp1 = a7;
                                    } else {
                                        float k = BU2.k((floatValue3 - f12) / ((float) 520), 0.0f, 1.0f);
                                        Number number3 = (Number) a7.N;
                                        Float valueOf2 = Float.valueOf(((((Number) a8.N).floatValue() - number3.floatValue()) * k) + number3.floatValue());
                                        Number number4 = (Number) a7.O;
                                        c1727Qp1 = new C1727Qp1(valueOf2, Float.valueOf(((((Number) a8.O).floatValue() - number4.floatValue()) * k) + number4.floatValue()));
                                    }
                                    if (floatValue3 >= f12) {
                                        f4 = ((float) Math.sin(BU2.k((floatValue3 - f12) / ((float) 520), 0.0f, 1.0f) * 3.141592653589793d)) * 0.8f;
                                        if (c1727Qp1 == null) {
                                            c1727Qp1 = RM0.a(c2, j11, i16);
                                        }
                                        float floatValue4 = ((Number) c1727Qp1.N).floatValue();
                                        float floatValue5 = ((Number) c1727Qp1.O).floatValue();
                                        int i23 = i16;
                                        ArrayList arrayList3 = arrayList;
                                        arrayList3.add(new GM0(floatValue4, floatValue5, f4, i15, i23));
                                        i16 = i23 + 1;
                                        c2 = c2;
                                        arrayList2 = arrayList3;
                                        interfaceC2712a102 = interfaceC2712a10;
                                        i17 = 4;
                                        i14 = -1;
                                    }
                                }
                                if (c1727Qp1 == null) {
                                }
                                float floatValue42 = ((Number) c1727Qp1.N).floatValue();
                                float floatValue52 = ((Number) c1727Qp1.O).floatValue();
                                int i232 = i16;
                                ArrayList arrayList32 = arrayList;
                                arrayList32.add(new GM0(floatValue42, floatValue52, f4, i15, i232));
                                i16 = i232 + 1;
                                c2 = c2;
                                arrayList2 = arrayList32;
                                interfaceC2712a102 = interfaceC2712a10;
                                i17 = 4;
                                i14 = -1;
                            }
                        }
                        arrayList = arrayList2;
                        interfaceC2712a10 = interfaceC2712a102;
                        c1727Qp1 = null;
                        f4 = 0.0f;
                        if (c1727Qp1 == null) {
                        }
                        float floatValue422 = ((Number) c1727Qp1.N).floatValue();
                        float floatValue522 = ((Number) c1727Qp1.O).floatValue();
                        int i2322 = i16;
                        ArrayList arrayList322 = arrayList;
                        arrayList322.add(new GM0(floatValue422, floatValue522, f4, i15, i2322));
                        i16 = i2322 + 1;
                        c2 = c2;
                        arrayList2 = arrayList322;
                        interfaceC2712a102 = interfaceC2712a10;
                        i17 = 4;
                        i14 = -1;
                    }
                    i15++;
                    arrayList2 = arrayList2;
                    i13 = 0;
                    i14 = -1;
                }
                ArrayList arrayList4 = arrayList2;
                InterfaceC2712a10 interfaceC2712a103 = interfaceC2712a102;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Iterator it = arrayList4.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    GM0 gm02 = (GM0) next;
                    float f14 = 4;
                    C1727Qp1 c1727Qp16 = new C1727Qp1(Integer.valueOf((int) (gm02.c * f14)), Integer.valueOf((int) (gm02.d * f14)));
                    Object obj3 = linkedHashMap2.get(c1727Qp16);
                    if (obj3 == null) {
                        obj3 = new ArrayList();
                        linkedHashMap2.put(c1727Qp16, obj3);
                    }
                    ((List) obj3).add(next);
                }
                HM0 hm02 = this;
                int i24 = hm02.S;
                Set t02 = i24 >= 0 ? SK.t0(hm02.T) : M30.N;
                for (GM0 gm03 : SK.k0(arrayList4, new C4528hG0(6))) {
                    float f15 = 4;
                    Integer valueOf3 = Integer.valueOf((int) (gm03.c * f15));
                    float f16 = gm03.d;
                    List list = (List) linkedHashMap2.get(new C1727Qp1(valueOf3, Integer.valueOf((int) (f15 * f16))));
                    if (list == null) {
                        list = H30.N;
                    }
                    int indexOf = list.indexOf(gm03);
                    int size = list.size();
                    float f17 = gm03.e;
                    float f18 = (size <= 1 || f17 != 0.0f) ? 0.0f : 0.22f;
                    if (size > 1) {
                        c8060vO0 = c8060vO05;
                        d = (indexOf * 6.283185307179586d) / size;
                    } else {
                        c8060vO0 = c8060vO05;
                        d = 0.0d;
                    }
                    if (size > 1) {
                        gm0 = gm03;
                        f = (float) (Math.sin(d) * f18);
                    } else {
                        gm0 = gm03;
                        f = 0.0f;
                    }
                    float f19 = (gm0.c + f) - f17;
                    float cos = f16 + (size > 1 ? (float) (Math.cos(d) * f18) : 0.0f);
                    int i25 = i11;
                    int i26 = 0;
                    while (i26 < i25) {
                        float f20 = 15.0f - f19;
                        i26++;
                        f19 = cos;
                        cos = f20;
                    }
                    long a9 = HO2.a(cos * f11, f19 * f11);
                    float q = AbstractC4244g8.q(f17, 0.25f, 1.0f, ((size <= 1 || f17 != 0.0f) ? 0.4f : 0.33f) * f11);
                    int i27 = gm0.a;
                    C8060vO0 c8060vO06 = c8060vO0;
                    PM0 c3 = c8060vO06.c(i27);
                    int i28 = gm0.b;
                    if (i27 == i24 && t02.contains(Integer.valueOf(i28))) {
                        long j12 = ZK.d;
                        hm0 = this;
                        C2945ax0 c2945ax0 = (C2945ax0) hm0.Y;
                        c8060vO02 = c8060vO06;
                        i = i28;
                        i2 = i27;
                        f2 = q;
                        j = a9;
                        linkedHashMap = linkedHashMap2;
                        f3 = 0.22f;
                        interfaceC2712a103.D(ZK.b((((Number) c2945ax0.Q.getValue()).floatValue() * 0.5f) + 0.35f, j12), ((((Number) c2945ax0.Q.getValue()).floatValue() * 0.25f) + 1.35f) * q, (r19 & 4) != 0 ? interfaceC2712a103.Y() : a9, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                        interfaceC2712a103.D(ZK.b(((Number) c2945ax0.Q.getValue()).floatValue() * 0.6f, AbstractC5557lN0.a(c3)), ((((Number) c2945ax0.Q.getValue()).floatValue() * 0.25f) + 1.35f) * f2, (r19 & 4) != 0 ? interfaceC2712a103.Y() : j, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : new C2500Ya2(f11 * 0.06f, 0.0f, 0, 0, null, 30), null, 3);
                    } else {
                        hm0 = this;
                        linkedHashMap = linkedHashMap2;
                        c8060vO02 = c8060vO06;
                        i = i28;
                        i2 = i27;
                        f2 = q;
                        j = a9;
                        f3 = 0.22f;
                    }
                    int i29 = i + 1;
                    boolean z2 = i2 == hm0.U;
                    long b = ZK.b(f3, ZK.b);
                    float f21 = 0.12f * f2;
                    float f22 = f2;
                    interfaceC2712a103.D(b, f22, (r19 & 4) != 0 ? interfaceC2712a103.Y() : C7891ui1.i(j, HO2.a(f21, f2 * 0.18f)), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                    long j13 = j;
                    interfaceC2712a103.D(AbstractC5557lN0.a(c3), f22, (r19 & 4) != 0 ? interfaceC2712a103.Y() : j13, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                    interfaceC2712a103.D(AbstractC5557lN0.b(c3), f2 * 0.82f, (r19 & 4) != 0 ? interfaceC2712a103.Y() : j13, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                    long j14 = ZK.d;
                    Set set2 = t02;
                    interfaceC2712a103.D(ZK.b(0.85f, j14), f2 * 0.52f, (r19 & 4) != 0 ? interfaceC2712a103.Y() : j, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                    float f23 = -f2;
                    interfaceC2712a103.D(ZK.b(0.35f, j14), f2 * 0.3f, (r19 & 4) != 0 ? interfaceC2712a103.Y() : C7891ui1.i(j, HO2.a(f23 * 0.35f, f23 * 0.38f)), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                    if (z2) {
                        interfaceC2712a103.D(j14, f2 * 1.02f, (r19 & 4) != 0 ? interfaceC2712a103.Y() : j, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : new C2500Ya2(f21, 0.0f, 0, 0, null, 30), null, 3);
                    }
                    Paint paint = (Paint) NM0.a.getValue();
                    paint.setColor(AbstractC5216k03.j(AbstractC5557lN0.a(c3)));
                    paint.setTextSize(f2 * 0.9f);
                    InterfaceC2489Xy t = interfaceC2712a103.F().t();
                    Canvas canvas = I9.a;
                    ((H9) t).a.drawText(String.valueOf(i29), C7891ui1.e(j), (f2 * 0.32f) + C7891ui1.f(j), paint);
                    hm02 = hm0;
                    linkedHashMap2 = linkedHashMap;
                    c8060vO05 = c8060vO02;
                    t02 = set2;
                    i11 = i25;
                }
                return C0589Fq2.a;
            }
            Object next2 = c7910un0.next();
            int i30 = i12 + 1;
            if (i12 < 0) {
                TK.s();
                throw null;
            }
            C1727Qp1 c1727Qp17 = (C1727Qp1) next2;
            int intValue3 = ((Number) c1727Qp17.N).intValue();
            int intValue4 = ((Number) c1727Qp17.O).intValue();
            Iterator it2 = PM0.V.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next3 = it2.next();
                if (((PM0) next3).ordinal() * 13 == i12) {
                    obj2 = next3;
                    break;
                }
            }
            PM0 pm04 = (PM0) obj2;
            NM0.c(fm0, interfaceC2712a102, f11, intValue3, intValue4, pm04 != null ? AbstractC5557lN0.b(pm04) : ZK.d);
            if (C8060vO0.g.contains(Integer.valueOf(i12))) {
                Float valueOf4 = Float.valueOf(intValue3 + 0.5f);
                i4 = intValue4;
                NM0.d(interfaceC2712a102, ((C7891ui1) fm0.j(valueOf4, Float.valueOf(i4 + 0.5f))).a, f11 * 0.34f, ZK.b(0.55f, AbstractC5557lN0.b));
            } else {
                i4 = intValue4;
            }
            if (pm04 != null) {
                NM0.d(interfaceC2712a102, ((C7891ui1) fm0.j(Float.valueOf(intValue3 + 0.5f), Float.valueOf(i4 + 0.5f))).a, f11 * 0.3f, ZK.b(0.9f, ZK.d));
            }
            i12 = i30;
        }
    }
}
