package defpackage;

/* renamed from: tb1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7613tb1 {
    public final long a;
    public final boolean b;
    public final String c;
    public final boolean d;

    public C7613tb1(long j, boolean z, String str, boolean z2) {
        this.a = j;
        this.b = z;
        this.c = str;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7613tb1)) {
            return false;
        }
        C7613tb1 c7613tb1 = (C7613tb1) obj;
        return this.a == c7613tb1.a && this.b == c7613tb1.b && TX2.b(this.c, c7613tb1.c) && this.d == c7613tb1.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC2628Zg2.i(AbstractC2628Zg2.h(Long.hashCode(this.a) * 31, 31, this.b), this.c, 31);
    }

    public final String toString() {
        return "Crash(atMs=" + this.a + ", inModels=" + this.b + ", thread=" + this.c + ", readable=" + this.d + ")";
    }
}
