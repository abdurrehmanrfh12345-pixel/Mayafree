package defpackage;

/* renamed from: oq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6422oq extends AbstractC7171rq {
    public final String a;
    public final String b;
    public final String c;

    public C6422oq(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6422oq)) {
            return false;
        }
        C6422oq c6422oq = (C6422oq) obj;
        return TX2.b(this.a, c6422oq.a) && TX2.b(this.b, c6422oq.b) && TX2.b(this.c, c6422oq.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Image(prompt=");
        sb.append(this.a);
        sb.append(", key=");
        sb.append(this.b);
        sb.append(", caption=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
