package defpackage;

/* renamed from: as0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2925as0 {
    public final String a;
    public final String b;

    public C2925as0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2925as0)) {
            return false;
        }
        C2925as0 c2925as0 = (C2925as0) obj;
        return TX2.b(this.a, c2925as0.a) && TX2.b(this.b, c2925as0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QueryKey(tag=");
        sb.append(this.a);
        sb.append(", text=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
