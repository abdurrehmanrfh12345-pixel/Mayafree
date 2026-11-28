package defpackage;

/* renamed from: nG1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6030nG1 extends AbstractC6530pG1 {
    public final String a;
    public final String b;

    public C6030nG1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6030nG1)) {
            return false;
        }
        C6030nG1 c6030nG1 = (C6030nG1) obj;
        return TX2.b(this.a, c6030nG1.a) && TX2.b(this.b, c6030nG1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("No(message=");
        sb.append(this.a);
        sb.append(", reason=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
