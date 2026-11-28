package defpackage;

/* renamed from: jz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5210jz2 {
    public final C5461kz2 a;
    public final String b;

    public C5210jz2(C5461kz2 c5461kz2, String str) {
        this.a = c5461kz2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5210jz2)) {
            return false;
        }
        C5210jz2 c5210jz2 = (C5210jz2) obj;
        return TX2.b(this.a, c5210jz2.a) && TX2.b(this.b, c5210jz2.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "Rolled(state=" + this.a + ", summary=" + this.b + ")";
    }
}
