package defpackage;

/* renamed from: Zg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2625Zg {
    public long a;
    public long b;
    public int c;

    public boolean a(long j) {
        if (j < 0 || j > this.a) {
            return false;
        }
        this.b = j;
        return true;
    }

    public C1727Qp1 b() {
        long j = this.b;
        long j2 = this.a;
        if (j >= j2) {
            return null;
        }
        return new C1727Qp1(Long.valueOf(j), Integer.valueOf((int) Math.min(this.c, j2 - this.b)));
    }
}
