package defpackage;

/* renamed from: fp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4165fp implements InterfaceC4667hp {
    public final String a;

    public C4165fp(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4165fp) && TX2.b(this.a, ((C4165fp) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Key(accessKey="), this.a, ")");
    }
}
