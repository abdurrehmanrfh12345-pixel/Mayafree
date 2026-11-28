package defpackage;

import android.content.ContentValues;
import android.net.Uri;
import android.view.Surface;

/* renamed from: Px, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1653Px implements PQ {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C1653Px(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.PQ
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                AbstractC1956Su2 abstractC1956Su2 = (AbstractC1956Su2) obj;
                if (abstractC1956Su2 instanceof C1748Qu2) {
                    InterfaceC1974Sz0 interfaceC1974Sz0 = (ML) this.b;
                    if (((C5004jA0) interfaceC1974Sz0).d0()) {
                        return;
                    }
                    ((NL) interfaceC1974Sz0).h0(abstractC1956Su2);
                    return;
                }
                return;
            case 1:
                C0046Al c0046Al = (C0046Al) obj;
                LC1 lc1 = (LC1) this.b;
                lc1.getClass();
                if (c0046Al.a.f.g) {
                    return;
                }
                lc1.a.execute(new RunnableC4731i40(16, lc1, c0046Al));
                return;
            case 2:
                ((EF1) this.b).F = (Uri) obj;
                return;
            case 3:
                Uri uri = (Uri) obj;
                if (uri.equals(Uri.EMPTY)) {
                    return;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("is_pending", (Integer) 0);
                ((C4744i71) this.b).O.c.update(uri, contentValues, null, null);
                return;
            case 4:
                C6958qz c6958qz = (C6958qz) this.b;
                if (c6958qz != null) {
                    c6958qz.c();
                    return;
                }
                return;
            case 5:
                ((C2165Uv) this.b).b((C1709Ql) obj);
                return;
            default:
                C1709Ql c1709Ql = (C1709Ql) obj;
                C1017Jt2 c1017Jt2 = (C1017Jt2) this.b;
                c1017Jt2.getClass();
                c1709Ql.b.hashCode();
                Surface surface = (Surface) c1017Jt2.T;
                Surface surface2 = c1709Ql.b;
                if (surface2 != surface) {
                    surface2.release();
                    return;
                }
                c1017Jt2.T = null;
                ((C2165Uv) c1017Jt2.a0).b((C5731m40) c1017Jt2.S);
                c1017Jt2.c();
                return;
        }
    }
}
