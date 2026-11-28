package defpackage;

/* renamed from: lI, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5536lI extends YZ2 {
    public final String b;
    public final boolean c;

    public C5536lI(String str, boolean z) {
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5536lI)) {
            return false;
        }
        C5536lI c5536lI = (C5536lI) obj;
        return TX2.b(this.b, c5536lI.b) && this.c == c5536lI.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("One(slug=");
        sb.append(this.b);
        sb.append(", exact=");
        return YK1.c(sb, this.c, ")");
    }
}
