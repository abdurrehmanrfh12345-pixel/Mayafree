package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;

/* renamed from: tZ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7606tZ2 {
    public static C1854Rv0 a;

    public static C3261cD a(long j, TO to) {
        long j2 = ZK.h;
        C4547hL c4547hL = (C4547hL) to.l(AbstractC4798iL.a);
        C3261cD c3261cD = c4547hL.Q;
        if (c3261cD == null) {
            long c = AbstractC4798iL.c(c4547hL, AbstractC4264gD.d);
            long j3 = ZK.g;
            int i = AbstractC4264gD.b;
            long c2 = AbstractC4798iL.c(c4547hL, i);
            int i2 = AbstractC4264gD.c;
            c3261cD = new C3261cD(c, j3, c2, j3, ZK.b(0.38f, AbstractC4798iL.c(c4547hL, i2)), j3, ZK.b(0.38f, AbstractC4798iL.c(c4547hL, i2)), AbstractC4798iL.c(c4547hL, i), AbstractC4798iL.c(c4547hL, AbstractC4264gD.f), ZK.b(0.38f, AbstractC4798iL.c(c4547hL, i2)), ZK.b(0.38f, AbstractC4798iL.c(c4547hL, AbstractC4264gD.e)), ZK.b(0.38f, AbstractC4798iL.c(c4547hL, i2)));
            c4547hL.Q = c3261cD;
        }
        long j4 = ZK.g;
        long j5 = j2 != 16 ? j2 : c3261cD.a;
        long j6 = j4 != 16 ? j4 : c3261cD.b;
        long j7 = j != 16 ? j : c3261cD.c;
        long j8 = j4 != 16 ? j4 : c3261cD.d;
        long j9 = j2 != 16 ? j2 : c3261cD.e;
        if (j4 == 16) {
            j4 = c3261cD.f;
        }
        long j10 = j4;
        long j11 = j2 != 16 ? j2 : c3261cD.g;
        long j12 = j != 16 ? j : c3261cD.h;
        long j13 = j2 != 16 ? j2 : c3261cD.i;
        long j14 = j2 != 16 ? j2 : c3261cD.j;
        long j15 = j2 != 16 ? j2 : c3261cD.k;
        if (j2 == 16) {
            j2 = c3261cD.l;
        }
        return new C3261cD(j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j2);
    }

    public static final C1854Rv0 b() {
        C1854Rv0 c1854Rv0 = a;
        if (c1854Rv0 != null) {
            return c1854Rv0;
        }
        C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.Lightbulb", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = AbstractC8936yt2.a;
        long j = ZK.b;
        L62 l62 = new L62(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new C7173rq1(12.0f, 22.0f));
        arrayList.add(new C8423wq1(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f));
        arrayList.add(new C8673xq1(-4.0f));
        arrayList.add(new C6424oq1(10.0f, 21.1f, 10.9f, 22.0f, 12.0f, 22.0f));
        C6174nq1 c6174nq1 = C6174nq1.c;
        arrayList.add(c6174nq1);
        C1750Qv0.a(c1750Qv0, arrayList, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        L62 l622 = new L62(j);
        C0622Fz c0622Fz = new C0622Fz(3, false);
        c0622Fz.l(9.0f, 19.0f);
        c0622Fz.i(6.0f);
        c0622Fz.g(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        c0622Fz.r(0.0f);
        c0622Fz.g(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        c0622Fz.h(9.0f);
        c0622Fz.g(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        c0622Fz.r(0.0f);
        c0622Fz.f(8.0f, 18.55f, 8.45f, 19.0f, 9.0f, 19.0f);
        c0622Fz.e();
        C1750Qv0.a(c1750Qv0, c0622Fz.a, "", l622, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        L62 l623 = new L62(j);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new C7173rq1(12.0f, 2.0f));
        arrayList2.add(new C6424oq1(7.86f, 2.0f, 4.5f, 5.36f, 4.5f, 9.5f));
        arrayList2.add(new C8423wq1(0.0f, 3.82f, 2.66f, 5.86f, 3.77f, 6.5f));
        arrayList2.add(new C8673xq1(7.46f));
        arrayList2.add(new C8423wq1(1.11f, -0.64f, 3.77f, -2.68f, 3.77f, -6.5f));
        arrayList2.add(new C6424oq1(19.5f, 5.36f, 16.14f, 2.0f, 12.0f, 2.0f));
        arrayList2.add(c6174nq1);
        C1750Qv0.a(c1750Qv0, arrayList2, "", l623, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C1854Rv0 b = c1750Qv0.b();
        a = b;
        return b;
    }

    public static final boolean c(AbstractC3661do1 abstractC3661do1, float f, float f2, InterfaceC5424kq1 interfaceC5424kq1, InterfaceC5424kq1 interfaceC5424kq12) {
        boolean e;
        if (!(abstractC3661do1 instanceof C3161bo1)) {
            if (!(abstractC3661do1 instanceof C3411co1)) {
                if (abstractC3661do1 instanceof C2910ao1) {
                    return d(((C2910ao1) abstractC3661do1).a, f, f2, interfaceC5424kq1, interfaceC5424kq12);
                }
                throw new RuntimeException();
            }
            C5804mM1 c5804mM1 = ((C3411co1) abstractC3661do1).a;
            if (f < c5804mM1.a) {
                return false;
            }
            float f3 = c5804mM1.c;
            if (f >= f3) {
                return false;
            }
            float f4 = c5804mM1.b;
            if (f2 < f4) {
                return false;
            }
            float f5 = c5804mM1.d;
            if (f2 >= f5) {
                return false;
            }
            long j = c5804mM1.e;
            float b = AbstractC4579hT.b(j);
            long j2 = c5804mM1.f;
            if (AbstractC4579hT.b(j2) + b <= c5804mM1.b()) {
                long j3 = c5804mM1.h;
                float b2 = AbstractC4579hT.b(j3);
                long j4 = c5804mM1.g;
                if (AbstractC4579hT.b(j4) + b2 <= c5804mM1.b()) {
                    if (AbstractC4579hT.c(j3) + AbstractC4579hT.c(j) <= c5804mM1.a()) {
                        if (AbstractC4579hT.c(j4) + AbstractC4579hT.c(j2) <= c5804mM1.a()) {
                            float b3 = AbstractC4579hT.b(j);
                            float f6 = c5804mM1.a;
                            float f7 = b3 + f6;
                            float c = AbstractC4579hT.c(j) + f4;
                            float b4 = f3 - AbstractC4579hT.b(j2);
                            float c2 = AbstractC4579hT.c(j2) + f4;
                            float b5 = f3 - AbstractC4579hT.b(j4);
                            float c3 = f5 - AbstractC4579hT.c(j4);
                            float c4 = f5 - AbstractC4579hT.c(j3);
                            float b6 = f6 + AbstractC4579hT.b(j3);
                            if (f < f7 && f2 < c) {
                                e = e(f, f2, f7, c, c5804mM1.e);
                            } else if (f < b6 && f2 > c4) {
                                e = e(f, f2, b6, c4, c5804mM1.h);
                            } else if (f > b4 && f2 < c2) {
                                e = e(f, f2, b4, c2, c5804mM1.f);
                            } else if (f > b5 && f2 > c3) {
                                e = e(f, f2, b5, c3, c5804mM1.g);
                            }
                            return e;
                        }
                    }
                }
            }
            InterfaceC5424kq1 a2 = interfaceC5424kq12 == null ? TS2.a() : interfaceC5424kq12;
            InterfaceC5424kq1.c(a2, c5804mM1);
            return d(a2, f, f2, interfaceC5424kq1, interfaceC5424kq12);
        }
        WF1 wf1 = ((C3161bo1) abstractC3661do1).a;
        if (wf1.a > f || f >= wf1.c || wf1.b > f2 || f2 >= wf1.d) {
            return false;
        }
        return true;
    }

    public static final boolean d(InterfaceC5424kq1 interfaceC5424kq1, float f, float f2, InterfaceC5424kq1 interfaceC5424kq12, InterfaceC5424kq1 interfaceC5424kq13) {
        float f3 = f - 0.005f;
        float f4 = f2 - 0.005f;
        float f5 = f + 0.005f;
        float f6 = f2 + 0.005f;
        if (interfaceC5424kq12 == null) {
            interfaceC5424kq12 = TS2.a();
        }
        C0526Fb c0526Fb = (C0526Fb) interfaceC5424kq12;
        if (Float.isNaN(f3) || Float.isNaN(f4) || Float.isNaN(f5) || Float.isNaN(f6)) {
            throw new IllegalStateException("Invalid rectangle, make sure no value is NaN");
        }
        if (c0526Fb.b == null) {
            c0526Fb.b = new RectF();
        }
        c0526Fb.b.set(f3, f4, f5, f6);
        c0526Fb.a.addRect(c0526Fb.b, TS2.c(1));
        if (interfaceC5424kq13 == null) {
            interfaceC5424kq13 = TS2.a();
        }
        C0526Fb c0526Fb2 = (C0526Fb) interfaceC5424kq13;
        c0526Fb2.j(interfaceC5424kq1, interfaceC5424kq12, 1);
        boolean isEmpty = c0526Fb2.a.isEmpty();
        c0526Fb2.k();
        ((C0526Fb) interfaceC5424kq12).k();
        return !isEmpty;
    }

    public static final boolean e(float f, float f2, float f3, float f4, long j) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        float b = AbstractC4579hT.b(j);
        float c = AbstractC4579hT.c(j);
        return ((f6 * f6) / (c * c)) + ((f5 * f5) / (b * b)) <= 1.0f;
    }
}
