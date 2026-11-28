package defpackage;

/* renamed from: Vy2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2284Vy2 {
    public final long a;
    public final boolean b;
    public final boolean c;

    public C2284Vy2(long j, boolean z, boolean z2) {
        this.a = j;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2284Vy2)) {
            return false;
        }
        C2284Vy2 c2284Vy2 = (C2284Vy2) obj;
        return this.a == c2284Vy2.a && this.b == c2284Vy2.b && this.c == c2284Vy2.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC2628Zg2.h(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "Verdict(waitingMs=" + this.a + ", log=" + this.b + ", speak=" + this.c + ")";
    }
}
