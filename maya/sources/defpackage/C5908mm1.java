package defpackage;

/* renamed from: mm1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5908mm1 {
    public final String a;
    public final String b;

    public C5908mm1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5908mm1)) {
            return false;
        }
        C5908mm1 c5908mm1 = (C5908mm1) obj;
        return TX2.b(this.a, c5908mm1.a) && TX2.b(this.b, c5908mm1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FullText(label=");
        sb.append(this.a);
        sb.append(", asset=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
