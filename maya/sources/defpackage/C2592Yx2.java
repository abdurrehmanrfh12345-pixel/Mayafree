package defpackage;

/* renamed from: Yx2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2592Yx2 extends AbstractC2951ay2 {
    public final String a;
    public final String b;

    public C2592Yx2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2592Yx2)) {
            return false;
        }
        C2592Yx2 c2592Yx2 = (C2592Yx2) obj;
        return TX2.b(this.a, c2592Yx2.a) && TX2.b(this.b, c2592Yx2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refused(message=");
        sb.append(this.a);
        sb.append(", reason=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
