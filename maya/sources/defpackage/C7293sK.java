package defpackage;

/* renamed from: sK, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7293sK {
    public final String a;
    public final String b;

    public C7293sK(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7293sK)) {
            return false;
        }
        C7293sK c7293sK = (C7293sK) obj;
        return TX2.b(this.a, c7293sK.a) && TX2.b(this.b, c7293sK.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Write(path=");
        sb.append(this.a);
        sb.append(", content=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
