package defpackage;

/* renamed from: zT, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9079zT {
    public final String a;
    public final int b;
    public final C7337sV c;

    public C9079zT(String str, int i, C7337sV c7337sV) {
        this.a = str;
        this.b = i;
        this.c = c7337sV;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9079zT)) {
            return false;
        }
        C9079zT c9079zT = (C9079zT) obj;
        return TX2.b(this.a, c9079zT.a) && this.b == c9079zT.b && TX2.b(this.c, c9079zT.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + YK1.b(0L, YK1.b(0L, IB0.d(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        return "Row(file=" + this.a + ", index=" + this.b + ", startMs=0, endMs=0, record=" + this.c + ")";
    }
}
