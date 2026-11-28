package defpackage;

import java.io.File;

/* renamed from: un1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7911un1 extends UP2 {
    public final File d;
    public final long e;
    public final int f;

    public C7911un1(File file, long j, int i) {
        this.d = file;
        this.e = j;
        this.f = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7911un1)) {
            return false;
        }
        C7911un1 c7911un1 = (C7911un1) obj;
        return TX2.b(this.d, c7911un1.d) && this.e == c7911un1.e && this.f == c7911un1.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + YK1.b(this.e, this.d.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ok(file=");
        sb.append(this.d);
        sb.append(", durationMs=");
        sb.append(this.e);
        sb.append(", packets=");
        return AbstractC5894mj.m(sb, this.f, ")");
    }
}
