package defpackage;

/* renamed from: nb2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6115nb2 {
    public final boolean a;
    public final String b;
    public final String c;

    public C6115nb2(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6115nb2)) {
            return false;
        }
        C6115nb2 c6115nb2 = (C6115nb2) obj;
        return this.a == c6115nb2.a && TX2.b(this.b, c6115nb2.b) && TX2.b(this.c, c6115nb2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(Boolean.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TestResult(ok=");
        sb.append(this.a);
        sb.append(", model=");
        sb.append(this.b);
        sb.append(", detail=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
