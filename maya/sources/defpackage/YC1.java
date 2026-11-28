package defpackage;

/* loaded from: classes.dex */
public final class YC1 extends PT2 {
    public final UC1 b;
    public final boolean c;

    public YC1(UC1 uc1, boolean z) {
        this.b = uc1;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YC1)) {
            return false;
        }
        YC1 yc1 = (YC1) obj;
        return TX2.b(this.b, yc1.b) && this.c == yc1.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (this.b.a.hashCode() * 31);
    }

    public final String toString() {
        return "Set(card=" + this.b + ", changed=" + this.c + ")";
    }
}
