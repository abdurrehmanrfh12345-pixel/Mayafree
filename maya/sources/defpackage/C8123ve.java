package defpackage;

/* renamed from: ve, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8123ve implements InterfaceC8873ye {
    public final String a;

    public C8123ve(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8123ve) && TX2.b(this.a, ((C8123ve) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("NotAuthorised(detail="), this.a, ")");
    }
}
