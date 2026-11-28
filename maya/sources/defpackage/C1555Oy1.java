package defpackage;

/* renamed from: Oy1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1555Oy1 extends MS2 {
    public final String b;
    public final boolean c;

    public C1555Oy1(String str, boolean z) {
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1555Oy1)) {
            return false;
        }
        C1555Oy1 c1555Oy1 = (C1555Oy1) obj;
        return TX2.b(this.b, c1555Oy1.b) && this.c == c1555Oy1.c;
    }

    public final int hashCode() {
        String str = this.b;
        return Boolean.hashCode(this.c) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "RoomChatAnswer(room=" + this.b + ", accept=" + this.c + ")";
    }
}
