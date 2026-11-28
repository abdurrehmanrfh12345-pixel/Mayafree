package defpackage;

/* renamed from: rp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7167rp implements InterfaceC7417sp {
    public final C5839mV0 a;
    public final C5589lV0 b;
    public final String c;

    public C7167rp(C5839mV0 c5839mV0, C5589lV0 c5589lV0, String str) {
        this.a = c5839mV0;
        this.b = c5589lV0;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7167rp)) {
            return false;
        }
        C7167rp c7167rp = (C7167rp) obj;
        return TX2.b(this.a, c7167rp.a) && TX2.b(this.b, c7167rp.b) && TX2.b(this.c, c7167rp.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        C5589lV0 c5589lV0 = this.b;
        return this.c.hashCode() + ((hashCode + (c5589lV0 == null ? 0 : c5589lV0.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ok(state=");
        sb.append(this.a);
        sb.append(", info=");
        sb.append(this.b);
        sb.append(", accessKey=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
