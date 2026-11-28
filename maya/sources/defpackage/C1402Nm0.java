package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.provider.ContactsContract;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: Nm0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1402Nm0 {
    public static volatile C0332De1 a;
    public static volatile long b;
    public static volatile GE2 c;
    public static volatile boolean d;
    public static volatile boolean e;
    public static final AtomicBoolean f = new AtomicBoolean(false);

    public static List a(Context context) {
        if (RQ2.b(context, "android.permission.READ_CONTACTS") != 0) {
            return H30.N;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Cursor query = context.getContentResolver().query(ContactsContract.Contacts.CONTENT_URI, new String[]{"display_name"}, null, null, "starred DESC, display_name");
        if (query != null) {
            while (true) {
                try {
                    if (!query.moveToNext() || linkedHashSet.size() >= 2000) {
                        break;
                    }
                    String string = query.getString(0);
                    String obj = string != null ? AbstractC1564Pa2.s0(string).toString() : null;
                    if (obj != null && obj.length() != 0) {
                        linkedHashSet.add(obj);
                    }
                } finally {
                }
            }
            PZ2.s(query, null);
        }
        return SK.q0(linkedHashSet);
    }
}
