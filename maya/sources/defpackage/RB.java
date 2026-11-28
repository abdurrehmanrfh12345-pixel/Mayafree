package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.getmaya.android.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class RB extends X81 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public final Context O;
    public final int P;
    public final int Q;
    public final int R;
    public final boolean S;
    public final Handler T;
    public View b0;
    public View c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public int g0;
    public int h0;
    public boolean j0;
    public InterfaceC4752i91 k0;
    public ViewTreeObserver l0;
    public PopupWindow.OnDismissListener m0;
    public boolean n0;
    public final ArrayList U = new ArrayList();
    public final ArrayList V = new ArrayList();
    public final OB W = new OB(this, 0);
    public final ViewOnAttachStateChangeListenerC5107ja X = new ViewOnAttachStateChangeListenerC5107ja(this, 1);
    public final CP Y = new CP(this, 17);
    public int Z = 0;
    public int a0 = 0;
    public boolean i0 = false;

    public RB(Context context, View view, int i, int i2, boolean z) {
        this.O = context;
        this.b0 = view;
        this.Q = i;
        this.R = i2;
        this.S = z;
        Field field = AbstractC3941ev2.a;
        this.d0 = view.getLayoutDirection() == 1 ? 0 : 1;
        Resources resources = context.getResources();
        this.P = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.T = new Handler();
    }

    @Override // defpackage.PY1
    public final void a() {
        if (k()) {
            return;
        }
        ArrayList arrayList = this.U;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            v((P81) it.next());
        }
        arrayList.clear();
        View view = this.b0;
        this.c0 = view;
        if (view != null) {
            boolean z = this.l0 == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.l0 = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.W);
            }
            this.c0.addOnAttachStateChangeListener(this.X);
        }
    }

    @Override // defpackage.InterfaceC5001j91
    public final void c(InterfaceC4752i91 interfaceC4752i91) {
        this.k0 = interfaceC4752i91;
    }

    @Override // defpackage.PY1
    public final void dismiss() {
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        if (size > 0) {
            QB[] qbArr = (QB[]) arrayList.toArray(new QB[size]);
            for (int i = size - 1; i >= 0; i--) {
                QB qb = qbArr[i];
                if (qb.a.i0.isShowing()) {
                    qb.a.dismiss();
                }
            }
        }
    }

    @Override // defpackage.InterfaceC5001j91
    public final void e() {
        Iterator it = this.V.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((QB) it.next()).a.P.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((L81) adapter).notifyDataSetChanged();
        }
    }

    @Override // defpackage.PY1
    public final ListView f() {
        ArrayList arrayList = this.V;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((QB) AbstractC6454oy.d(arrayList, 1)).a.P;
    }

    @Override // defpackage.InterfaceC5001j91
    public final void g(P81 p81, boolean z) {
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (p81 == ((QB) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            ((QB) arrayList.get(i2)).b.c(false);
        }
        QB qb = (QB) arrayList.remove(i);
        CopyOnWriteArrayList copyOnWriteArrayList = qb.b.r;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC5001j91 interfaceC5001j91 = (InterfaceC5001j91) weakReference.get();
            if (interfaceC5001j91 == null || interfaceC5001j91 == this) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        boolean z2 = this.n0;
        C3999f91 c3999f91 = qb.a;
        if (z2) {
            AbstractC2997b91.b(c3999f91.i0, null);
            c3999f91.i0.setAnimationStyle(0);
        }
        c3999f91.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.d0 = ((QB) arrayList.get(size2 - 1)).c;
        } else {
            View view = this.b0;
            Field field = AbstractC3941ev2.a;
            this.d0 = view.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z) {
                ((QB) arrayList.get(0)).b.c(false);
                return;
            }
            return;
        }
        dismiss();
        InterfaceC4752i91 interfaceC4752i91 = this.k0;
        if (interfaceC4752i91 != null) {
            interfaceC4752i91.g(p81, true);
        }
        ViewTreeObserver viewTreeObserver = this.l0;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.l0.removeGlobalOnLayoutListener(this.W);
            }
            this.l0 = null;
        }
        this.c0.removeOnAttachStateChangeListener(this.X);
        this.m0.onDismiss();
    }

    @Override // defpackage.InterfaceC5001j91
    public final boolean i(SubMenuC0633Gb2 subMenuC0633Gb2) {
        Iterator it = this.V.iterator();
        while (it.hasNext()) {
            QB qb = (QB) it.next();
            if (subMenuC0633Gb2 == qb.b) {
                qb.a.P.requestFocus();
                return true;
            }
        }
        if (!subMenuC0633Gb2.hasVisibleItems()) {
            return false;
        }
        l(subMenuC0633Gb2);
        InterfaceC4752i91 interfaceC4752i91 = this.k0;
        if (interfaceC4752i91 != null) {
            interfaceC4752i91.u(subMenuC0633Gb2);
        }
        return true;
    }

    @Override // defpackage.InterfaceC5001j91
    public final boolean j() {
        return false;
    }

    @Override // defpackage.PY1
    public final boolean k() {
        ArrayList arrayList = this.V;
        return arrayList.size() > 0 && ((QB) arrayList.get(0)).a.i0.isShowing();
    }

    @Override // defpackage.X81
    public final void l(P81 p81) {
        p81.b(this, this.O);
        if (k()) {
            v(p81);
        } else {
            this.U.add(p81);
        }
    }

    @Override // defpackage.X81
    public final void n(View view) {
        if (this.b0 != view) {
            this.b0 = view;
            int i = this.Z;
            Field field = AbstractC3941ev2.a;
            this.a0 = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // defpackage.X81
    public final void o(boolean z) {
        this.i0 = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        QB qb;
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                qb = null;
                break;
            }
            qb = (QB) arrayList.get(i);
            if (!qb.a.i0.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (qb != null) {
            qb.b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.X81
    public final void p(int i) {
        if (this.Z != i) {
            this.Z = i;
            View view = this.b0;
            Field field = AbstractC3941ev2.a;
            this.a0 = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // defpackage.X81
    public final void q(int i) {
        this.e0 = true;
        this.g0 = i;
    }

    @Override // defpackage.X81
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.m0 = onDismissListener;
    }

    @Override // defpackage.X81
    public final void s(boolean z) {
        this.j0 = z;
    }

    @Override // defpackage.X81
    public final void t(int i) {
        this.f0 = true;
        this.h0 = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0146, code lost:
    
        if (((r8.getWidth() + r10[0]) + r5) > r11.right) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0148, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x014b, code lost:
    
        r8 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0150, code lost:
    
        if ((r10[0] - r5) < 0) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0181  */
    /* JADX WARN: Type inference failed for: r7v0, types: [uJ0, f91] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(P81 p81) {
        QB qb;
        View view;
        int i;
        MenuItem menuItem;
        L81 l81;
        int i2;
        int firstVisiblePosition;
        Context context = this.O;
        LayoutInflater from = LayoutInflater.from(context);
        L81 l812 = new L81(p81, from, this.S, R.layout.abc_cascading_menu_item_layout);
        if (!k() && this.i0) {
            l812.P = true;
        } else if (k()) {
            l812.P = X81.u(p81);
        }
        int m = X81.m(l812, context, this.P);
        ?? abstractC7790uJ0 = new AbstractC7790uJ0(context, this.Q, this.R);
        abstractC7790uJ0.l0 = this.Y;
        abstractC7790uJ0.Z = this;
        abstractC7790uJ0.i0.setOnDismissListener(this);
        abstractC7790uJ0.Y = this.b0;
        abstractC7790uJ0.W = this.a0;
        abstractC7790uJ0.h0 = true;
        abstractC7790uJ0.i0.setFocusable(true);
        abstractC7790uJ0.i0.setInputMethodMode(2);
        abstractC7790uJ0.b(l812);
        Drawable background = abstractC7790uJ0.i0.getBackground();
        if (background != null) {
            Rect rect = abstractC7790uJ0.f0;
            background.getPadding(rect);
            abstractC7790uJ0.Q = rect.left + rect.right + m;
        } else {
            abstractC7790uJ0.Q = m;
        }
        abstractC7790uJ0.W = this.a0;
        ArrayList arrayList = this.V;
        if (arrayList.size() > 0) {
            qb = (QB) AbstractC6454oy.d(arrayList, 1);
            P81 p812 = qb.b;
            int size = p812.f.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    menuItem = null;
                    break;
                }
                menuItem = p812.getItem(i3);
                if (menuItem.hasSubMenu() && p81 == menuItem.getSubMenu()) {
                    break;
                } else {
                    i3++;
                }
            }
            if (menuItem != null) {
                C3748e91 c3748e91 = qb.a.P;
                ListAdapter adapter = c3748e91.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i2 = headerViewListAdapter.getHeadersCount();
                    l81 = (L81) headerViewListAdapter.getWrappedAdapter();
                } else {
                    l81 = (L81) adapter;
                    i2 = 0;
                }
                int count = l81.getCount();
                int i4 = 0;
                while (true) {
                    if (i4 >= count) {
                        i4 = -1;
                        break;
                    } else if (menuItem == l81.getItem(i4)) {
                        break;
                    } else {
                        i4++;
                    }
                }
                if (i4 != -1 && (firstVisiblePosition = (i4 + i2) - c3748e91.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < c3748e91.getChildCount()) {
                    view = c3748e91.getChildAt(firstVisiblePosition);
                    if (view == null) {
                        int i5 = Build.VERSION.SDK_INT;
                        C4376gf c4376gf = abstractC7790uJ0.i0;
                        if (i5 <= 28) {
                            Method method = C3999f91.m0;
                            if (method != null) {
                                try {
                                    method.invoke(c4376gf, Boolean.FALSE);
                                } catch (Exception unused) {
                                }
                            }
                        } else {
                            AbstractC3247c91.a(c4376gf, false);
                        }
                        AbstractC2997b91.a(abstractC7790uJ0.i0, null);
                        C3748e91 c3748e912 = ((QB) arrayList.get(arrayList.size() - 1)).a.P;
                        int[] iArr = new int[2];
                        c3748e912.getLocationOnScreen(iArr);
                        Rect rect2 = new Rect();
                        this.c0.getWindowVisibleDisplayFrame(rect2);
                        if (this.d0 == 1) {
                        }
                        boolean z = i == 1;
                        this.d0 = i;
                        abstractC7790uJ0.Y = view;
                        if ((this.a0 & 5) != 5) {
                            m = z ? view.getWidth() : 0 - m;
                        } else if (!z) {
                            m = 0 - view.getWidth();
                        }
                        abstractC7790uJ0.R = m;
                        abstractC7790uJ0.V = true;
                        abstractC7790uJ0.U = true;
                        abstractC7790uJ0.S = 0;
                        abstractC7790uJ0.T = true;
                    } else {
                        if (this.e0) {
                            abstractC7790uJ0.R = this.g0;
                        }
                        if (this.f0) {
                            abstractC7790uJ0.S = this.h0;
                            abstractC7790uJ0.T = true;
                        }
                        Rect rect3 = this.N;
                        abstractC7790uJ0.g0 = rect3 != null ? new Rect(rect3) : null;
                    }
                    arrayList.add(new QB(abstractC7790uJ0, p81, this.d0));
                    abstractC7790uJ0.a();
                    C3748e91 c3748e913 = abstractC7790uJ0.P;
                    c3748e913.setOnKeyListener(this);
                    if (qb == null || !this.j0 || p81.l == null) {
                        return;
                    }
                    FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c3748e913, false);
                    TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                    frameLayout.setEnabled(false);
                    textView.setText(p81.l);
                    c3748e913.addHeaderView(frameLayout, null, false);
                    abstractC7790uJ0.a();
                    return;
                }
            }
        } else {
            qb = null;
        }
        view = null;
        if (view == null) {
        }
        arrayList.add(new QB(abstractC7790uJ0, p81, this.d0));
        abstractC7790uJ0.a();
        C3748e91 c3748e9132 = abstractC7790uJ0.P;
        c3748e9132.setOnKeyListener(this);
        if (qb == null) {
        }
    }
}
