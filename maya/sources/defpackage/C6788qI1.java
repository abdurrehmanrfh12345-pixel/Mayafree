package defpackage;

/* renamed from: qI1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6788qI1 extends AI1 {
    public final String a;

    public C6788qI1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6788qI1) && TX2.b(this.a, ((C6788qI1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Failed(detail="), this.a, ")");
    }
}
