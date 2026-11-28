package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes.dex */
public final class LE2 extends AbstractC5086jU2 {
    public final C3022bF2 a;
    public final String b;
    public final int c;
    public final List d;
    public final ArrayList e;
    public final ArrayList f = new ArrayList();
    public boolean g;
    public WW h;

    static {
        C7363sb1.t("WorkContinuationImpl");
    }

    public LE2(C3022bF2 c3022bF2, String str, int i, List list) {
        this.a = c3022bF2;
        this.b = str;
        this.c = i;
        this.d = list;
        this.e = new ArrayList(list.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (i == 1 && ((AbstractC5277kF2) list.get(i2)).b.u != Long.MAX_VALUE) {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String uuid = ((AbstractC5277kF2) list.get(i2)).a.toString();
            this.e.add(uuid);
            this.f.add(uuid);
        }
    }

    public static HashSet e(LE2 le2) {
        HashSet hashSet = new HashSet();
        le2.getClass();
        return hashSet;
    }

    public final WW d() {
        if (this.g) {
            C7363sb1 m = C7363sb1.m();
            TextUtils.join(", ", this.e);
            m.getClass();
        } else {
            WW ww = new WW(1);
            this.a.l.a(new M40(this, ww));
            this.h = ww;
        }
        return this.h;
    }
}
