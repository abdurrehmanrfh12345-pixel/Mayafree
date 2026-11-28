package defpackage;

/* renamed from: me0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5875me0 {
    public final String a;
    public final String b;

    public C5875me0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5875me0)) {
            return false;
        }
        C5875me0 c5875me0 = (C5875me0) obj;
        return TX2.b(this.a, c5875me0.a) && TX2.b(this.b, c5875me0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ask(label=");
        sb.append(this.a);
        sb.append(", value=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
