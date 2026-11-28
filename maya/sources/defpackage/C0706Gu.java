package defpackage;

/* renamed from: Gu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0706Gu {
    public final String a;
    public final String b;

    public C0706Gu(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0706Gu)) {
            return false;
        }
        C0706Gu c0706Gu = (C0706Gu) obj;
        return TX2.b(this.a, c0706Gu.a) && TX2.b(this.b, c0706Gu.b);
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Seen(state=");
        sb.append(this.a);
        sb.append(", number=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
