package defpackage;

/* renamed from: zL1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC9049zL1 {
    public static final C3356ca2 a = new PD1(C6864qb1.s0);
    public static final C4061fP b = AbstractC8466x03.c(C6864qb1.r0);
    public static final DL1 c;
    public static final DL1 d;

    /* JADX WARN: Type inference failed for: r1v0, types: [ca2, PD1] */
    static {
        long j = ZK.h;
        c = new DL1(Float.NaN, j, true);
        d = new DL1(Float.NaN, j, false);
    }

    public static final DL1 a(float f, long j, boolean z) {
        return (LZ.a(f, Float.NaN) && ZK.c(j, ZK.h)) ? z ? c : d : new DL1(f, j, z);
    }

    public static final InterfaceC0091Aw0 b(boolean z, float f, long j, TO to, int i, int i2) {
        InterfaceC0091Aw0 a2;
        boolean z2 = true;
        if ((i2 & 1) != 0) {
            z = true;
        }
        if ((i2 & 2) != 0) {
            f = Float.NaN;
        }
        if ((i2 & 4) != 0) {
            j = ZK.h;
        }
        to.b0(-1280632857);
        if (((Boolean) to.l(a)).booleanValue()) {
            C0793Hp2 c0793Hp2 = AL1.a;
            InterfaceC1367Nd1 m = AbstractC6217o03.m(new ZK(j), to);
            boolean z3 = (((i & 14) ^ 6) > 4 && to.h(z)) || (i & 6) == 4;
            if ((((i & 112) ^ 48) <= 32 || !to.d(f)) && (i & 48) != 32) {
                z2 = false;
            }
            boolean z4 = z3 | z2;
            Object Q = to.Q();
            if (z4 || Q == OO.a) {
                Q = new C0612Fw1(z, f, m);
                to.l0(Q);
            }
            a2 = (C0612Fw1) Q;
        } else {
            a2 = a(f, j, z);
        }
        to.r(false);
        return a2;
    }
}
