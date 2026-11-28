package defpackage;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;

/* loaded from: classes.dex */
public final class HY0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ ContentResolver S;
    public final /* synthetic */ Uri T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HY0(ContentResolver contentResolver, Uri uri, CS cs) {
        super(2, cs);
        this.S = contentResolver;
        this.T = uri;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((HY0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        HY0 hy0 = new HY0(this.S, this.T, cs);
        hy0.R = obj;
        return hy0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        try {
            Cursor query = this.S.query(this.T, null, null, null, null);
            if (query != null) {
                try {
                    int columnIndex = query.getColumnIndex("_display_name");
                    rk1 = (columnIndex < 0 || !query.moveToFirst()) ? null : query.getString(columnIndex);
                    PZ2.s(query, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        PZ2.s(query, th);
                        throw th2;
                    }
                }
            } else {
                rk1 = null;
            }
        } catch (Throwable th3) {
            rk1 = new RK1(th3);
        }
        if (rk1 instanceof RK1) {
            return null;
        }
        return rk1;
    }
}
