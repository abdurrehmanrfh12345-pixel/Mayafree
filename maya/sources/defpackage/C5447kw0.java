package defpackage;

import android.util.Size;
import android.view.Surface;

/* renamed from: kw0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5447kw0 extends AbstractC4842iW {
    public final /* synthetic */ int n = 0;
    public final Object o;

    public C5447kw0(Surface surface, Size size, int i) {
        super(size, i);
        this.o = surface;
    }

    @Override // defpackage.AbstractC4842iW
    public final InterfaceFutureC8790yJ0 e() {
        switch (this.n) {
            case 0:
                return OJ2.f((Surface) this.o);
            default:
                return ((C5373kd2) this.o).f;
        }
    }

    public C5447kw0(Surface surface) {
        super(AbstractC4842iW.k, 0);
        this.o = surface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5447kw0(C5373kd2 c5373kd2, Size size) {
        super(size, 34);
        this.o = c5373kd2;
    }
}
