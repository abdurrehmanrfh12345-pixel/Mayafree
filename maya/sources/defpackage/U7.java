package defpackage;

/* loaded from: classes.dex */
public final class U7 extends AbstractC5078jS2 {
    public final W7 a;

    public U7(W7 w7) {
        this.a = w7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof U7) && TX2.b(this.a, ((U7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ok(rules=" + this.a + ")";
    }
}
