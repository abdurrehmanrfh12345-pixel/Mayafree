package defpackage;

/* renamed from: vu1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8189vu1 extends AbstractC0084Au1 {
    public final String e;

    public C8189vu1(String str) {
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8189vu1) && TX2.b(this.e, ((C8189vu1) obj).e);
    }

    public final int hashCode() {
        return this.e.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("AtPath(path="), this.e, ")");
    }
}
