package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class FV2 implements BV2 {
    public final ArrayList a;

    public FV2(Context context, C8840yV2 c8840yV2) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        if (c8840yV2.b) {
            arrayList.add(new TV2(context, c8840yV2));
        }
    }

    @Override // defpackage.BV2
    public final void a(WW ww) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((BV2) it.next()).a(ww);
        }
    }
}
