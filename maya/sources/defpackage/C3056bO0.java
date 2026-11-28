package defpackage;

/* renamed from: bO0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3056bO0 {
    public final int a;
    public final String b;
    public final boolean c;

    public C3056bO0(String str, int i, boolean z) {
        this.a = i;
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3056bO0)) {
            return false;
        }
        C3056bO0 c3056bO0 = (C3056bO0) obj;
        return this.a == c3056bO0.a && TX2.b(this.b, c3056bO0.b) && this.c == c3056bO0.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC2628Zg2.i(AbstractC8195vw.C(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Result(kind=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "ENDED" : "ABORTED" : "LOST" : "WON");
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(", fromRules=");
        return YK1.c(sb, this.c, ")");
    }
}
