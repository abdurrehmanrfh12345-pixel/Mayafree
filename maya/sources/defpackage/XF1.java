package defpackage;

/* loaded from: classes.dex */
public final class XF1 extends AbstractC3086bV2 {
    public final String b;

    public XF1(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XF1) && TX2.b(this.b, ((XF1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Content(uri="), this.b, ")");
    }
}
