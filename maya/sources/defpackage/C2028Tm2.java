package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* renamed from: Tm2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2028Tm2 implements InterfaceC5001j91 {
    public P81 N;
    public U81 O;
    public final /* synthetic */ Toolbar P;

    public C2028Tm2(Toolbar toolbar) {
        this.P = toolbar;
    }

    @Override // defpackage.InterfaceC5001j91
    public final boolean b(U81 u81) {
        Toolbar toolbar = this.P;
        KeyEvent.Callback callback = toolbar.V;
        if (callback instanceof QK) {
            SearchView searchView = (SearchView) ((QK) callback);
            SearchView.SearchAutoComplete searchAutoComplete = searchView.f0;
            searchAutoComplete.setText("");
            searchAutoComplete.setSelection(searchAutoComplete.length());
            searchView.L0 = "";
            searchView.clearFocus();
            searchView.u(true);
            searchAutoComplete.setImeOptions(searchView.N0);
            searchView.M0 = false;
        }
        toolbar.removeView(toolbar.V);
        toolbar.removeView(toolbar.U);
        toolbar.V = null;
        ArrayList arrayList = toolbar.u0;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.O = null;
        toolbar.requestLayout();
        u81.B = false;
        u81.n.o(false);
        toolbar.s();
        return true;
    }

    @Override // defpackage.InterfaceC5001j91
    public final boolean d(U81 u81) {
        Toolbar toolbar = this.P;
        toolbar.c();
        ViewParent parent = toolbar.U.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.U);
            }
            toolbar.addView(toolbar.U);
        }
        View view = u81.z;
        if (view == null) {
            view = null;
        }
        toolbar.V = view;
        this.O = u81;
        ViewParent parent2 = view.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.V);
            }
            C2132Um2 g = Toolbar.g();
            g.a = (toolbar.d0 & 112) | 8388611;
            g.b = 2;
            toolbar.V.setLayoutParams(g);
            toolbar.addView(toolbar.V);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((C2132Um2) childAt.getLayoutParams()).b != 2 && childAt != toolbar.N) {
                toolbar.removeViewAt(childCount);
                toolbar.u0.add(childAt);
            }
        }
        toolbar.requestLayout();
        u81.B = true;
        u81.n.o(false);
        KeyEvent.Callback callback = toolbar.V;
        if (callback instanceof QK) {
            SearchView searchView = (SearchView) ((QK) callback);
            if (!searchView.M0) {
                searchView.M0 = true;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.f0;
                int imeOptions = searchAutoComplete.getImeOptions();
                searchView.N0 = imeOptions;
                searchAutoComplete.setImeOptions(imeOptions | 33554432);
                searchAutoComplete.setText("");
                searchView.setIconified(false);
            }
        }
        toolbar.s();
        return true;
    }

    @Override // defpackage.InterfaceC5001j91
    public final void e() {
        if (this.O != null) {
            P81 p81 = this.N;
            if (p81 != null) {
                int size = p81.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.N.getItem(i) == this.O) {
                        return;
                    }
                }
            }
            b(this.O);
        }
    }

    @Override // defpackage.InterfaceC5001j91
    public final void g(P81 p81, boolean z) {
    }

    @Override // defpackage.InterfaceC5001j91
    public final void h(Context context, P81 p81) {
        U81 u81;
        P81 p812 = this.N;
        if (p812 != null && (u81 = this.O) != null) {
            p812.d(u81);
        }
        this.N = p81;
    }

    @Override // defpackage.InterfaceC5001j91
    public final boolean i(SubMenuC0633Gb2 subMenuC0633Gb2) {
        return false;
    }

    @Override // defpackage.InterfaceC5001j91
    public final boolean j() {
        return false;
    }
}
