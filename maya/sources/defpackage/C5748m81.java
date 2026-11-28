package defpackage;

/* renamed from: m81, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5748m81 extends AbstractC5998n81 {
    public final String a;

    public C5748m81(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5748m81) && TX2.b(this.a, ((C5748m81) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Refused(reason="), this.a, ")");
    }
}
