package defpackage;

/* loaded from: classes.dex */
public final class M81 {
    public final String a = "PrimaryNotEditable";

    public final boolean equals(Object obj) {
        if (obj instanceof M81) {
            return TX2.b(this.a, ((M81) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a;
    }
}
