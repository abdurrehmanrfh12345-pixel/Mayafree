package defpackage;

/* renamed from: mK0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5795mK0 extends AbstractC6545pK0 {
    public final String a;
    public final boolean b;
    public final int c;

    public C5795mK0(String str, int i, boolean z) {
        this.a = str;
        this.b = z;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5795mK0)) {
            return false;
        }
        C5795mK0 c5795mK0 = (C5795mK0) obj;
        return TX2.b(this.a, c5795mK0.a) && this.b == c5795mK0.b && this.c == c5795mK0.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC2628Zg2.h(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Done(text=");
        sb.append(this.a);
        sb.append(", truncated=");
        sb.append(this.b);
        sb.append(", promptTokens=");
        return AbstractC5894mj.m(sb, this.c, ")");
    }
}
