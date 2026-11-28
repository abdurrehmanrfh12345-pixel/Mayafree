package defpackage;

/* renamed from: em1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3904em1 {
    public final String a;
    public final String b;

    public C3904em1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3904em1)) {
            return false;
        }
        C3904em1 c3904em1 = (C3904em1) obj;
        return TX2.b(this.a, c3904em1.a) && TX2.b(this.b, c3904em1.b);
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Event(audio=");
        sb.append(this.a);
        sb.append(", error=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
