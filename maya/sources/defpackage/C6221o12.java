package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: o12, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6221o12 implements Iterable, PA0 {
    public int O;
    public int Q;
    public int R;
    public boolean S;
    public int T;
    public HashMap V;
    public C6622pd1 W;
    public int[] N = new int[0];
    public Object[] P = new Object[0];
    public ArrayList U = new ArrayList();

    public final int d(C3245c9 c3245c9) {
        if (!(!this.S)) {
            ZE2.c("Use active SlotWriter to determine anchor location instead");
            throw null;
        }
        if (c3245c9.a()) {
            return c3245c9.a;
        }
        BT2.f("Anchor refers to a group that was removed");
        throw null;
    }

    public final void e() {
        this.V = new HashMap();
    }

    public final C5971n12 f() {
        if (this.S) {
            throw new IllegalStateException("Cannot read while a writer is pending".toString());
        }
        this.R++;
        return new C5971n12(this);
    }

    public final C6721q12 h() {
        if (!(!this.S)) {
            ZE2.c("Cannot start a writer when another writer is pending");
            throw null;
        }
        if (!(this.R <= 0)) {
            ZE2.c("Cannot start a writer when a reader is pending");
            throw null;
        }
        this.S = true;
        this.T++;
        return new C6721q12(this);
    }

    public final boolean i(C3245c9 c3245c9) {
        if (c3245c9.a()) {
            int w = PZ2.w(c3245c9.a, this.O, this.U);
            if (w >= 0 && TX2.b(this.U.get(w), c3245c9)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C3645dk0(this, 0, this.O);
    }
}
