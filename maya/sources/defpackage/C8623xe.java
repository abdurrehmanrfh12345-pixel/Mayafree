package defpackage;

/* renamed from: xe, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8623xe implements InterfaceC8873ye {
    public final int a;
    public final String b;

    public C8623xe(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8623xe)) {
            return false;
        }
        C8623xe c8623xe = (C8623xe) obj;
        return this.a == c8623xe.a && TX2.b(this.b, c8623xe.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Other(code=");
        sb.append(this.a);
        sb.append(", detail=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
