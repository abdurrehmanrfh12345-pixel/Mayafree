package defpackage;

/* renamed from: cw1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3443cw1 {
    public final int a;
    public final long b;
    public final boolean c;

    public C3443cw1(int i, long j, boolean z) {
        this.a = i;
        this.b = j;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3443cw1)) {
            return false;
        }
        C3443cw1 c3443cw1 = (C3443cw1) obj;
        return this.a == c3443cw1.a && this.b == c3443cw1.b && this.c == c3443cw1.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + YK1.b(this.b, AbstractC8195vw.C(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlanSeen(kind=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "NONE" : "ENDED" : "HELD");
        sb.append(", untilMs=");
        sb.append(this.b);
        sb.append(", gift=");
        return YK1.c(sb, this.c, ")");
    }
}
