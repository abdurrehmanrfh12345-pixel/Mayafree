package defpackage;

/* renamed from: Cq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0274Cq {
    public C4109fb a = null;
    public InterfaceC2489Xy b = null;
    public C3954ez c = null;
    public InterfaceC5424kq1 d = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0274Cq)) {
            return false;
        }
        C0274Cq c0274Cq = (C0274Cq) obj;
        return TX2.b(this.a, c0274Cq.a) && TX2.b(this.b, c0274Cq.b) && TX2.b(this.c, c0274Cq.c) && TX2.b(this.d, c0274Cq.d);
    }

    public final int hashCode() {
        C4109fb c4109fb = this.a;
        int hashCode = (c4109fb == null ? 0 : c4109fb.hashCode()) * 31;
        InterfaceC2489Xy interfaceC2489Xy = this.b;
        int hashCode2 = (hashCode + (interfaceC2489Xy == null ? 0 : interfaceC2489Xy.hashCode())) * 31;
        C3954ez c3954ez = this.c;
        int hashCode3 = (hashCode2 + (c3954ez == null ? 0 : c3954ez.hashCode())) * 31;
        InterfaceC5424kq1 interfaceC5424kq1 = this.d;
        return hashCode3 + (interfaceC5424kq1 != null ? interfaceC5424kq1.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.a + ", canvas=" + this.b + ", canvasDrawScope=" + this.c + ", borderPath=" + this.d + ')';
    }
}
