package defpackage;

/* loaded from: classes.dex */
public final class X5 extends AbstractC2983b6 {
    public final EnumC2732a6 a;

    public X5(EnumC2732a6 enumC2732a6) {
        this.a = enumC2732a6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof X5) && this.a == ((X5) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NotReady(why=" + this.a + ")";
    }
}
