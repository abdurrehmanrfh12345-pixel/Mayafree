package defpackage;

import android.util.SparseArray;

/* loaded from: classes.dex */
public final class G91 {
    public final SparseArray a;
    public C2144Up2 b;

    public G91(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(C2144Up2 c2144Up2, int i, int i2) {
        int a = c2144Up2.a(i);
        SparseArray sparseArray = this.a;
        G91 g91 = sparseArray == null ? null : (G91) sparseArray.get(a);
        if (g91 == null) {
            g91 = new G91(1);
            sparseArray.put(c2144Up2.a(i), g91);
        }
        if (i2 > i) {
            g91.a(c2144Up2, i + 1, i2);
        } else {
            g91.b = c2144Up2;
        }
    }
}
