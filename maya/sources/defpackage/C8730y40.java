package defpackage;

/* renamed from: y40, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8730y40 extends MO2 {
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final int l;
    public final long m;

    public C8730y40(long j, long j2, long j3, long j4, int i, long j5) {
        this.h = j;
        this.i = j2;
        this.j = j3;
        this.k = j4;
        this.l = i;
        this.m = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8730y40)) {
            return false;
        }
        C8730y40 c8730y40 = (C8730y40) obj;
        return this.h == c8730y40.h && this.i == c8730y40.i && this.j == c8730y40.j && this.k == c8730y40.k && this.l == c8730y40.l && this.m == c8730y40.m;
    }

    public final int hashCode() {
        return Long.hashCode(this.m) + AbstractC3637di0.i(this.l, YK1.b(this.k, YK1.b(this.j, YK1.b(this.i, Long.hashCode(this.h) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TurnEnd(speechMs=");
        sb.append(this.h);
        sb.append(", silenceMs=");
        sb.append(this.i);
        sb.append(", baseMs=");
        sb.append(this.j);
        sb.append(", thresholdMs=");
        sb.append(this.k);
        sb.append(", hint=");
        int i = this.l;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "NEUTRAL" : "LIKELY_INCOMPLETE" : "LIKELY_COMPLETE");
        sb.append(", modelMs=");
        return AbstractC5894mj.h(this.m, ")", sb);
    }
}
