package defpackage;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class QX {
    public static final /* synthetic */ int a = 0;

    static {
        C7363sb1.t("DiagnosticsWrkr");
    }

    public static final void a(C4275gF2 c4275gF2, C6527pF2 c6527pF2, C1476Oe2 c1476Oe2, ArrayList arrayList) {
        String str;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C5777mF2 c5777mF2 = (C5777mF2) it.next();
            C1268Me2 r = c1476Oe2.r(AbstractC9086zU2.d(c5777mF2));
            Integer valueOf = r != null ? Integer.valueOf(r.c) : null;
            c4275gF2.getClass();
            C2798aM1 g = C2798aM1.g(1, "SELECT name FROM workname WHERE work_spec_id=?");
            String str2 = c5777mF2.a;
            if (str2 == null) {
                g.B(1);
            } else {
                g.q(1, str2);
            }
            WorkDatabase workDatabase = (WorkDatabase) c4275gF2.O;
            workDatabase.b();
            Cursor n = workDatabase.n(g, null);
            try {
                ArrayList arrayList2 = new ArrayList(n.getCount());
                while (n.moveToNext()) {
                    arrayList2.add(n.isNull(0) ? null : n.getString(0));
                }
                n.close();
                g.m();
                String R = SK.R(arrayList2, ",", null, null, null, 62);
                String R2 = SK.R(c6527pF2.g(str2), ",", null, null, null, 62);
                StringBuilder g2 = AbstractC8232w42.g("\n", str2, "\t ");
                g2.append(c5777mF2.c);
                g2.append("\t ");
                g2.append(valueOf);
                g2.append("\t ");
                switch (c5777mF2.b) {
                    case 1:
                        str = "ENQUEUED";
                        break;
                    case 2:
                        str = "RUNNING";
                        break;
                    case 3:
                        str = "SUCCEEDED";
                        break;
                    case 4:
                        str = "FAILED";
                        break;
                    case 5:
                        str = "BLOCKED";
                        break;
                    case 6:
                        str = "CANCELLED";
                        break;
                    default:
                        throw null;
                }
                g2.append(str);
                g2.append("\t ");
                g2.append(R);
                g2.append("\t ");
                g2.append(R2);
                g2.append('\t');
            } catch (Throwable th) {
                n.close();
                g.m();
                throw th;
            }
        }
    }
}
