package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: h13, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4470h13 implements InterfaceC4219g13 {
    public final ArrayList a;

    public C4470h13(Context context, C3968f13 c3968f13) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        if (c3968f13.b) {
            arrayList.add(new l13(context, c3968f13));
        }
    }

    @Override // defpackage.InterfaceC4219g13
    public final void a(C3874ef c3874ef) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC4219g13) it.next()).a(c3874ef);
        }
    }
}
