package defpackage;

/* renamed from: fl1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4151fl1 implements InterfaceC4653hl1 {
    public final String a;

    public C4151fl1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4151fl1) && TX2.b(this.a, ((C4151fl1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Unreadable(detail="), this.a, ")");
    }
}
