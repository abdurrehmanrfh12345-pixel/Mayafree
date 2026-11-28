package defpackage;

/* renamed from: iI, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4786iI {
    public final String a;
    public final String b;

    public C4786iI(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4786iI)) {
            return false;
        }
        C4786iI c4786iI = (C4786iI) obj;
        return TX2.b(this.a, c4786iI.a) && TX2.b(this.b, c4786iI.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Candidate(slug=");
        sb.append(this.a);
        sb.append(", name=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
