package defpackage;

/* loaded from: classes.dex */
public final class Z41 extends U03 {
    public final String b;

    public Z41(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Z41) && TX2.b(this.b, ((Z41) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Pinned(note="), this.b, ")");
    }
}
