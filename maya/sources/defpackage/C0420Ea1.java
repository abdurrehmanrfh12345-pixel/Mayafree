package defpackage;

/* renamed from: Ea1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0420Ea1 extends AbstractC5543lJ2 {
    public final C5360ka1 c;

    public C0420Ea1(C5360ka1 c5360ka1) {
        this.c = c5360ka1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0420Ea1) && TX2.b(this.c, ((C0420Ea1) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "RecentlyDone(mission=" + this.c + ")";
    }
}
