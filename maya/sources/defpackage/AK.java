package defpackage;

/* loaded from: classes.dex */
public final class AK extends BK {
    public final FI a;
    public final boolean b;

    public AK(FI fi, boolean z) {
        this.a = fi;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AK)) {
            return false;
        }
        AK ak = (AK) obj;
        return TX2.b(this.a, ak.a) && this.b == ak.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("One(project=");
        sb.append(this.a);
        sb.append(", exact=");
        return YK1.c(sb, this.b, ")");
    }
}
