package defpackage;

/* renamed from: Jm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0986Jm implements InterfaceC1090Km {
    public final String a;
    public final int b;

    public C0986Jm(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0986Jm)) {
            return false;
        }
        C0986Jm c0986Jm = (C0986Jm) obj;
        return TX2.b(this.a, c0986Jm.a) && this.b == c0986Jm.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Failed(reason=");
        sb.append(this.a);
        sb.append(", installed=");
        return AbstractC5894mj.m(sb, this.b, ")");
    }
}
