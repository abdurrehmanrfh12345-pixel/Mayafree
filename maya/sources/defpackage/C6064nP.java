package defpackage;

/* renamed from: nP, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6064nP extends E03 {
    public final String a;

    public C6064nP(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6064nP) && TX2.b(this.a, ((C6064nP) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Refused(reason="), this.a, ")");
    }
}
