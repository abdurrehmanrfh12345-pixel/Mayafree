package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class L81 extends BaseAdapter {
    public final P81 N;
    public int O = -1;
    public boolean P;
    public final boolean Q;
    public final LayoutInflater R;
    public final int S;

    public L81(P81 p81, LayoutInflater layoutInflater, boolean z, int i) {
        this.Q = z;
        this.R = layoutInflater;
        this.N = p81;
        this.S = i;
        a();
    }

    public final void a() {
        P81 p81 = this.N;
        U81 u81 = p81.s;
        if (u81 != null) {
            p81.i();
            ArrayList arrayList = p81.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((U81) arrayList.get(i)) == u81) {
                    this.O = i;
                    return;
                }
            }
        }
        this.O = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final U81 getItem(int i) {
        ArrayList k;
        boolean z = this.Q;
        P81 p81 = this.N;
        if (z) {
            p81.i();
            k = p81.j;
        } else {
            k = p81.k();
        }
        int i2 = this.O;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (U81) k.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList k;
        boolean z = this.Q;
        P81 p81 = this.N;
        if (z) {
            p81.i();
            k = p81.j;
        } else {
            k = p81.k();
        }
        return this.O < 0 ? k.size() : k.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.R.inflate(this.S, viewGroup, false);
        }
        int i2 = getItem(i).b;
        int i3 = i - 1;
        int i4 = i3 >= 0 ? getItem(i3).b : i2;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.N.l() && i2 != i4) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        InterfaceC5752m91 interfaceC5752m91 = (InterfaceC5752m91) view;
        if (this.P) {
            listMenuItemView.setForceShowIcon(true);
        }
        interfaceC5752m91.a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
