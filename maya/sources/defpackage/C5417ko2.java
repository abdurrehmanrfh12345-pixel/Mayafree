package defpackage;

import java.io.File;

/* renamed from: ko2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5417ko2 {
    public final File a;
    public final int b;
    public final String c;

    public C5417ko2(File file, int i, String str) {
        this.a = file;
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5417ko2)) {
            return false;
        }
        C5417ko2 c5417ko2 = (C5417ko2) obj;
        return TX2.b(this.a, c5417ko2.a) && this.b == c5417ko2.b && TX2.b(this.c, c5417ko2.c);
    }

    public final int hashCode() {
        File file = this.a;
        int d = IB0.d(this.b, (file == null ? 0 : file.hashCode()) * 31, 31);
        String str = this.c;
        return d + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Export(file=");
        sb.append(this.a);
        sb.append(", rows=");
        sb.append(this.b);
        sb.append(", error=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
