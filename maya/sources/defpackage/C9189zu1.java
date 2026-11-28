package defpackage;

/* renamed from: zu1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9189zu1 extends AbstractC0084Au1 {
    public final String e;

    public C9189zu1(String str) {
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9189zu1) && TX2.b(this.e, ((C9189zu1) obj).e);
    }

    public final int hashCode() {
        return this.e.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("TermuxOnly(path="), this.e, ")");
    }
}
