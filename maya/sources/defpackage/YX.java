package defpackage;

import android.content.ComponentCallbacks;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.util.Log;
import android.view.ContextMenu;
import android.view.View;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class YX implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener, ComponentCallbacks, View.OnCreateContextMenuListener, InterfaceC9036zI0, InterfaceC0713Gv2, InterfaceC0467Em0, InterfaceC7057rN1 {
    public static final Object W = null;
    public final String N = UUID.randomUUID().toString();
    public final EnumC6037nI0 O;
    public final BI0 P;
    public final C4862ib Q;
    public final XX R;
    public final boolean S;
    public final int T;
    public boolean U;
    public boolean V;

    public YX() {
        new C4526hF2(19);
        this.O = EnumC6037nI0.R;
        new OJ0();
        new AtomicInteger();
        new ArrayList();
        this.P = new BI0(this);
        this.Q = new C4862ib(this);
        new RunnableC3353ca(this, 2);
        new WX(this);
        this.R = new XX(this);
        this.S = true;
        this.T = -1;
        new CP(this, 23);
    }

    @Override // defpackage.InterfaceC7057rN1
    public final H50 b() {
        return (H50) this.Q.Q;
    }

    @Override // defpackage.InterfaceC0467Em0
    public final InterfaceC0401Dv2 c() {
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    @Override // defpackage.InterfaceC0713Gv2
    public final C0609Fv2 e() {
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    @Override // defpackage.InterfaceC9036zI0
    public final BI0 f() {
        return this.P;
    }

    public final int g() {
        return this.O.ordinal();
    }

    public final C4526hF2 h() {
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public final void i() {
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    public final View j() {
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.U) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            toString();
        }
        if (this.V) {
            return;
        }
        this.V = true;
        this.U = true;
        if (this.T < 0) {
            C8909yn c8909yn = new C8909yn(h());
            c8909yn.a(new C8874ye0(3, this));
            c8909yn.e(true);
        } else {
            C4526hF2 h = h();
            int i = this.T;
            if (i < 0) {
                throw new IllegalArgumentException(AbstractC4244g8.j("Bad id: ", i));
            }
            h.getClass();
            throw new IllegalStateException("FragmentManager has not been attached to a host.");
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.N);
        sb.append(")");
        return sb.toString();
    }
}
