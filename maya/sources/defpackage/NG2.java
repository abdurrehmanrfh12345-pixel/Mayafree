package defpackage;

/* loaded from: classes.dex */
public final class NG2 {
    public final String a;
    public final String b;

    public NG2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NG2)) {
            return false;
        }
        NG2 ng2 = (NG2) obj;
        return TX2.b(this.a, ng2.a) && TX2.b(this.b, ng2.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Video(id=");
        sb.append(this.a);
        sb.append(", title=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
