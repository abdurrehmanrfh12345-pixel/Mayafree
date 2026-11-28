package defpackage;

/* renamed from: dy2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3702dy2 {
    public final String a;
    public final String b;
    public final boolean c;

    public C3702dy2(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3702dy2)) {
            return false;
        }
        C3702dy2 c3702dy2 = (C3702dy2) obj;
        return TX2.b(this.a, c3702dy2.a) && TX2.b(this.b, c3702dy2.b) && this.c == c3702dy2.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VoiceOption(id=");
        sb.append(this.a);
        sb.append(", characteristic=");
        sb.append(this.b);
        sb.append(", feminine=");
        return YK1.c(sb, this.c, ")");
    }
}
