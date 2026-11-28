package defpackage;

/* renamed from: iy0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4953iy0 extends AbstractC6455oy0 {
    public final String a;

    public C4953iy0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4953iy0) && TX2.b(this.a, ((C4953iy0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Installed(label="), this.a, ")");
    }
}
