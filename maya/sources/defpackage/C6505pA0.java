package defpackage;

/* renamed from: pA0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6505pA0 {
    public final Object a;
    public final Object b;

    public C6505pA0(Number number, Object obj) {
        this.a = number;
        this.b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6505pA0)) {
            return false;
        }
        C6505pA0 c6505pA0 = (C6505pA0) obj;
        return TX2.b(this.a, c6505pA0.a) && TX2.b(this.b, c6505pA0.b);
    }

    public final int hashCode() {
        Object obj = this.a;
        int i = 0;
        int ordinal = (obj instanceof Enum ? ((Enum) obj).ordinal() : obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.b;
        if (obj2 instanceof Enum) {
            i = ((Enum) obj2).ordinal();
        } else if (obj2 != null) {
            i = obj2.hashCode();
        }
        return i + ordinal;
    }

    public final String toString() {
        return "JoinedKey(left=" + this.a + ", right=" + this.b + ')';
    }
}
