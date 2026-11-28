package defpackage;

/* loaded from: classes.dex */
public final class Y41 extends U03 {
    public final String b;

    public Y41(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Y41) && TX2.b(this.b, ((Y41) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("OtherTool(tool="), this.b, ")");
    }
}
