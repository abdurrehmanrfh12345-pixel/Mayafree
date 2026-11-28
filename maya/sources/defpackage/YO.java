package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class YO implements UO {
    public final VO N;
    public final InterfaceC1693Qh O;
    public final AtomicReference P = new AtomicReference(null);
    public final Object Q = new Object();
    public final C0952Jd1 R;
    public final C6221o12 S;
    public final C2258Vs0 T;
    public final C1056Kd1 U;
    public final C1056Kd1 V;
    public final C2258Vs0 W;
    public final C4511hC X;
    public final C4511hC Y;
    public final C2258Vs0 Z;
    public C2258Vs0 a0;
    public boolean b0;
    public YO c0;
    public int d0;
    public final C8655xm e0;
    public final TO f0;
    public boolean g0;

    /* JADX WARN: Type inference failed for: r0v1, types: [xm, java.lang.Object] */
    public YO(VO vo, C5174jq2 c5174jq2) {
        this.N = vo;
        this.O = c5174jq2;
        C0952Jd1 c0952Jd1 = new C0952Jd1(new C1056Kd1());
        this.R = c0952Jd1;
        C6221o12 c6221o12 = new C6221o12();
        if (vo.c()) {
            c6221o12.W = new C6622pd1();
        }
        if (vo.e()) {
            c6221o12.e();
        }
        this.S = c6221o12;
        this.T = new C2258Vs0(18);
        this.U = new C1056Kd1();
        this.V = new C1056Kd1();
        this.W = new C2258Vs0(18);
        C4511hC c4511hC = new C4511hC();
        this.X = c4511hC;
        C4511hC c4511hC2 = new C4511hC();
        this.Y = c4511hC2;
        this.Z = new C2258Vs0(18);
        this.a0 = new C2258Vs0(18);
        ?? obj = new Object();
        obj.a = false;
        this.e0 = obj;
        TO to = new TO(c5174jq2, vo, c6221o12, c0952Jd1, c4511hC, c4511hC2, this);
        vo.l(to);
        this.f0 = to;
        boolean z = vo instanceof C7025rF1;
        int i = PM.a;
    }

    public final void A(Object obj) {
        synchronized (this.Q) {
            try {
                t(obj);
                Object e = ((C0640Gd1) this.W.O).e(obj);
                if (e != null) {
                    if (e instanceof C1056Kd1) {
                        C1056Kd1 c1056Kd1 = (C1056Kd1) e;
                        Object[] objArr = c1056Kd1.b;
                        long[] jArr = c1056Kd1.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i = 0;
                            while (true) {
                                long j = jArr[i];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i2 = 8 - ((~(i - length)) >>> 31);
                                    for (int i3 = 0; i3 < i2; i3++) {
                                        if ((255 & j) < 128) {
                                            t((C2840aX) objArr[(i << 3) + i3]);
                                        }
                                        j >>= 8;
                                    }
                                    if (i2 != 8) {
                                        break;
                                    }
                                }
                                if (i == length) {
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    } else {
                        t((C2840aX) e);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.UO
    public final void a() {
        synchronized (this.Q) {
            try {
                TO to = this.f0;
                if (!(!to.E)) {
                    BT2.g("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                    throw null;
                }
                if (!this.g0) {
                    this.g0 = true;
                    int i = PM.a;
                    C4511hC c4511hC = to.K;
                    if (c4511hC != null) {
                        g(c4511hC);
                    }
                    boolean z = this.S.O > 0;
                    if (z || (!this.R.N.g())) {
                        XO xo = new XO(this.R);
                        if (z) {
                            this.O.getClass();
                            C6721q12 h = this.S.h();
                            try {
                                ZE2.i(h, xo);
                                h.e(true);
                                this.O.clear();
                                this.O.d();
                                xo.e();
                            } catch (Throwable th) {
                                h.e(false);
                                throw th;
                            }
                        }
                        xo.d();
                    }
                    TO to2 = this.f0;
                    to2.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        to2.b.o(to2);
                        to2.D.N.clear();
                        to2.r.clear();
                        to2.e.c.d();
                        to2.u = null;
                        to2.a.clear();
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        this.N.p(this);
    }

    @Override // defpackage.UO
    public final void b(InterfaceC0959Jf0 interfaceC0959Jf0) {
        l((C5802mM) interfaceC0959Jf0);
    }

    public final void c() {
        this.P.set(null);
        this.X.c.d();
        this.Y.c.d();
        C0952Jd1 c0952Jd1 = this.R;
        if (!(!c0952Jd1.N.g())) {
            return;
        }
        new ArrayList();
        new ArrayList();
        new ArrayList();
        new ArrayList();
        if (!(!c0952Jd1.N.g())) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = c0952Jd1.iterator();
            while (true) {
                C1486Oh0 c1486Oh0 = (C1486Oh0) it;
                if (!c1486Oh0.hasNext()) {
                    return;
                }
                II1 ii1 = (II1) c1486Oh0.next();
                c1486Oh0.remove();
                ii1.c();
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void d(Object obj, boolean z) {
        int i;
        Object e = ((C0640Gd1) this.T.O).e(obj);
        if (e == null) {
            return;
        }
        boolean z2 = e instanceof C1056Kd1;
        C1056Kd1 c1056Kd1 = this.U;
        C1056Kd1 c1056Kd12 = this.V;
        C2258Vs0 c2258Vs0 = this.Z;
        if (!z2) {
            C5276kF1 c5276kF1 = (C5276kF1) e;
            if (c2258Vs0.y(obj, c5276kF1) || c5276kF1.b(obj) == 1) {
                return;
            }
            if (c5276kF1.g == null || z) {
                c1056Kd1.a(c5276kF1);
                return;
            } else {
                c1056Kd12.a(c5276kF1);
                return;
            }
        }
        C1056Kd1 c1056Kd13 = (C1056Kd1) e;
        Object[] objArr = c1056Kd13.b;
        long[] jArr = c1056Kd13.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j = jArr[i2];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8;
                int i4 = 8 - ((~(i2 - length)) >>> 31);
                int i5 = 0;
                while (i5 < i4) {
                    if ((j & 255) < 128) {
                        C5276kF1 c5276kF12 = (C5276kF1) objArr[(i2 << 3) + i5];
                        if (!c2258Vs0.y(obj, c5276kF12) && c5276kF12.b(obj) != 1) {
                            if (c5276kF12.g == null || z) {
                                c1056Kd1.a(c5276kF12);
                            } else {
                                c1056Kd12.a(c5276kF12);
                            }
                        }
                        i = 8;
                    } else {
                        i = i3;
                    }
                    j >>= i;
                    i5++;
                    i3 = i;
                }
                if (i4 != i3) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    public final void e(Set set, boolean z) {
        C2258Vs0 c2258Vs0;
        int i;
        long[] jArr;
        long[] jArr2;
        int i2;
        int i3;
        boolean c;
        Object[] objArr;
        long[] jArr3;
        Object[] objArr2;
        long[] jArr4;
        long[] jArr5;
        int i4;
        long[] jArr6;
        int i5;
        int i6;
        int i7;
        boolean z2;
        Object[] objArr3;
        int i8;
        Object[] objArr4;
        Object[] objArr5;
        C2258Vs0 c2258Vs02;
        Object[] objArr6;
        C2258Vs0 c2258Vs03;
        int i9;
        int i10;
        int i11;
        boolean z3 = set instanceof ZN1;
        C2258Vs0 c2258Vs04 = this.W;
        char c2 = 7;
        long j = -9187201950435737472L;
        int i12 = 8;
        if (z3) {
            C1056Kd1 c1056Kd1 = ((ZN1) set).N;
            Object[] objArr7 = c1056Kd1.b;
            long[] jArr7 = c1056Kd1.a;
            int length = jArr7.length - 2;
            if (length >= 0) {
                int i13 = 0;
                while (true) {
                    long j2 = jArr7[i13];
                    if ((((~j2) << c2) & j2 & j) != j) {
                        int i14 = 8 - ((~(i13 - length)) >>> 31);
                        int i15 = 0;
                        while (i15 < i14) {
                            if ((j2 & 255) < 128) {
                                Object obj = objArr7[(i13 << 3) + i15];
                                if (obj instanceof C5276kF1) {
                                    ((C5276kF1) obj).b(null);
                                } else {
                                    d(obj, z);
                                    Object e = ((C0640Gd1) c2258Vs04.O).e(obj);
                                    if (e != null) {
                                        if (e instanceof C1056Kd1) {
                                            C1056Kd1 c1056Kd12 = (C1056Kd1) e;
                                            Object[] objArr8 = c1056Kd12.b;
                                            long[] jArr8 = c1056Kd12.a;
                                            int length2 = jArr8.length - 2;
                                            if (length2 >= 0) {
                                                objArr6 = objArr7;
                                                c2258Vs03 = c2258Vs04;
                                                int i16 = 0;
                                                while (true) {
                                                    long j3 = jArr8[i16];
                                                    i9 = i14;
                                                    i10 = i15;
                                                    if ((((~j3) << c2) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i17 = 8 - ((~(i16 - length2)) >>> 31);
                                                        for (int i18 = 0; i18 < i17; i18++) {
                                                            if ((j3 & 255) < 128) {
                                                                d((C2840aX) objArr8[(i16 << 3) + i18], z);
                                                            }
                                                            j3 >>= 8;
                                                        }
                                                        if (i17 != 8) {
                                                            break;
                                                        }
                                                    }
                                                    if (i16 == length2) {
                                                        break;
                                                    }
                                                    i16++;
                                                    i14 = i9;
                                                    i15 = i10;
                                                    c2 = 7;
                                                }
                                            }
                                        } else {
                                            objArr6 = objArr7;
                                            c2258Vs03 = c2258Vs04;
                                            i9 = i14;
                                            i10 = i15;
                                            d((C2840aX) e, z);
                                        }
                                        i11 = 8;
                                    }
                                }
                                objArr6 = objArr7;
                                c2258Vs03 = c2258Vs04;
                                i9 = i14;
                                i10 = i15;
                                i11 = 8;
                            } else {
                                objArr6 = objArr7;
                                c2258Vs03 = c2258Vs04;
                                i9 = i14;
                                i10 = i15;
                                i11 = i12;
                            }
                            j2 >>= i11;
                            i15 = i10 + 1;
                            i12 = i11;
                            c2258Vs04 = c2258Vs03;
                            i14 = i9;
                            c2 = 7;
                            objArr7 = objArr6;
                        }
                        objArr5 = objArr7;
                        c2258Vs02 = c2258Vs04;
                        if (i14 != i12) {
                            break;
                        }
                    } else {
                        objArr5 = objArr7;
                        c2258Vs02 = c2258Vs04;
                    }
                    if (i13 == length) {
                        break;
                    }
                    i13++;
                    objArr7 = objArr5;
                    c2258Vs04 = c2258Vs02;
                    c2 = 7;
                    j = -9187201950435737472L;
                    i12 = 8;
                }
            }
        } else {
            C2258Vs0 c2258Vs05 = c2258Vs04;
            for (Object obj2 : set) {
                if (obj2 instanceof C5276kF1) {
                    ((C5276kF1) obj2).b(null);
                    c2258Vs0 = c2258Vs05;
                } else {
                    d(obj2, z);
                    c2258Vs0 = c2258Vs05;
                    Object e2 = ((C0640Gd1) c2258Vs0.O).e(obj2);
                    if (e2 != null) {
                        if (e2 instanceof C1056Kd1) {
                            C1056Kd1 c1056Kd13 = (C1056Kd1) e2;
                            Object[] objArr9 = c1056Kd13.b;
                            long[] jArr9 = c1056Kd13.a;
                            int length3 = jArr9.length - 2;
                            if (length3 >= 0) {
                                while (true) {
                                    long j4 = jArr9[i];
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i19 = 8 - ((~(i - length3)) >>> 31);
                                        for (int i20 = 0; i20 < i19; i20++) {
                                            if ((j4 & 255) < 128) {
                                                d((C2840aX) objArr9[(i << 3) + i20], z);
                                            }
                                            j4 >>= 8;
                                        }
                                        if (i19 != 8) {
                                            break;
                                        }
                                    }
                                    i = i != length3 ? i + 1 : 0;
                                }
                            }
                        } else {
                            d((C2840aX) e2, z);
                        }
                    }
                }
                c2258Vs05 = c2258Vs0;
            }
        }
        C2258Vs0 c2258Vs06 = this.T;
        C1056Kd1 c1056Kd14 = this.U;
        if (z) {
            C1056Kd1 c1056Kd15 = this.V;
            if (c1056Kd15.h()) {
                C0640Gd1 c0640Gd1 = (C0640Gd1) c2258Vs06.O;
                long[] jArr10 = c0640Gd1.a;
                int length4 = jArr10.length - 2;
                if (length4 >= 0) {
                    int i21 = 0;
                    while (true) {
                        long j5 = jArr10[i21];
                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i22 = 8 - ((~(i21 - length4)) >>> 31);
                            int i23 = 0;
                            while (i23 < i22) {
                                if ((j5 & 255) < 128) {
                                    int i24 = (i21 << 3) + i23;
                                    Object obj3 = c0640Gd1.b[i24];
                                    Object obj4 = c0640Gd1.c[i24];
                                    if (obj4 instanceof C1056Kd1) {
                                        C1056Kd1 c1056Kd16 = (C1056Kd1) obj4;
                                        Object[] objArr10 = c1056Kd16.b;
                                        long[] jArr11 = c1056Kd16.a;
                                        int length5 = jArr11.length - 2;
                                        jArr6 = jArr10;
                                        i5 = length4;
                                        if (length5 >= 0) {
                                            int i25 = 0;
                                            while (true) {
                                                long j6 = jArr11[i25];
                                                i7 = i22;
                                                long[] jArr12 = jArr11;
                                                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i26 = 8 - ((~(i25 - length5)) >>> 31);
                                                    int i27 = 0;
                                                    while (i27 < i26) {
                                                        if ((j6 & 255) < 128) {
                                                            i8 = i21;
                                                            int i28 = (i25 << 3) + i27;
                                                            objArr4 = objArr10;
                                                            C5276kF1 c5276kF1 = (C5276kF1) objArr10[i28];
                                                            if (c1056Kd15.c(c5276kF1) || c1056Kd14.c(c5276kF1)) {
                                                                c1056Kd16.k(i28);
                                                            }
                                                        } else {
                                                            i8 = i21;
                                                            objArr4 = objArr10;
                                                        }
                                                        j6 >>= 8;
                                                        i27++;
                                                        i21 = i8;
                                                        objArr10 = objArr4;
                                                    }
                                                    i6 = i21;
                                                    objArr3 = objArr10;
                                                    if (i26 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    i6 = i21;
                                                    objArr3 = objArr10;
                                                }
                                                if (i25 == length5) {
                                                    break;
                                                }
                                                i25++;
                                                i22 = i7;
                                                jArr11 = jArr12;
                                                i21 = i6;
                                                objArr10 = objArr3;
                                            }
                                        } else {
                                            i6 = i21;
                                            i7 = i22;
                                        }
                                        z2 = c1056Kd16.g();
                                    } else {
                                        jArr6 = jArr10;
                                        i5 = length4;
                                        i6 = i21;
                                        i7 = i22;
                                        C5276kF1 c5276kF12 = (C5276kF1) obj4;
                                        z2 = c1056Kd15.c(c5276kF12) || c1056Kd14.c(c5276kF12);
                                    }
                                    if (z2) {
                                        c0640Gd1.h(i24);
                                    }
                                } else {
                                    jArr6 = jArr10;
                                    i5 = length4;
                                    i6 = i21;
                                    i7 = i22;
                                }
                                j5 >>= 8;
                                i23++;
                                length4 = i5;
                                jArr10 = jArr6;
                                i22 = i7;
                                i21 = i6;
                            }
                            jArr5 = jArr10;
                            int i29 = length4;
                            int i30 = i21;
                            if (i22 != 8) {
                                break;
                            }
                            length4 = i29;
                            i4 = i30;
                        } else {
                            jArr5 = jArr10;
                            i4 = i21;
                        }
                        if (i4 == length4) {
                            break;
                        }
                        i21 = i4 + 1;
                        jArr10 = jArr5;
                    }
                }
                c1056Kd15.b();
                j();
                return;
            }
        }
        if (c1056Kd14.h()) {
            C0640Gd1 c0640Gd12 = (C0640Gd1) c2258Vs06.O;
            long[] jArr13 = c0640Gd12.a;
            int length6 = jArr13.length - 2;
            if (length6 >= 0) {
                int i31 = 0;
                while (true) {
                    long j7 = jArr13[i31];
                    if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i32 = 8 - ((~(i31 - length6)) >>> 31);
                        int i33 = 0;
                        while (i33 < i32) {
                            if ((j7 & 255) < 128) {
                                int i34 = (i31 << 3) + i33;
                                Object obj5 = c0640Gd12.b[i34];
                                Object obj6 = c0640Gd12.c[i34];
                                if (obj6 instanceof C1056Kd1) {
                                    C1056Kd1 c1056Kd17 = (C1056Kd1) obj6;
                                    Object[] objArr11 = c1056Kd17.b;
                                    long[] jArr14 = c1056Kd17.a;
                                    int length7 = jArr14.length - 2;
                                    if (length7 >= 0) {
                                        long[] jArr15 = jArr13;
                                        i2 = length6;
                                        int i35 = 0;
                                        while (true) {
                                            long j8 = jArr14[i35];
                                            i3 = i32;
                                            jArr2 = jArr15;
                                            if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i36 = 8 - ((~(i35 - length7)) >>> 31);
                                                int i37 = 0;
                                                while (i37 < i36) {
                                                    if ((j8 & 255) < 128) {
                                                        jArr4 = jArr14;
                                                        int i38 = (i35 << 3) + i37;
                                                        objArr2 = objArr11;
                                                        if (c1056Kd14.c((C5276kF1) objArr11[i38])) {
                                                            c1056Kd17.k(i38);
                                                        }
                                                    } else {
                                                        objArr2 = objArr11;
                                                        jArr4 = jArr14;
                                                    }
                                                    j8 >>= 8;
                                                    i37++;
                                                    jArr14 = jArr4;
                                                    objArr11 = objArr2;
                                                }
                                                objArr = objArr11;
                                                jArr3 = jArr14;
                                                if (i36 != 8) {
                                                    break;
                                                }
                                            } else {
                                                objArr = objArr11;
                                                jArr3 = jArr14;
                                            }
                                            if (i35 == length7) {
                                                break;
                                            }
                                            i35++;
                                            i32 = i3;
                                            jArr15 = jArr2;
                                            jArr14 = jArr3;
                                            objArr11 = objArr;
                                        }
                                    } else {
                                        jArr2 = jArr13;
                                        i2 = length6;
                                        i3 = i32;
                                    }
                                    c = c1056Kd17.g();
                                } else {
                                    jArr2 = jArr13;
                                    i2 = length6;
                                    i3 = i32;
                                    c = c1056Kd14.c((C5276kF1) obj6);
                                }
                                if (c) {
                                    c0640Gd12.h(i34);
                                }
                            } else {
                                jArr2 = jArr13;
                                i2 = length6;
                                i3 = i32;
                            }
                            j7 >>= 8;
                            i33++;
                            length6 = i2;
                            i32 = i3;
                            jArr13 = jArr2;
                        }
                        jArr = jArr13;
                        int i39 = length6;
                        if (i32 != 8) {
                            break;
                        } else {
                            length6 = i39;
                        }
                    } else {
                        jArr = jArr13;
                    }
                    if (i31 == length6) {
                        break;
                    }
                    i31++;
                    jArr13 = jArr;
                }
            }
            j();
            c1056Kd14.b();
        }
    }

    public final void f() {
        synchronized (this.Q) {
            try {
                g(this.X);
                o();
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.R.N.g()) {
                            C0952Jd1 c0952Jd1 = this.R;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c0952Jd1.N.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = c0952Jd1.iterator();
                                    while (((WT1) ((C1486Oh0) it).P).hasNext()) {
                                        II1 ii1 = (II1) ((WT1) ((C1486Oh0) it).P).next();
                                        ((C1486Oh0) it).remove();
                                        ii1.c();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                } catch (Exception e) {
                    c();
                    throw e;
                }
            }
        }
    }

    public final void g(C4511hC c4511hC) {
        XO xo;
        boolean z;
        long[] jArr;
        int i;
        boolean z2;
        XO xo2;
        long[] jArr2;
        int i2;
        int i3;
        char c;
        long j;
        int i4;
        boolean z3;
        long[] jArr3;
        long[] jArr4;
        InterfaceC1693Qh interfaceC1693Qh = this.O;
        C4511hC c4511hC2 = this.Y;
        XO xo3 = new XO(this.R);
        try {
            if (c4511hC.c.f()) {
                if (c4511hC2.c.f()) {
                    xo3.d();
                    return;
                }
                return;
            }
            try {
                Trace.beginSection("Compose:applyChanges");
                try {
                    interfaceC1693Qh.getClass();
                    C6721q12 h = this.S.h();
                    int i5 = 0;
                    try {
                        c4511hC.c(interfaceC1693Qh, h, xo3);
                        boolean z4 = true;
                        h.e(true);
                        interfaceC1693Qh.d();
                        Trace.endSection();
                        xo3.e();
                        ArrayList arrayList = (ArrayList) xo3.e;
                        if (!arrayList.isEmpty()) {
                            Trace.beginSection("Compose:sideeffects");
                            try {
                                int size = arrayList.size();
                                for (int i6 = 0; i6 < size; i6++) {
                                    ((InterfaceC0439Ef0) arrayList.get(i6)).a();
                                }
                                arrayList.clear();
                                Trace.endSection();
                            } finally {
                                Trace.endSection();
                            }
                        }
                        if (this.b0) {
                            Trace.beginSection("Compose:unobserve");
                            try {
                                this.b0 = false;
                                C0640Gd1 c0640Gd1 = (C0640Gd1) this.T.O;
                                long[] jArr5 = c0640Gd1.a;
                                int length = jArr5.length - 2;
                                if (length >= 0) {
                                    int i7 = 0;
                                    while (true) {
                                        long j2 = jArr5[i7];
                                        char c2 = 7;
                                        long j3 = -9187201950435737472L;
                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i8 = 8;
                                            int i9 = 8 - ((~(i7 - length)) >>> 31);
                                            while (i5 < i9) {
                                                if ((j2 & 255) < 128) {
                                                    int i10 = (i7 << 3) + i5;
                                                    Object obj = c0640Gd1.b[i10];
                                                    Object obj2 = c0640Gd1.c[i10];
                                                    if (obj2 instanceof C1056Kd1) {
                                                        C1056Kd1 c1056Kd1 = (C1056Kd1) obj2;
                                                        Object[] objArr = c1056Kd1.b;
                                                        long[] jArr6 = c1056Kd1.a;
                                                        int length2 = jArr6.length - 2;
                                                        xo2 = xo3;
                                                        jArr2 = jArr5;
                                                        if (length2 >= 0) {
                                                            int i11 = 0;
                                                            while (true) {
                                                                try {
                                                                    long j4 = jArr6[i11];
                                                                    i2 = length;
                                                                    i3 = i7;
                                                                    c = 7;
                                                                    j = -9187201950435737472L;
                                                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                        int i12 = 8 - ((~(i11 - length2)) >>> 31);
                                                                        int i13 = 0;
                                                                        while (i13 < i12) {
                                                                            if ((j4 & 255) < 128) {
                                                                                jArr4 = jArr6;
                                                                                int i14 = (i11 << 3) + i13;
                                                                                if (!((C5276kF1) objArr[i14]).a()) {
                                                                                    c1056Kd1.k(i14);
                                                                                }
                                                                            } else {
                                                                                jArr4 = jArr6;
                                                                            }
                                                                            j4 >>= 8;
                                                                            i13++;
                                                                            jArr6 = jArr4;
                                                                        }
                                                                        jArr3 = jArr6;
                                                                        z2 = true;
                                                                        if (i12 != 8) {
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        jArr3 = jArr6;
                                                                        z2 = true;
                                                                    }
                                                                    if (i11 == length2) {
                                                                        break;
                                                                    }
                                                                    i11++;
                                                                    length = i2;
                                                                    i7 = i3;
                                                                    jArr6 = jArr3;
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    throw th;
                                                                }
                                                            }
                                                        } else {
                                                            i2 = length;
                                                            i3 = i7;
                                                            c = 7;
                                                            j = -9187201950435737472L;
                                                            z2 = true;
                                                        }
                                                        z3 = c1056Kd1.g();
                                                    } else {
                                                        xo2 = xo3;
                                                        jArr2 = jArr5;
                                                        i2 = length;
                                                        i3 = i7;
                                                        c = c2;
                                                        j = -9187201950435737472L;
                                                        z2 = true;
                                                        z3 = !((C5276kF1) obj2).a();
                                                    }
                                                    if (z3) {
                                                        c0640Gd1.h(i10);
                                                    }
                                                    i4 = 8;
                                                } else {
                                                    z2 = z4;
                                                    xo2 = xo3;
                                                    jArr2 = jArr5;
                                                    i2 = length;
                                                    i3 = i7;
                                                    c = c2;
                                                    j = j3;
                                                    i4 = i8;
                                                }
                                                j2 >>= i4;
                                                i5++;
                                                i8 = i4;
                                                c2 = c;
                                                j3 = j;
                                                xo3 = xo2;
                                                jArr5 = jArr2;
                                                length = i2;
                                                i7 = i3;
                                                z4 = z2;
                                            }
                                            z = z4;
                                            xo = xo3;
                                            jArr = jArr5;
                                            int i15 = length;
                                            int i16 = i7;
                                            if (i9 != i8) {
                                                break;
                                            }
                                            length = i15;
                                            i = i16;
                                        } else {
                                            z = z4;
                                            xo = xo3;
                                            jArr = jArr5;
                                            i = i7;
                                        }
                                        if (i == length) {
                                            break;
                                        }
                                        i7 = i + 1;
                                        xo3 = xo;
                                        jArr5 = jArr;
                                        z4 = z;
                                        i5 = 0;
                                    }
                                } else {
                                    xo = xo3;
                                }
                                j();
                                Trace.endSection();
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } else {
                            xo = xo3;
                        }
                        if (c4511hC2.c.f()) {
                            xo.d();
                        }
                    } catch (Throwable th3) {
                        try {
                            h.e(false);
                            throw th3;
                        } catch (Throwable th4) {
                            th = th4;
                            Trace.endSection();
                            throw th;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
                if (c4511hC2.c.f()) {
                    xo3.d();
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public final void h() {
        synchronized (this.Q) {
            try {
                if (this.Y.c.g()) {
                    g(this.Y);
                }
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.R.N.g()) {
                            C0952Jd1 c0952Jd1 = this.R;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c0952Jd1.N.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = c0952Jd1.iterator();
                                    while (((WT1) ((C1486Oh0) it).P).hasNext()) {
                                        II1 ii1 = (II1) ((WT1) ((C1486Oh0) it).P).next();
                                        ((C1486Oh0) it).remove();
                                        ii1.c();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e) {
                        c();
                        throw e;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public final void i() {
        synchronized (this.Q) {
            try {
                this.f0.u = null;
                if (!this.R.N.g()) {
                    C0952Jd1 c0952Jd1 = this.R;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!c0952Jd1.N.g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = c0952Jd1.iterator();
                            while (true) {
                                C1486Oh0 c1486Oh0 = (C1486Oh0) it;
                                if (!c1486Oh0.hasNext()) {
                                    break;
                                }
                                II1 ii1 = (II1) c1486Oh0.next();
                                c1486Oh0.remove();
                                ii1.c();
                            }
                            Trace.endSection();
                        } finally {
                        }
                    }
                }
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.R.N.g()) {
                            C0952Jd1 c0952Jd12 = this.R;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c0952Jd12.N.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it2 = c0952Jd12.iterator();
                                    while (true) {
                                        C1486Oh0 c1486Oh02 = (C1486Oh0) it2;
                                        if (!c1486Oh02.hasNext()) {
                                            break;
                                        }
                                        II1 ii12 = (II1) c1486Oh02.next();
                                        c1486Oh02.remove();
                                        ii12.c();
                                    }
                                    Trace.endSection();
                                } finally {
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e) {
                        c();
                        throw e;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void j() {
        long[] jArr;
        long[] jArr2;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        Object[] objArr;
        long[] jArr3;
        Object[] objArr2;
        long[] jArr4;
        YO yo = this;
        C0640Gd1 c0640Gd1 = (C0640Gd1) yo.W.O;
        long[] jArr5 = c0640Gd1.a;
        int length = jArr5.length - 2;
        long j = 255;
        char c = 7;
        long j2 = -9187201950435737472L;
        int i5 = 8;
        if (length >= 0) {
            int i6 = 0;
            while (true) {
                long j3 = jArr5[i6];
                if ((((~j3) << c) & j3 & j2) != j2) {
                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                    int i8 = 0;
                    while (i8 < i7) {
                        if ((j3 & j) < 128) {
                            int i9 = (i6 << 3) + i8;
                            Object obj = c0640Gd1.b[i9];
                            Object obj2 = c0640Gd1.c[i9];
                            boolean z2 = obj2 instanceof C1056Kd1;
                            C2258Vs0 c2258Vs0 = yo.T;
                            if (z2) {
                                C1056Kd1 c1056Kd1 = (C1056Kd1) obj2;
                                Object[] objArr3 = c1056Kd1.b;
                                long[] jArr6 = c1056Kd1.a;
                                int length2 = jArr6.length - 2;
                                jArr2 = jArr5;
                                i = length;
                                if (length2 >= 0) {
                                    int i10 = 0;
                                    while (true) {
                                        long j4 = jArr6[i10];
                                        i2 = i7;
                                        i3 = i8;
                                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                            int i12 = 0;
                                            while (i12 < i11) {
                                                if ((j4 & 255) < 128) {
                                                    jArr4 = jArr6;
                                                    int i13 = (i10 << 3) + i12;
                                                    objArr2 = objArr3;
                                                    if (!((C0640Gd1) c2258Vs0.O).b((C2840aX) objArr3[i13])) {
                                                        c1056Kd1.k(i13);
                                                    }
                                                } else {
                                                    objArr2 = objArr3;
                                                    jArr4 = jArr6;
                                                }
                                                j4 >>= 8;
                                                i12++;
                                                jArr6 = jArr4;
                                                objArr3 = objArr2;
                                            }
                                            objArr = objArr3;
                                            jArr3 = jArr6;
                                            if (i11 != 8) {
                                                break;
                                            }
                                        } else {
                                            objArr = objArr3;
                                            jArr3 = jArr6;
                                        }
                                        if (i10 == length2) {
                                            break;
                                        }
                                        i10++;
                                        i7 = i2;
                                        i8 = i3;
                                        jArr6 = jArr3;
                                        objArr3 = objArr;
                                    }
                                } else {
                                    i2 = i7;
                                    i3 = i8;
                                }
                                z = c1056Kd1.g();
                            } else {
                                jArr2 = jArr5;
                                i = length;
                                i2 = i7;
                                i3 = i8;
                                z = !((C0640Gd1) c2258Vs0.O).b((C2840aX) obj2);
                            }
                            if (z) {
                                c0640Gd1.h(i9);
                            }
                            i4 = 8;
                        } else {
                            jArr2 = jArr5;
                            i = length;
                            i2 = i7;
                            i3 = i8;
                            i4 = i5;
                        }
                        j3 >>= i4;
                        i8 = i3 + 1;
                        i5 = i4;
                        jArr5 = jArr2;
                        length = i;
                        i7 = i2;
                        j = 255;
                        yo = this;
                    }
                    jArr = jArr5;
                    int i14 = length;
                    if (i7 != i5) {
                        break;
                    } else {
                        length = i14;
                    }
                } else {
                    jArr = jArr5;
                }
                if (i6 == length) {
                    break;
                }
                i6++;
                yo = this;
                jArr5 = jArr;
                j = 255;
                c = 7;
                j2 = -9187201950435737472L;
                i5 = 8;
            }
        }
        C1056Kd1 c1056Kd12 = this.V;
        if (!c1056Kd12.h()) {
            return;
        }
        Object[] objArr4 = c1056Kd12.b;
        long[] jArr7 = c1056Kd12.a;
        int length3 = jArr7.length - 2;
        if (length3 < 0) {
            return;
        }
        int i15 = 0;
        while (true) {
            long j5 = jArr7[i15];
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i16 = 8 - ((~(i15 - length3)) >>> 31);
                for (int i17 = 0; i17 < i16; i17++) {
                    if ((j5 & 255) < 128) {
                        int i18 = (i15 << 3) + i17;
                        if (!(((C5276kF1) objArr4[i18]).g != null)) {
                            c1056Kd12.k(i18);
                        }
                    }
                    j5 >>= 8;
                }
                if (i16 != 8) {
                    return;
                }
            }
            if (i15 == length3) {
                return;
            } else {
                i15++;
            }
        }
    }

    public final void k(C5802mM c5802mM) {
        try {
            synchronized (this.Q) {
                n();
                C2258Vs0 c2258Vs0 = this.a0;
                this.a0 = new C2258Vs0(18);
                try {
                    u();
                    TO to = this.f0;
                    if (!to.e.c.f()) {
                        ZE2.c("Expected applyChanges() to have been called");
                        throw null;
                    }
                    to.p(c2258Vs0, c5802mM);
                } catch (Exception e) {
                    this.a0 = c2258Vs0;
                    throw e;
                }
            }
        } catch (Throwable th) {
            try {
                if (!this.R.N.g()) {
                    C0952Jd1 c0952Jd1 = this.R;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!c0952Jd1.N.g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = c0952Jd1.iterator();
                            while (((WT1) ((C1486Oh0) it).P).hasNext()) {
                                II1 ii1 = (II1) ((WT1) ((C1486Oh0) it).P).next();
                                ((C1486Oh0) it).remove();
                                ii1.c();
                            }
                            Trace.endSection();
                        } catch (Throwable th2) {
                            Trace.endSection();
                            throw th2;
                        }
                    }
                }
                throw th;
            } catch (Exception e2) {
                c();
                throw e2;
            }
        }
    }

    public final void l(C5802mM c5802mM) {
        if (!this.g0) {
            this.N.a(this, c5802mM);
        } else {
            BT2.g("The composition is disposed");
            throw null;
        }
    }

    public final void m() {
        synchronized (this.Q) {
            try {
                boolean z = this.S.O > 0;
                try {
                    if (!z) {
                        if (!this.R.N.g()) {
                        }
                        ((C0640Gd1) this.T.O).a();
                        ((C0640Gd1) this.W.O).a();
                        ((C0640Gd1) this.a0.O).a();
                        this.X.c.d();
                        this.Y.c.d();
                        TO to = this.f0;
                        to.D.N.clear();
                        to.r.clear();
                        to.e.c.d();
                        to.u = null;
                    }
                    XO xo = new XO(this.R);
                    if (z) {
                        this.O.getClass();
                        C6721q12 h = this.S.h();
                        try {
                            ZE2.e(h, xo);
                            h.e(true);
                            this.O.d();
                            xo.e();
                        } catch (Throwable th) {
                            h.e(false);
                            throw th;
                        }
                    }
                    xo.d();
                    Trace.endSection();
                    ((C0640Gd1) this.T.O).a();
                    ((C0640Gd1) this.W.O).a();
                    ((C0640Gd1) this.a0.O).a();
                    this.X.c.d();
                    this.Y.c.d();
                    TO to2 = this.f0;
                    to2.D.N.clear();
                    to2.r.clear();
                    to2.e.c.d();
                    to2.u = null;
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
                Trace.beginSection("Compose:deactivate");
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void n() {
        AtomicReference atomicReference = this.P;
        Object obj = AbstractC3523dF2.a;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                ZE2.d("pending composition has not been applied");
                throw null;
            }
            if (andSet instanceof Set) {
                e((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                ZE2.d("corrupt pendingModifications drain: " + atomicReference);
                throw null;
            }
            for (Set set : (Set[]) andSet) {
                e(set, true);
            }
        }
    }

    public final void o() {
        AtomicReference atomicReference = this.P;
        Object andSet = atomicReference.getAndSet(null);
        if (TX2.b(andSet, AbstractC3523dF2.a)) {
            return;
        }
        if (andSet instanceof Set) {
            e((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                e(set, false);
            }
            return;
        }
        if (andSet == null) {
            ZE2.d("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw null;
        }
        ZE2.d("corrupt pendingModifications drain: " + atomicReference);
        throw null;
    }

    public final void p(ArrayList arrayList) {
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                z = true;
                break;
            }
            ((AbstractC0324Dc1) ((C1727Qp1) arrayList.get(i)).N).getClass();
            if (!TX2.b(null, this)) {
                break;
            } else {
                i++;
            }
        }
        ZE2.j(z);
        try {
            TO to = this.f0;
            to.getClass();
            try {
                to.G(arrayList);
                to.j();
            } catch (Throwable th) {
                to.a();
                throw th;
            }
        } catch (Throwable th2) {
            C0952Jd1 c0952Jd1 = this.R;
            try {
                if (!c0952Jd1.N.g()) {
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!c0952Jd1.N.g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = c0952Jd1.iterator();
                            while (true) {
                                C1486Oh0 c1486Oh0 = (C1486Oh0) it;
                                if (!c1486Oh0.hasNext()) {
                                    break;
                                }
                                II1 ii1 = (II1) c1486Oh0.next();
                                c1486Oh0.remove();
                                ii1.c();
                            }
                            Trace.endSection();
                        } catch (Throwable th3) {
                            Trace.endSection();
                            throw th3;
                        }
                    }
                }
                throw th2;
            } catch (Exception e) {
                c();
                throw e;
            }
        }
    }

    public final int q(C5276kF1 c5276kF1, Object obj) {
        YO yo;
        int i = c5276kF1.a;
        if ((i & 2) != 0) {
            c5276kF1.a = i | 4;
        }
        C3245c9 c3245c9 = c5276kF1.c;
        if (c3245c9 != null && c3245c9.a()) {
            if (!this.S.i(c3245c9)) {
                synchronized (this.Q) {
                    yo = this.c0;
                }
                if (yo != null) {
                    TO to = yo.f0;
                    if (to.E && to.h0(c5276kF1, obj)) {
                        return 4;
                    }
                }
                return 1;
            }
            if (c5276kF1.d != null) {
                return s(c5276kF1, c3245c9, obj);
            }
        }
        return 1;
    }

    public final void r() {
        YO yo;
        synchronized (this.Q) {
            try {
                for (Object obj : this.S.P) {
                    C5276kF1 c5276kF1 = obj instanceof C5276kF1 ? (C5276kF1) obj : null;
                    if (c5276kF1 != null && (yo = c5276kF1.b) != null) {
                        yo.q(c5276kF1, null);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int s(C5276kF1 c5276kF1, C3245c9 c3245c9, Object obj) {
        YO yo;
        int i;
        synchronized (this.Q) {
            try {
                YO yo2 = this.c0;
                if (yo2 != null) {
                    C6221o12 c6221o12 = this.S;
                    int i2 = this.d0;
                    if (!(!c6221o12.S)) {
                        ZE2.c("Writer is active");
                        throw null;
                    }
                    if (i2 < 0 || i2 >= c6221o12.O) {
                        ZE2.c("Invalid group index");
                        throw null;
                    }
                    if (c6221o12.i(c3245c9)) {
                        int i3 = PZ2.i(i2, c6221o12.N) + i2;
                        int i4 = c3245c9.a;
                        yo = (i2 <= i4 && i4 < i3) ? yo2 : null;
                    }
                    yo2 = null;
                }
                if (yo == null) {
                    TO to = this.f0;
                    if (to.E && to.h0(c5276kF1, obj)) {
                        return 4;
                    }
                    u();
                    if (obj == null) {
                        ((C0640Gd1) this.a0.O).i(c5276kF1, C1779Rc1.Y);
                    } else if (obj instanceof C2840aX) {
                        Object e = ((C0640Gd1) this.a0.O).e(c5276kF1);
                        if (e != null) {
                            if (e instanceof C1056Kd1) {
                                C1056Kd1 c1056Kd1 = (C1056Kd1) e;
                                Object[] objArr = c1056Kd1.b;
                                long[] jArr = c1056Kd1.a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i5 = 0;
                                    loop0: while (true) {
                                        long j = jArr[i5];
                                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i6 = 8;
                                            int i7 = 8 - ((~(i5 - length)) >>> 31);
                                            int i8 = 0;
                                            while (i8 < i7) {
                                                if ((j & 255) >= 128) {
                                                    i = i6;
                                                } else {
                                                    if (objArr[(i5 << 3) + i8] == C1779Rc1.Y) {
                                                        break loop0;
                                                    }
                                                    i = 8;
                                                }
                                                j >>= i;
                                                i8++;
                                                i6 = i;
                                            }
                                            if (i7 != i6) {
                                                break;
                                            }
                                        }
                                        if (i5 == length) {
                                            break;
                                        }
                                        i5++;
                                    }
                                }
                            } else if (e == C1779Rc1.Y) {
                            }
                        }
                        this.a0.m(c5276kF1, obj);
                    } else {
                        ((C0640Gd1) this.a0.O).i(c5276kF1, C1779Rc1.Y);
                    }
                }
                if (yo != null) {
                    return yo.s(c5276kF1, c3245c9, obj);
                }
                this.N.i(this);
                return this.f0.E ? 3 : 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void t(Object obj) {
        Object e = ((C0640Gd1) this.T.O).e(obj);
        if (e == null) {
            return;
        }
        boolean z = e instanceof C1056Kd1;
        C2258Vs0 c2258Vs0 = this.Z;
        if (!z) {
            C5276kF1 c5276kF1 = (C5276kF1) e;
            if (c5276kF1.b(obj) == 4) {
                c2258Vs0.m(obj, c5276kF1);
                return;
            }
            return;
        }
        C1056Kd1 c1056Kd1 = (C1056Kd1) e;
        Object[] objArr = c1056Kd1.b;
        long[] jArr = c1056Kd1.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        C5276kF1 c5276kF12 = (C5276kF1) objArr[(i << 3) + i3];
                        if (c5276kF12.b(obj) == 4) {
                            c2258Vs0.m(obj, c5276kF12);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void u() {
        if (this.e0.a) {
            return;
        }
        this.N.getClass();
        TX2.b(null, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005a, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean v(Set set) {
        boolean z = set instanceof ZN1;
        C2258Vs0 c2258Vs0 = this.W;
        C2258Vs0 c2258Vs02 = this.T;
        if (z) {
            C1056Kd1 c1056Kd1 = ((ZN1) set).N;
            Object[] objArr = c1056Kd1.b;
            long[] jArr = c1056Kd1.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                loop0: while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                Object obj = objArr[(i << 3) + i3];
                                if (((C0640Gd1) c2258Vs02.O).b(obj) || ((C0640Gd1) c2258Vs0.O).b(obj)) {
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        }
                    }
                    if (i == length) {
                        break;
                    }
                    i++;
                }
            }
        } else {
            for (Object obj2 : set) {
                if (((C0640Gd1) c2258Vs02.O).b(obj2) || ((C0640Gd1) c2258Vs0.O).b(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean w() {
        boolean K;
        synchronized (this.Q) {
            try {
                n();
                try {
                    C2258Vs0 c2258Vs0 = this.a0;
                    this.a0 = new C2258Vs0(18);
                    try {
                        u();
                        K = this.f0.K(c2258Vs0);
                        if (!K) {
                            o();
                        }
                    } catch (Exception e) {
                        this.a0 = c2258Vs0;
                        throw e;
                    }
                } catch (Throwable th) {
                    try {
                        if (!this.R.N.g()) {
                            C0952Jd1 c0952Jd1 = this.R;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c0952Jd1.N.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = c0952Jd1.iterator();
                                    while (((WT1) ((C1486Oh0) it).P).hasNext()) {
                                        II1 ii1 = (II1) ((WT1) ((C1486Oh0) it).P).next();
                                        ((C1486Oh0) it).remove();
                                        ii1.c();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e2) {
                        c();
                        throw e2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return K;
    }

    public final void x() {
        this.b0 = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.Set[]] */
    public final void y(ZN1 zn1) {
        ZN1 zn12;
        while (true) {
            Object obj = this.P.get();
            if (obj == null ? true : obj.equals(AbstractC3523dF2.a)) {
                zn12 = zn1;
            } else if (obj instanceof Set) {
                zn12 = new Set[]{obj, zn1};
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.P).toString());
                }
                Set[] setArr = (Set[]) obj;
                int length = setArr.length;
                ?? copyOf = Arrays.copyOf(setArr, length + 1);
                copyOf[length] = zn1;
                zn12 = copyOf;
            }
            AtomicReference atomicReference = this.P;
            while (!atomicReference.compareAndSet(obj, zn12)) {
                if (atomicReference.get() != obj) {
                    break;
                }
            }
            if (obj == null) {
                synchronized (this.Q) {
                    o();
                }
                return;
            }
            return;
        }
    }

    public final void z(Object obj) {
        C5276kF1 C;
        boolean z;
        boolean z2;
        int i;
        int i2;
        TO to = this.f0;
        if (to.z <= 0 && (C = to.C()) != null) {
            boolean z3 = true;
            int i3 = C.a | 1;
            C.a = i3;
            if ((i3 & 32) == 0) {
                C8871yd1 c8871yd1 = C.f;
                if (c8871yd1 == null) {
                    c8871yd1 = new C8871yd1();
                    C.f = c8871yd1;
                }
                int i4 = C.e;
                int b = c8871yd1.b(obj);
                if (b < 0) {
                    b = ~b;
                    i2 = -1;
                } else {
                    i2 = c8871yd1.c[b];
                }
                c8871yd1.b[b] = obj;
                c8871yd1.c[b] = i4;
                if (i2 == C.e) {
                    return;
                }
            }
            if (obj instanceof T92) {
                ((T92) obj).g(1);
            }
            this.T.m(obj, C);
            if (obj instanceof C2840aX) {
                C2840aX c2840aX = (C2840aX) obj;
                YW i5 = c2840aX.i();
                C2258Vs0 c2258Vs0 = this.W;
                c2258Vs0.z(obj);
                C8871yd1 c8871yd12 = i5.e;
                Object[] objArr = c8871yd12.b;
                long[] jArr = c8871yd12.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i6 = 0;
                    while (true) {
                        long j = jArr[i6];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i7 = 8;
                            int i8 = 8 - ((~(i6 - length)) >>> 31);
                            int i9 = 0;
                            while (i9 < i8) {
                                if ((j & 255) < 128) {
                                    S92 s92 = (S92) objArr[(i6 << 3) + i9];
                                    if (s92 instanceof T92) {
                                        z2 = true;
                                        ((T92) s92).g(1);
                                    } else {
                                        z2 = true;
                                    }
                                    c2258Vs0.m(s92, obj);
                                    i = 8;
                                } else {
                                    z2 = z3;
                                    i = i7;
                                }
                                j >>= i;
                                i9++;
                                i7 = i;
                                z3 = z2;
                            }
                            z = z3;
                            if (i8 != i7) {
                                break;
                            }
                        } else {
                            z = z3;
                        }
                        if (i6 == length) {
                            break;
                        }
                        i6++;
                        z3 = z;
                    }
                }
                Object obj2 = i5.f;
                C0640Gd1 c0640Gd1 = C.g;
                if (c0640Gd1 == null) {
                    c0640Gd1 = new C0640Gd1();
                    C.g = c0640Gd1;
                }
                c0640Gd1.i(c2840aX, obj2);
            }
        }
    }
}
