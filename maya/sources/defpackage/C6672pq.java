package defpackage;

/* renamed from: pq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6672pq extends AbstractC7171rq {
    public final String a;
    public final String b;

    public C6672pq(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6672pq)) {
            return false;
        }
        C6672pq c6672pq = (C6672pq) obj;
        return TX2.b(this.a, c6672pq.a) && TX2.b(this.b, c6672pq.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shape(kind=");
        sb.append(this.a);
        sb.append(", label=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
