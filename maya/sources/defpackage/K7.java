package defpackage;

/* loaded from: classes.dex */
public final class K7 {
    public final boolean a;
    public final String b;

    public K7(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K7)) {
            return false;
        }
        K7 k7 = (K7) obj;
        return this.a == k7.a && TX2.b(this.b, k7.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TestResult(ok=");
        sb.append(this.a);
        sb.append(", detail=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
