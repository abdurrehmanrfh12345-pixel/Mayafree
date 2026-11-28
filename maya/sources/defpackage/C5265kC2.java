package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.provider.ContactsContract;
import java.util.ArrayList;

/* renamed from: kC2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5265kC2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C9014zC2 R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5265kC2(C9014zC2 c9014zC2, String str, CS cs) {
        super(2, cs);
        this.R = c9014zC2;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5265kC2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5265kC2(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        Context context = this.R.a;
        String str = this.S;
        try {
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (RQ2.b(context, "android.permission.READ_CONTACTS") != 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Cursor query = context.getContentResolver().query(ContactsContract.Data.CONTENT_URI, new String[]{"contact_id", "display_name", "data1"}, "mimetype = ? AND display_name = ? COLLATE NOCASE", new String[]{"vnd.android.cursor.item/vnd.com.whatsapp.profile", AbstractC1564Pa2.s0(str).toString()}, null);
        if (query != null) {
            while (query.moveToNext() && arrayList.size() < 20) {
                try {
                    long j = query.getLong(0);
                    String string = query.getString(1);
                    String str2 = "";
                    if (string == null) {
                        string = "";
                    }
                    String string2 = query.getString(2);
                    if (string2 != null) {
                        str2 = string2;
                    }
                    arrayList.add(new C0101Ay2(j, string, str2));
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        PZ2.s(query, th2);
                        throw th3;
                    }
                }
            }
            PZ2.s(query, null);
        }
        rk1 = OS2.c(str, arrayList);
        return (String) (rk1 instanceof RK1 ? null : rk1);
    }
}
