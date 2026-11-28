package defpackage;

/* renamed from: Hu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0810Hu extends XX2 {
    public final C0706Gu a;

    public C0810Hu(C0706Gu c0706Gu) {
        this.a = c0706Gu;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0810Hu) && TX2.b(this.a, ((C0810Hu) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Drop(seen=" + this.a + ")";
    }
}
