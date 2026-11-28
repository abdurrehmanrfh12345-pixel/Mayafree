package defpackage;

/* renamed from: jx1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5201jx1 extends AbstractC5952mx1 {
    public final String a;

    public C5201jx1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5201jx1) && TX2.b(this.a, ((C5201jx1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Refused(error="), this.a, ")");
    }
}
