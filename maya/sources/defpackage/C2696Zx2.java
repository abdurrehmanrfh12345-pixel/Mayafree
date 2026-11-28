package defpackage;

/* renamed from: Zx2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2696Zx2 extends AbstractC2951ay2 {
    public final String a;
    public final String b;

    public C2696Zx2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2696Zx2)) {
            return false;
        }
        C2696Zx2 c2696Zx2 = (C2696Zx2) obj;
        return TX2.b(this.a, c2696Zx2.a) && TX2.b(this.b, c2696Zx2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Sent(chat=");
        sb.append(this.a);
        sb.append(", language=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
