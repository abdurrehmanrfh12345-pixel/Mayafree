package defpackage;

/* renamed from: Oy0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1554Oy0 {
    public final float a;
    public final String b;
    public final String c;
    public final String d;

    public C1554Oy0(float f, String str, String str2, String str3) {
        this.a = f;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1554Oy0)) {
            return false;
        }
        C1554Oy0 c1554Oy0 = (C1554Oy0) obj;
        return Float.compare(this.a, c1554Oy0.a) == 0 && TX2.b(this.b, c1554Oy0.b) && TX2.b(this.c, c1554Oy0.c) && TX2.b(this.d, c1554Oy0.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.i(Float.hashCode(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Candidate(score=");
        sb.append(this.a);
        sb.append(", category=");
        sb.append(this.b);
        sb.append(", reason=");
        sb.append(this.c);
        sb.append(", utterance=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}
