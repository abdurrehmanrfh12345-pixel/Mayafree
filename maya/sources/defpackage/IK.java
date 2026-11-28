package defpackage;

/* loaded from: classes.dex */
public final class IK {
    public final FI a;
    public final CI b;
    public final boolean c;

    public IK(FI fi, CI ci, boolean z) {
        this.a = fi;
        this.b = ci;
        this.c = z;
    }

    public final String a() {
        CI ci = this.b;
        return ci.c() + "/" + ci.b.size();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IK)) {
            return false;
        }
        IK ik = (IK) obj;
        return TX2.b(this.a, ik.a) && TX2.b(this.b, ik.b) && this.c == ik.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Unfinished(project=");
        sb.append(this.a);
        sb.append(", plan=");
        sb.append(this.b);
        sb.append(", interrupted=");
        return YK1.c(sb, this.c, ")");
    }
}
