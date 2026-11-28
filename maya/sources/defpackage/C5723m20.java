package defpackage;

/* renamed from: m20, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5723m20 {
    public final int a = 20;
    public final float b = 8.0f;
    public final float c = 0.97f;
    public final float d = 2.0f;
    public final float e = 20.0f;
    public final int f = 2;
    public final int g = 300;
    public final float h = 100.0f;
    public final float i = 7000.0f;
    public final int j = -20;
    public final int k = 250;
    public final int l = 5;
    public final int m = 40;
    public final int n = 600;
    public final float o = 20.0f;
    public final float p = 0.8f;
    public final float q = 0.0f;
    public final float r = 1.2f;
    public final float s = -1.0f;
    public final float t = 2.0f;
    public final float u = 30.0f;
    public final float v = 10.0f;
    public final float w = -45.0f;
    public final int x = 300;
    public final int y = 50;
    public final int z = 50;
    public final int A = 15;
    public final int B = 1;
    public final float C = 6.0f;
    public final float D = 2.0f;
    public final float E = -8.0f;
    public final int F = 200;
    public final int G = 3000;
    public final float H = 3.0f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5723m20)) {
            return false;
        }
        C5723m20 c5723m20 = (C5723m20) obj;
        return this.a == c5723m20.a && Float.compare(this.b, c5723m20.b) == 0 && Float.compare(this.c, c5723m20.c) == 0 && Float.compare(this.d, c5723m20.d) == 0 && Float.compare(this.e, c5723m20.e) == 0 && this.f == c5723m20.f && this.g == c5723m20.g && Float.compare(this.h, c5723m20.h) == 0 && Float.compare(this.i, c5723m20.i) == 0 && this.j == c5723m20.j && this.k == c5723m20.k && this.l == c5723m20.l && this.m == c5723m20.m && this.n == c5723m20.n && Float.compare(this.o, c5723m20.o) == 0 && Float.compare(this.p, c5723m20.p) == 0 && Float.compare(this.q, c5723m20.q) == 0 && Float.compare(this.r, c5723m20.r) == 0 && Float.compare(this.s, c5723m20.s) == 0 && Float.compare(this.t, c5723m20.t) == 0 && Float.compare(this.u, c5723m20.u) == 0 && Float.compare(this.v, c5723m20.v) == 0 && Float.compare(this.w, c5723m20.w) == 0 && this.x == c5723m20.x && this.y == c5723m20.y && this.z == c5723m20.z && this.A == c5723m20.A && this.B == c5723m20.B && Float.compare(this.C, c5723m20.C) == 0 && Float.compare(this.D, c5723m20.D) == 0 && Float.compare(this.E, c5723m20.E) == 0 && this.F == c5723m20.F && this.G == c5723m20.G && Float.compare(this.H, c5723m20.H) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.H) + IB0.d(this.G, IB0.d(this.F, AbstractC3830eU.g(this.E, AbstractC3830eU.g(this.D, AbstractC3830eU.g(this.C, IB0.d(this.B, IB0.d(this.A, IB0.d(this.z, IB0.d(this.y, IB0.d(this.x, AbstractC3830eU.g(this.w, AbstractC3830eU.g(this.v, AbstractC3830eU.g(this.u, AbstractC3830eU.g(this.t, AbstractC3830eU.g(this.s, AbstractC3830eU.g(this.r, AbstractC3830eU.g(this.q, AbstractC3830eU.g(this.p, AbstractC3830eU.g(this.o, IB0.d(this.n, IB0.d(this.m, IB0.d(this.l, IB0.d(this.k, IB0.d(this.j, AbstractC3830eU.g(this.i, AbstractC3830eU.g(this.h, IB0.d(this.g, IB0.d(this.f, AbstractC3830eU.g(this.e, AbstractC3830eU.g(this.d, AbstractC3830eU.g(this.c, AbstractC3830eU.g(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "EchoBandConfig(bands=" + this.a + ", overDb=" + this.b + ", bandQuantile=" + this.c + ", bandMarginDb=" + this.d + ", maxBandBarDb=" + this.e + ", quietMaxBands=" + this.f + ", barWarmupFrames=" + this.g + ", lowHz=" + this.h + ", highHz=" + this.i + ", delayMinMs=" + this.j + ", delayMaxMs=" + this.k + ", lockedDilationMs=" + this.l + ", resumeDilationMs=" + this.m + ", resumeWideMs=" + this.n + ", smoothMs=" + this.o + ", priorSlope=" + this.p + ", slopeMin=" + this.q + ", slopeMax=" + this.r + ", levelSlopeMin=" + this.s + ", levelSlopeMax=" + this.t + ", slopePriorFrames=" + this.u + ", priorGainDb=" + this.v + ", priorRefDb=" + this.w + ", memoryFrames=" + this.x + ", fastAdaptFrames=" + this.y + ", calibratingFrames=" + this.z + ", restoredCalibratingFrames=" + this.A + ", soloMaxBands=" + this.B + ", loudDb=" + this.C + ", tailDecayDbPer10ms=" + this.D + ", tailStartDb=" + this.E + ", pauseLatencyMs=" + this.F + ", pauseExpiryMs=" + this.G + ", continuityMs=" + this.H + ")";
    }
}
