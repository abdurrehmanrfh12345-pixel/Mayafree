package defpackage;

/* renamed from: gB2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4259gB2 extends AbstractC5833mT2 {
    public final String a;
    public final boolean b;

    public C4259gB2(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4259gB2)) {
            return false;
        }
        C4259gB2 c4259gB2 = (C4259gB2) obj;
        return TX2.b(this.a, c4259gB2.a) && this.b == c4259gB2.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Url(url=");
        sb.append(this.a);
        sb.append(", searched=");
        return YK1.c(sb, this.b, ")");
    }
}
