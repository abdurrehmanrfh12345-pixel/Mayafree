package defpackage;

/* renamed from: Mk1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1291Mk1 {
    public final String a;
    public final String b;

    public C1291Mk1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1291Mk1)) {
            return false;
        }
        C1291Mk1 c1291Mk1 = (C1291Mk1) obj;
        return TX2.b(this.a, c1291Mk1.a) && TX2.b(this.b, c1291Mk1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Segment(mood=");
        sb.append(this.a);
        sb.append(", text=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
