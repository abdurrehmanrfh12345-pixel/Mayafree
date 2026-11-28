package defpackage;

/* renamed from: hn0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4660hn0 extends VT2 {
    public final String b;
    public final boolean c;

    public C4660hn0(String str, boolean z) {
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4660hn0)) {
            return false;
        }
        C4660hn0 c4660hn0 = (C4660hn0) obj;
        return TX2.b(this.b, c4660hn0.b) && this.c == c4660hn0.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "Tool(name=" + this.b + ", byMaya=" + this.c + ")";
    }
}
