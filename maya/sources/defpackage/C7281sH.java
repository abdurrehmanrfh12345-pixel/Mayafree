package defpackage;

/* renamed from: sH, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7281sH implements InterfaceC7781uH {
    public final String a;

    public C7281sH(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7281sH) && TX2.b(this.a, ((C7281sH) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Done(summary="), this.a, ")");
    }
}
