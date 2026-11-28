package defpackage;

/* renamed from: fW0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4090fW0 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public C4090fW0(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4090fW0)) {
            return false;
        }
        C4090fW0 c4090fW0 = (C4090fW0) obj;
        return TX2.b(this.a, c4090fW0.a) && this.b == c4090fW0.b && this.c == c4090fW0.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC2628Zg2.h(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DelegatedChat(name=");
        sb.append(this.a);
        sb.append(", business=");
        sb.append(this.b);
        sb.append(", isGroup=");
        return YK1.c(sb, this.c, ")");
    }
}
