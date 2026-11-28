package defpackage;

/* loaded from: classes.dex */
public final class Y90 {
    public final String a;
    public final int b;
    public final boolean c;

    public Y90(String str, int i, boolean z) {
        this.a = str;
        this.b = i;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y90)) {
            return false;
        }
        Y90 y90 = (Y90) obj;
        return TX2.b(this.a, y90.a) && this.b == y90.b && this.c == y90.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + IB0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HistoryPick(title=");
        sb.append(this.a);
        sb.append(", plays=");
        sb.append(this.b);
        sb.append(", mostPlayed=");
        return YK1.c(sb, this.c, ")");
    }
}
