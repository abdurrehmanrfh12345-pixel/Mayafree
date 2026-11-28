package defpackage;

/* loaded from: classes.dex */
public final class TJ0 {
    public final String a;
    public final String b;

    public TJ0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TJ0)) {
            return false;
        }
        TJ0 tj0 = (TJ0) obj;
        return TX2.b(this.a, tj0.a) && TX2.b(this.b, tj0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FileShown(path=");
        sb.append(this.a);
        sb.append(", content=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
