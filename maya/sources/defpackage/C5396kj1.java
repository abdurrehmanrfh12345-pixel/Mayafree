package defpackage;

/* renamed from: kj1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5396kj1 {
    public final String a;
    public final boolean b;
    public final String c;
    public final boolean d;

    public C5396kj1(String str, String str2, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = str2;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5396kj1)) {
            return false;
        }
        C5396kj1 c5396kj1 = (C5396kj1) obj;
        return TX2.b(this.a, c5396kj1.a) && this.b == c5396kj1.b && TX2.b(this.c, c5396kj1.c) && this.d == c5396kj1.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC2628Zg2.i(AbstractC2628Zg2.h(this.a.hashCode() * 31, 31, this.b), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Who(userName=");
        sb.append(this.a);
        sb.append(", userFemale=");
        sb.append(this.b);
        sb.append(", assistantName=");
        sb.append(this.c);
        sb.append(", assistantFemale=");
        return YK1.c(sb, this.d, ")");
    }
}
