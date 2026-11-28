package defpackage;

import android.os.Parcelable;
import android.util.SparseArray;

/* renamed from: nv2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6195nv2 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C6445ov2 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6195nv2(C6445ov2 c6445ov2, int i) {
        super(0);
        this.O = i;
        this.P = c6445ov2;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                this.P.m0.saveHierarchyState(sparseArray);
                return sparseArray;
            case 1:
                C6445ov2 c6445ov2 = this.P;
                c6445ov2.getReleaseBlock().l(c6445ov2.m0);
                C6445ov2.l(c6445ov2);
                return C0589Fq2.a;
            case 2:
                C6445ov2 c6445ov22 = this.P;
                c6445ov22.getResetBlock().l(c6445ov22.m0);
                return C0589Fq2.a;
            default:
                C6445ov2 c6445ov23 = this.P;
                c6445ov23.getUpdateBlock().l(c6445ov23.m0);
                return C0589Fq2.a;
        }
    }
}
