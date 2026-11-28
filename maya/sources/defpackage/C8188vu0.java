package defpackage;

/* renamed from: vu0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8188vu0 extends AbstractC0395Du0 {
    public final String a;

    public C8188vu0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8188vu0) && TX2.b(this.a, ((C8188vu0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("AlreadyThere(location="), this.a, ")");
    }
}
