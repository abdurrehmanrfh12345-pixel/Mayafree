package defpackage;

import java.io.File;

/* renamed from: yT, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8829yT {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final File f;
    public final String g;

    public C8829yT(int i, int i2, int i3, int i4, int i5, File file, String str) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = file;
        this.g = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8829yT)) {
            return false;
        }
        C8829yT c8829yT = (C8829yT) obj;
        return this.a == c8829yT.a && this.b == c8829yT.b && this.c == c8829yT.c && this.d == c8829yT.d && this.e == c8829yT.e && TX2.b(this.f, c8829yT.f) && TX2.b(this.g, c8829yT.g);
    }

    public final int hashCode() {
        int d = IB0.d(this.e, IB0.d(this.d, IB0.d(this.c, IB0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31);
        File file = this.f;
        int hashCode = (d + (file == null ? 0 : file.hashCode())) * 31;
        String str = this.g;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Result(files=");
        sb.append(this.a);
        sb.append(", segments=");
        sb.append(this.b);
        sb.append(", forwarded=");
        sb.append(this.c);
        sb.append(", abstained=");
        sb.append(this.d);
        sb.append(", suppressed=");
        sb.append(this.e);
        sb.append(", csv=");
        sb.append(this.f);
        sb.append(", error=");
        return AbstractC6454oy.g(sb, this.g, ")");
    }
}
