package defpackage;

/* loaded from: classes.dex */
public final class NZ1 implements OZ1 {
    public final String a;
    public final String b;

    public NZ1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NZ1)) {
            return false;
        }
        NZ1 nz1 = (NZ1) obj;
        return TX2.b(this.a, nz1.a) && TX2.b(this.b, nz1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Running(project=");
        sb.append(this.a);
        sb.append(", name=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
