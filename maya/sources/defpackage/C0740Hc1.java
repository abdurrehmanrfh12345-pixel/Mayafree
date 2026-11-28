package defpackage;

/* renamed from: Hc1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0740Hc1 {
    public final String a;
    public final String b;

    public C0740Hc1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0740Hc1)) {
            return false;
        }
        C0740Hc1 c0740Hc1 = (C0740Hc1) obj;
        return TX2.b(this.a, c0740Hc1.a) && TX2.b(this.b, c0740Hc1.b);
    }

    public final int hashCode() {
        String str = this.a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MoveEnd(winner=");
        sb.append(this.a);
        sb.append(", reason=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
