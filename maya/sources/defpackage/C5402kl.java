package defpackage;

/* renamed from: kl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5402kl {
    public final C8651xl a;
    public final int b;

    public C5402kl(C8651xl c8651xl, int i) {
        if (c8651xl == null) {
            throw new NullPointerException("Null packet");
        }
        this.a = c8651xl;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C5402kl)) {
            return false;
        }
        C5402kl c5402kl = (C5402kl) obj;
        return this.a.equals(c5402kl.a) && this.b == c5402kl.b;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("In{packet=");
        sb.append(this.a);
        sb.append(", jpegQuality=");
        return AbstractC5894mj.m(sb, this.b, "}");
    }
}
