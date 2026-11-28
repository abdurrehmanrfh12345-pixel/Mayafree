package defpackage;

/* renamed from: vo1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8165vo1 extends AbstractC8320wQ2 {
    public final int a;

    public C8165vo1(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8165vo1) && this.a == ((C8165vo1) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.m(new StringBuilder("Limit(allowed="), this.a, ")");
    }
}
