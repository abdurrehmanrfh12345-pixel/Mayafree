package defpackage;

/* renamed from: id0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4871id0 implements InterfaceC5371kd0 {
    public final C4369gd0 a;

    public C4871id0(C4369gd0 c4369gd0) {
        this.a = c4369gd0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4871id0) && TX2.b(this.a, ((C4871id0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "One(folder=" + this.a + ")";
    }
}
