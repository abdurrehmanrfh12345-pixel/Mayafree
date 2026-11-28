package defpackage;

/* loaded from: classes.dex */
public final class SE2 {
    public final String a;
    public final int b;

    public SE2(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SE2)) {
            return false;
        }
        SE2 se2 = (SE2) obj;
        return TX2.b(this.a, se2.a) && this.b == se2.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WorkGenerationalId(workSpecId=");
        sb.append(this.a);
        sb.append(", generation=");
        return AbstractC5894mj.l(sb, this.b, ')');
    }
}
