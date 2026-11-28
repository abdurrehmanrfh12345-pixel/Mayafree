package defpackage;

/* renamed from: Tz0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2078Tz0 {
    public final String a;
    public final String b;
    public final int c;

    public C2078Tz0(String str, int i, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2078Tz0)) {
            return false;
        }
        C2078Tz0 c2078Tz0 = (C2078Tz0) obj;
        return TX2.b(this.a, c2078Tz0.a) && TX2.b(this.b, c2078Tz0.b) && this.c == c2078Tz0.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JobBrief(id=");
        sb.append(this.a);
        sb.append(", state=");
        sb.append(this.b);
        sb.append(", steps=");
        return AbstractC5894mj.m(sb, this.c, ")");
    }
}
