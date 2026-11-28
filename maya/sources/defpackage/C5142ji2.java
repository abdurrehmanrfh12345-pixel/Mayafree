package defpackage;

/* renamed from: ji2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5142ji2 extends AbstractC5643li2 {
    public final String a;

    public C5142ji2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5142ji2) && TX2.b(this.a, ((C5142ji2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Installing(uri="), this.a, ")");
    }
}
