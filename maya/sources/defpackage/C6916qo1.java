package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.SystemClock;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.ui.focus.b;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* renamed from: qo1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6916qo1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6916qo1(int i, Object obj, Object obj2) {
        super(1);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
    }

    private final Object c(Object obj) {
        C0767Hj0 c0767Hj0;
        int i;
        float f;
        C5229k32 c5229k32;
        InterfaceC2712a10 interfaceC2712a10;
        float f2;
        InterfaceC2712a10 interfaceC2712a102 = (InterfaceC2712a10) obj;
        float d = C5716m02.d(interfaceC2712a102.d()) / 10.0f;
        InterfaceC2712a10.b0(interfaceC2712a102, O32.e, 0L, 0L, 0.0f, null, 126);
        for (int i2 = 1; i2 < 101; i2++) {
            C5229k32 c5229k322 = C5229k32.c;
            C1727Qp1 b = WZ2.b(i2);
            int intValue = ((Number) b.N).intValue();
            int intValue2 = ((Number) b.O).intValue();
            long a = HO2.a(intValue * d, (9 - intValue2) * d);
            int i3 = (intValue2 * 3) + intValue;
            List list = O32.c;
            float f3 = d - 2.0f;
            InterfaceC2712a10.b0(interfaceC2712a102, ((ZK) list.get(i3 % list.size())).a, C7891ui1.i(a, HO2.a(1.0f, 1.0f)), KZ2.a(f3, f3), 0.0f, null, 120);
            C2332Wk2 c2332Wk2 = (C2332Wk2) ((List) this.P).get(i2 - 1);
            long i4 = C7891ui1.i(a, HO2.a(0.07f * d, 0.04f * d));
            long j = ZK.h;
            C7494t72 c7494t72 = c2332Wk2.a.b.a;
            C4601hY1 c4601hY1 = c7494t72.n;
            C4526hF2 F = interfaceC2712a102.F();
            long C = F.C();
            F.t().o();
            try {
                CP cp = (CP) F.O;
                cp.F(C7891ui1.e(i4), C7891ui1.f(i4));
                HO2.b(cp, c2332Wk2);
                C2228Vk2 c2228Vk2 = c2332Wk2.a;
                AbstractC1321Ms b2 = c2228Vk2.b.a.a.b();
                C2224Vj2 c2224Vj2 = c7494t72.m;
                AbstractC3213c10 abstractC3213c10 = c7494t72.p;
                C6655pl2 c6655pl2 = c2228Vk2.b;
                if (b2 == null || j != 16) {
                    C2091Uc1 c2091Uc1 = c2332Wk2.b;
                    InterfaceC2489Xy t = interfaceC2712a102.F().t();
                    if (j == 16) {
                        j = c6655pl2.b();
                    }
                    c2091Uc1.g(t, AbstractC5797mK2.b(Float.NaN, j), c4601hY1, c2224Vj2, abstractC3213c10, 3);
                } else {
                    c2332Wk2.b.i(interfaceC2712a102.F().t(), b2, !Float.isNaN(Float.NaN) ? Float.NaN : c6655pl2.a.a.c(), c4601hY1, c2224Vj2, abstractC3213c10, 3);
                }
                F.t().k();
                F.U(C);
            } catch (Throwable th) {
                AbstractC5894mj.r(F, C);
                throw th;
            }
        }
        float f4 = 10 * d;
        InterfaceC2712a10.b0(interfaceC2712a102, AbstractC5216k03.d(4293913577L), HO2.a(0.0f, f4 + 2.0f), KZ2.a(C5716m02.d(interfaceC2712a102.d()), (C5716m02.b(interfaceC2712a102.d()) - f4) - 2.0f), 0.0f, null, 120);
        C5229k32 c5229k323 = (C5229k32) this.Q;
        Iterator it = c5229k323.a.entrySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            c0767Hj0 = C0767Hj0.j0;
            i = 0;
            f = 4.0f;
            if (!hasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            int intValue3 = ((Number) entry.getKey()).intValue();
            int intValue4 = ((Number) entry.getValue()).intValue();
            C5229k32 c5229k324 = C5229k32.c;
            C1727Qp1 b3 = WZ2.b(intValue3);
            long j2 = C7891ui1.j(d, b3 == null ? HO2.a((0 * 0.75f) + 0.55f, 10.45f) : HO2.a(((Number) b3.N).floatValue() + 0.5f, (9 - ((Number) b3.O).intValue()) + 0.5f));
            C1727Qp1 b4 = WZ2.b(intValue4);
            long j3 = C7891ui1.j(d, b4 == null ? HO2.a((0 * 0.75f) + 0.55f, 10.45f) : HO2.a(((Number) b4.N).floatValue() + 0.5f, (9 - ((Number) b4.O).intValue()) + 0.5f));
            long h = C7891ui1.h(j3, j2);
            float sqrt = (float) Math.sqrt((C7891ui1.f(h) * C7891ui1.f(h)) + (C7891ui1.e(h) * C7891ui1.e(h)));
            if (sqrt < 1.0f) {
                c5229k32 = c5229k323;
                interfaceC2712a10 = interfaceC2712a102;
                f2 = d;
            } else {
                long j4 = C7891ui1.j(d * 0.2f, HO2.a((-C7891ui1.f(h)) / sqrt, C7891ui1.e(h) / sqrt));
                float f5 = 0.09f * d;
                InterfaceC2712a10 interfaceC2712a103 = interfaceC2712a102;
                long j5 = h;
                c5229k32 = c5229k323;
                interfaceC2712a103.w(AbstractC5216k03.b(855638016), C7891ui1.i(C7891ui1.i(j2, j4), HO2.a(3.0f, 4.0f)), C7891ui1.i(C7891ui1.i(j3, j4), HO2.a(3.0f, 4.0f)), f5, (r24 & 16) != 0 ? 0 : 1, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
                long j6 = j2;
                interfaceC2712a103.w(AbstractC5216k03.b(855638016), C7891ui1.i(C7891ui1.h(j2, j4), HO2.a(3.0f, 4.0f)), C7891ui1.i(C7891ui1.h(j3, j4), HO2.a(3.0f, 4.0f)), f5, (r24 & 16) != 0 ? 0 : 1, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
                int i5 = (int) (sqrt / (0.38f * d));
                int i6 = i5 < 2 ? 2 : i5;
                int i7 = 1;
                while (i7 < i6) {
                    long j7 = j5;
                    long j8 = j6;
                    long i8 = C7891ui1.i(j8, C7891ui1.j(i7 / i6, j7));
                    interfaceC2712a102.w(O32.g, C7891ui1.i(i8, j4), C7891ui1.h(i8, j4), f5 * 0.75f, (r24 & 16) != 0 ? 0 : 1, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
                    i7++;
                    j5 = j7;
                    j6 = j8;
                }
                long j9 = j6;
                long j10 = O32.f;
                interfaceC2712a10 = interfaceC2712a102;
                f2 = d;
                interfaceC2712a102.w(j10, C7891ui1.i(j9, j4), C7891ui1.i(j3, j4), f5, (r24 & 16) != 0 ? 0 : 1, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
                interfaceC2712a10.w(j10, C7891ui1.h(j9, j4), C7891ui1.h(j3, j4), f5, (r24 & 16) != 0 ? 0 : 1, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
            }
            interfaceC2712a102 = interfaceC2712a10;
            d = f2;
            c5229k323 = c5229k32;
        }
        InterfaceC2712a10 interfaceC2712a104 = interfaceC2712a102;
        float f6 = d;
        float f7 = 3.0f;
        Iterator it2 = c5229k323.b.entrySet().iterator();
        int i9 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i10 = i9 + 1;
            if (i9 < 0) {
                TK.s();
                throw null;
            }
            Map.Entry entry2 = (Map.Entry) next;
            int intValue5 = ((Number) entry2.getKey()).intValue();
            int intValue6 = ((Number) entry2.getValue()).intValue();
            List list2 = O32.h;
            C1727Qp1 c1727Qp1 = (C1727Qp1) list2.get(i9 % list2.size());
            long j11 = ((ZK) c1727Qp1.N).a;
            long j12 = ((ZK) c1727Qp1.O).a;
            List Q = c0767Hj0.Q(intValue5, intValue6);
            C8704xy0 c8704xy0 = new C8704xy0(i, 28, 1);
            ArrayList arrayList = new ArrayList(UK.t(c8704xy0, 10));
            C8954yy0 it3 = c8704xy0.iterator();
            while (it3.P) {
                C0767Hj0 c0767Hj02 = c0767Hj0;
                float f8 = f6;
                arrayList.add(new C7891ui1(C7891ui1.j(f8, C0767Hj0.q(it3.a() / 28, Q))));
                f6 = f8;
                c0767Hj0 = c0767Hj02;
            }
            C0767Hj0 c0767Hj03 = c0767Hj0;
            float f9 = f6;
            int i11 = 0;
            while (i11 < 28) {
                float f10 = (0.3f - ((i11 / 28) * 0.22f)) * f9;
                long b5 = AbstractC5216k03.b(855638016);
                long j13 = j12;
                long i12 = C7891ui1.i(((C7891ui1) arrayList.get(i11)).a, HO2.a(f7, f));
                int i13 = i11 + 1;
                interfaceC2712a104.w(b5, i12, C7891ui1.i(((C7891ui1) arrayList.get(i13)).a, HO2.a(f7, f)), f10, (r24 & 16) != 0 ? 0 : 1, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
                arrayList = arrayList;
                f9 = f9;
                c0767Hj03 = c0767Hj03;
                i11 = i13;
                j12 = j13;
                j11 = j11;
                it2 = it2;
                f = f;
                f7 = 3.0f;
            }
            Iterator it4 = it2;
            long j14 = j12;
            long j15 = j11;
            float f11 = f;
            ArrayList arrayList2 = arrayList;
            C0767Hj0 c0767Hj04 = c0767Hj03;
            float f12 = f9;
            int i14 = 0;
            while (i14 < 28) {
                int i15 = i14 + 1;
                interfaceC2712a104.w((i14 / 3) % 2 == 0 ? j15 : j14, ((C7891ui1) arrayList2.get(i14)).a, ((C7891ui1) arrayList2.get(i15)).a, (0.3f - ((i14 / 28) * 0.22f)) * f12, (r24 & 16) != 0 ? 0 : 1, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
                i14 = i15;
            }
            long j16 = ((C7891ui1) arrayList2.get(0)).a;
            long b6 = C7891ui1.b(BU2.e((float) Math.sqrt((C7891ui1.f(r2) * C7891ui1.f(r2)) + (C7891ui1.e(r2) * C7891ui1.e(r2))), 0.01f), C7891ui1.h(((C7891ui1) arrayList2.get(0)).a, ((C7891ui1) arrayList2.get(2)).a));
            long a2 = HO2.a(-C7891ui1.f(b6), C7891ui1.e(b6));
            long i16 = C7891ui1.i(j16, C7891ui1.j(f12 * 0.2f, b6));
            float f13 = 0.14f * f12;
            float f14 = f12 * 0.05f;
            float f15 = 0.03f * f12;
            long j17 = j16;
            interfaceC2712a104.w(AbstractC5216k03.d(4292149248L), i16, C7891ui1.i(C7891ui1.i(i16, C7891ui1.j(f13, b6)), C7891ui1.j(f14, a2)), f15, (r24 & 16) != 0 ? 0 : 1, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
            long j18 = a2;
            long j19 = b6;
            interfaceC2712a104.w(AbstractC5216k03.d(4292149248L), i16, C7891ui1.h(C7891ui1.i(i16, C7891ui1.j(f13, b6)), C7891ui1.j(f14, a2)), f15, (r24 & 16) != 0 ? 0 : 1, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
            interfaceC2712a104.D(j15, f12 * 0.21f, (r19 & 4) != 0 ? interfaceC2712a104.Y() : j17, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
            Iterator it5 = TK.m(Float.valueOf(1.0f), Float.valueOf(-1.0f)).iterator();
            while (it5.hasNext()) {
                long j20 = j19;
                long j21 = j17;
                long j22 = j18;
                long i17 = C7891ui1.i(C7891ui1.i(j21, C7891ui1.j(f12 * 0.07f, j20)), C7891ui1.j(f12 * 0.09f * ((Number) it5.next()).floatValue(), j22));
                interfaceC2712a104.D(ZK.d, f12 * 0.055f, (r19 & 4) != 0 ? interfaceC2712a104.Y() : i17, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                interfaceC2712a104.D(ZK.b, f12 * 0.028f, (r19 & 4) != 0 ? interfaceC2712a104.Y() : C7891ui1.i(i17, C7891ui1.j(f12 * 0.012f, j20)), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                j19 = j20;
                j18 = j22;
                j17 = j21;
            }
            i9 = i10;
            i = 0;
            f6 = f12;
            c0767Hj0 = c0767Hj04;
            it2 = it4;
            f = f11;
            f7 = 3.0f;
        }
        return C0589Fq2.a;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        float f;
        float e;
        boolean z;
        int i;
        long a;
        Object rk1;
        Bitmap createBitmap;
        Object next;
        float i2;
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        Object obj2;
        int i3 = 18;
        int i4 = 10;
        int i5 = 6;
        int i6 = 5;
        int i7 = 28;
        int i8 = 4;
        boolean z2 = true;
        int i9 = 0;
        switch (this.O) {
            case 0:
                WD0 wd0 = (WD0) obj;
                long j = ((C5716m02) ((InterfaceC0439Ef0) this.P).a()).a;
                float d = C5716m02.d(j);
                if (d > 0.0f) {
                    float B = wd0.B(AbstractC7165ro1.a);
                    float B2 = wd0.B(((InterfaceC8669xp1) this.Q).a(wd0.getLayoutDirection())) - B;
                    float f2 = 2;
                    float f3 = (B * f2) + d + B2;
                    HD0 layoutDirection = wd0.getLayoutDirection();
                    int[] iArr = AbstractC6666po1.a;
                    int i10 = iArr[layoutDirection.ordinal()];
                    C3954ez c3954ez = wd0.N;
                    if (i10 == 1) {
                        e = C5716m02.d(c3954ez.d()) - f3;
                        f = 0.0f;
                    } else {
                        f = 0.0f;
                        e = BU2.e(B2, 0.0f);
                    }
                    if (iArr[wd0.getLayoutDirection().ordinal()] == 1) {
                        f3 = C5716m02.d(c3954ez.d()) - BU2.e(B2, f);
                    }
                    float f4 = f3;
                    float b = C5716m02.b(j);
                    float f5 = (-b) / f2;
                    float f6 = b / f2;
                    C4526hF2 F = wd0.F();
                    long C = F.C();
                    F.t().o();
                    try {
                        ((CP) F.O).p(e, f5, f4, f6, 0);
                        wd0.b();
                    } finally {
                        AbstractC5894mj.r(F, C);
                    }
                } else {
                    wd0.b();
                }
                return C0589Fq2.a;
            case 1:
                return C6432os1.a((C6432os1) obj, ((TG1) this.P).N, (String) this.Q, null, 2, 0L, null, null, null, null, null, null, 0L, false, false, false, false, 8388439);
            case 2:
                C1631Pr1 c1631Pr1 = (C1631Pr1) this.P;
                KX2.d(c1631Pr1.b, null, 0, new C1319Mr1(c1631Pr1, (String) this.Q, (String) obj, null), 3);
                return C0589Fq2.a;
            case 3:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                ((MayaAccessibilityService) this.P).getClass();
                C1937Sq e2 = MayaAccessibilityService.e(accessibilityNodeInfo);
                if (e2 != null) {
                    C0936Iz1 c0936Iz1 = ((C0832Hz1) this.Q).b;
                    if (e2.a == c0936Iz1.b && e2.b == c0936Iz1.c && e2.c == c0936Iz1.d && e2.d == c0936Iz1.e && accessibilityNodeInfo.isClickable()) {
                        z = true;
                        return Boolean.valueOf(z);
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            case 4:
                C0204By1 c0204By1 = (C0204By1) this.P;
                String str = (String) this.Q;
                c0204By1.z(str);
                return new C0002Aa(i5, c0204By1, str);
            case 5:
                C6332oT1 c6332oT1 = (C6332oT1) obj;
                QL1 ql1 = (QL1) this.P;
                if (ql1.d) {
                    StringBuilder i11 = AbstractC1815Rl1.i(ql1.a.b, ", ");
                    i11.append((String) this.Q);
                    AbstractC9081zT1.e(c6332oT1, i11.toString());
                }
                return C0589Fq2.a;
            case 6:
                MotionEvent motionEvent = (MotionEvent) obj;
                int actionMasked = motionEvent.getActionMasked();
                SA1 sa1 = (SA1) this.Q;
                if (actionMasked == 0) {
                    InterfaceC0543Ff0 interfaceC0543Ff0 = sa1.b;
                    ((C3874ef) this.P).O = ((Boolean) (interfaceC0543Ff0 != null ? interfaceC0543Ff0 : null).l(motionEvent)).booleanValue() ? 2 : 3;
                } else {
                    InterfaceC0543Ff0 interfaceC0543Ff02 = sa1.b;
                    (interfaceC0543Ff02 != null ? interfaceC0543Ff02 : null).l(motionEvent);
                }
                return C0589Fq2.a;
            case 7:
                InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
                float B3 = interfaceC2712a10.B(AE1.c);
                J92 j92 = (J92) this.P;
                float f7 = 2;
                float f8 = B3 / f7;
                interfaceC2712a10.D(((ZK) j92.getValue()).a, interfaceC2712a10.B(BE1.a / f7) - f8, (r19 & 4) != 0 ? interfaceC2712a10.Y() : 0L, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : new C2500Ya2(B3, 0.0f, 0, 0, null, 30), null, 3);
                J92 j922 = (J92) this.Q;
                if (Float.compare(((LZ) j922.getValue()).N, 0) > 0) {
                    interfaceC2712a10.D(((ZK) j92.getValue()).a, interfaceC2712a10.B(((LZ) j922.getValue()).N) - f8, (r19 & 4) != 0 ? interfaceC2712a10.Y() : 0L, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : C1770Ra0.a, null, 3);
                }
                return C0589Fq2.a;
            case 8:
                Throwable th = (Throwable) obj;
                C7025rF1 c7025rF1 = (C7025rF1) this.P;
                Object obj3 = c7025rF1.b;
                Throwable th2 = (Throwable) this.Q;
                synchronized (obj3) {
                    if (th2 == null) {
                        th2 = null;
                    } else if (th != null) {
                        try {
                            if (th instanceof CancellationException) {
                                th = null;
                            }
                            if (th != null) {
                                AbstractC4817iP2.c(th2, th);
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    c7025rF1.d = th2;
                    M92 m92 = c7025rF1.r;
                    EnumC5526lF1 enumC5526lF1 = EnumC5526lF1.N;
                    m92.getClass();
                    m92.j(null, enumC5526lF1);
                }
                return C0589Fq2.a;
            case 9:
                ((YO) this.P).A(obj);
                C1056Kd1 c1056Kd1 = (C1056Kd1) this.Q;
                if (c1056Kd1 != null) {
                    c1056Kd1.a(obj);
                }
                return C0589Fq2.a;
            case 10:
                ((C2303Wd1) this.P).a.setValue(new P50((OD2) this.Q, (OD2) obj));
                return C0589Fq2.a;
            case 11:
                long j2 = ((C4962j00) obj).a;
                if (((FQ1) this.Q).d == EnumC2135Un1.O) {
                    i = 1;
                    a = C7891ui1.a(j2, 0.0f, 1);
                } else {
                    i = 1;
                    a = C7891ui1.a(j2, 0.0f, 2);
                }
                FQ1 fq1 = ((CQ1) this.P).a;
                fq1.g = i;
                InterfaceC1307Mo1 interfaceC1307Mo1 = fq1.b;
                if (interfaceC1307Mo1 == null || !(fq1.a.c() || fq1.a.a())) {
                    FQ1.a(fq1, fq1.h, a, 1);
                } else {
                    interfaceC1307Mo1.c(a, fq1.g, fq1.j);
                }
                return C0589Fq2.a;
            case 12:
                OA1 oa1 = (OA1) obj;
                if (((InterfaceC2607Zb1) this.P).f(oa1.c, (XR1) this.Q)) {
                    oa1.a();
                }
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                WR1 wr1 = (WR1) obj;
                ((C8827yS1) this.P).m(wr1);
                ((InterfaceC0543Ff0) this.Q).l(wr1);
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                C7325sS c7325sS = (C7325sS) obj;
                C8827yS1 c8827yS1 = (C8827yS1) this.Q;
                boolean h = c8827yS1.h();
                C7211s c7211s = new C7211s(2, i3);
                C8575xS c8575xS = (C8575xS) this.P;
                C7325sS.b(c7325sS, c7211s, h, new AS1(c8575xS, c8827yS1, i9));
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                C7325sS.b(c7325sS, new C7211s(i8, i3), !c8827yS1.f(), new AS1(c8575xS, c8827yS1, 1));
                TK.m(c0589Fq2, c0589Fq2);
                return c0589Fq2;
            case 15:
                InterfaceC7188ru0 interfaceC7188ru0 = (InterfaceC7188ru0) obj;
                Context context = (Context) this.P;
                C4832iT1 c4832iT1 = (C4832iT1) this.Q;
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    EnumC1120Kt1 enumC1120Kt1 = ((C5582lT1) c4832iT1.h.getValue()).a;
                    EnumC1120Kt1 enumC1120Kt12 = EnumC1120Kt1.N;
                    EnumC1120Kt1 enumC1120Kt13 = EnumC1120Kt1.O;
                    if ((enumC1120Kt1 == enumC1120Kt12 || enumC1120Kt1 == enumC1120Kt13) && elapsedRealtime - c4832iT1.d >= 250) {
                        c4832iT1.d = elapsedRealtime;
                        D70 a2 = D70.m.a(context);
                        if (a2 != null) {
                            try {
                                rk1 = interfaceC7188ru0.A();
                            } catch (Throwable th4) {
                                rk1 = new RK1(th4);
                            }
                            if (rk1 instanceof RK1) {
                                rk1 = null;
                            }
                            Bitmap bitmap = (Bitmap) rk1;
                            if (bitmap == null) {
                                createBitmap = null;
                            } else {
                                int a3 = interfaceC7188ru0.p().a();
                                if (a3 == 0) {
                                    createBitmap = bitmap;
                                } else {
                                    Matrix matrix = new Matrix();
                                    matrix.postRotate(a3);
                                    createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                                    if (createBitmap != bitmap) {
                                        bitmap.recycle();
                                    }
                                }
                            }
                            if (createBitmap != null) {
                                try {
                                    ArrayList c = D70.c(a2, createBitmap);
                                    Iterator it = c.iterator();
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (it.hasNext()) {
                                            A70 a70 = (A70) next;
                                            float f9 = a70.d * a70.e;
                                            do {
                                                Object next2 = it.next();
                                                A70 a702 = (A70) next2;
                                                float f10 = a702.d * a702.e;
                                                if (Float.compare(f9, f10) < 0) {
                                                    f9 = f10;
                                                    next = next2;
                                                }
                                            } while (it.hasNext());
                                        }
                                    } else {
                                        next = null;
                                    }
                                    A70 a703 = (A70) next;
                                    float i12 = XS1.i(createBitmap, 0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                                    if (a703 == null) {
                                        i2 = 0.0f;
                                    } else {
                                        float f11 = a703.b;
                                        float f12 = a703.c;
                                        i2 = XS1.i(createBitmap, (int) f11, (int) f12, (int) (f11 + a703.d), (int) (f12 + a703.e));
                                    }
                                    C4581hT1 c4581hT1 = c4832iT1.b;
                                    if (c4581hT1 == null) {
                                        c4581hT1 = new C4581hT1(elapsedRealtime);
                                        c4832iT1.b = c4581hT1;
                                    }
                                    InterfaceC3828eT1 a4 = c4581hT1.a(c, createBitmap.getWidth(), createBitmap.getHeight(), i12, i2, elapsedRealtime);
                                    String a5 = c4832iT1.c.a(a4, elapsedRealtime);
                                    if (a5 != null) {
                                        M92 m922 = JS1.d;
                                        IS1 is1 = new IS1(elapsedRealtime, a5);
                                        m922.getClass();
                                        m922.j(null, is1);
                                    }
                                    if (a4 instanceof C2826aT1) {
                                        if (enumC1120Kt1 == enumC1120Kt13) {
                                            c4832iT1.e++;
                                            if (c4832iT1.e >= 2) {
                                                File file = W5.a;
                                                W5.c("SELFIE countdown aborted " + ((C2826aT1) a4).a);
                                                M92 m923 = c4832iT1.h;
                                                do {
                                                    value5 = m923.getValue();
                                                } while (!m923.h(value5, C5582lT1.a((C5582lT1) value5, enumC1120Kt12, ((C2826aT1) a4).a, ((C2826aT1) a4).b, 0.0f, 0, null, null, null, null, null, 992)));
                                            }
                                        } else {
                                            M92 m924 = c4832iT1.h;
                                            do {
                                                value4 = m924.getValue();
                                            } while (!m924.h(value4, C5582lT1.a((C5582lT1) value4, null, ((C2826aT1) a4).a, ((C2826aT1) a4).b, 0.0f, 0, null, null, null, null, null, 1009)));
                                        }
                                    } else if (a4 instanceof C3077bT1) {
                                        c4832iT1.e = 0;
                                        M92 m925 = c4832iT1.h;
                                        do {
                                            value3 = m925.getValue();
                                        } while (!m925.h(value3, C5582lT1.a((C5582lT1) value3, null, null, ((C3077bT1) a4).b, ((C3077bT1) a4).a, 0, null, null, null, null, null, 1009)));
                                    } else if (a4 instanceof C3578dT1) {
                                        c4832iT1.e = 0;
                                        if (enumC1120Kt1 == enumC1120Kt12) {
                                            W5.c("SELFIE pose held, countdown");
                                            M92 m926 = c4832iT1.h;
                                            do {
                                                value2 = m926.getValue();
                                            } while (!m926.h(value2, C5582lT1.a((C5582lT1) value2, enumC1120Kt13, null, ((C3578dT1) a4).a, 1.0f, 0, null, null, null, null, null, 1008)));
                                        }
                                    } else if (a4.equals(C3327cT1.a) && enumC1120Kt1 == enumC1120Kt12) {
                                        EnumC4330gT1 d2 = c4581hT1.d();
                                        File file2 = W5.a;
                                        W5.c("SELFIE timeout why=" + d2);
                                        c4832iT1.g = true;
                                        M92 m927 = c4832iT1.h;
                                        do {
                                            value = m927.getValue();
                                        } while (!m927.h(value, C5582lT1.a((C5582lT1) value, EnumC1120Kt1.R, null, null, 0.0f, 0, null, null, d2, null, null, 878)));
                                        M92 m928 = JS1.e;
                                        int i13 = d2 == null ? -1 : ZS1.a[d2.ordinal()];
                                        FS1 fs1 = new FS1(2, elapsedRealtime, "", (i13 == -1 || i13 == 1) ? "20 second me chehra nahi dikha" : i13 != 2 ? i13 != 3 ? "chehra oval me set nahi hua" : "chehra bahut door tha" : "roshni kam thi");
                                        m928.getClass();
                                        m928.j(null, fs1);
                                    }
                                } finally {
                                    createBitmap.recycle();
                                }
                            }
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        File file3 = W5.a;
                        String simpleName = th5.getClass().getSimpleName();
                        String message = th5.getMessage();
                        W5.c("SELFIE frame failed " + simpleName + ": " + (message != null ? AbstractC1564Pa2.p0(120, message) : null));
                    } finally {
                        interfaceC7188ru0.close();
                    }
                }
                return C0589Fq2.a;
            case 16:
                C8717y1 c8717y1 = new C8717y1((InterfaceC0439Ef0) this.P, i8);
                InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) this.Q;
                interfaceC9036zI0.f().a(c8717y1);
                return new C4215g1(interfaceC9036zI0, c8717y1, i4);
            case TYPE_SINT32_VALUE:
                AbstractC8443wv1.i((AbstractC8443wv1) obj, (AbstractC8693xv1) this.P, 0, 0, ((C2850aZ1) this.Q).q0, 4);
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                C8970z12 c8970z12 = (C8970z12) obj;
                List list = c8970z12.m;
                ArrayList arrayList = new ArrayList(UK.t(list, 10));
                Iterator it2 = list.iterator();
                while (true) {
                    boolean hasNext = it2.hasNext();
                    C7164ro0 c7164ro0 = (C7164ro0) this.P;
                    if (!hasNext) {
                        List list2 = c7164ro0.e;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj4 : list2) {
                            C8910yn0 c8910yn0 = (C8910yn0) obj4;
                            if (!list.isEmpty()) {
                                Iterator it3 = list.iterator();
                                while (it3.hasNext()) {
                                    if (((C8720y12) it3.next()).b == c8910yn0.a) {
                                        break;
                                    }
                                }
                            }
                            arrayList2.add(obj4);
                        }
                        ArrayList arrayList3 = new ArrayList(UK.t(arrayList2, 10));
                        Iterator it4 = arrayList2.iterator();
                        while (it4.hasNext()) {
                            C8910yn0 c8910yn02 = (C8910yn0) it4.next();
                            int i14 = c8910yn02.a;
                            String str2 = c8910yn02.e;
                            if (AbstractC2396Xa2.p(str2)) {
                                str2 = "off";
                            }
                            arrayList3.add(new C8720y12(i14, 24, c8970z12.a, c8910yn02.b, str2));
                        }
                        String str3 = c7164ro0.b;
                        if (AbstractC2396Xa2.p(str3)) {
                            str3 = c8970z12.b;
                        }
                        C6089nV0 c6089nV0 = C6089nV0.a;
                        String a6 = C6089nV0.a(c7164ro0.j);
                        if (a6 == null) {
                            a6 = c8970z12.l;
                        }
                        String str4 = a6;
                        int i15 = c7164ro0.g;
                        return C8970z12.a(c8970z12, str3, null, null, (String) this.Q, c7164ro0.c, null, false, i15, i15 >= 3 && c7164ro0.h, str4, SK.k0(SK.d0(arrayList3, arrayList), new C8403wl1(i7)), null, 0L, 25037);
                    }
                    C8720y12 c8720y12 = (C8720y12) it2.next();
                    Iterator it5 = c7164ro0.e.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            obj2 = it5.next();
                            if (((C8910yn0) obj2).a == c8720y12.b) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    C8910yn0 c8910yn03 = (C8910yn0) obj2;
                    if (c8910yn03 != null) {
                        String str5 = c8910yn03.e;
                        if (!AbstractC2396Xa2.p(str5)) {
                            c8720y12 = C8720y12.a(c8720y12, null, str5, false, 95);
                        }
                    }
                    arrayList.add(c8720y12);
                }
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C8970z12 c8970z122 = (C8970z12) obj;
                int max = Math.max(c8970z122.j, 3);
                Boolean bool = (Boolean) this.Q;
                return C8970z12.a(c8970z122, null, null, null, null, null, (String) this.P, false, max, bool != null ? bool.booleanValue() : c8970z122.k, null, null, null, 0L, 30847);
            case 20:
                return c(obj);
            case 21:
                int intValue = ((Number) obj).intValue();
                List list3 = S42.a;
                return AbstractC3830eU.j(S42.m(intValue, (List) this.P), " ", S42.h(((Number) ((A42) this.Q).b.get(intValue)).intValue()));
            case 22:
                Boolean bool2 = (Boolean) obj;
                boolean booleanValue = bool2.booleanValue();
                ((InterfaceC1367Nd1) this.Q).setValue(bool2);
                ((IW1) this.P).m().edit().putBoolean("subagent_use_custom", booleanValue).apply();
                return C0589Fq2.a;
            case 23:
                HashMap hashMap = C5118jc2.d;
                String str6 = (String) this.P;
                InterfaceC1974Sz0 interfaceC1974Sz0 = (InterfaceC1974Sz0) this.Q;
                synchronized (hashMap) {
                    if (hashMap.get(str6) == interfaceC1974Sz0) {
                        hashMap.remove(str6);
                    }
                }
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C6120nd c6120nd = (C6120nd) obj;
                ((InterfaceC0959Jf0) this.P).j(c6120nd.e.getValue(), ((C0897Ip2) this.Q).b.l(c6120nd.f));
                return C0589Fq2.a;
            case 25:
                ((C2918aq1) this.P).i(((Number) obj).longValue());
                ((InterfaceC1367Nd1) this.Q).setValue(EnumC1104Kp1.P);
                return C0589Fq2.a;
            case 26:
                C8717y1 c8717y12 = new C8717y1((Context) this.Q, i6);
                InterfaceC9036zI0 interfaceC9036zI02 = (InterfaceC9036zI0) this.P;
                interfaceC9036zI02.f().a(c8717y12);
                return new C4215g1(interfaceC9036zI02, c8717y12, 12);
            case 27:
                KeyEvent keyEvent = ((C4257gB0) obj).a;
                InputDevice device = keyEvent.getDevice();
                if (device != null && device.supportsSource(513) && !device.isVirtual() && AbstractC6103nY2.a(AbstractC4508hB0.l(keyEvent), 2) && keyEvent.getSource() != 257) {
                    boolean a7 = MN2.a(19, keyEvent);
                    InterfaceC0843Ic0 interfaceC0843Ic0 = (InterfaceC0843Ic0) this.P;
                    if (a7) {
                        z2 = ((b) interfaceC0843Ic0).d(5);
                    } else if (MN2.a(20, keyEvent)) {
                        z2 = ((b) interfaceC0843Ic0).d(6);
                    } else if (MN2.a(21, keyEvent)) {
                        z2 = ((b) interfaceC0843Ic0).d(3);
                    } else if (MN2.a(22, keyEvent)) {
                        z2 = ((b) interfaceC0843Ic0).d(4);
                    } else if (MN2.a(23, keyEvent)) {
                        I62 i62 = ((C7032rH0) this.Q).c;
                        if (i62 != null) {
                            ((BW) i62).b();
                        }
                    }
                    return Boolean.valueOf(z2);
                }
                z2 = false;
                return Boolean.valueOf(z2);
            case 28:
                AbstractC7820uQ2.c((InterfaceC2712a10) obj, (AbstractC3661do1) this.P, ((InterfaceC4296gL) this.Q).a());
                return C0589Fq2.a;
            default:
                C3934eu c3934eu = (C3934eu) obj;
                return c3934eu.b(new C3683du(i9, new C6916qo1(i7, ((InterfaceC5352kY1) this.P).j(c3934eu.N.d(), c3934eu.N.getLayoutDirection(), c3934eu), (C3647dk2) ((InterfaceC4296gL) this.Q))));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6916qo1(InterfaceC0959Jf0 interfaceC0959Jf0) {
        super(1);
        this.O = 24;
        C0897Ip2 c0897Ip2 = AbstractC7936ut2.a;
        this.P = interfaceC0959Jf0;
        this.Q = c0897Ip2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6916qo1(InterfaceC9036zI0 interfaceC9036zI0, InterfaceC0439Ef0 interfaceC0439Ef0) {
        super(1);
        this.O = 16;
        this.Q = interfaceC9036zI0;
        this.P = interfaceC0439Ef0;
    }
}
