package defpackage;

/* renamed from: Cz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0313Cz2 {
    public final boolean a;
    public final boolean b;

    public C0313Cz2(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0313Cz2)) {
            return false;
        }
        C0313Cz2 c0313Cz2 = (C0313Cz2) obj;
        return this.a == c0313Cz2.a && this.b == c0313Cz2.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Report(wasOurs=");
        sb.append(this.a);
        sb.append(", stillOurs=");
        return YK1.c(sb, this.b, ")");
    }
}
