package defpackage;

/* renamed from: fr1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4175fr1 {
    public final C6432os1 a;
    public final boolean b;

    public C4175fr1(C6432os1 c6432os1, boolean z) {
        this.a = c6432os1;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4175fr1)) {
            return false;
        }
        C4175fr1 c4175fr1 = (C4175fr1) obj;
        return TX2.b(this.a, c4175fr1.a) && this.b == c4175fr1.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Waited(row=");
        sb.append(this.a);
        sb.append(", reportEnd=");
        return YK1.c(sb, this.b, ")");
    }
}
