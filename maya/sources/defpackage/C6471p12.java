package defpackage;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: p12, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6471p12 implements Iterable, PA0 {
    public final C6221o12 N;
    public final int O;
    public final int P;

    public C6471p12(C6221o12 c6221o12, int i, int i2) {
        this.N = c6221o12;
        this.O = i;
        this.P = i2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i;
        ArrayList arrayList;
        int w;
        C6221o12 c6221o12 = this.N;
        if (c6221o12.T != this.P) {
            throw new ConcurrentModificationException();
        }
        HashMap hashMap = c6221o12.V;
        C3245c9 c3245c9 = null;
        int i2 = this.O;
        if (hashMap != null) {
            if (!(!c6221o12.S)) {
                ZE2.c("use active SlotWriter to crate an anchor for location instead");
                throw null;
            }
            if (i2 >= 0 && i2 < (i = c6221o12.O) && (w = PZ2.w(i2, i, (arrayList = c6221o12.U))) >= 0) {
                c3245c9 = (C3245c9) arrayList.get(w);
            }
            if (c3245c9 != null) {
            }
        }
        return new C3645dk0(c6221o12, i2 + 1, PZ2.i(i2, c6221o12.N) + i2);
    }
}
