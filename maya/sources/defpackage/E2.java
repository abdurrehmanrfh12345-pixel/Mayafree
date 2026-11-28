package defpackage;

import android.app.Activity;
import android.content.Context;
import java.util.Iterator;
import kotlin.Metadata;

@InterfaceC9129zf1("activity")
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"LE2;", "LAf1;", "LD2;", "navigation-runtime_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public class E2 extends AbstractC0024Af1 {
    public final Activity c;

    public E2(Context context) {
        Object obj;
        Iterator it = XT1.h(context, G1.Q).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((Context) obj) instanceof Activity) {
                    break;
                }
            }
        }
        this.c = (Activity) obj;
    }

    @Override // defpackage.AbstractC0024Af1
    public final AbstractC3876ef1 a() {
        return new AbstractC3876ef1(this);
    }

    @Override // defpackage.AbstractC0024Af1
    public final AbstractC3876ef1 c(AbstractC3876ef1 abstractC3876ef1) {
        throw new IllegalStateException(AbstractC5894mj.m(new StringBuilder("Destination "), ((D2) abstractC3876ef1).T, " does not have an Intent set.").toString());
    }

    @Override // defpackage.AbstractC0024Af1
    public final boolean f() {
        Activity activity = this.c;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }
}
