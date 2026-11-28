package defpackage;

/* renamed from: rt0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7184rt0 extends XU2 {
    public final String a;

    public C7184rt0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7184rt0) && TX2.b(this.a, ((C7184rt0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Image(b64="), this.a, ")");
    }
}
