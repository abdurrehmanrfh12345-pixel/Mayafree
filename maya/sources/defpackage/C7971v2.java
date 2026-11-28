package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.getmaya.android.R;
import java.util.ArrayList;

/* renamed from: v2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7971v2 implements InterfaceC5001j91 {
    public final Context N;
    public Context O;
    public P81 P;
    public final LayoutInflater Q;
    public InterfaceC4752i91 R;
    public ActionMenuView T;
    public C7721u2 U;
    public Drawable V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public int Z;
    public int a0;
    public int b0;
    public boolean c0;
    public C7221s2 e0;
    public C7221s2 f0;
    public RunnableC2622Zf0 g0;
    public C7471t2 h0;
    public final int S = R.layout.abc_action_menu_item_layout;
    public final SparseBooleanArray d0 = new SparseBooleanArray();
    public final C4804iM1 i0 = new C4804iM1(this, 5);

    public C7971v2(Context context) {
        this.N = context;
        this.Q = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v4, types: [m91] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    public final View a(U81 u81, View view, ViewGroup viewGroup) {
        View view2 = u81.z;
        if (view2 == null) {
            view2 = null;
        }
        if (view2 == null || u81.c()) {
            ActionMenuItemView actionMenuItemView = view instanceof InterfaceC5752m91 ? (InterfaceC5752m91) view : (InterfaceC5752m91) this.Q.inflate(this.S, viewGroup, false);
            actionMenuItemView.a(u81);
            ActionMenuItemView actionMenuItemView2 = actionMenuItemView;
            actionMenuItemView2.setItemInvoker(this.T);
            if (this.h0 == null) {
                this.h0 = new C7471t2(this);
            }
            actionMenuItemView2.setPopupCallback(this.h0);
            view2 = actionMenuItemView;
        }
        view2.setVisibility(u81.B ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof C8471x2)) {
            view2.setLayoutParams(ActionMenuView.i(layoutParams));
        }
        return view2;
    }

    @Override // defpackage.InterfaceC5001j91
    public final boolean b(U81 u81) {
        return false;
    }

    @Override // defpackage.InterfaceC5001j91
    public final void c(InterfaceC4752i91 interfaceC4752i91) {
        this.R = interfaceC4752i91;
    }

    @Override // defpackage.InterfaceC5001j91
    public final boolean d(U81 u81) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC5001j91
    public final void e() {
        int i;
        ViewGroup viewGroup = this.T;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            P81 p81 = this.P;
            if (p81 != null) {
                p81.i();
                ArrayList k = this.P.k();
                int size = k.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    U81 u81 = (U81) k.get(i2);
                    if (u81.d()) {
                        View childAt = viewGroup.getChildAt(i);
                        U81 itemData = childAt instanceof InterfaceC5752m91 ? ((InterfaceC5752m91) childAt).getItemData() : null;
                        View a = a(u81, childAt, viewGroup);
                        if (u81 != itemData) {
                            a.setPressed(false);
                            a.jumpDrawablesToCurrentState();
                        }
                        if (a != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) a.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(a);
                            }
                            this.T.addView(a, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.U) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        this.T.requestLayout();
        P81 p812 = this.P;
        if (p812 != null) {
            p812.i();
            ArrayList arrayList2 = p812.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ((U81) arrayList2.get(i3)).getClass();
            }
        }
        P81 p813 = this.P;
        if (p813 != null) {
            p813.i();
            arrayList = p813.j;
        }
        if (this.X && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((U81) arrayList.get(0)).B;
            } else if (size3 > 0) {
                z = true;
            }
        }
        if (z) {
            if (this.U == null) {
                this.U = new C7721u2(this, this.N);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.U.getParent();
            if (viewGroup3 != this.T) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.U);
                }
                ActionMenuView actionMenuView = this.T;
                C7721u2 c7721u2 = this.U;
                actionMenuView.getClass();
                C8471x2 h = ActionMenuView.h();
                h.a = true;
                actionMenuView.addView(c7721u2, h);
            }
        } else {
            C7721u2 c7721u22 = this.U;
            if (c7721u22 != null) {
                ViewParent parent = c7721u22.getParent();
                ActionMenuView actionMenuView2 = this.T;
                if (parent == actionMenuView2) {
                    actionMenuView2.removeView(this.U);
                }
            }
        }
        this.T.setOverflowReserved(this.X);
    }

    public final boolean f() {
        ActionMenuView actionMenuView;
        RunnableC2622Zf0 runnableC2622Zf0 = this.g0;
        if (runnableC2622Zf0 != null && (actionMenuView = this.T) != null) {
            actionMenuView.removeCallbacks(runnableC2622Zf0);
            this.g0 = null;
            return true;
        }
        C7221s2 c7221s2 = this.e0;
        if (c7221s2 == null) {
            return false;
        }
        if (c7221s2.b()) {
            c7221s2.j.dismiss();
        }
        return true;
    }

    @Override // defpackage.InterfaceC5001j91
    public final void g(P81 p81, boolean z) {
        f();
        C7221s2 c7221s2 = this.f0;
        if (c7221s2 != null && c7221s2.b()) {
            c7221s2.j.dismiss();
        }
        InterfaceC4752i91 interfaceC4752i91 = this.R;
        if (interfaceC4752i91 != null) {
            interfaceC4752i91.g(p81, z);
        }
    }

    @Override // defpackage.InterfaceC5001j91
    public final void h(Context context, P81 p81) {
        this.O = context;
        LayoutInflater.from(context);
        this.P = p81;
        Resources resources = context.getResources();
        if (!this.Y) {
            this.X = true;
        }
        int i = 2;
        this.Z = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.b0 = i;
        int i4 = this.Z;
        if (this.X) {
            if (this.U == null) {
                C7721u2 c7721u2 = new C7721u2(this, this.N);
                this.U = c7721u2;
                if (this.W) {
                    c7721u2.setImageDrawable(this.V);
                    this.V = null;
                    this.W = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.U.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i4 -= this.U.getMeasuredWidth();
        } else {
            this.U = null;
        }
        this.a0 = i4;
        float f = resources.getDisplayMetrics().density;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC5001j91
    public final boolean i(SubMenuC0633Gb2 subMenuC0633Gb2) {
        boolean z;
        if (!subMenuC0633Gb2.hasVisibleItems()) {
            return false;
        }
        SubMenuC0633Gb2 subMenuC0633Gb22 = subMenuC0633Gb2;
        while (true) {
            P81 p81 = subMenuC0633Gb22.v;
            if (p81 == this.P) {
                break;
            }
            subMenuC0633Gb22 = (SubMenuC0633Gb2) p81;
        }
        ActionMenuView actionMenuView = this.T;
        View view = null;
        if (actionMenuView != null) {
            int childCount = actionMenuView.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = actionMenuView.getChildAt(i);
                if ((childAt instanceof InterfaceC5752m91) && ((InterfaceC5752m91) childAt).getItemData() == subMenuC0633Gb22.w) {
                    view = childAt;
                    break;
                }
                i++;
            }
        }
        if (view == null) {
            return false;
        }
        subMenuC0633Gb2.w.getClass();
        int size = subMenuC0633Gb2.f.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                z = false;
                break;
            }
            MenuItem item = subMenuC0633Gb2.getItem(i2);
            if (item.isVisible() && item.getIcon() != null) {
                z = true;
                break;
            }
            i2++;
        }
        C7221s2 c7221s2 = new C7221s2(this, this.O, subMenuC0633Gb2, view);
        this.f0 = c7221s2;
        c7221s2.h = z;
        X81 x81 = c7221s2.j;
        if (x81 != null) {
            x81.o(z);
        }
        C7221s2 c7221s22 = this.f0;
        if (!c7221s22.b()) {
            if (c7221s22.f == null) {
                throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
            }
            c7221s22.d(0, 0, false, false);
        }
        InterfaceC4752i91 interfaceC4752i91 = this.R;
        if (interfaceC4752i91 != null) {
            interfaceC4752i91.u(subMenuC0633Gb2);
        }
        return true;
    }

    @Override // defpackage.InterfaceC5001j91
    public final boolean j() {
        int i;
        ArrayList arrayList;
        int i2;
        boolean z;
        P81 p81 = this.P;
        if (p81 != null) {
            arrayList = p81.k();
            i = arrayList.size();
        } else {
            i = 0;
            arrayList = null;
        }
        int i3 = this.b0;
        int i4 = this.a0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ActionMenuView actionMenuView = this.T;
        int i5 = 0;
        boolean z2 = false;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i2 = 2;
            z = true;
            if (i5 >= i) {
                break;
            }
            U81 u81 = (U81) arrayList.get(i5);
            int i8 = u81.y;
            if ((i8 & 2) == 2) {
                i6++;
            } else if ((i8 & 1) == 1) {
                i7++;
            } else {
                z2 = true;
            }
            if (this.c0 && u81.B) {
                i3 = 0;
            }
            i5++;
        }
        if (this.X && (z2 || i7 + i6 > i3)) {
            i3--;
        }
        int i9 = i3 - i6;
        SparseBooleanArray sparseBooleanArray = this.d0;
        sparseBooleanArray.clear();
        int i10 = 0;
        int i11 = 0;
        while (i10 < i) {
            U81 u812 = (U81) arrayList.get(i10);
            int i12 = u812.y;
            boolean z3 = (i12 & 2) == i2 ? z : false;
            int i13 = u812.b;
            if (z3) {
                View a = a(u812, null, actionMenuView);
                a.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredWidth = a.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                if (i13 != 0) {
                    sparseBooleanArray.put(i13, z);
                }
                u812.f(z);
            } else if ((i12 & 1) == z) {
                boolean z4 = sparseBooleanArray.get(i13);
                boolean z5 = ((i9 > 0 || z4) && i4 > 0) ? z : false;
                if (z5) {
                    View a2 = a(u812, null, actionMenuView);
                    a2.measure(makeMeasureSpec, makeMeasureSpec);
                    int measuredWidth2 = a2.getMeasuredWidth();
                    i4 -= measuredWidth2;
                    if (i11 == 0) {
                        i11 = measuredWidth2;
                    }
                    z5 &= i4 + i11 > 0;
                }
                if (z5 && i13 != 0) {
                    sparseBooleanArray.put(i13, true);
                } else if (z4) {
                    sparseBooleanArray.put(i13, false);
                    for (int i14 = 0; i14 < i10; i14++) {
                        U81 u813 = (U81) arrayList.get(i14);
                        if (u813.b == i13) {
                            if (u813.d()) {
                                i9++;
                            }
                            u813.f(false);
                        }
                    }
                }
                if (z5) {
                    i9--;
                }
                u812.f(z5);
            } else {
                u812.f(false);
                i10++;
                i2 = 2;
                z = true;
            }
            i10++;
            i2 = 2;
            z = true;
        }
        return z;
    }

    public final boolean k() {
        P81 p81;
        if (!this.X) {
            return false;
        }
        C7221s2 c7221s2 = this.e0;
        if ((c7221s2 != null && c7221s2.b()) || (p81 = this.P) == null || this.T == null || this.g0 != null) {
            return false;
        }
        p81.i();
        if (p81.j.isEmpty()) {
            return false;
        }
        RunnableC2622Zf0 runnableC2622Zf0 = new RunnableC2622Zf0((Object) this, (Object) new C7221s2(this, this.O, this.P, this.U), false, 1);
        this.g0 = runnableC2622Zf0;
        this.T.post(runnableC2622Zf0);
        return true;
    }
}
