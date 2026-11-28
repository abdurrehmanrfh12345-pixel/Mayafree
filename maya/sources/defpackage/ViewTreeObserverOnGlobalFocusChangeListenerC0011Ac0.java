package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.ui.focus.b;

/* renamed from: Ac0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalFocusChangeListenerC0011Ac0 extends AbstractC0112Bb1 implements InterfaceC1258Mc0, ViewTreeObserver.OnGlobalFocusChangeListener, View.OnAttachStateChangeListener {
    public View a0;

    @Override // defpackage.AbstractC0112Bb1
    public final void I0() {
        DQ2.d(this).addOnAttachStateChangeListener(this);
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void J0() {
        DQ2.d(this).removeOnAttachStateChangeListener(this);
        this.a0 = null;
    }

    public final C1882Sc0 Q0() {
        AbstractC0112Bb1 abstractC0112Bb1 = this.N;
        if (!abstractC0112Bb1.Z) {
            EX2.e("visitLocalDescendants called on an unattached node");
            throw null;
        }
        if ((abstractC0112Bb1.Q & 1024) != 0) {
            boolean z = false;
            for (AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1.S; abstractC0112Bb12 != null; abstractC0112Bb12 = abstractC0112Bb12.S) {
                if ((abstractC0112Bb12.P & 1024) != 0) {
                    AbstractC0112Bb1 abstractC0112Bb13 = abstractC0112Bb12;
                    C2199Vd1 c2199Vd1 = null;
                    while (abstractC0112Bb13 != null) {
                        if (abstractC0112Bb13 instanceof C1882Sc0) {
                            C1882Sc0 c1882Sc0 = (C1882Sc0) abstractC0112Bb13;
                            if (z) {
                                return c1882Sc0;
                            }
                            z = true;
                        } else if ((abstractC0112Bb13.P & 1024) != 0 && (abstractC0112Bb13 instanceof AbstractC9091zW)) {
                            int i = 0;
                            for (AbstractC0112Bb1 abstractC0112Bb14 = ((AbstractC9091zW) abstractC0112Bb13).b0; abstractC0112Bb14 != null; abstractC0112Bb14 = abstractC0112Bb14.S) {
                                if ((abstractC0112Bb14.P & 1024) != 0) {
                                    i++;
                                    if (i == 1) {
                                        abstractC0112Bb13 = abstractC0112Bb14;
                                    } else {
                                        if (c2199Vd1 == null) {
                                            c2199Vd1 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                        }
                                        if (abstractC0112Bb13 != null) {
                                            c2199Vd1.c(abstractC0112Bb13);
                                            abstractC0112Bb13 = null;
                                        }
                                        c2199Vd1.c(abstractC0112Bb14);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        abstractC0112Bb13 = AbstractC4793iJ2.b(c2199Vd1);
                    }
                }
            }
        }
        throw new IllegalStateException("Could not find focus target of embedded view wrapper".toString());
    }

    @Override // defpackage.InterfaceC1258Mc0
    public final void V(InterfaceC0947Jc0 interfaceC0947Jc0) {
        interfaceC0947Jc0.b(false);
        interfaceC0947Jc0.d(new U9(1, this, ViewTreeObserverOnGlobalFocusChangeListenerC0011Ac0.class, "onEnter", "onEnter-3ESFkO8(I)Landroidx/compose/ui/focus/FocusRequester;", 0, 4));
        interfaceC0947Jc0.c(new U9(1, this, ViewTreeObserverOnGlobalFocusChangeListenerC0011Ac0.class, "onExit", "onExit-3ESFkO8(I)Landroidx/compose/ui/focus/FocusRequester;", 0, 5));
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        if (AbstractC4793iJ2.g(this).V == null) {
            return;
        }
        View d = DQ2.d(this);
        InterfaceC0843Ic0 focusOwner = ((C4105fa) AbstractC4793iJ2.h(this)).getFocusOwner();
        InterfaceC1723Qo1 h = AbstractC4793iJ2.h(this);
        boolean z = (view == null || view.equals(h) || !DQ2.b(d, view)) ? false : true;
        boolean z2 = (view2 == null || view2.equals(h) || !DQ2.b(d, view2)) ? false : true;
        if (z && z2) {
            this.a0 = view2;
            return;
        }
        if (!z2) {
            if (!z) {
                this.a0 = null;
                return;
            }
            this.a0 = null;
            if (Q0().R0().a()) {
                ((b) focusOwner).a(8, false, false);
                return;
            }
            return;
        }
        this.a0 = view2;
        C1882Sc0 Q0 = Q0();
        int ordinal = Q0.R0().ordinal();
        if (ordinal == 0 || ordinal == 1 || ordinal == 2) {
            return;
        }
        if (ordinal != 3) {
            throw new RuntimeException();
        }
        C4862ib c4862ib = ((b) focusOwner).h;
        try {
            if (c4862ib.O) {
                C4862ib.c(c4862ib);
            }
            c4862ib.O = true;
            NQ2.h(Q0);
            C4862ib.d(c4862ib);
        } catch (Throwable th) {
            C4862ib.d(c4862ib);
            throw th;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.getViewTreeObserver().addOnGlobalFocusChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        view.getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
    }
}
