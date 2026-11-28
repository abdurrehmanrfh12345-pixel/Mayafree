package defpackage;

/* renamed from: ow1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6448ow1 extends AbstractC8828yS2 {
    public final EnumC5044jK0 a;
    public final AbstractC6829qS2 b;
    public final String c;

    public C6448ow1(EnumC5044jK0 enumC5044jK0, AbstractC6829qS2 abstractC6829qS2, String str) {
        this.a = enumC5044jK0;
        this.b = abstractC6829qS2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6448ow1)) {
            return false;
        }
        C6448ow1 c6448ow1 = (C6448ow1) obj;
        return this.a == c6448ow1.a && TX2.b(this.b, c6448ow1.b) && TX2.b(this.c, c6448ow1.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        AbstractC6829qS2 abstractC6829qS2 = this.b;
        return this.c.hashCode() + ((hashCode + (abstractC6829qS2 == null ? 0 : abstractC6829qS2.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Stop(fault=");
        sb.append(this.a);
        sb.append(", outcome=");
        sb.append(this.b);
        sb.append(", word=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
