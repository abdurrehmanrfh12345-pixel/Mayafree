package defpackage;

/* renamed from: Va0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2186Va0 {
    public static final float a = AbstractC2290Wa0.a;

    public static OR1 a(long j, long j2, long j3, long j4, TO to, int i) {
        long j5 = (i & 1) != 0 ? ZK.h : j;
        long j6 = (i & 2) != 0 ? ZK.h : j2;
        long j7 = ZK.h;
        long j8 = (i & 512) != 0 ? j7 : j4;
        OR1 b = b((C4547hL) to.l(AbstractC4798iL.a));
        if (j5 == 16) {
            j5 = b.a;
        }
        long j9 = j5;
        if (j6 == 16) {
            j6 = b.b;
        }
        long j10 = j6;
        long j11 = j7 != 16 ? j7 : b.c;
        long j12 = j7 != 16 ? j7 : b.d;
        long j13 = j7 != 16 ? j7 : b.e;
        long j14 = j7 != 16 ? j7 : b.f;
        long j15 = j7 != 16 ? j7 : b.g;
        long j16 = j7 != 16 ? j7 : b.h;
        long j17 = j3 != 16 ? j3 : b.i;
        long j18 = j7 != 16 ? j7 : b.j;
        if (j8 == 16) {
            j8 = b.k;
        }
        long j19 = j8;
        long j20 = j7 != 16 ? j7 : b.l;
        if (j7 == 16) {
            j7 = b.m;
        }
        return new OR1(j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j7);
    }

    public static OR1 b(C4547hL c4547hL) {
        OR1 or1 = c4547hL.O;
        if (or1 != null) {
            return or1;
        }
        long j = ZK.g;
        long c = AbstractC4798iL.c(c4547hL, AbstractC2290Wa0.r);
        int i = AbstractC2290Wa0.u;
        long c2 = AbstractC4798iL.c(c4547hL, i);
        long c3 = AbstractC4798iL.c(c4547hL, i);
        long b = ZK.b(0.38f, AbstractC4798iL.c(c4547hL, 18));
        int i2 = AbstractC2290Wa0.s;
        long c4 = AbstractC4798iL.c(c4547hL, i2);
        float f = AbstractC2290Wa0.k;
        long b2 = ZK.b(f, c4);
        long b3 = ZK.b(f, AbstractC4798iL.c(c4547hL, i2));
        long c5 = AbstractC4798iL.c(c4547hL, AbstractC2290Wa0.n);
        long b4 = ZK.b(AbstractC2290Wa0.d, AbstractC4798iL.c(c4547hL, AbstractC2290Wa0.l));
        long c6 = AbstractC4798iL.c(c4547hL, AbstractC2290Wa0.q);
        int i3 = AbstractC2290Wa0.t;
        OR1 or12 = new OR1(j, c, c2, c3, j, b, b2, b3, c5, b4, c6, AbstractC4798iL.c(c4547hL, i3), AbstractC4798iL.c(c4547hL, i3));
        c4547hL.O = or12;
        return or12;
    }
}
