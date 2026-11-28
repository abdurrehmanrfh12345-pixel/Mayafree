package defpackage;

/* renamed from: p71, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6494p71 {
    public final String a;
    public final T71 b;
    public final String c;

    public C6494p71(String str, T71 t71, String str2) {
        this.a = str;
        this.b = t71;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6494p71)) {
            return false;
        }
        C6494p71 c6494p71 = (C6494p71) obj;
        return TX2.b(this.a, c6494p71.a) && this.b == c6494p71.b && TX2.b(this.c, c6494p71.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("It(sid=");
        sb.append(this.a);
        sb.append(", kind=");
        sb.append(this.b);
        sb.append(", text=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
