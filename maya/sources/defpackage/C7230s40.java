package defpackage;

/* renamed from: s40, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7230s40 {
    public final String a;

    public C7230s40(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7230s40)) {
            return false;
        }
        return this.a.equals(((C7230s40) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}
