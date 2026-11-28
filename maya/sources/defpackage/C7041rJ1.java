package defpackage;

/* renamed from: rJ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7041rJ1 {
    public final String a;
    public final String b;
    public final boolean c;
    public final long d;

    public C7041rJ1(String str, String str2, boolean z, long j) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7041rJ1)) {
            return false;
        }
        C7041rJ1 c7041rJ1 = (C7041rJ1) obj;
        return TX2.b(this.a, c7041rJ1.a) && TX2.b(this.b, c7041rJ1.b) && this.c == c7041rJ1.c && this.d == c7041rJ1.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC2628Zg2.h(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chat(title=");
        sb.append(this.a);
        sb.append(", chat=");
        sb.append(this.b);
        sb.append(", isGroup=");
        sb.append(this.c);
        sb.append(", postTime=");
        return AbstractC5894mj.h(this.d, ")", sb);
    }
}
