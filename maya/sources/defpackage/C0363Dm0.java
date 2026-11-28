package defpackage;

/* renamed from: Dm0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0363Dm0 {
    public final int a = 0;

    public final boolean equals(Object obj) {
        if (obj instanceof C0363Dm0) {
            return this.a == ((C0363Dm0) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        int i = this.a;
        return i == 0 ? "LongPress" : i == 9 ? "TextHandleMove" : "Invalid";
    }
}
