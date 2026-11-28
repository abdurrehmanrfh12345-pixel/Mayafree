package defpackage;

/* loaded from: classes2.dex */
public final class SL {
    public final Object a;
    public final InterfaceC0543Ff0 b;

    public SL(Object obj, InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.a = obj;
        this.b = interfaceC0543Ff0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SL)) {
            return false;
        }
        SL sl = (SL) obj;
        return TX2.b(this.a, sl.a) && TX2.b(this.b, sl.b);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "CompletedWithCancellation(result=" + this.a + ", onCancellation=" + this.b + ')';
    }
}
