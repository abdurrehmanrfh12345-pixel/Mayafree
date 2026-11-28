package defpackage;

/* loaded from: classes.dex */
public final class AZ1 implements BZ1 {
    public final String a;

    public AZ1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AZ1) && TX2.b(this.a, ((AZ1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Refused(words="), this.a, ")");
    }
}
