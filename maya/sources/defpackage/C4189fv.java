package defpackage;

/* renamed from: fv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4189fv extends AbstractC3599dY2 {
    public final String a;

    public C4189fv(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4189fv) && TX2.b(this.a, ((C4189fv) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Hangup(reason="), this.a, ")");
    }
}
