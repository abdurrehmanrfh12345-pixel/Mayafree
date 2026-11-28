package defpackage;

/* renamed from: eu2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3937eu2 extends AbstractC4690hu2 {
    public final String a;
    public final String b;

    public C3937eu2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3937eu2)) {
            return false;
        }
        C3937eu2 c3937eu2 = (C3937eu2) obj;
        return TX2.b(this.a, c3937eu2.a) && TX2.b(this.b, c3937eu2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Invalid(error=");
        sb.append(this.a);
        sb.append(", message=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
