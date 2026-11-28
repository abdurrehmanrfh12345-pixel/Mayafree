package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: fZ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4104fZ2 {
    public static C1854Rv0 a;

    public static void b(String str, StringBuilder sb, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        sb.append("## ");
        sb.append(str);
        sb.append('\n');
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C3358cb0 c3358cb0 = (C3358cb0) it.next();
            sb.append("- ");
            sb.append(c3358cb0.b);
            sb.append(": ");
            sb.append(c3358cb0.c);
            sb.append('\n');
        }
    }

    public abstract void a();
}
