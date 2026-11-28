package defpackage;

/* renamed from: g32, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4227g32 extends AbstractC4478h32 {
    public final String a;

    public C4227g32(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4227g32) && TX2.b(this.a, ((C4227g32) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Ok(messageId="), this.a, ")");
    }
}
