package defpackage;

import android.database.DataSetObserver;

/* renamed from: hU, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4583hU extends DataSetObserver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C4583hU(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        switch (this.a) {
            case 0:
                AbstractC4834iU abstractC4834iU = (AbstractC4834iU) this.b;
                abstractC4834iU.N = true;
                abstractC4834iU.notifyDataSetChanged();
                return;
            default:
                AbstractC7790uJ0 abstractC7790uJ0 = (AbstractC7790uJ0) this.b;
                if (abstractC7790uJ0.i0.isShowing()) {
                    abstractC7790uJ0.a();
                    return;
                }
                return;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        switch (this.a) {
            case 0:
                AbstractC4834iU abstractC4834iU = (AbstractC4834iU) this.b;
                abstractC4834iU.N = false;
                abstractC4834iU.notifyDataSetInvalidated();
                return;
            default:
                ((AbstractC7790uJ0) this.b).dismiss();
                return;
        }
    }
}
