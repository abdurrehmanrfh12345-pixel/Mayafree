package defpackage;

/* renamed from: mJ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5790mJ {
    public final String a;
    public final ZH b;

    public C5790mJ(ZH zh, String str) {
        this.a = str;
        this.b = zh;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5790mJ)) {
            return false;
        }
        C5790mJ c5790mJ = (C5790mJ) obj;
        return TX2.b(this.a, c5790mJ.a) && this.b == c5790mJ.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Wrapped(text=" + this.a + ", kind=" + this.b + ")";
    }
}
