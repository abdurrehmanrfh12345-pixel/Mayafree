package defpackage;

import android.view.View;
import android.view.ViewGroup;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public abstract class DF2 {
    public static final ViewGroup.LayoutParams a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AF2 a(L l, VO vo, C5802mM c5802mM) {
        C4105fa c4105fa;
        AF2 af2;
        if (AbstractC8644xj0.a.compareAndSet(false, true)) {
            C4181ft a2 = AbstractC5607lZ2.a(1, 0, 6);
            KX2.d(AbstractC5815mP0.a((InterfaceC5580lT) C7365sc.Y.getValue()), null, 0, new C8394wj0(a2, null), 3);
            I i = new I(a2, 28);
            synchronized (AbstractC2731a52.b) {
                AbstractC2731a52.h = SK.e0(i, AbstractC2731a52.h);
            }
            AbstractC2731a52.a();
        }
        if (l.getChildCount() > 0) {
            View childAt = l.getChildAt(0);
            if (childAt instanceof C4105fa) {
                c4105fa = (C4105fa) childAt;
                if (c4105fa == null) {
                    c4105fa = new C4105fa(l.getContext(), vo.h());
                    l.addView(c4105fa.getView(), a);
                }
                YO yo = new YO(vo, new C5174jq2(c4105fa.getRoot()));
                Object tag = c4105fa.getView().getTag(R.id.wrapped_composition_tag);
                af2 = tag instanceof AF2 ? (AF2) tag : null;
                if (af2 == null) {
                    af2 = new AF2(c4105fa, yo);
                    c4105fa.getView().setTag(R.id.wrapped_composition_tag, af2);
                }
                af2.b(c5802mM);
                if (!TX2.b(c4105fa.getCoroutineContext(), vo.h())) {
                    c4105fa.setCoroutineContext(vo.h());
                }
                return af2;
            }
        } else {
            l.removeAllViews();
        }
        c4105fa = null;
        if (c4105fa == null) {
        }
        YO yo2 = new YO(vo, new C5174jq2(c4105fa.getRoot()));
        Object tag2 = c4105fa.getView().getTag(R.id.wrapped_composition_tag);
        if (tag2 instanceof AF2) {
        }
        if (af2 == null) {
        }
        af2.b(c5802mM);
        if (!TX2.b(c4105fa.getCoroutineContext(), vo.h())) {
        }
        return af2;
    }
}
