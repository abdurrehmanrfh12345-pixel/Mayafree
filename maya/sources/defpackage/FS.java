package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class FS {
    public final long a;
    public final String b;
    public final List c;

    public FS(long j, String str, List list) {
        this.a = j;
        this.b = str;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FS)) {
            return false;
        }
        FS fs = (FS) obj;
        return this.a == fs.a && TX2.b(this.b, fs.b) && TX2.b(this.c, fs.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Conversation(id=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", lines=");
        return AbstractC5894mj.o(sb, this.c, ")");
    }
}
