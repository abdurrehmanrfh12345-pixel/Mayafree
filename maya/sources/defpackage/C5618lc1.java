package defpackage;

/* renamed from: lc1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5618lc1 extends AbstractC6118nc1 {
    public final String a;
    public final boolean b;

    public C5618lc1(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5618lc1)) {
            return false;
        }
        C5618lc1 c5618lc1 = (C5618lc1) obj;
        return TX2.b(this.a, c5618lc1.a) && this.b == c5618lc1.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Done(said=");
        sb.append(this.a);
        sb.append(", whole=");
        return YK1.c(sb, this.b, ")");
    }
}
