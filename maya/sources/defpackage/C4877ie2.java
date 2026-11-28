package defpackage;

/* renamed from: ie2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4877ie2 {
    public final long a = 60000;
    public long b = -1;
    public int c;
    public int d;
    public long e;
    public Object f;
    public long g;

    public final void a(long j) {
        if (this.f != null) {
            this.e = Math.max(this.e, j - this.g);
        }
        this.f = null;
    }

    public final String b(long j) {
        long max = Math.max(this.e, this.f != null ? j - this.g : 0L);
        int i = this.c;
        int i2 = this.d;
        long j2 = ((j - this.b) + 500) / 1000;
        StringBuilder p = AbstractC5894mj.p(i, i2, "switches=", " fails=", " stuck_ms=");
        p.append(max);
        p.append(" s=");
        p.append(j2);
        return p.toString();
    }
}
