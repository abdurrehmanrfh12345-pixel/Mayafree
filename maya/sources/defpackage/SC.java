package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;

/* loaded from: classes.dex */
public final class SC extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SC(int i, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context) {
        super(1);
        this.O = i;
        this.P = interfaceC1367Nd1;
        this.Q = context;
        this.R = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        Object rk1;
        switch (this.O) {
            case 0:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    this.P.setValue(uri);
                    try {
                        Cursor query = this.Q.getContentResolver().query(uri, null, null, null, null);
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
                    String str = (String) (rk1 instanceof RK1 ? null : rk1);
                    if (str == null && (str = uri.getLastPathSegment()) == null) {
                        str = "";
                    }
                    this.R.setValue(str);
                }
                return C0589Fq2.a;
            case 1:
                this.P.setValue(Boolean.FALSE);
                L03.m(this.Q, this.R, (I12) obj);
                return C0589Fq2.a;
            case 2:
                this.P.setValue(Boolean.FALSE);
                L03.m(this.Q, this.R, (I12) obj);
                return C0589Fq2.a;
            case 3:
                this.P.setValue(null);
                L03.m(this.Q, this.R, (I12) obj);
                return C0589Fq2.a;
            default:
                this.P.setValue(null);
                L03.m(this.Q, this.R, (I12) obj);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SC(Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(1);
        this.O = 0;
        this.Q = context;
        this.P = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
    }
}
