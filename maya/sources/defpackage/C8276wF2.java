package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* renamed from: wF2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8276wF2 extends AbstractC0112Bb1 implements OD0 {
    public int a0;
    public boolean b0;
    public InterfaceC0959Jf0 c0;

    @Override // defpackage.OD0
    public final J61 h(K61 k61, F61 f61, long j) {
        int k = this.a0 != 1 ? 0 : JQ.k(j);
        int j2 = this.a0 == 2 ? JQ.j(j) : 0;
        int i = this.a0;
        int i2 = Reader.READ_DONE;
        int i3 = (i == 1 || !this.b0) ? JQ.i(j) : Integer.MAX_VALUE;
        if (this.a0 == 2 || !this.b0) {
            i2 = JQ.h(j);
        }
        AbstractC8693xv1 b = f61.b(I03.a(k, i3, j2, i2));
        int l = BU2.l(b.N, JQ.k(j), JQ.i(j));
        int l2 = BU2.l(b.O, JQ.j(j), JQ.h(j));
        return k61.o(l, l2, I30.N, new C8026vF2(this, l, b, l2, k61));
    }
}
