package defpackage;

/* renamed from: Ey1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0516Ey1 extends MS2 {
    public final C4628hf0 b;

    public C0516Ey1(C4628hf0 c4628hf0) {
        this.b = c4628hf0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0516Ey1) && TX2.b(this.b, ((C0516Ey1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "FriendAdded(friend=" + this.b + ")";
    }
}
