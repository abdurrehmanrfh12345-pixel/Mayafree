package defpackage;

/* renamed from: ua2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7860ua2 implements InterfaceC8360wa2 {
    public final String a;
    public final String b;
    public final boolean c;
    public final long d;

    public C7860ua2(String str, String str2, boolean z, long j) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7860ua2)) {
            return false;
        }
        C7860ua2 c7860ua2 = (C7860ua2) obj;
        return TX2.b(this.a, c7860ua2.a) && TX2.b(this.b, c7860ua2.b) && this.c == c7860ua2.c && this.d == c7860ua2.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC2628Zg2.h(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Signed(entitlement=");
        sb.append(this.a);
        sb.append(", tier=");
        sb.append(this.b);
        sb.append(", suspended=");
        sb.append(this.c);
        sb.append(", atMs=");
        return AbstractC5894mj.h(this.d, ")", sb);
    }
}
