package androidx.compose.ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import com.getmaya.android.R;
import defpackage.AbstractC1416Np2;
import defpackage.AbstractC3560dP;
import defpackage.AbstractC4557hN1;
import defpackage.AbstractC6217o03;
import defpackage.AbstractC6793qJ2;
import defpackage.AbstractC7048rL0;
import defpackage.AbstractC8466x03;
import defpackage.BR;
import defpackage.C0589Fq2;
import defpackage.C1;
import defpackage.C2166Uv0;
import defpackage.C2824aT;
import defpackage.C3356ca2;
import defpackage.C4061fP;
import defpackage.C4105fa;
import defpackage.C4306gN1;
import defpackage.C5276kF1;
import defpackage.C6975r3;
import defpackage.C7295sK1;
import defpackage.C7562tO2;
import defpackage.C7711u;
import defpackage.C8115vc;
import defpackage.C8217w1;
import defpackage.CY;
import defpackage.ComponentCallbacks2C0106Ba;
import defpackage.ComponentCallbacks2C0210Ca;
import defpackage.H50;
import defpackage.I;
import defpackage.InterfaceC0543Ff0;
import defpackage.InterfaceC0959Jf0;
import defpackage.InterfaceC1367Nd1;
import defpackage.InterfaceC4055fN1;
import defpackage.InterfaceC7057rN1;
import defpackage.L7;
import defpackage.OO;
import defpackage.PD1;
import defpackage.R9;
import defpackage.SD1;
import defpackage.TO;
import defpackage.XL;
import java.util.LinkedHashMap;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\" \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003¨\u0006\t²\u0006\u000e\u0010\b\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, d2 = {"LPD1;", "LzI0;", "getLocalLifecycleOwner", "()LPD1;", "getLocalLifecycleOwner$annotations", "()V", "LocalLifecycleOwner", "Landroid/content/res/Configuration;", "configuration", "ui_release"}, k = 2, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class AndroidCompositionLocals_androidKt {
    public static final C4061fP a = AbstractC8466x03.c(C7711u.a0);
    public static final C3356ca2 b = new PD1(C7711u.b0);
    public static final C3356ca2 c = new PD1(C7711u.c0);
    public static final C3356ca2 d = new PD1(C7711u.d0);
    public static final C3356ca2 e = new PD1(C7711u.e0);
    public static final C3356ca2 f = new PD1(C7711u.f0);

    public static final void a(C4105fa c4105fa, InterfaceC0959Jf0 interfaceC0959Jf0, TO to, int i) {
        LinkedHashMap linkedHashMap;
        boolean z;
        int i2 = 4;
        to.d0(1396852028);
        int i3 = (i & 6) == 0 ? (to.i(c4105fa) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= to.i(interfaceC0959Jf0) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && to.F()) {
            to.V();
        } else {
            Context context = c4105fa.getContext();
            Object Q = to.Q();
            Object obj = OO.a;
            if (Q == obj) {
                Q = AbstractC6217o03.g(new Configuration(context.getResources().getConfiguration()), C7562tO2.d0);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            Object Q2 = to.Q();
            if (Q2 == obj) {
                Q2 = new C6975r3(interfaceC1367Nd1, i2);
                to.l0(Q2);
            }
            c4105fa.setConfigurationChangeObserver((InterfaceC0543Ff0) Q2);
            Object Q3 = to.Q();
            if (Q3 == obj) {
                Q3 = new C8115vc(context);
                to.l0(Q3);
            }
            C8115vc c8115vc = (C8115vc) Q3;
            R9 viewTreeOwners = c4105fa.getViewTreeOwners();
            if (viewTreeOwners == null) {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            Object Q4 = to.Q();
            InterfaceC7057rN1 interfaceC7057rN1 = viewTreeOwners.b;
            if (Q4 == obj) {
                View view = (View) c4105fa.getParent();
                Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
                String str = tag instanceof String ? (String) tag : null;
                if (str == null) {
                    str = String.valueOf(view.getId());
                }
                String str2 = InterfaceC4055fN1.class.getSimpleName() + ':' + str;
                H50 b2 = interfaceC7057rN1.b();
                Bundle a2 = b2.a(str2);
                if (a2 != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (String str3 : a2.keySet()) {
                        linkedHashMap.put(str3, a2.getParcelableArrayList(str3));
                    }
                } else {
                    linkedHashMap = null;
                }
                BR br = BR.d0;
                C3356ca2 c3356ca2 = AbstractC4557hN1.a;
                C4306gN1 c4306gN1 = new C4306gN1(linkedHashMap, br);
                try {
                    b2.e(str2, new XL(c4306gN1, 1));
                    z = true;
                } catch (IllegalArgumentException unused) {
                    z = false;
                }
                Object cy = new CY(c4306gN1, new C2824aT(z, b2, str2, 1));
                to.l0(cy);
                Q4 = cy;
            }
            Object obj2 = (CY) Q4;
            C0589Fq2 c0589Fq2 = C0589Fq2.a;
            boolean i4 = to.i(obj2);
            Object Q5 = to.Q();
            if (i4 || Q5 == obj) {
                Q5 = new I(obj2, 6);
                to.l0(Q5);
            }
            AbstractC6793qJ2.b(c0589Fq2, (InterfaceC0543Ff0) Q5, to);
            Configuration configuration = (Configuration) interfaceC1367Nd1.getValue();
            Object Q6 = to.Q();
            if (Q6 == obj) {
                Q6 = new C2166Uv0();
                to.l0(Q6);
            }
            C2166Uv0 c2166Uv0 = (C2166Uv0) Q6;
            Object Q7 = to.Q();
            Object obj3 = Q7;
            if (Q7 == obj) {
                Configuration configuration2 = new Configuration();
                if (configuration != null) {
                    configuration2.setTo(configuration);
                }
                to.l0(configuration2);
                obj3 = configuration2;
            }
            Configuration configuration3 = (Configuration) obj3;
            Object Q8 = to.Q();
            if (Q8 == obj) {
                Q8 = new ComponentCallbacks2C0106Ba(configuration3, c2166Uv0);
                to.l0(Q8);
            }
            ComponentCallbacks2C0106Ba componentCallbacks2C0106Ba = (ComponentCallbacks2C0106Ba) Q8;
            boolean i5 = to.i(context);
            Object Q9 = to.Q();
            if (i5 || Q9 == obj) {
                Q9 = new C1(4, context, componentCallbacks2C0106Ba);
                to.l0(Q9);
            }
            AbstractC6793qJ2.b(c2166Uv0, (InterfaceC0543Ff0) Q9, to);
            Object Q10 = to.Q();
            if (Q10 == obj) {
                Q10 = new C7295sK1();
                to.l0(Q10);
            }
            C7295sK1 c7295sK1 = (C7295sK1) Q10;
            Object Q11 = to.Q();
            if (Q11 == obj) {
                Q11 = new ComponentCallbacks2C0210Ca(c7295sK1);
                to.l0(Q11);
            }
            ComponentCallbacks2C0210Ca componentCallbacks2C0210Ca = (ComponentCallbacks2C0210Ca) Q11;
            boolean i6 = to.i(context);
            Object Q12 = to.Q();
            if (i6 || Q12 == obj) {
                Q12 = new C1(5, context, componentCallbacks2C0210Ca);
                to.l0(Q12);
            }
            AbstractC6793qJ2.b(c7295sK1, (InterfaceC0543Ff0) Q12, to);
            PD1 pd1 = AbstractC3560dP.t;
            AbstractC8466x03.b(new SD1[]{a.a((Configuration) interfaceC1367Nd1.getValue()), b.a(context), AbstractC7048rL0.a.a(viewTreeOwners.a), e.a(interfaceC7057rN1), AbstractC4557hN1.a.a(obj2), f.a(c4105fa.getView()), c.a(c2166Uv0), d.a(c7295sK1), pd1.a(Boolean.valueOf(((Boolean) to.l(pd1)).booleanValue() | c4105fa.getScrollCaptureInProgress$ui_release()))}, AbstractC1416Np2.o(1471621628, to, new L7(c4105fa, c8115vc, interfaceC0959Jf0, 2)), to, 56);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8217w1(c4105fa, interfaceC0959Jf0, i, 3);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    public static final C3356ca2 c() {
        return b;
    }

    public static final PD1 getLocalLifecycleOwner() {
        return AbstractC7048rL0.a;
    }
}
