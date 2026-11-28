package defpackage;

/* renamed from: Ql1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1711Ql1 {
    public final String a;

    public C1711Ql1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1711Ql1) && TX2.b(this.a, ((C1711Ql1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AT0.j(new StringBuilder("OpaqueKey(key="), this.a, ')');
    }
}
