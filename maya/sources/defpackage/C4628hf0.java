package defpackage;

/* renamed from: hf0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4628hf0 {
    public final String a;
    public final String b;
    public final NB1 c;
    public final long d;

    public C4628hf0(String str, String str2, NB1 nb1, long j) {
        this.a = str;
        this.b = str2;
        this.c = nb1;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4628hf0)) {
            return false;
        }
        C4628hf0 c4628hf0 = (C4628hf0) obj;
        return TX2.b(this.a, c4628hf0.a) && TX2.b(this.b, c4628hf0.b) && this.c == c4628hf0.c && this.d == c4628hf0.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ((this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Friend(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", status=");
        sb.append(this.c);
        sb.append(", lastSeenMs=");
        return AbstractC5894mj.h(this.d, ")", sb);
    }

    public /* synthetic */ C4628hf0(String str, String str2) {
        this(str, str2, NB1.R, 0L);
    }
}
