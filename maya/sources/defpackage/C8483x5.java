package defpackage;

/* renamed from: x5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8483x5 {
    public final String a;
    public final String b;

    public C8483x5(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8483x5)) {
            return false;
        }
        C8483x5 c8483x5 = (C8483x5) obj;
        return TX2.b(this.a, c8483x5.a) && TX2.b(this.b, c8483x5.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Observation(elements=");
        sb.append(this.a);
        sb.append(", foregroundPackage=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
