package defpackage;

/* renamed from: rK, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7043rK {
    public final String a;
    public final int b;
    public final int c;

    public C7043rK(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7043rK)) {
            return false;
        }
        C7043rK c7043rK = (C7043rK) obj;
        return TX2.b(this.a, c7043rK.a) && this.b == c7043rK.b && this.c == c7043rK.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + IB0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Read(path=");
        sb.append(this.a);
        sb.append(", from=");
        sb.append(this.b);
        sb.append(", to=");
        return AbstractC5894mj.m(sb, this.c, ")");
    }
}
