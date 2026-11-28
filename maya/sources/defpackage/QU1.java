package defpackage;

/* loaded from: classes.dex */
public final class QU1 {
    public final String a;
    public final float b;
    public final boolean c;

    public QU1(String str, float f, boolean z) {
        this.a = str;
        this.b = f;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QU1)) {
            return false;
        }
        QU1 qu1 = (QU1) obj;
        return TX2.b(this.a, qu1.a) && Float.compare(this.b, qu1.b) == 0 && this.c == qu1.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC3830eU.g(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Text(text=");
        sb.append(this.a);
        sb.append(", weight=");
        sb.append(this.b);
        sb.append(", joins=");
        return YK1.c(sb, this.c, ")");
    }
}
