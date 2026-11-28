package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* renamed from: mu2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5941mu2 implements MD0 {
    public final C8400wk2 b;
    public final int c;
    public final C0477Eo2 d;
    public final InterfaceC0439Ef0 e;

    public C5941mu2(C8400wk2 c8400wk2, int i, C0477Eo2 c0477Eo2, InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.b = c8400wk2;
        this.c = i;
        this.d = c0477Eo2;
        this.e = interfaceC0439Ef0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5941mu2)) {
            return false;
        }
        C5941mu2 c5941mu2 = (C5941mu2) obj;
        return TX2.b(this.b, c5941mu2.b) && this.c == c5941mu2.c && TX2.b(this.d, c5941mu2.d) && TX2.b(this.e, c5941mu2.e);
    }

    @Override // defpackage.MD0
    public final J61 h(K61 k61, F61 f61, long j) {
        AbstractC8693xv1 b = f61.b(JQ.b(j, 0, 0, 0, Reader.READ_DONE, 7));
        int min = Math.min(b.O, JQ.h(j));
        return k61.o(b.N, min, I30.N, new ZW(k61, this, b, min, 6));
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + IB0.d(this.c, this.b.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.b + ", cursorOffset=" + this.c + ", transformedText=" + this.d + ", textLayoutResultProvider=" + this.e + ')';
    }
}
