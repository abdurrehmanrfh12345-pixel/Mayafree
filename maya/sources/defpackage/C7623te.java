package defpackage;

/* renamed from: te, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7623te implements InterfaceC8873ye {
    public final String a;
    public final boolean b;

    public C7623te(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7623te)) {
            return false;
        }
        C7623te c7623te = (C7623te) obj;
        return TX2.b(this.a, c7623te.a) && this.b == c7623te.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BadKey(detail=");
        sb.append(this.a);
        sb.append(", local=");
        return YK1.c(sb, this.b, ")");
    }
}
