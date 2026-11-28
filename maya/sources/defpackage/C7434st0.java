package defpackage;

/* renamed from: st0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7434st0 extends XU2 {
    public final String a;

    public C7434st0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7434st0) && TX2.b(this.a, ((C7434st0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Link(url="), this.a, ")");
    }
}
