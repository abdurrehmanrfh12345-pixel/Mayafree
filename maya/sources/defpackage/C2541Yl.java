package defpackage;

/* renamed from: Yl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2541Yl {
    public final String a;
    public final int b;
    public final C3898el c;

    public C2541Yl(String str, int i, C3898el c3898el) {
        this.a = str;
        this.b = i;
        this.c = c3898el;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2541Yl)) {
            return false;
        }
        C2541Yl c2541Yl = (C2541Yl) obj;
        if (this.a.equals(c2541Yl.a) && this.b == c2541Yl.b) {
            C3898el c3898el = c2541Yl.c;
            C3898el c3898el2 = this.c;
            if (c3898el2 == null) {
                if (c3898el == null) {
                    return true;
                }
            } else if (c3898el2.equals(c3898el)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003;
        C3898el c3898el = this.c;
        return hashCode ^ (c3898el == null ? 0 : c3898el.hashCode());
    }

    public final String toString() {
        return "VideoMimeInfo{mimeType=" + this.a + ", profile=" + this.b + ", compatibleVideoProfile=" + this.c + "}";
    }
}
