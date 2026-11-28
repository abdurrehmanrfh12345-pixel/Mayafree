package defpackage;

/* renamed from: yu1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8939yu1 extends AbstractC0084Au1 {
    public final String e;

    public C8939yu1(String str) {
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8939yu1) && TX2.b(this.e, ((C8939yu1) obj).e);
    }

    public final int hashCode() {
        return this.e.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("OfPerson(name="), this.e, ")");
    }
}
