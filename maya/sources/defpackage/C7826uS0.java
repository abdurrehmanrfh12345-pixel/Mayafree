package defpackage;

/* renamed from: uS0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7826uS0 extends AbstractC8966z03 {
    public final String b;

    public C7826uS0(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7826uS0) && TX2.b(this.b, ((C7826uS0) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("RoomStarted(room="), this.b, ")");
    }
}
