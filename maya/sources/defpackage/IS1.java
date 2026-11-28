package defpackage;

/* loaded from: classes.dex */
public final class IS1 {
    public final String a;
    public final long b;

    public IS1(long j, String str) {
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IS1)) {
            return false;
        }
        IS1 is1 = (IS1) obj;
        return TX2.b(this.a, is1.a) && this.b == is1.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Spoken(line=");
        sb.append(this.a);
        sb.append(", at=");
        return AbstractC5894mj.h(this.b, ")", sb);
    }
}
