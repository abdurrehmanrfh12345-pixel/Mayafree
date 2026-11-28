package defpackage;

/* renamed from: Em2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0469Em2 {
    public final String a;
    public final String b;

    public /* synthetic */ C0469Em2(String str) {
        this(str, "error");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0469Em2)) {
            return false;
        }
        C0469Em2 c0469Em2 = (C0469Em2) obj;
        return TX2.b(this.a, c0469Em2.a) && TX2.b(this.b, c0469Em2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refusal(message=");
        sb.append(this.a);
        sb.append(", reason=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }

    public C0469Em2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
