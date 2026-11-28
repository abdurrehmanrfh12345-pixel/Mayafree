package defpackage;

/* renamed from: Mz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1352Mz2 {
    public final String a;
    public final String b;

    public C1352Mz2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1352Mz2)) {
            return false;
        }
        C1352Mz2 c1352Mz2 = (C1352Mz2) obj;
        return TX2.b(this.a, c1352Mz2.a) && TX2.b(this.b, c1352Mz2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Component(packageName=");
        sb.append(this.a);
        sb.append(", serviceName=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
