package defpackage;

/* loaded from: classes.dex */
public final class B40 implements D40 {
    public final Object a;

    public B40(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof B40) && TX2.b(this.a, ((B40) obj).a);
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "Done(value=" + this.a + ")";
    }
}
