package defpackage;

/* renamed from: xq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8671xq {
    public final String a;
    public final String b;

    public C8671xq(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8671xq)) {
            return false;
        }
        C8671xq c8671xq = (C8671xq) obj;
        return TX2.b(this.a, c8671xq.a) && TX2.b(this.b, c8671xq.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Job(key=");
        sb.append(this.a);
        sb.append(", prompt=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
