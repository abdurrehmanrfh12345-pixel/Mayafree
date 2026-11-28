package defpackage;

/* renamed from: jo, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5163jo {
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final int a;
    public final int b;
    public final int c;
    public final float d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final float l;
    public final boolean m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final float t;
    public final float u;
    public final long v;
    public final long w;
    public final int x;
    public final int y;
    public final int z;

    public C5163jo(int i, int i2, int i3, float f, int i4, int i5, int i6, int i7, int i8, int i9, int i10, float f2, boolean z, int i11, int i12, int i13, int i14, int i15, int i16, float f3, float f4, long j, long j2, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
        this.i = i8;
        this.j = i9;
        this.k = i10;
        this.l = f2;
        this.m = z;
        this.n = i11;
        this.o = i12;
        this.p = i13;
        this.q = i14;
        this.r = i15;
        this.s = i16;
        this.t = f3;
        this.u = f4;
        this.v = j;
        this.w = j2;
        this.x = i17;
        this.y = i18;
        this.z = i19;
        this.A = i20;
        this.B = i21;
        this.C = i22;
        this.D = i23;
        this.E = i24;
        this.F = i25;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5163jo)) {
            return false;
        }
        C5163jo c5163jo = (C5163jo) obj;
        return this.a == c5163jo.a && this.b == c5163jo.b && this.c == c5163jo.c && Float.compare(this.d, c5163jo.d) == 0 && this.e == c5163jo.e && this.f == c5163jo.f && this.g == c5163jo.g && this.h == c5163jo.h && this.i == c5163jo.i && this.j == c5163jo.j && this.k == c5163jo.k && Float.compare(this.l, c5163jo.l) == 0 && this.m == c5163jo.m && this.n == c5163jo.n && this.o == c5163jo.o && this.p == c5163jo.p && this.q == c5163jo.q && this.r == c5163jo.r && this.s == c5163jo.s && Float.compare(this.t, c5163jo.t) == 0 && Float.compare(this.u, c5163jo.u) == 0 && this.v == c5163jo.v && this.w == c5163jo.w && this.x == c5163jo.x && this.y == c5163jo.y && this.z == c5163jo.z && this.A == c5163jo.A && this.B == c5163jo.B && this.C == c5163jo.C && this.D == c5163jo.D && this.E == c5163jo.E && this.F == c5163jo.F;
    }

    public final int hashCode() {
        return Integer.hashCode(this.F) + IB0.d(this.E, IB0.d(this.D, IB0.d(this.C, IB0.d(this.B, IB0.d(this.A, IB0.d(this.z, IB0.d(this.y, IB0.d(this.x, YK1.b(this.w, YK1.b(this.v, AbstractC3830eU.g(this.u, AbstractC3830eU.g(this.t, IB0.d(this.s, IB0.d(this.r, IB0.d(this.q, IB0.d(this.p, IB0.d(this.o, IB0.d(this.n, AbstractC2628Zg2.h(AbstractC3830eU.g(this.l, IB0.d(this.k, IB0.d(this.j, IB0.d(this.i, IB0.d(this.h, IB0.d(this.g, IB0.d(this.f, IB0.d(this.e, AbstractC3830eU.g(this.d, IB0.d(this.c, IB0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31, this.m), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BargeDeciderConfig(voteBands=");
        sb.append(this.a);
        sb.append(", voteWindowMs=");
        sb.append(this.b);
        sb.append(", voteFrames=");
        sb.append(this.c);
        sb.append(", pauseSpeechProb=");
        sb.append(this.d);
        sb.append(", onsetBands=");
        sb.append(this.e);
        sb.append(", onsetGapMs=");
        sb.append(this.f);
        sb.append(", backdateMaxMs=");
        sb.append(this.g);
        sb.append(", outputLatencyMs=");
        sb.append(this.h);
        sb.append(", cleanMarginMs=");
        sb.append(this.i);
        sb.append(", earlyCleanMs=");
        sb.append(this.j);
        sb.append(", cleanBands=");
        sb.append(this.k);
        sb.append(", cleanSpeechProb=");
        sb.append(this.l);
        sb.append(", cleanNeedsBands=");
        sb.append(this.m);
        sb.append(", cleanConfirmMs=");
        sb.append(this.n);
        sb.append(", commitSpeechMs=");
        sb.append(this.o);
        sb.append(", endHangMs=");
        sb.append(this.p);
        sb.append(", cleanObserveMs=");
        sb.append(this.q);
        sb.append(", endBeforeStopMs=");
        sb.append(this.r);
        sb.append(", earliestStopMs=");
        sb.append(this.s);
        sb.append(", strongRunBands=");
        sb.append(this.t);
        sb.append(", minRunFill=");
        sb.append(this.u);
        sb.append(", maxPausedMs=");
        sb.append(this.v);
        sb.append(", decideMarginMs=");
        sb.append(this.w);
        sb.append(", rearmMs=");
        sb.append(this.x);
        sb.append(", falseAlarmStepBands=");
        sb.append(this.y);
        sb.append(", falseAlarmMaxExtraBands=");
        sb.append(this.z);
        sb.append(", herGapMs=");
        sb.append(this.A);
        sb.append(", newTurnGapMs=");
        sb.append(this.B);
        sb.append(", committedMaxMs=");
        sb.append(this.C);
        sb.append(", sameClockSlackMs=");
        sb.append(this.D);
        sb.append(", assumedLagMs=");
        sb.append(this.E);
        sb.append(", frameMs=");
        return AbstractC5894mj.m(sb, this.F, ")");
    }
}
