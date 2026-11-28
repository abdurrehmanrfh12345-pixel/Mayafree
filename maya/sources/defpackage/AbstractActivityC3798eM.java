package defpackage;

import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import com.getmaya.android.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: eM */
/* loaded from: classes.dex */
public abstract class AbstractActivityC3798eM extends Activity implements InterfaceC0713Gv2, InterfaceC0467Em0, InterfaceC7057rN1, InterfaceC3892ej1, Q2, InterfaceC9036zI0 {
    public static final /* synthetic */ int g0 = 0;
    public final BI0 N = new BI0(this);
    public final C4073fS O;
    public final C0123Be0 P;
    public final C4862ib Q;
    public C0609Fv2 R;
    public final ViewTreeObserverOnDrawListenerC3047bM S;
    public final C0021Ae2 T;
    public final AtomicInteger U;
    public final C3297cM V;
    public final CopyOnWriteArrayList W;
    public final CopyOnWriteArrayList X;
    public final CopyOnWriteArrayList Y;
    public final CopyOnWriteArrayList Z;
    public final CopyOnWriteArrayList a0;
    public final CopyOnWriteArrayList b0;
    public boolean c0;
    public boolean d0;
    public final C0021Ae2 e0;
    public final C0021Ae2 f0;

    public AbstractActivityC3798eM() {
        C4073fS c4073fS = new C4073fS();
        this.O = c4073fS;
        this.P = new C0123Be0(16);
        C4862ib c4862ib = new C4862ib(this);
        this.Q = c4862ib;
        this.S = new ViewTreeObserverOnDrawListenerC3047bM(this);
        this.T = new C0021Ae2(new C3548dM(this, 2));
        this.U = new AtomicInteger();
        this.V = new C3297cM(this);
        this.W = new CopyOnWriteArrayList();
        this.X = new CopyOnWriteArrayList();
        this.Y = new CopyOnWriteArrayList();
        this.Z = new CopyOnWriteArrayList();
        this.a0 = new CopyOnWriteArrayList();
        this.b0 = new CopyOnWriteArrayList();
        BI0 bi0 = this.N;
        if (bi0 == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.".toString());
        }
        final int i = 0;
        bi0.a(new InterfaceC8286wI0(this) { // from class: WL
            public final /* synthetic */ AbstractActivityC3798eM O;

            {
                this.O = this;
            }

            @Override // defpackage.InterfaceC8286wI0
            public final void w(InterfaceC9036zI0 interfaceC9036zI0, EnumC5787mI0 enumC5787mI0) {
                Window window;
                View peekDecorView;
                switch (i) {
                    case 0:
                        if (enumC5787mI0 != EnumC5787mI0.ON_STOP || (window = this.O.getWindow()) == null || (peekDecorView = window.peekDecorView()) == null) {
                            return;
                        }
                        peekDecorView.cancelPendingInputEvents();
                        return;
                    default:
                        AbstractActivityC3798eM abstractActivityC3798eM = this.O;
                        if (enumC5787mI0 == EnumC5787mI0.ON_DESTROY) {
                            abstractActivityC3798eM.O.b = null;
                            if (!abstractActivityC3798eM.isChangingConfigurations()) {
                                abstractActivityC3798eM.e().a();
                            }
                            ViewTreeObserverOnDrawListenerC3047bM viewTreeObserverOnDrawListenerC3047bM = abstractActivityC3798eM.S;
                            AbstractActivityC3798eM abstractActivityC3798eM2 = viewTreeObserverOnDrawListenerC3047bM.Q;
                            abstractActivityC3798eM2.getWindow().getDecorView().removeCallbacks(viewTreeObserverOnDrawListenerC3047bM);
                            abstractActivityC3798eM2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(viewTreeObserverOnDrawListenerC3047bM);
                            return;
                        }
                        return;
                }
            }
        });
        final int i2 = 1;
        this.N.a(new InterfaceC8286wI0(this) { // from class: WL
            public final /* synthetic */ AbstractActivityC3798eM O;

            {
                this.O = this;
            }

            @Override // defpackage.InterfaceC8286wI0
            public final void w(InterfaceC9036zI0 interfaceC9036zI0, EnumC5787mI0 enumC5787mI0) {
                Window window;
                View peekDecorView;
                switch (i2) {
                    case 0:
                        if (enumC5787mI0 != EnumC5787mI0.ON_STOP || (window = this.O.getWindow()) == null || (peekDecorView = window.peekDecorView()) == null) {
                            return;
                        }
                        peekDecorView.cancelPendingInputEvents();
                        return;
                    default:
                        AbstractActivityC3798eM abstractActivityC3798eM = this.O;
                        if (enumC5787mI0 == EnumC5787mI0.ON_DESTROY) {
                            abstractActivityC3798eM.O.b = null;
                            if (!abstractActivityC3798eM.isChangingConfigurations()) {
                                abstractActivityC3798eM.e().a();
                            }
                            ViewTreeObserverOnDrawListenerC3047bM viewTreeObserverOnDrawListenerC3047bM = abstractActivityC3798eM.S;
                            AbstractActivityC3798eM abstractActivityC3798eM2 = viewTreeObserverOnDrawListenerC3047bM.Q;
                            abstractActivityC3798eM2.getWindow().getDecorView().removeCallbacks(viewTreeObserverOnDrawListenerC3047bM);
                            abstractActivityC3798eM2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(viewTreeObserverOnDrawListenerC3047bM);
                            return;
                        }
                        return;
                }
            }
        });
        this.N.a(new VF1(this, 1));
        c4862ib.r();
        WO2.c(this);
        ((H50) c4862ib.Q).e("android:support:activity-result", new XL(this, 0));
        YL yl = new YL(this);
        if (((Context) c4073fS.b) != null) {
            yl.a();
        }
        ((CopyOnWriteArraySet) c4073fS.a).add(yl);
        this.e0 = new C0021Ae2(new C3548dM(this, 0));
        this.f0 = new C0021Ae2(new C3548dM(this, 3));
    }

    @Override // defpackage.InterfaceC3892ej1
    public final C3642dj1 a() {
        return (C3642dj1) this.f0.getValue();
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        h();
        this.S.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // defpackage.InterfaceC7057rN1
    public final H50 b() {
        return (H50) this.Q.Q;
    }

    @Override // defpackage.InterfaceC0467Em0
    public final InterfaceC0401Dv2 c() {
        return (InterfaceC0401Dv2) this.e0.getValue();
    }

    @Override // defpackage.InterfaceC0467Em0
    public final CP2 d() {
        C5872md1 c5872md1 = new C5872md1();
        if (getApplication() != null) {
            c5872md1.y(C0297Cv2.d, getApplication());
        }
        c5872md1.y(WO2.a, this);
        c5872md1.y(WO2.b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            c5872md1.y(WO2.c, extras);
        }
        return c5872md1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v9, types: [dv2, java.lang.Object] */
    @Override // android.app.Activity, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Object invoke;
        boolean booleanValue;
        if (AbstractC5853mY2.g(getWindow().getDecorView(), keyEvent)) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return super.dispatchKeyEvent(keyEvent);
        }
        onUserInteraction();
        Window window = getWindow();
        boolean z = false;
        if (window.hasFeature(8)) {
            ActionBar actionBar = getActionBar();
            if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                if (!AbstractC5853mY2.a) {
                    try {
                        AbstractC5853mY2.b = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                    } catch (NoSuchMethodException unused) {
                    }
                    AbstractC5853mY2.a = true;
                }
                Method method = AbstractC5853mY2.b;
                if (method != null) {
                    try {
                        invoke = method.invoke(actionBar, keyEvent);
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                    if (invoke != null) {
                        booleanValue = ((Boolean) invoke).booleanValue();
                        if (booleanValue) {
                            return true;
                        }
                    }
                }
                booleanValue = false;
                if (booleanValue) {
                }
            }
        }
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        Field field = AbstractC3941ev2.a;
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList = C3690dv2.d;
            C3690dv2 c3690dv2 = (C3690dv2) decorView.getTag(R.id.tag_unhandled_key_event_manager);
            C3690dv2 c3690dv22 = c3690dv2;
            if (c3690dv2 == null) {
                ?? obj = new Object();
                obj.a = null;
                obj.b = null;
                obj.c = null;
                decorView.setTag(R.id.tag_unhandled_key_event_manager, obj);
                c3690dv22 = obj;
            }
            if (keyEvent.getAction() == 0) {
                WeakHashMap weakHashMap = c3690dv22.a;
                if (weakHashMap != null) {
                    weakHashMap.clear();
                }
                ArrayList arrayList2 = C3690dv2.d;
                if (!arrayList2.isEmpty()) {
                    synchronized (arrayList2) {
                        try {
                            if (c3690dv22.a == null) {
                                c3690dv22.a = new WeakHashMap();
                            }
                            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                                ArrayList arrayList3 = C3690dv2.d;
                                View view = (View) ((WeakReference) arrayList3.get(size)).get();
                                if (view == null) {
                                    arrayList3.remove(size);
                                } else {
                                    c3690dv22.a.put(view, Boolean.TRUE);
                                    for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                        c3690dv22.a.put((View) parent, Boolean.TRUE);
                                    }
                                }
                            }
                        } finally {
                        }
                    }
                }
            }
            View a = c3690dv22.a(decorView);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (a != null && !KeyEvent.isModifierKey(keyCode)) {
                    if (c3690dv22.b == null) {
                        c3690dv22.b = new SparseArray();
                    }
                    c3690dv22.b.put(keyCode, new WeakReference(a));
                }
            }
            if (a != null) {
                z = true;
            }
        }
        if (z) {
            return true;
        }
        return keyEvent.dispatch(this, decorView != 0 ? decorView.getKeyDispatcherState() : null, this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        if (AbstractC5853mY2.g(getWindow().getDecorView(), keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // defpackage.InterfaceC0713Gv2
    public final C0609Fv2 e() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.".toString());
        }
        if (this.R == null) {
            C2796aM c2796aM = (C2796aM) getLastNonConfigurationInstance();
            if (c2796aM != null) {
                this.R = c2796aM.a;
            }
            if (this.R == null) {
                this.R = new C0609Fv2();
            }
        }
        return this.R;
    }

    @Override // defpackage.InterfaceC9036zI0
    public final BI0 f() {
        return this.N;
    }

    public final void h() {
        AbstractC6829qS2.e(getWindow().getDecorView(), this);
        AbstractC8078vS2.b(getWindow().getDecorView(), this);
        AbstractC7578tS2.h(getWindow().getDecorView(), this);
        getWindow().getDecorView().setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        getWindow().getDecorView().setTag(R.id.report_drawn, this);
    }

    public final void i(Bundle bundle) {
        super.onCreate(bundle);
        int i = BJ1.O;
        GX2.c(this);
    }

    public final void j(Bundle bundle) {
        this.N.g(EnumC6037nI0.P);
        super.onSaveInstanceState(bundle);
    }

    public final M2 k(H2 h2, N2 n2) {
        String str = "activity_rq#" + this.U.getAndIncrement();
        BI0 bi0 = this.N;
        if (!(!bi0.d.a(EnumC6037nI0.Q))) {
            throw new IllegalStateException(("LifecycleOwner " + this + " is attempting to register while current state is " + bi0.d + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        C3297cM c3297cM = this.V;
        c3297cM.c(str);
        LinkedHashMap linkedHashMap = c3297cM.c;
        L2 l2 = (L2) linkedHashMap.get(str);
        if (l2 == null) {
            l2 = new L2(bi0);
        }
        L2 l22 = l2;
        J2 j2 = new J2(c3297cM, str, n2, h2, 0);
        l22.a.a(j2);
        l22.b.add(j2);
        linkedHashMap.put(str, l22);
        return new M2(c3297cM, str, h2, 0);
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (this.V.a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        a().d();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator it = this.W.iterator();
        while (it.hasNext()) {
            ((PQ) it.next()).a(configuration);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        this.Q.s(bundle);
        C4073fS c4073fS = this.O;
        c4073fS.b = this;
        Iterator it = ((CopyOnWriteArraySet) c4073fS.a).iterator();
        while (it.hasNext()) {
            ((YL) it.next()).a();
        }
        i(bundle);
        int i = BJ1.O;
        GX2.c(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.P.O).iterator();
        if (!it.hasNext()) {
            return true;
        }
        AbstractC8232w42.l(it.next());
        throw null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i != 0) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) this.P.O).iterator();
        if (!it.hasNext()) {
            return false;
        }
        AbstractC8232w42.l(it.next());
        throw null;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        if (this.c0) {
            return;
        }
        Iterator it = this.Z.iterator();
        while (it.hasNext()) {
            ((PQ) it.next()).a(new C5435kt0(5));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.Y.iterator();
        while (it.hasNext()) {
            ((PQ) it.next()).a(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.P.O).iterator();
        if (it.hasNext()) {
            AbstractC8232w42.l(it.next());
            throw null;
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.d0) {
            return;
        }
        Iterator it = this.a0.iterator();
        while (it.hasNext()) {
            ((PQ) it.next()).a(new Object());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.P.O).iterator();
        if (!it.hasNext()) {
            return true;
        }
        AbstractC8232w42.l(it.next());
        throw null;
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (this.V.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, aM] */
    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        C2796aM c2796aM;
        C0609Fv2 c0609Fv2 = this.R;
        if (c0609Fv2 == null && (c2796aM = (C2796aM) getLastNonConfigurationInstance()) != null) {
            c0609Fv2 = c2796aM.a;
        }
        if (c0609Fv2 == null) {
            return null;
        }
        ?? obj = new Object();
        obj.a = c0609Fv2;
        return obj;
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        BI0 bi0 = this.N;
        if (bi0 instanceof BI0) {
            bi0.g(EnumC6037nI0.P);
        }
        j(bundle);
        this.Q.t(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.X.iterator();
        while (it.hasNext()) {
            ((PQ) it.next()).a(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.b0.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (NP2.a()) {
                Trace.beginSection("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            C0335Df0 c0335Df0 = (C0335Df0) this.T.getValue();
            synchronized (c0335Df0.a) {
                try {
                    c0335Df0.b = true;
                    Iterator it = c0335Df0.c.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC0439Ef0) it.next()).a();
                    }
                    c0335Df0.c.clear();
                } finally {
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i) {
        h();
        this.S.a(getWindow().getDecorView());
        super.setContentView(i);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        h();
        this.S.a(getWindow().getDecorView());
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        this.c0 = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.c0 = false;
            Iterator it = this.Z.iterator();
            while (it.hasNext()) {
                ((PQ) it.next()).a(new C5435kt0(5));
            }
        } catch (Throwable th) {
            this.c0 = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        this.d0 = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.d0 = false;
            Iterator it = this.a0.iterator();
            while (it.hasNext()) {
                ((PQ) it.next()).a(new Object());
            }
        } catch (Throwable th) {
            this.d0 = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        h();
        this.S.a(getWindow().getDecorView());
        super.setContentView(view, layoutParams);
    }
}
