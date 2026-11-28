package defpackage;

/* loaded from: classes.dex */
public final class T32 {
    public final boolean a;
    public final ZZ2 b;
    public final long c;

    public T32(boolean z, ZZ2 zz2, long j) {
        this.a = z;
        this.b = zz2;
        this.c = j;
    }

    public static T32 a(T32 t32, boolean z, ZZ2 zz2, long j, int i) {
        if ((i & 1) != 0) {
            z = t32.a;
        }
        if ((i & 2) != 0) {
            zz2 = t32.b;
        }
        if ((i & 4) != 0) {
            j = t32.c;
        }
        t32.getClass();
        return new T32(z, zz2, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T32)) {
            return false;
        }
        T32 t32 = (T32) obj;
        return this.a == t32.a && TX2.b(this.b, t32.b) && this.c == t32.c;
    }

    public final int hashCode() {
        int hashCode = Boolean.hashCode(this.a) * 31;
        ZZ2 zz2 = this.b;
        return Long.hashCode(this.c) + ((hashCode + (zz2 == null ? 0 : zz2.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ui(rolling=");
        sb.append(this.a);
        sb.append(", error=");
        sb.append(this.b);
        sb.append(", errorAt=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}
