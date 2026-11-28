package defpackage;

/* renamed from: nq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6172nq extends AbstractC7171rq {
    public final String a;
    public final boolean b;

    public C6172nq(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6172nq)) {
            return false;
        }
        C6172nq c6172nq = (C6172nq) obj;
        return TX2.b(this.a, c6172nq.a) && this.b == c6172nq.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Heading(text=");
        sb.append(this.a);
        sb.append(", big=");
        return YK1.c(sb, this.b, ")");
    }
}
