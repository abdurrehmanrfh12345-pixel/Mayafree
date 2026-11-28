package defpackage;

/* renamed from: Ww0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2378Ww0 extends AbstractC2482Xw0 {
    public final String a;

    public C2378Ww0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2378Ww0) && TX2.b(this.a, ((C2378Ww0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Ok(key="), this.a, ")");
    }
}
