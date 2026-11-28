package defpackage;

/* renamed from: iG1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4780iG1 {
    public final EnumC7197rw1 a;
    public final int b;
    public final String c;

    public C4780iG1(EnumC7197rw1 enumC7197rw1, int i, String str) {
        this.a = enumC7197rw1;
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4780iG1)) {
            return false;
        }
        C4780iG1 c4780iG1 = (C4780iG1) obj;
        return this.a == c4780iG1.a && this.b == c4780iG1.b && TX2.b(this.c, c4780iG1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC3637di0.i(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Step(platform=");
        sb.append(this.a);
        sb.append(", kind=");
        int i = this.b;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "CHECK" : "SHARE" : "CAPTION" : "NEXT" : "HAND_OVER");
        sb.append(", text=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
