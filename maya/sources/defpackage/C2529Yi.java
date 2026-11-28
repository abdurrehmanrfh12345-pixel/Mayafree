package defpackage;

/* renamed from: Yi, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2529Yi extends AbstractC2888aj {
    public final String a;
    public final String b;

    public C2529Yi(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2529Yi)) {
            return false;
        }
        C2529Yi c2529Yi = (C2529Yi) obj;
        return TX2.b(this.a, c2529Yi.a) && TX2.b(this.b, c2529Yi.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Supported(geminiMime=");
        sb.append(this.a);
        sb.append(", label=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
