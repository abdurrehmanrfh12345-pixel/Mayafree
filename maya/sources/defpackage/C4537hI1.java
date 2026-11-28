package defpackage;

/* renamed from: hI1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4537hI1 extends AbstractC7098rX2 {
    public final String a;
    public final int b;

    public C4537hI1(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4537hI1)) {
            return false;
        }
        C4537hI1 c4537hI1 = (C4537hI1) obj;
        return TX2.b(this.a, c4537hI1.a) && this.b == c4537hI1.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rejected(word=");
        sb.append(this.a);
        sb.append(", http=");
        return AbstractC5894mj.m(sb, this.b, ")");
    }
}
