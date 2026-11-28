package defpackage;

/* loaded from: classes.dex */
public final class Z4 {
    public static final Z4 D = new Z4();
    public final int a = 20;
    public final float b = 100.0f;
    public final float c = 7000.0f;
    public final float d = 12.0f;
    public final int e = 100;
    public final int f = 300;
    public final float g = 10.0f;
    public final float h = 20.0f;
    public final int i = 0;
    public final int j = -2;
    public final int k = 79;
    public final int l = 60;
    public final float m = -55.0f;
    public final int n = 100;
    public final int o = 10;
    public final int p = 50;
    public final int q = 30;
    public final int r = 1500;
    public final float s = 0.05f;
    public final int t = 200;
    public final int u = 3000;
    public final int v = 50;
    public final float w = -40.0f;
    public final float x = 4000.0f;
    public final int y = 300;
    public final boolean z = true;
    public final int A = 400;
    public final int B = 20;
    public final boolean C = true;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z4)) {
            return false;
        }
        Z4 z4 = (Z4) obj;
        return this.a == z4.a && Float.compare(this.b, z4.b) == 0 && Float.compare(this.c, z4.c) == 0 && Float.compare(this.d, z4.d) == 0 && this.e == z4.e && this.f == z4.f && Float.compare(this.g, z4.g) == 0 && Float.compare(this.h, z4.h) == 0 && this.i == z4.i && this.j == z4.j && this.k == z4.k && this.l == z4.l && Float.compare(this.m, z4.m) == 0 && this.n == z4.n && this.o == z4.o && this.p == z4.p && this.q == z4.q && this.r == z4.r && Float.compare(this.s, z4.s) == 0 && this.t == z4.t && this.u == z4.u && this.v == z4.v && Float.compare(this.w, z4.w) == 0 && Float.compare(this.x, z4.x) == 0 && this.y == z4.y && this.z == z4.z && this.A == z4.A && this.B == z4.B && this.C == z4.C;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.C) + IB0.d(this.B, IB0.d(this.A, AbstractC2628Zg2.h(IB0.d(this.y, AbstractC3830eU.g(this.x, AbstractC3830eU.g(this.w, IB0.d(this.v, IB0.d(this.u, IB0.d(this.t, AbstractC3830eU.g(this.s, IB0.d(this.r, IB0.d(this.q, IB0.d(this.p, IB0.d(this.o, IB0.d(this.n, AbstractC3830eU.g(this.m, IB0.d(this.l, IB0.d(this.k, IB0.d(this.j, IB0.d(this.i, AbstractC3830eU.g(this.h, AbstractC3830eU.g(this.g, IB0.d(this.f, IB0.d(this.e, AbstractC3830eU.g(this.d, AbstractC3830eU.g(this.c, AbstractC3830eU.g(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31, this.z), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Aec3FrontConfig(bands=");
        sb.append(this.a);
        sb.append(", lowHz=");
        sb.append(this.b);
        sb.append(", highHz=");
        sb.append(this.c);
        sb.append(", gateDb=");
        sb.append(this.d);
        sb.append(", gateMs=");
        sb.append(this.e);
        sb.append(", roomQuietMs=");
        sb.append(this.f);
        sb.append(", overDb=");
        sb.append(this.g);
        sb.append(", smoothMs=");
        sb.append(this.h);
        sb.append(", refShiftMs=");
        sb.append(this.i);
        sb.append(", streamDelayMs=");
        sb.append(this.j);
        sb.append(", echoDelayMs=");
        sb.append(this.k);
        sb.append(", refTailMs=");
        sb.append(this.l);
        sb.append(", refOnDb=");
        sb.append(this.m);
        sb.append(", calibratingFrames=");
        sb.append(this.n);
        sb.append(", flushCalibratingFrames=");
        sb.append(this.o);
        sb.append(", outputCalibratingFrames=");
        sb.append(this.p);
        sb.append(", floorFrames=");
        sb.append(this.q);
        sb.append(", floorWindowMs=");
        sb.append(this.r);
        sb.append(", floorRate=");
        sb.append(this.s);
        sb.append(", pauseLatencyMs=");
        sb.append(this.t);
        sb.append(", pauseExpiryMs=");
        sb.append(this.u);
        sb.append(", metricsEveryFrames=");
        sb.append(this.v);
        sb.append(", absGateDbfs=");
        sb.append(this.w);
        sb.append(", maxBlockUs=");
        sb.append(this.x);
        sb.append(", slowAfterFrames=");
        sb.append(this.y);
        sb.append(", idleBypass=");
        sb.append(this.z);
        sb.append(", idleTailMs=");
        sb.append(this.A);
        sb.append(", warmFrames=");
        sb.append(this.B);
        sb.append(", echoTrack=");
        return YK1.c(sb, this.C, ")");
    }
}
