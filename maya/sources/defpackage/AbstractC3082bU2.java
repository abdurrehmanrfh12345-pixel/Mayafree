package defpackage;

import java.util.ArrayList;

/* renamed from: bU2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3082bU2 {
    public static C1854Rv0 a;
    public static C1854Rv0 b;

    public static boolean a(int i, C8389wi c8389wi, long j, boolean z) {
        if (i >= 34 && !z && c8389wi.a > 0) {
            long j2 = c8389wi.b;
            if (j2 > 0 && j - j2 < 604800000) {
                return true;
            }
        }
        return false;
    }

    public static int b(int i, boolean z, String str, boolean z2, boolean z3, boolean z4) {
        if (i < 34 || !z || !z2 || str == null || !AbstractC1564Pa2.x(str, "microphone", true)) {
            return 1;
        }
        if (z3) {
            return z4 ? 4 : 3;
        }
        return 2;
    }

    public static final C1854Rv0 c() {
        C1854Rv0 c1854Rv0 = a;
        if (c1854Rv0 != null) {
            return c1854Rv0;
        }
        C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.Home", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = AbstractC8936yt2.a;
        L62 l62 = new L62(ZK.b);
        C0622Fz c0622Fz = new C0622Fz(3, false);
        c0622Fz.l(10.0f, 19.0f);
        c0622Fz.r(-5.0f);
        c0622Fz.i(4.0f);
        c0622Fz.r(5.0f);
        c0622Fz.g(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        c0622Fz.i(3.0f);
        c0622Fz.g(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        c0622Fz.r(-7.0f);
        c0622Fz.i(1.7f);
        c0622Fz.g(0.46f, 0.0f, 0.68f, -0.57f, 0.33f, -0.87f);
        c0622Fz.j(12.67f, 3.6f);
        c0622Fz.g(-0.38f, -0.34f, -0.96f, -0.34f, -1.34f, 0.0f);
        c0622Fz.k(-8.36f, 7.53f);
        c0622Fz.g(-0.34f, 0.3f, -0.13f, 0.87f, 0.33f, 0.87f);
        c0622Fz.h(5.0f);
        c0622Fz.r(7.0f);
        c0622Fz.g(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        c0622Fz.i(3.0f);
        c0622Fz.g(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        c0622Fz.e();
        C1750Qv0.a(c1750Qv0, c0622Fz.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C1854Rv0 b2 = c1750Qv0.b();
        a = b2;
        return b2;
    }

    public static final C1854Rv0 d() {
        C1854Rv0 c1854Rv0 = b;
        if (c1854Rv0 != null) {
            return c1854Rv0;
        }
        C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.Psychology", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = AbstractC8936yt2.a;
        long j = ZK.b;
        L62 l62 = new L62(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new C7173rq1(13.0f, 8.57f));
        arrayList.add(new C8423wq1(-0.79f, 0.0f, -1.43f, 0.64f, -1.43f, 1.43f));
        arrayList.add(new C0172Bq1(0.64f, 1.43f, 1.43f, 1.43f));
        arrayList.add(new C0172Bq1(1.43f, -0.64f, 1.43f, -1.43f));
        arrayList.add(new C7673tq1(13.79f, 8.57f, 13.0f, 8.57f));
        arrayList.add(C6174nq1.c);
        C1750Qv0.a(c1750Qv0, arrayList, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        L62 l622 = new L62(j);
        C0622Fz a2 = AbstractC6454oy.a(13.21f, 3.0f);
        a2.g(-3.84f, -0.11f, -7.0f, 2.87f, -7.19f, 6.64f);
        a2.j(4.1f, 12.2f);
        a2.f(3.85f, 12.53f, 4.09f, 13.0f, 4.5f, 13.0f);
        a2.h(6.0f);
        a2.r(3.0f);
        a2.g(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        a2.i(1.0f);
        a2.r(2.0f);
        a2.g(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        a2.i(5.0f);
        a2.g(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        a2.r(-3.68f);
        a2.g(2.44f, -1.16f, 4.1f, -3.68f, 4.0f, -6.58f);
        a2.f(19.86f, 6.12f, 16.82f, 3.11f, 13.21f, 3.0f);
        a2.e();
        a2.l(16.0f, 10.0f);
        a2.g(0.0f, 0.13f, -0.01f, 0.26f, -0.02f, 0.39f);
        a2.k(0.83f, 0.66f);
        a2.g(0.08f, 0.06f, 0.1f, 0.16f, 0.05f, 0.25f);
        a2.k(-0.8f, 1.39f);
        a2.g(-0.05f, 0.09f, -0.16f, 0.12f, -0.24f, 0.09f);
        a2.k(-0.99f, -0.4f);
        a2.g(-0.21f, 0.16f, -0.43f, 0.29f, -0.67f, 0.39f);
        a2.j(14.0f, 13.83f);
        a2.g(-0.01f, 0.1f, -0.1f, 0.17f, -0.2f, 0.17f);
        a2.i(-1.6f);
        a2.g(-0.1f, 0.0f, -0.18f, -0.07f, -0.2f, -0.17f);
        a2.k(-0.15f, -1.06f);
        a2.g(-0.25f, -0.1f, -0.47f, -0.23f, -0.68f, -0.39f);
        a2.k(-0.99f, 0.4f);
        a2.g(-0.09f, 0.03f, -0.2f, 0.0f, -0.25f, -0.09f);
        a2.k(-0.8f, -1.39f);
        a2.g(-0.05f, -0.08f, -0.03f, -0.19f, 0.05f, -0.25f);
        a2.k(0.84f, -0.66f);
        a2.f(10.01f, 10.26f, 10.0f, 10.13f, 10.0f, 10.0f);
        a2.g(0.0f, -0.13f, 0.02f, -0.27f, 0.04f, -0.39f);
        a2.j(9.19f, 8.95f);
        a2.g(-0.08f, -0.06f, -0.1f, -0.16f, -0.05f, -0.26f);
        a2.k(0.8f, -1.38f);
        a2.g(0.05f, -0.09f, 0.15f, -0.12f, 0.24f, -0.09f);
        a2.k(1.0f, 0.4f);
        a2.g(0.2f, -0.15f, 0.43f, -0.29f, 0.67f, -0.39f);
        a2.k(0.15f, -1.06f);
        a2.f(12.02f, 6.07f, 12.1f, 6.0f, 12.2f, 6.0f);
        a2.i(1.6f);
        a2.g(0.1f, 0.0f, 0.18f, 0.07f, 0.2f, 0.17f);
        a2.k(0.15f, 1.06f);
        a2.g(0.24f, 0.1f, 0.46f, 0.23f, 0.67f, 0.39f);
        a2.k(1.0f, -0.4f);
        a2.g(0.09f, -0.03f, 0.2f, 0.0f, 0.24f, 0.09f);
        a2.k(0.8f, 1.38f);
        a2.g(0.05f, 0.09f, 0.03f, 0.2f, -0.05f, 0.26f);
        a2.k(-0.85f, 0.66f);
        a2.f(15.99f, 9.73f, 16.0f, 9.86f, 16.0f, 10.0f);
        a2.e();
        C1750Qv0.a(c1750Qv0, a2.a, "", l622, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C1854Rv0 b2 = c1750Qv0.b();
        b = b2;
        return b2;
    }

    public static final C0615Fx0 e(C0095Ax0 c0095Ax0) {
        return new C0615Fx0(c0095Ax0.a, c0095Ax0.b, c0095Ax0.c, c0095Ax0.d);
    }
}
