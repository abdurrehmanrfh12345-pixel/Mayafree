package defpackage;

/* renamed from: Qu0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1746Qu0 {
    public final String a;
    public final String b;
    public final C6216o02 c;
    public final long d;

    public C1746Qu0(String str, String str2, C6216o02 c6216o02) {
        long currentTimeMillis = System.currentTimeMillis();
        this.a = str;
        this.b = str2;
        this.c = c6216o02;
        this.d = currentTimeMillis;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1746Qu0)) {
            return false;
        }
        C1746Qu0 c1746Qu0 = (C1746Qu0) obj;
        return TX2.b(this.a, c1746Qu0.a) && TX2.b(this.b, c1746Qu0.b) && TX2.b(this.c, c1746Qu0.c) && this.d == c1746Qu0.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ((this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Made(location=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", size=");
        sb.append(this.c);
        sb.append(", at=");
        return AbstractC5894mj.h(this.d, ")", sb);
    }
}
