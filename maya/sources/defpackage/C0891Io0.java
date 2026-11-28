package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* renamed from: Io0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0891Io0 implements MD0 {
    public final C8400wk2 b;
    public final int c;
    public final C0477Eo2 d;
    public final InterfaceC0439Ef0 e;

    public C0891Io0(C8400wk2 c8400wk2, int i, C0477Eo2 c0477Eo2, InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.b = c8400wk2;
        this.c = i;
        this.d = c0477Eo2;
        this.e = interfaceC0439Ef0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0891Io0)) {
            return false;
        }
        C0891Io0 c0891Io0 = (C0891Io0) obj;
        return TX2.b(this.b, c0891Io0.b) && this.c == c0891Io0.c && TX2.b(this.d, c0891Io0.d) && TX2.b(this.e, c0891Io0.e);
    }

    @Override // defpackage.MD0
    public final J61 h(K61 k61, F61 f61, long j) {
        AbstractC8693xv1 b = f61.b(f61.d0(JQ.h(j)) < JQ.i(j) ? j : JQ.b(j, 0, Reader.READ_DONE, 0, 0, 13));
        int min = Math.min(b.N, JQ.i(j));
        return k61.o(min, b.O, I30.N, new ZW(k61, this, b, min, 1));
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + IB0.d(this.c, this.b.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.b + ", cursorOffset=" + this.c + ", transformedText=" + this.d + ", textLayoutResultProvider=" + this.e + ')';
    }
}
